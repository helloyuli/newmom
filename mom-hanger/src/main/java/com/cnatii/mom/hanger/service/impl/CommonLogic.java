package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.RankReflowFlag;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ModelProcessSortDeleteLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.service.DispatchLogService;
import com.cnatii.mom.hanger.service.RankLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 公共逻辑
 *
 * @author WangY
 * @date 2024/01/21
 */
@Component
public class CommonLogic {


    @Resource
    private DispatchBiz dispatchBiz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private MesApi mesApi;

    @Resource
    private RankLogService rankLogService;

    @Resource
    private DispatchLogService dispatchLogService;

    /**
     * 工序流，跨部件连线方法
     *
     * @param addDto 添加dto
     */
    public List<ProcessFlowShowViewDto> lineTo(ProcessFlowToAddDto addDto) {
        //线的起点
        ProcessFlowViewDto beginPointVo = addDto.getBeginPointVo();
        //线的终点
        ProcessFlowViewDto endPointVo = addDto.getEndPointVo();
        //款式工序流模型
        List<ProcessFlowShowViewDto> modelList = addDto.getAllLineList();

        checkLineTo(beginPointVo, endPointVo, modelList);
        /** 连线时 这两个部位中的工序顺序号需要先设置好才能操作，不然计算顺序号会出问题 */
        checkSortNum(CollUtil.newArrayList(beginPointVo.getComponentId(), endPointVo.getComponentId()), addDto.getAllLineList());

        Map<String, String> componentNameMap = modelList.stream().flatMap(i -> i.getProcessLibList().stream()).collect(Collectors.toMap(i -> i.getComponentId() + "-" + i.getProcessId(), j -> j.getComponentName() + "-" + j.getProcessName()));
        //将工序流修改后的前后节点关系维护进模型图中
        //上级节点的规则是(部位主键-工序主键,部位主键-工序主键)
        for (ProcessFlowShowViewDto showViewDto : modelList) {
            showViewDto.setComponentId(showViewDto.getComponentVo().getComponentId());
            showViewDto.setComponentCode(showViewDto.getComponentVo().getComponentCode());
            showViewDto.setComponentName(showViewDto.getComponentVo().getComponentName());
            upKeepStartNode(showViewDto, beginPointVo, endPointVo, componentNameMap);
            //维护终点节点的关系
            upKeepEndNode(showViewDto, endPointVo, beginPointVo, componentNameMap);
        }
        //维护起点的上下游关系
        beginPointVo.setNextComponentProcessId(endPointVo.getComponentId());
        beginPointVo.setNextProcessId(endPointVo.getProcessId());
        //维护终点的上下游关系
        upKeepLine(endPointVo, beginPointVo);

        //获取部件的列表键值对
        Map<String, List<ProcessFlowViewDto>> componentMap = modelList.stream().collect(Collectors.toMap(i -> i.getComponentVo().getComponentId(), ProcessFlowShowViewDto::getProcessLibList));

        //起点和终点所有的工序流节点
        List<ProcessFlowViewDto> beginComponentList;
        List<ProcessFlowViewDto> endComponentList;
        Map<String, Integer> updateSortNumber = new HashMap<>();
        if (CollUtil.isNotEmpty(componentMap)) {
            //起点所有的部件工序流
            beginComponentList = componentMap.get(beginPointVo.getComponentId());
            //终点所在的部件
            endComponentList = componentMap.get(endPointVo.getComponentId());
            checkFinishNodeComponent(beginComponentList, endComponentList);

            //判断起点是否为当前部件工序流最大的节点，如果不是，则报错
            ProcessFlowViewDto modelProcessLibViewDto = beginComponentList.stream().filter(i -> Objects.nonNull(i.getSortNum())).max(Comparator.comparing(ProcessFlowViewDto::getSortNum)).orElse(null);
            checkStartNodeMaxSort(modelProcessLibViewDto, beginPointVo);
            //1. 计算终点节点之前的节点个数，子分支顺序号增加的个数和这个节点个数有关
            Integer songAddSortDiff = 0;
            if (StrUtil.isNotBlank(endPointVo.getBeforeProcessIdStr())) {
                if (endPointVo.getBeforeProcessIdStr().contains(",")) {
                    songAddSortDiff = initBeforeNode(endPointVo, beginPointVo, componentMap, songAddSortDiff);
                } else {
                    songAddSortDiff = endComponentList.stream().filter(i -> i.getSortNum() < endPointVo.getSortNum() && i.getSortNum() != 0).mapToInt(ProcessFlowViewDto::getSortNum).max().orElse(0);
                }
                //2.获取串联过来的部件及关联的部件列表
                List<ProcessFlowViewDto> addProcessList = new ArrayList<>();
                Integer addNewPoint = 0;
                addProcess(beginComponentList, componentMap, addProcessList);
                addNewPoint = computeNewPrint(addProcessList, updateSortNumber, songAddSortDiff, addNewPoint);
                //3.1 提前将终点的顺序号数量加好。
                updateSortNumber.put(endPointVo.getId(), endPointVo.getSortNum() + addNewPoint);

                //4. 变更终点及终点相关联节点的顺序号。
                initFinishNodeAndSave(endComponentList, endPointVo, componentMap, updateSortNumber, addNewPoint);
            }
        }
        changeSortNumber(updateSortNumber, modelList);

        return modelList;
    }

    /**
     * 初始化完成节点并保存
     *
     * @param endComponentList 末端组件列表
     * @param endPointVo       终点vo
     * @param componentMap     组件图
     * @param updateSortNumber 更新排序号
     * @param addNewPoint      添加新点
     */
    private void initFinishNodeAndSave(List<ProcessFlowViewDto> endComponentList, ProcessFlowViewDto endPointVo, Map<String, List<ProcessFlowViewDto>> componentMap, Map<String, Integer> updateSortNumber, Integer addNewPoint) {
        List<ProcessFlowViewDto> addProcessList;
        addProcessList = new ArrayList<>();
        List<ProcessFlowViewDto> endProcessList = endComponentList.stream().filter(i -> i.getSortNum() > endPointVo.getSortNum()).toList();
        if (CollUtil.isNotEmpty(endProcessList)) {
            addProcess(endProcessList, componentMap, addProcessList);
        }
        if (CollUtil.isNotEmpty(addProcessList)) {
            for (ProcessFlowViewDto viewDto : addProcessList) {
                updateSortNumber.put(viewDto.getId(), viewDto.getSortNum() + addNewPoint);
            }
        }
    }

    /**
     * 计算新打印
     *
     * @param addProcessList   添加进程列表
     * @param updateSortNumber 更新排序号
     * @param songAddSortDiff  歌曲添加排序差异
     * @param addNewPoint      添加新点
     * @return {@link Integer }
     */
    private static Integer computeNewPrint(List<ProcessFlowViewDto> addProcessList, Map<String, Integer> updateSortNumber, Integer songAddSortDiff, Integer addNewPoint) {
        if (CollUtil.isNotEmpty(addProcessList)) {
            for (ProcessFlowViewDto viewDto : addProcessList) {
                updateSortNumber.put(viewDto.getId(), viewDto.getSortNum() + songAddSortDiff);
            }
            //3.计算串联过来的节点数量
            addNewPoint = addProcessList.size();
        }
        return addNewPoint;
    }

    /**
     * 在节点之前初始化
     *
     * @param endPointVo      终点vo
     * @param beginPointVo    起始点vo
     * @param componentMap    组件图
     * @param songAddSortDiff 歌曲添加排序差异
     * @return {@link Integer }
     */
    private Integer initBeforeNode(ProcessFlowViewDto endPointVo, ProcessFlowViewDto beginPointVo,
                                   Map<String, List<ProcessFlowViewDto>> componentMap, Integer songAddSortDiff) {
        //获取所有的上一级节点
        List<String> contentsComponent = new ArrayList<>();
        List<ProcessFlowViewDto> beforeAllProcess = new ArrayList<>();
        for (String s : endPointVo.getBeforeProcessIdStr().split(",")) {
            String[] split = s.split("-");
            if (!Objects.equals(beginPointVo.getComponentId(), split[0])) {
                contentsComponent.add(split[0]);
            }
        }
        if (CollUtil.isNotEmpty(contentsComponent)) {
            for (String component : contentsComponent) {
                List<ProcessFlowViewDto> processLibViewDtoList = componentMap.get(component);
                if (Objects.equals(endPointVo.getComponentId(), component)) {
                    processLibViewDtoList = processLibViewDtoList.stream().filter(i -> i.getSortNum() < endPointVo.getSortNum()).toList();
                }
                beforeAllProcess.addAll(processLibViewDtoList);
            }
        }
        if (CollUtil.isNotEmpty(beforeAllProcess)) {
            songAddSortDiff = beforeAllProcess.stream().mapToInt(ProcessFlowViewDto::getSortNum).max().orElse(0);
        }
        return songAddSortDiff;
    }

    /**
     * 检查起始节点最大排序
     *
     * @param modelProcessLibViewDto 模型过程库视图dto
     * @param beginPointVo           起始点vo
     */
    private void checkStartNodeMaxSort(ProcessFlowViewDto modelProcessLibViewDto, ProcessFlowViewDto beginPointVo) {
        checkData(modelProcessLibViewDto);
        if (!StrUtil.equals(beginPointVo.getId(), modelProcessLibViewDto.getId())) {
            throw new ServiceException("当前的起始节点不是部件：" + beginPointVo.getComponentName() + "的最后一个节点。操作失败");
        }
    }

    /**
     * 检查完成节点组件
     *
     * @param beginComponentList 开始组件列表
     * @param endComponentList   末端组件列表
     */
    private static void checkFinishNodeComponent(List<ProcessFlowViewDto> beginComponentList, List<ProcessFlowViewDto> endComponentList) {
        if (CollUtil.isEmpty(beginComponentList) || CollUtil.isEmpty(endComponentList)) {
            throw new ServiceException("数据异常");
        }
    }

    /**
     * 排队等候
     *
     * @param endPointVo   终点vo
     * @param beginPointVo 起始点vo
     */
    private static void upKeepLine(ProcessFlowViewDto endPointVo, ProcessFlowViewDto beginPointVo) {
        if (StrUtil.isBlank(endPointVo.getBeforeProcessIdStr())) {
            endPointVo.setBeforeProcessIdStr(beginPointVo.getComponentId() + "-" + beginPointVo.getProcessId());
        } else {
            endPointVo.setBeforeProcessIdStr(endPointVo.getBeforeProcessIdStr() + "," + beginPointVo.getComponentId() + "-" + beginPointVo.getProcessId());
        }
    }

    /**
     * up-keep端节点
     *
     * @param showViewDto      显示视图dto
     * @param endPointVo       终点vo
     * @param beginPointVo     起始点vo
     * @param componentNameMap 组件名称映射
     */
    private void upKeepEndNode(ProcessFlowShowViewDto showViewDto, ProcessFlowViewDto endPointVo, ProcessFlowViewDto beginPointVo, Map<String, String> componentNameMap) {
        if (showViewDto.getComponentId().equals(endPointVo.getComponentId())) {
            if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                for (ProcessFlowViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                    if (endPointVo.getId().equals(modelProcessLibViewDto.getId())) {
                        initBeforeNode(beginPointVo, componentNameMap, modelProcessLibViewDto);
                    }
                }
            }
        }
    }

    /**
     * 在节点之前初始化
     *
     * @param beginPointVo           起始点vo
     * @param componentNameMap       组件名称映射
     * @param modelProcessLibViewDto 模型过程库视图dto
     */
    private void initBeforeNode(ProcessFlowViewDto beginPointVo, Map<String, String> componentNameMap, ProcessFlowViewDto modelProcessLibViewDto) {
        upKeepLine(modelProcessLibViewDto, beginPointVo);
        initName(componentNameMap, modelProcessLibViewDto);
    }

    /**
     * up-keep-启动节点
     *
     * @param showViewDto      显示视图dto
     * @param beginPointVo     起始点vo
     * @param endPointVo       终点vo
     * @param componentNameMap 组件名称映射
     */
    private void upKeepStartNode(ProcessFlowShowViewDto showViewDto, ProcessFlowViewDto beginPointVo, ProcessFlowViewDto endPointVo, Map<String, String> componentNameMap) {
        //维护起始节点的关系
        if (showViewDto.getComponentId().equals(beginPointVo.getComponentId())) {
            if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                for (ProcessFlowViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                    if (beginPointVo.getId().equals(modelProcessLibViewDto.getId())) {
                        modelProcessLibViewDto.setNextProcessId(endPointVo.getProcessId());
                        modelProcessLibViewDto.setNextComponentProcessId(endPointVo.getComponentId());
                        initName(componentNameMap, modelProcessLibViewDto);
                    }
                }
            }
        }
    }

    /**
     * 检查线路
     *
     * @param beginPointVo 起始点vo
     * @param endPointVo   终点vo
     * @param modelList    型号列表
     */
    private static void checkLineTo(ProcessFlowViewDto beginPointVo, ProcessFlowViewDto endPointVo, List<ProcessFlowShowViewDto> modelList) {
        if (beginPointVo == null || endPointVo == null) {
            throw new ServiceException("连线的起点或者终点为空，数据异常");
        }
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("款式工序流模型为空，数据异常");
        }
        if (beginPointVo.getSortNum() == null) {
            throw new ServiceException("连线起点的顺序号为空");
        }
    }

    /**
     * 删除跨行节点的连线
     *
     * @param deleteDto 删除dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    public List<ProcessFlowShowViewDto> deleteLine(ModelProcessSortDeleteLineViewDto deleteDto) {
        checkDeleteData(deleteDto);
        // 删除连线时 这两个部位中的工序顺序号需要先设置好才能操作，不然计算顺序号会出问题
        List<String> componentIdList = deleteDto.getLineConnectPointList().stream().map(ProcessFlowViewDto::getComponentId).collect(Collectors.toList());
        checkSortNum(componentIdList, deleteDto.getAllLineList());

        //1. 通过关联的两个节点，判断要删除线的起点和终点
        ProcessFlowViewDto startPoint;
        ProcessFlowViewDto endPoint;
        List<ProcessFlowViewDto> lineConnectPointList = deleteDto.getLineConnectPointList();
        Map<String, Integer> updateSortNumber = new HashMap<>();
        List<ProcessFlowShowViewDto> allLineList = deleteDto.getAllLineList();
        Map<String, String> componentNameMap = allLineList.stream().flatMap(i -> i.getProcessLibList().stream()).collect(Collectors.toMap(i -> i.getComponentId() + "-" + i.getProcessId(), j -> j.getComponentName() + "-" + j.getProcessName()));

        if (lineConnectPointList.get(0).getSortNum() > lineConnectPointList.get(1).getSortNum()) {
            startPoint = lineConnectPointList.get(1);
            endPoint = lineConnectPointList.get(0);
        } else {
            startPoint = lineConnectPointList.get(0);
            endPoint = lineConnectPointList.get(1);
        }
        //2. 款式工序流的图，起点，终点，将关联关系删除。
        //起点置空下级节点
//        startPoint.setNextComponentId(null);
        startPoint.setNextProcessId(null);
        startPoint.setNextComponentProcessId(null);
        //终点删除相关上级节点
        deleteEndPrint(endPoint, startPoint);
        //图中对起点和终点进行修改
        changeStartPrintAndEndPrint(allLineList, startPoint, componentNameMap, endPoint);
        //获取部件的列表键值对
        Map<String, List<ProcessFlowViewDto>> componentMap = allLineList.stream().collect(Collectors.toMap(i -> i.getComponentVo().getComponentId(), ProcessFlowShowViewDto::getProcessLibList));
        List<ProcessFlowViewDto> startLine = componentMap.get(startPoint.getComponentId());
        List<ProcessFlowViewDto> endLine = componentMap.get(endPoint.getComponentId());
        //3. 确认子流程，以及得到子流程最小的顺序号和1之间的差值，以及得到子流程中所有相关的流程节点数
        Integer diff;
        Integer startIndex = 0;
        List<ProcessFlowViewDto> addProcessList = new ArrayList<>();
        startIndex = updateSongPrint(startLine, componentMap, addProcessList, startIndex, updateSortNumber);
        //4. 起点以及起点后续后续的节点对顺序号进行处理
        updateStartPrintSort(endLine, endPoint, componentMap, updateSortNumber, startIndex);
        //5. 更新款式工序流的图
        changeSortNumber(updateSortNumber, allLineList);

        return allLineList;
    }

    /**
     * 更新开始打印排序
     *
     * @param endLine          终点线
     * @param endPoint         终点
     * @param componentMap     组件图
     * @param updateSortNumber 更新排序号
     * @param startIndex       起始索引
     */
    private void updateStartPrintSort(List<ProcessFlowViewDto> endLine, ProcessFlowViewDto endPoint, Map<String, List<ProcessFlowViewDto>> componentMap, Map<String, Integer> updateSortNumber, Integer startIndex) {
        List<ProcessFlowViewDto> addProcessList;
        if (CollUtil.isNotEmpty(endLine)) {
            List<ProcessFlowViewDto> realEndLine = endLine.stream().filter(i -> i.getSortNum() >= endPoint.getSortNum()).toList();
            if (CollUtil.isNotEmpty(realEndLine)) {
                addProcessList = new ArrayList<>();
                addProcess(realEndLine, componentMap, addProcessList);
                if (CollUtil.isNotEmpty(addProcessList)) {
                    for (ProcessFlowViewDto modelProcessLibViewDto : addProcessList) {
                        updateSortNumber.put(modelProcessLibViewDto.getId(), modelProcessLibViewDto.getSortNum() - startIndex);
                    }
                }
            }
        }
    }

    /**
     * 更新歌曲打印
     *
     * @param startLine        起跑线
     * @param componentMap     组件图
     * @param addProcessList   添加进程列表
     * @param startIndex       起始索引
     * @param updateSortNumber 更新排序号
     * @return {@link Integer }
     */
    private Integer updateSongPrint(List<ProcessFlowViewDto> startLine, Map<String, List<ProcessFlowViewDto>> componentMap, List<ProcessFlowViewDto> addProcessList, Integer startIndex, Map<String, Integer> updateSortNumber) {
        Integer diff;
        if (CollUtil.isNotEmpty(startLine)) {
            diff = startLine.stream().mapToInt(ProcessFlowViewDto::getSortNum).min().orElse(0) - 1;
            addProcess(startLine, componentMap, addProcessList);
            if (CollUtil.isNotEmpty(addProcessList)) {
                startIndex = addProcessList.size();
                for (ProcessFlowViewDto modelProcessLibViewDto : addProcessList) {
                    updateSortNumber.put(modelProcessLibViewDto.getId(), modelProcessLibViewDto.getSortNum() - diff);
                }
            }
        }
        return startIndex;
    }

    /**
     * 更改开始打印和结束打印
     *
     * @param allLineList      所有行列表
     * @param startPoint       起点
     * @param componentNameMap 组件名称映射
     * @param endPoint         终点
     */
    private void changeStartPrintAndEndPrint(List<ProcessFlowShowViewDto> allLineList, ProcessFlowViewDto startPoint, Map<String, String> componentNameMap, ProcessFlowViewDto endPoint) {
        for (ProcessFlowShowViewDto showViewDto : allLineList) {
            if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                for (ProcessFlowViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                    if (modelProcessLibViewDto.getId().equals(startPoint.getId())) {
                        modelProcessLibViewDto.setNextProcessId(null);
                        modelProcessLibViewDto.setNextComponentProcessId(null);
                        initName(componentNameMap, modelProcessLibViewDto);
                    }
                    if (modelProcessLibViewDto.getId().equals(endPoint.getId())) {
                        modelProcessLibViewDto.setBeforeProcessIdStr(endPoint.getBeforeProcessIdStr());
                        initName(componentNameMap, modelProcessLibViewDto);
                    }
                }
            }
        }
    }

    /**
     * 删除结束打印
     *
     * @param endPoint   终点
     * @param startPoint 起点
     */
    private void deleteEndPrint(ProcessFlowViewDto endPoint, ProcessFlowViewDto startPoint) {
        if (StrUtil.isNotBlank(endPoint.getBeforeProcessIdStr())) {
            if (endPoint.getBeforeProcessIdStr().contains(",")) {
                ArrayList<String> beforeStr = CollUtil.toList(endPoint.getBeforeProcessIdStr().split(","));
                if (CollUtil.isNotEmpty(beforeStr)) {
                    endPoint.setBeforeProcessIdStr(beforeStr.stream().filter(i -> i.contains(startPoint.getComponentId() + "-" + startPoint.getId())).collect(Collectors.joining(",")));
                }
            }
        }
    }

    /**
     * 检查删除数据
     *
     * @param deleteDto 删除数据
     */
    private void checkDeleteData(ModelProcessSortDeleteLineViewDto deleteDto) {
        if (CollUtil.isEmpty(deleteDto.getLineConnectPointList()) || CollUtil.isEmpty(deleteDto.getAllLineList())) {
            throw new ServiceException("数据异常");
        }
        if (deleteDto.getLineConnectPointList().size() != 2) {
            throw new ServiceException("数据异常");
        }
    }


    /**
     * 修改节点
     *
     * @param addDto 添加dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    public List<ProcessFlowShowViewDto> modifyPoint(ProcessFlowToAddDto addDto) {

        checkModifyPrint(addDto);
        ProcessFlowViewDto changePointVo = addDto.getChangePointVo();

        ProcessFlowViewDto beforeChangePointVo = getBeforeChangePointVo(addDto, changePointVo);

        List<ProcessFlowShowViewDto> allLineList = addDto.getAllLineList();

        Map<String, List<ProcessFlowViewDto>> componentMap = allLineList.stream().collect(Collectors.toMap(i -> i.getComponentVo().getComponentId(), ProcessFlowShowViewDto::getProcessLibList));
        Map<String, String> componentNameMap = allLineList.stream().flatMap(i -> i.getProcessLibList().stream()).collect(Collectors.toMap(i -> i.getComponentId() + "-" + i.getProcessId(), j -> j.getComponentName() + "-" + j.getProcessName()));

        Map<String, Integer> updateSortNumber = new HashMap<>();
        checkData(beforeChangePointVo);
        //顺序号变化
        //如果修改之前的顺序号为0，则是工序同步新增的节点，顺序号修改要走占位逻辑，举例，修改前工序节点是0，修改后是6，则6号及6号以后的工序集体顺序号+1，6号工序的上级节点修改，5号节点的下级节点修改。
        if (beforeChangePointVo.getSortNum() == 0) {
            Integer afterSort = changePointVo.getSortNum();

            //设置需要设置的顺序号
            List<ProcessFlowViewDto> afterFlow = componentMap.get(changePointVo.getComponentId());
            List<ProcessFlowViewDto> changeList = new ArrayList<>();
            if (CollUtil.isNotEmpty(afterFlow)) {
                List<ProcessFlowViewDto> changeLine = afterFlow.stream().filter(i -> i.getSortNum() >= afterSort).toList();
                addProcess(changeLine, componentMap, changeList);
                initSort(changeList, updateSortNumber);
                //节点平移之后空置出来的顺序号占位
                updateSortNumber.put(changePointVo.getId(), changePointVo.getSortNum());
                //获取空值顺序号相关联的上下节点，修改上下级节点的值
                ProcessFlowViewDto secondPoint = afterFlow.stream().filter(i -> Objects.equals(i.getSortNum(), afterSort)).findFirst().orElse(null);
                ProcessFlowViewDto beforeSecondPoint = getBeforeSecondPrint(secondPoint, afterFlow);
                changerAfterNode(allLineList, secondPoint, beforeSecondPoint, changePointVo, componentNameMap);
            }
        } else {//如果不为0则走修改逻辑，举例，3号工序节点修改顺序为6号工序，则3号节点的顺序号以及上下级关系都要和6号节点相交换。
            //获取需要对换位置的节点
            ProcessFlowViewDto changPoint = selectChangePoint(allLineList, changePointVo);
            //赋值
            onlyChangeNode(allLineList, changPoint, beforeChangePointVo, componentNameMap, updateSortNumber, changePointVo);
        }
        //赋值顺序号
        changeSortNumber(updateSortNumber, allLineList);
        return allLineList;
    }

    /**
     * 仅更改节点
     *
     * @param allLineList         所有行列表
     * @param changPoint          常点
     * @param beforeChangePointVo 变点前vo
     * @param componentNameMap    组件名称映射
     * @param updateSortNumber    更新排序号
     * @param changePointVo       变更点vo
     */
    private void onlyChangeNode(List<ProcessFlowShowViewDto> allLineList, ProcessFlowViewDto changPoint, ProcessFlowViewDto beforeChangePointVo, Map<String, String> componentNameMap, Map<String, Integer> updateSortNumber, ProcessFlowViewDto changePointVo) {
        for (ProcessFlowShowViewDto viewDto : allLineList) {
            if (CollUtil.isNotEmpty(viewDto.getProcessLibList())) {
                for (ProcessFlowViewDto processFlowViewDto : viewDto.getProcessLibList()) {
                    changeNode(processFlowViewDto, changPoint, beforeChangePointVo, componentNameMap, updateSortNumber, changePointVo);

                }
            }
        }
    }

    /**
     * 更改节点
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param changPoint          常点
     * @param beforeChangePointVo 变点前vo
     * @param componentNameMap    组件名称映射
     * @param updateSortNumber    更新排序号
     * @param changePointVo       变更点vo
     */
    private void changeNode(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto changPoint, ProcessFlowViewDto beforeChangePointVo, Map<String, String> componentNameMap, Map<String, Integer> updateSortNumber, ProcessFlowViewDto changePointVo) {
        if (changPoint != null) {
            //赋值第一个节点
            //before-after
            setFirstNodeAfter(processFlowViewDto, beforeChangePointVo, changPoint, componentNameMap);
            //now
            setNowNode(processFlowViewDto, beforeChangePointVo, updateSortNumber, changPoint);
            //after-before
            setAfterBeforeNode(processFlowViewDto, beforeChangePointVo, changPoint, componentNameMap);
            //赋值第二个节点
            //before-after
            setFirstNodeAfter(processFlowViewDto, changPoint, beforeChangePointVo, componentNameMap);
            //now
            setSecondNowNode(processFlowViewDto, changPoint, beforeChangePointVo, updateSortNumber);
            //after-before
            setSecondAfterBeforeNode(processFlowViewDto, changPoint, beforeChangePointVo, componentNameMap);
        } else {
            if (processFlowViewDto.getId().equals(changePointVo.getId())) {
                processFlowViewDto.setSortNum(changePointVo.getSortNum());
            }
        }
    }

    /**
     * 立即设置第二个节点
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param changPoint          常点
     * @param beforeChangePointVo 变点前vo
     * @param updateSortNumber    更新排序号
     */
    private void setSecondNowNode(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto changPoint, ProcessFlowViewDto beforeChangePointVo, Map<String, Integer> updateSortNumber) {
        if (StrUtil.equals(processFlowViewDto.getId(), changPoint.getId())) {
            updateSortNumber.put(processFlowViewDto.getId(), beforeChangePointVo.getSortNum());
        }
    }

    /**
     * 在节点之前设置第二个
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param changPoint          常点
     * @param beforeChangePointVo 变点前vo
     * @param componentNameMap    组件名称映射
     */
    private void setSecondAfterBeforeNode(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto changPoint, ProcessFlowViewDto beforeChangePointVo, Map<String, String> componentNameMap) {
        if (StrUtil.equals(processFlowViewDto.getProcessId(), changPoint.getNextProcessId())) {
            processFlowViewDto.setBeforeProcessIdStr(processFlowViewDto.getBeforeProcessIdStr().replace(changPoint.getProcessId(), beforeChangePointVo.getProcessId()));
            initName(componentNameMap, processFlowViewDto);
        }
    }

    /**
     * 设置在节点之后
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param beforeChangePointVo 变点前vo
     * @param changPoint          常点
     * @param componentNameMap    组件名称映射
     */
    private void setAfterBeforeNode(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto beforeChangePointVo, ProcessFlowViewDto changPoint, Map<String, String> componentNameMap) {
        if (StrUtil.equals(beforeChangePointVo.getNextProcessId(), processFlowViewDto.getProcessId())) {
            processFlowViewDto.setBeforeProcessIdStr(processFlowViewDto.getBeforeProcessIdStr().replace(beforeChangePointVo.getProcessId(), changPoint.getProcessId()));
            initName(componentNameMap, processFlowViewDto);
        }
    }

    /**
     * 立即设置节点
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param beforeChangePointVo 变点前vo
     * @param updateSortNumber    更新排序号
     * @param changPoint          常点
     */
    private void setNowNode(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto beforeChangePointVo, Map<String, Integer> updateSortNumber, ProcessFlowViewDto changPoint) {
        if (beforeChangePointVo.getId().equals(processFlowViewDto.getId())) {
            updateSortNumber.put(processFlowViewDto.getId(), changPoint.getSortNum());
        }
    }

    /**
     * 在之后设置第一个节点
     *
     * @param processFlowViewDto  工艺流程视图dto
     * @param beforeChangePointVo 变点前vo
     * @param changPoint          常点
     * @param componentNameMap    组件名称映射
     */
    private void setFirstNodeAfter(ProcessFlowViewDto processFlowViewDto, ProcessFlowViewDto beforeChangePointVo, ProcessFlowViewDto changPoint, Map<String, String> componentNameMap) {
        if (StrUtil.isNotBlank(beforeChangePointVo.getBeforeProcessIdStr())) {
            if (beforeChangePointVo.getBeforeProcessIdStr().contains(processFlowViewDto.getProcessId()) && beforeChangePointVo.getComponentId().equals(processFlowViewDto.getComponentId())) {
                processFlowViewDto.setNextProcessId(changPoint.getProcessId());
                processFlowViewDto.setNextComponentProcessId(changPoint.getComponentId());
                initName(componentNameMap, processFlowViewDto);
            }
        }
    }

    /**
     * 选择更改点
     *
     * @param allLineList   所有行列表
     * @param changePointVo 变更点vo
     * @return {@link ProcessFlowViewDto }
     */
    private ProcessFlowViewDto selectChangePoint(List<ProcessFlowShowViewDto> allLineList, ProcessFlowViewDto changePointVo) {
        ProcessFlowViewDto changPoint = null;

        for (ProcessFlowShowViewDto processFlowShowViewDto : allLineList) {
            if (CollUtil.isNotEmpty(processFlowShowViewDto.getProcessLibList())) {
                for (ProcessFlowViewDto processFlowViewDto : processFlowShowViewDto.getProcessLibList()) {
                    if (processFlowViewDto.getComponentId().equals(changePointVo.getComponentId()) && processFlowViewDto.getSortNum().equals(changePointVo.getSortNum())) {
                        changPoint = ObjectUtil.clone(processFlowViewDto);
                    }
                }
            }
        }
        return changPoint;
    }

    /**
     * 节点后转换器
     *
     * @param allLineList       所有行列表
     * @param secondPoint       第二点
     * @param beforeSecondPoint 第二点之前
     * @param changePointVo     变更点vo
     * @param componentNameMap  组件名称映射
     */
    private void changerAfterNode(List<ProcessFlowShowViewDto> allLineList, ProcessFlowViewDto secondPoint, ProcessFlowViewDto beforeSecondPoint, ProcessFlowViewDto changePointVo, Map<String, String> componentNameMap) {
        for (ProcessFlowShowViewDto processFlowShowViewDto : allLineList) {
            if (CollUtil.isNotEmpty(processFlowShowViewDto.getProcessLibList())) {
                for (ProcessFlowViewDto processFlowViewDto : processFlowShowViewDto.getProcessLibList()) {
                    //修改对应下级节点
                    if (secondPoint != null && secondPoint.getId().equals(processFlowViewDto.getId())) {
                        if (StrUtil.isNotBlank(processFlowViewDto.getBeforeProcessIdStr()) && beforeSecondPoint != null) {
                            processFlowViewDto.setBeforeProcessIdStr(processFlowViewDto.getBeforeProcessIdStr().replace(beforeSecondPoint.getProcessId(), changePointVo.getProcessId()));
                        }
                        if (StrUtil.isBlank(processFlowViewDto.getBeforeProcessIdStr())) {
                            processFlowViewDto.setBeforeProcessIdStr(changePointVo.getComponentId() + "-" + changePointVo.getProcessId());
                        }
                        initName(componentNameMap, processFlowViewDto);
                    }
                    if (beforeSecondPoint != null && beforeSecondPoint.getId().equals(processFlowViewDto.getId())) {
                        processFlowViewDto.setNextProcessId(changePointVo.getProcessId());
                        processFlowViewDto.setNextComponentProcessId(changePointVo.getComponentId());
                        initName(componentNameMap, processFlowViewDto);
                    }

                }
            }
        }
    }

    /**
     * init排序
     *
     * @param changeList       更改列表
     * @param updateSortNumber 更新排序号
     */
    private static void initSort(List<ProcessFlowViewDto> changeList, Map<String, Integer> updateSortNumber) {
        if (CollUtil.isNotEmpty(changeList)) {
            for (ProcessFlowViewDto processFlowViewDto : changeList) {
                updateSortNumber.put(processFlowViewDto.getId(), processFlowViewDto.getSortNum() + 1);
            }
        }
    }

    /**
     * 在第二次打印之前获取
     *
     * @param secondPoint 第二点
     * @param afterFlow   后流
     * @return {@link ProcessFlowViewDto }
     */
    private ProcessFlowViewDto getBeforeSecondPrint(ProcessFlowViewDto secondPoint, List<ProcessFlowViewDto> afterFlow) {
        ProcessFlowViewDto beforeSecondPoint = null;
        if (secondPoint != null && StrUtil.isNotBlank(secondPoint.getBeforeProcessIdStr())) {
            if (secondPoint.getBeforeProcessIdStr().contains(",")) {
                for (String tmpProcessId : secondPoint.getBeforeProcessIdStr().split(",")) {
                    if (tmpProcessId.contains(secondPoint.getComponentId())) {
                        beforeSecondPoint = afterFlow.stream().filter(i -> i.getId().equals(tmpProcessId.split("-")[1])).findFirst().orElse(null);
                    }
                }
            } else {
                beforeSecondPoint = afterFlow.stream().filter(i -> i.getId().equals(secondPoint.getBeforeProcessIdStr().split("-")[1])).findFirst().orElse(null);
            }
        }
        return beforeSecondPoint;
    }

    /**
     * 检查数据
     *
     * @param beforeChangePointVo 变点前vo
     */
    private void checkData(ProcessFlowViewDto beforeChangePointVo) {
        if (beforeChangePointVo == null) {
            throw new ServiceException("数据异常");
        }
    }

    /**
     * 检查修改打印
     *
     * @param addDto 添加dto
     */
    private void checkModifyPrint(ProcessFlowToAddDto addDto) {
        checkData(addDto.getChangePointVo());
        if (CollUtil.isEmpty(addDto.getAllLineList())) {
            throw new ServiceException("数据异常");
        }
    }


    /**
     * 检查排序编号
     *
     * @param componentIdList 组件id列表
     * @param allLineList     所有行列表
     */
    private void checkSortNum(List<String> componentIdList, List<ProcessFlowShowViewDto> allLineList) {
        for (ProcessFlowShowViewDto item : allLineList) {
            if (componentIdList.contains(item.getComponentVo().getComponentId())) {
                if (item.getProcessLibList().stream().anyMatch(i -> i.getSortNum() == 0)) {
                    throw new ServiceException("当前部位顺序号设置完毕后才能执行当前操作");
                }
            }
        }
    }

    /**
     * 初始化上级节点以及下级节点的名称
     *
     * @param componentMap       组件映射
     * @param processFlowViewDto 流程视图dto
     */
    private void initName(Map<String, String> componentMap, ProcessFlowViewDto processFlowViewDto) {
        if (CollUtil.isNotEmpty(componentMap) && processFlowViewDto != null) {
            if (StrUtil.isNotBlank(processFlowViewDto.getNextComponentProcessId()) && StrUtil.isNotBlank(processFlowViewDto.getNextProcessId())) {
                processFlowViewDto.setNextProcessName(componentMap.get(processFlowViewDto.getNextComponentProcessId() + "-" + processFlowViewDto.getNextProcessId()));
            }
            if (StrUtil.isNotBlank(processFlowViewDto.getBeforeProcessIdStr())) {
                List<String> processName = new ArrayList<>();
                if (processFlowViewDto.getBeforeProcessIdStr().contains(",")) {
                    for (String processId : processFlowViewDto.getBeforeProcessIdStr().split(",")) {
                        processName.add(componentMap.get(processId));
                    }
                } else {
                    processName.add(componentMap.get(processFlowViewDto.getBeforeProcessIdStr()));
                }
                processFlowViewDto.setBeforeProcessNameList(processName);
            }
        }
    }

    /**
     * 整理并统计需要需改顺序号的节点
     *
     * @param startPointProcessList 起点流程列表
     * @param componentMap          组件映射
     * @param addProcessList        添加进程列表
     */
    private void addProcess(List<ProcessFlowViewDto> startPointProcessList, Map<String, List<ProcessFlowViewDto>> componentMap, List<ProcessFlowViewDto> addProcessList) {
        if (CollUtil.isNotEmpty(startPointProcessList)) {
            //首先将起点所在部件的工序流加入要修改顺序号的列表中
            addProcessList.addAll(startPointProcessList);
            //当前主线的部件ID
            String componentId = startPointProcessList.get(0).getComponentId();
            List<ProcessFlowViewDto> linePointList = startPointProcessList.stream().filter(i -> i.getBeforeProcessIdStr().contains(",")).toList();
            if (CollUtil.isNotEmpty(linePointList)) {
                for (ProcessFlowViewDto modelProcessLibViewDto : linePointList) {
                    if (StrUtil.isNotBlank(modelProcessLibViewDto.getBeforeProcessIdStr())) {
                        String[] split = modelProcessLibViewDto.getBeforeProcessIdStr().split(",");
                        if (ArrayUtil.isNotEmpty(split)) {
                            for (String componentAndProcessLib : split) {
                                String[] tmpSplit = componentAndProcessLib.split("-");
                                if (ArrayUtil.isNotEmpty(tmpSplit)) {
                                    if (!tmpSplit[0].equals(componentId)) {
                                        List<ProcessFlowViewDto> processLibViewDtoList = componentMap.get(tmpSplit[0]);
                                        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
                                            addProcess(processLibViewDtoList, componentMap, addProcessList);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 修改排序
     *
     * @param updateSortNumber 更新排序编号
     * @param allLineList      所有行列表
     */
    private void changeSortNumber(Map<String, Integer> updateSortNumber, List<ProcessFlowShowViewDto> allLineList) {
        if (CollUtil.isNotEmpty(updateSortNumber)) {
            for (ProcessFlowShowViewDto showViewDto : allLineList) {
                if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                    for (ProcessFlowViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                        Integer sortNumber = updateSortNumber.get(modelProcessLibViewDto.getId());
                        if (sortNumber != null) {
                            modelProcessLibViewDto.setSortNum(sortNumber);
                        }
                    }
                    showViewDto.setProcessLibList(showViewDto.getProcessLibList().stream().sorted(Comparator.comparing(ProcessFlowViewDto::getSortNum)).toList());
                    ;
                }
            }
        }
    }

    /**
     * 获取修改节点修改之前的数据
     *
     * @param addDto        添加dto
     * @param changePointVo 变化点vo
     * @return {@link ProcessFlowViewDto}
     */
    private ProcessFlowViewDto getBeforeChangePointVo(ProcessFlowToAddDto addDto, ProcessFlowViewDto changePointVo) {
        ProcessFlowViewDto beforeChangePointVo = null;
        for (ProcessFlowShowViewDto processFlowShowViewDto : addDto.getAllLineList()) {
            if (processFlowShowViewDto.getComponentVo().getComponentId().equals(changePointVo.getComponentId())) {
                for (ProcessFlowViewDto processFlowViewDto : processFlowShowViewDto.getProcessLibList()) {
                    if (processFlowViewDto.getProcessId().equals(changePointVo.getProcessId())) {
                        beforeChangePointVo = ObjectUtil.clone(processFlowViewDto);
                    }
                }
            }
        }
        return beforeChangePointVo;
    }

    /**
     * 修改派工主记录状态
     *
     * @param dispatchId 修改数据
     */
    public void updateDispatchStatus(String dispatchId) {
        Dispatch dispatch = dispatchBiz.queryById(dispatchId);
        if (DispatchStatus.UNASSIGNED.getCode().equals(dispatch.getStatus())) {
            dispatch.setStatus(DispatchStatus.ASSIGNED.getCode());
            //修改派工状态更新派工时间
            if(dispatch.getProductStartDate() == null){
                //老厂派工状态变更为已派工，开始生产时间更改为派工时间
                dispatch.setProductStartDate(LocalDateTime.now());
            }
            dispatchBiz.updateById(dispatch);
        }
    }


    /**
     * 同步工序流
     *
     * @param rankId    人机排位/派工主表主键
     * @param modelId   款式主键
     * @param modelCode 款式代码
     * @param articleNo 货号
     * @param syncType  同步类型：1.人机排位同步 2.派工同步
     */
    public void syncRankProcessFlow(String rankId, String modelId, String modelCode, String articleNo, Integer syncType) {
//2. 查询人机排位工序流信息
        List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rankId).build());
        Map<String, Object> param = new HashMap<>();
        param.put("modelId", modelId);
        param.put("articleNo", articleNo);
        List<ModelAnalysisProcessViewDto> processList = mesApi.queryAnalysisProcess(param);
        if (CollUtil.isEmpty(processList)) {
            throw new ServiceException("工序编排无工序数据，请检查！");
        }
        //4. 比对新增的工序
        //主动同步的工序应该要先用吊挂工段筛一遍，非吊挂工段的工序不能同步到人机
        processList.removeIf(i -> !i.getWorkshopName().equals(DefaultWorkShop.DG.getName()));
        //获取人机排位工序流的工序代码列表
        List<String> rankProcessCodeList = rankProcessFlows.stream().map(RankProcessFlow::getProcessCode).toList();
        //获取最大的人机排位工序流的顺序号
        int maxSortNum = rankProcessFlows.stream().mapToInt(RankProcessFlow::getSortNum).max().orElse(0);
        //人机排位工序流做键值对
        Map<String, RankProcessFlow> rankProcessFlowMap = rankProcessFlows.stream().collect(Collectors.toMap(RankProcessFlow::getProcessCode, Function.identity()));
        //比对工序
        List<ModelAnalysisProcessViewDto> insertProcess = processList.stream().filter(i -> !rankProcessCodeList.contains(i.getProcessCode())).toList();
        //5. 新增入人机排位工序流
        List<String> addStr = new ArrayList<>();
        List<RankProcessFlowAddDto> rankInsertProcess = new ArrayList<>();
        if (CollUtil.isNotEmpty(insertProcess)) {
            for (int i = 0; i < insertProcess.size(); i++) {
                RankProcessFlowAddDto addDto = new RankProcessFlowAddDto();
                addDto.setModelId(modelId);
                addDto.setModelCode(modelCode);
                addDto.setArticleNo(articleNo);
                addDto.setComponentId(insertProcess.get(i).getComponent());
//                addDto.setComponentCode(insertProcess.get(i).getComponentCode());
                addDto.setComponentName(insertProcess.get(i).getComponentName());
                addDto.setProcessId(insertProcess.get(i).getProcessId());
                addDto.setProcessCode(insertProcess.get(i).getProcessCode());
                addDto.setProcessName(insertProcess.get(i).getProcessName());
                addDto.setStandTime(insertProcess.get(i).getStandTime());
                addDto.setWorkshopId(insertProcess.get(i).getWorkshop());
                addDto.setWorkshopName(insertProcess.get(i).getWorkshopName());
                addDto.setSortNum(maxSortNum + i + 1);
                addDto.setLineType(LineType.IN_LINE.getCode().byteValue());
                addDto.setRankId(rankId);
                addDto.setReflowFlag(RankReflowFlag.REFLOW.getCode());
                addDto.setDisableFlag(insertProcess.get(i).getDisableFlag());
                rankInsertProcess.add(addDto);
                addStr.add(addDto.getProcessName() + "(" + addDto.getProcessCode() + ",默认顺序号" + addDto.getSortNum() + ")");
            }
        }
        //6. 对比修改工序
        List<ModelAnalysisProcessViewDto> updateList = processList.stream().filter(i -> rankProcessFlows.stream().anyMatch(k -> i.getProcessCode().equals(k.getProcessCode())
                && (!i.getProcessName().equals(k.getProcessName()) ||
                !i.getStandTime().equals(k.getStandTime()) ||
                !i.getDisableFlag().equals(k.getDisableFlag())))).toList();
        List<RankProcessFlow> flowUpdateList = new ArrayList<>();
        List<String> updateBeforeStr = new ArrayList<>();
        List<String> afterBeforeStr = new ArrayList<>();
        if (CollUtil.isNotEmpty(updateList)) {
            if (CollUtil.isNotEmpty(rankProcessFlowMap)) {
                for (ModelAnalysisProcessViewDto processViewDto : updateList) {
                    RankProcessFlow tmpFlow = rankProcessFlowMap.get(processViewDto.getProcessCode());
                    updateBeforeStr.add(tmpFlow.getProcessCode() + "(工序名称" + tmpFlow.getProcessName() + ",标准时间" + tmpFlow.getStandTime() + ",禁用启用状态:" + DisableFlag.getNameByCode(tmpFlow.getDisableFlag()) + ")");
                    afterBeforeStr.add(tmpFlow.getProcessCode() + "(工序名称" + processViewDto.getProcessName() + ",标准时间" + processViewDto.getStandTime() + ",禁用启用状态:" + DisableFlag.getNameByCode(tmpFlow.getDisableFlag()) + ")");
                    tmpFlow.setProcessName(processViewDto.getProcessName());
                    tmpFlow.setStandTime(processViewDto.getStandTime());
                    tmpFlow.setDisableFlag(processViewDto.getDisableFlag());
                    flowUpdateList.add(tmpFlow);
                }
            }
        }

        //7.对比删除工序
        List<String> deleteIdList = new ArrayList<>();
        List<String> deleteProcessCodeList = rankProcessCodeList.stream().filter(i -> !processList.stream().anyMatch(k -> i.equals(k.getProcessCode()))).toList();
        rankProcessFlows.forEach(i -> {
            if (deleteProcessCodeList.contains(i.getProcessCode())) {
                deleteIdList.add(i.getId());
            }
        });

        // 数据操作
        deleteOrUpdateOrAdd(deleteIdList, rankInsertProcess, flowUpdateList);

        // 日志处理
        saveLog(rankId, syncType, addStr, updateBeforeStr, afterBeforeStr);
    }

    private void deleteOrUpdateOrAdd(List<String> deleteIdList, List<RankProcessFlowAddDto> rankInsertProcess, List<RankProcessFlow> flowUpdateList) {
        if (CollUtil.isNotEmpty(deleteIdList)){
            UpdateWrapper<RankProcessFlow> updateWrapper = new UpdateWrapper<>();
            updateWrapper.in("id", deleteIdList);
            updateWrapper.set("del_flag", 1);
            rankProcessFlowBiz.update(new RankProcessFlow(), updateWrapper);
        }
        if (CollUtil.isNotEmpty(rankInsertProcess)) {
            rankProcessFlowBiz.batchAdd(rankInsertProcess);
        }
        if (CollUtil.isNotEmpty(flowUpdateList)) {
            rankProcessFlowBiz.updateBatchById(flowUpdateList);
        }
    }

    private void saveLog(String rankId, Integer syncType, List<String> addStr, List<String> updateBeforeStr, List<String> afterBeforeStr) {
        if (syncType == 1) {
            if (CollUtil.isNotEmpty(addStr)) {
                rankLogService.saveLog(rankId, "同步新增人机排位工序流", "", String.join(",", addStr));
            }
            if (CollUtil.isNotEmpty(updateBeforeStr) && CollUtil.isNotEmpty(afterBeforeStr)) {
                rankLogService.saveLog(rankId, "同步更新人机排位工序流", String.join(",", updateBeforeStr), String.join(",", afterBeforeStr));
            }
        }
        if (syncType == 2) {
            if (CollUtil.isNotEmpty(addStr)) {
                dispatchLogService.saveLog(rankId, "同步新增人机排位工序流,新增工序:"+String.join(",", addStr));
            }
            if (CollUtil.isNotEmpty(updateBeforeStr) && CollUtil.isNotEmpty(afterBeforeStr)) {
                dispatchLogService.saveLog(rankId, "同步更新人机排位工序流,修改前:("+String.join(",", updateBeforeStr)+"),修改后:("+String.join(",", afterBeforeStr) + ")");
            }
        }
    }

}
