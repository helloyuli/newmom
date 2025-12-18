package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.DispatchProcessPersonBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.mapper.DispatchProcessMapper;
import com.cnatii.mom.hanger.service.DispatchLogService;
import com.cnatii.mom.hanger.service.DispatchProcessService;
import com.cnatii.mom.hanger.vo.poi.EasyPoiDispatchProcessVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 派工工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchProcessServiceImpl implements DispatchProcessService {

    @Resource
    private DispatchBiz dispatchBiz;

    @Resource
    private DispatchProcessPersonBiz processPersonBiz;

    @Resource
    private DispatchLogService logService;

    @Resource
    private ModelAnalysisProcessClient analysisProcessClient;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(DispatchProcessModifyDto modifyDto) {
        RankProcessFlow process = rankProcessFlowBiz.queryById(modifyDto.getId());
        List<String> logInfoList = new ArrayList<>();
        RankProcessFlowModifyDto flowModifyDto = new RankProcessFlowModifyDto();
        flowModifyDto.setId(modifyDto.getId());
        if (modifyDto.getImportantProcessFlag() != null && !Objects.equals(process.getImportantProcessFlag(), modifyDto.getImportantProcessFlag())) {
            flowModifyDto.setImportantProcessFlag(modifyDto.getImportantProcessFlag());
            if (BooleanEnum.YES.getIntCode().equals(modifyDto.getImportantProcessFlag())) {
                List<DispatchProcessPerson> currentProcessPersonList = processPersonBiz.queryList(DispatchProcessPersonQueryDto.builder().dispatchProcessId(modifyDto.getId()).build());
                if (CollUtil.isNotEmpty(currentProcessPersonList)) {
                    List<DispatchProcessPersonViewDto> otherProcessList = processPersonBiz.queryProcessExistsPersonList(DispatchProcessPersonQueryDto.builder()
                            .neProcessCode(process.getProcessCode()).userIdList(currentProcessPersonList.stream().map(DispatchProcessPerson::getUserId).collect(Collectors.toList()))
                            .importantProcessFlag(BooleanEnum.YES.getIntCode()).build());
                    if (CollUtil.isNotEmpty(otherProcessList)) {
                        throw new CheckedException(otherProcessList.stream().map(DispatchProcessPersonViewDto::getUserName).collect(Collectors.joining(","))+"操作工已存在其他关键工序，不可重复标记为关键工序！");
                    }
                }
            }
            logInfoList.add("关键工序状态修改为:"+ BooleanEnum.getNameByIntCode(modifyDto.getImportantProcessFlag()));
        }
        boolean isLineTypeChanged = false;
        Byte oldLineType = process.getLineType();
        Byte newLineType = null;
        if (modifyDto.getLineType() != null && !Objects.equals(oldLineType, modifyDto.getLineType().byteValue())) {
            flowModifyDto.setLineType(modifyDto.getLineType().byteValue());
            logInfoList.add("产线类型修改为:" + LineType.getNameByCode(modifyDto.getLineType()));
            isLineTypeChanged = true;
            newLineType = modifyDto.getLineType().byteValue();
        }

        rankProcessFlowBiz.update(flowModifyDto);
        //修改状态
        commonLogic.updateDispatchStatus(process.getRankId());

        if (CollUtil.isNotEmpty(logInfoList)) {
            logService.saveLog(process.getRankId(),"工序"+process.getProcessName()+"("+process.getProcessCode()+")数据变更:" + String.join(",", logInfoList));
        }

        // 如果是线内线外变更，则进行排序处理
        if (isLineTypeChanged) {
            adjustSortAfterLineTypeChange(modifyDto, process, newLineType);
        }

    }

    /**
     * 批量更新
     *
     * @param addDto 添加dto
     */
    @Override
    public void batchUpdate(DispatchProcessAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcessIdList())) {
            throw new CheckedException("请选择要更新的数据");
        }
        List<RankProcessFlow> processList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().idList(addDto.getProcessIdList()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("没有可以更新的数据");
        }
        // Step 1: 检查是否都属于同一个 rankId
        Set<String> rankIds = processList.stream()
                .map(RankProcessFlow::getRankId)
                .collect(Collectors.toSet());

        if (rankIds.size() > 1) {
            throw new CheckedException("所选工序不属于同一个排位，无法批量更新");
        }

        String rankId = rankIds.iterator().next();
        // Step 2: 设置新的 lineType
        for (RankProcessFlow dispatchProcess : processList) {
            dispatchProcess.setLineType(addDto.getLineType().byteValue());
        }
        // Step 3: 批量更新 lineType
        rankProcessFlowBiz.updateBatchById(processList);
        // Step 4: 重新调整排序
        adjustSortAfterBatchLineTypeChange(rankId);
        //修改状态
        commonLogic.updateDispatchStatus(processList.get(0).getRankId());
        //记录日志
        logService.saveLog(addDto.getDispatchId(),"工序:" + processList.stream().map(i->i.getProcessName()+"("+i.getProcessCode()+")").collect(Collectors.joining(",")) + "数据变更:产线类型修改为" + LineType.getNameByCode(addDto.getLineType()));
    }

    /**
     * 批量更新 lineType 后重新调整排序
     *
     * @param rankId 排位ID
     */
    private void adjustSortAfterBatchLineTypeChange(String rankId) {
        List<RankProcessFlow> allProcesses = rankProcessFlowBiz.queryList(
                RankProcessFlowQueryDto.builder().rankId(rankId).build());

        if (CollUtil.isEmpty(allProcesses)) {
            return;
        }

        // Step 1: 拆分为线内线外两组
        List<RankProcessFlow> inlineProcesses = new ArrayList<>();
        List<RankProcessFlow> outlineProcesses = new ArrayList<>();

        for (RankProcessFlow flow : allProcesses) {
            if (LineType.IN_LINE.getCode().byteValue() == flow.getLineType()) {
                inlineProcesses.add(flow);
            } else {
                outlineProcesses.add(flow);
            }
        }

        // Step 2: 分别排序（保持原有序性）
        outlineProcesses.sort(Comparator.comparing(RankProcessFlow::getSortNum));
        inlineProcesses.sort(Comparator.comparing(RankProcessFlow::getSortNum));

        // Step 3: 合并后重新分配 sortNum
        List<RankProcessFlow> updatedList = new ArrayList<>(outlineProcesses);
        updatedList.addAll(inlineProcesses);

        for (int i = 0; i < updatedList.size(); i++) {
            updatedList.get(i).setSortNum(i + 1);
        }

        // Step 4: 批量更新排序号
        rankProcessFlowBiz.updateBatchById(updatedList);

        // Step 5: 同步站位工序表的排序
        syncStationProcessSort(rankId, updatedList);
    }

    /**
     * 导出Excel
     *
     * @param response 响应
     * @param queryDto 查询dto
     */
    @Override
    public void exportExcel(HttpServletResponse response, DispatchProcessQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getDispatchId())) {
            throw new ServiceException("派工表主键不能为空");
        }
        //获取派工主表
        Dispatch dispatch = dispatchBiz.queryById(queryDto.getDispatchId());
        //查询派工工序表
        List<RankProcessFlow> processList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(queryDto.getDispatchId()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new ServiceException("没有可以导出的数据");
        }
        List<EasyPoiDispatchProcessVo> exportList = DispatchProcessMapper.INSTANCE.entityList2EasyPoiVoList(processList);
        initExportListResult(dispatch,exportList);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "派工工序表("+dispatch.getArticleNo()+")", EasyPoiDispatchProcessVo.class, response);
    }

    /**
     * 初始化导出结果
     *
     * @param exportList 导出列表
     */
    private void initExportListResult(Dispatch dispatch,List<EasyPoiDispatchProcessVo> exportList){
        //从工序编排获取工序其他信息
        List<ModelAnalysisProcessViewDto> commonProcessList = analysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                .modelId(dispatch.getModelId()).articleNo(dispatch.getArticleNo())
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        Map<String, List<ModelAnalysisProcessViewDto>> commonProcessMap = null;
        if (CollUtil.isNotEmpty(commonProcessList)) {
            commonProcessMap = commonProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getProcessCode));
        }
        //获取工序人员
        List<DispatchProcessPerson> personList = processPersonBiz.queryList(DispatchProcessPersonQueryDto.builder().dispatchId(dispatch.getId()).build());
        Map<String, List<DispatchProcessPerson>> personMap = null;
        if (CollUtil.isNotEmpty(personList)) {
            personMap = personList.stream().collect(Collectors.groupingBy(DispatchProcessPerson::getDispatchProcessId));
        }
        for (EasyPoiDispatchProcessVo easyPoiDispatchProcessVo : exportList) {
            if (CollUtil.isNotEmpty(commonProcessMap) && commonProcessMap.containsKey(easyPoiDispatchProcessVo.getProcessCode())) {
                ModelAnalysisProcessViewDto modelAnalysisProcessViewDto = commonProcessMap.get(easyPoiDispatchProcessVo.getProcessCode()).get(0);
                easyPoiDispatchProcessVo.setProcessLevelName(modelAnalysisProcessViewDto.getProcessLevelName());
                easyPoiDispatchProcessVo.setComponentName(modelAnalysisProcessViewDto.getComponentName());
                easyPoiDispatchProcessVo.setMachineTypeName(modelAnalysisProcessViewDto.getMachineTypeName());
                easyPoiDispatchProcessVo.setClothingTypeName(modelAnalysisProcessViewDto.getClothingTypeName());
            }
            easyPoiDispatchProcessVo.setLineTypeName(LineType.getNameByCode(easyPoiDispatchProcessVo.getLineType()));
            if (easyPoiDispatchProcessVo.getImportantProcessFlag() != null){
                easyPoiDispatchProcessVo.setImportantProcessFlagName(BooleanEnum.getNameByIntCode(easyPoiDispatchProcessVo.getImportantProcessFlag()));
            }
            if (CollUtil.isNotEmpty(personMap) && personMap.containsKey(easyPoiDispatchProcessVo.getId())) {
                List<DispatchProcessPerson> tmpPersonList = personMap.get(easyPoiDispatchProcessVo.getId());
                easyPoiDispatchProcessVo.setOperator(tmpPersonList.stream().map(DispatchProcessPerson::getUserName).collect(Collectors.joining(",")));
            }
        }
    }

    /**
     * 根据线内/线外类型变化调整排序
     *
     * @param modifyDto   修改dto
     * @param process     当前工序
     * @param newLineType 新线类型
     */
    private void adjustSortAfterLineTypeChange(DispatchProcessModifyDto modifyDto,
                                               RankProcessFlow process,
                                               Byte newLineType) {

        // 获取整个工序流
        List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(
                RankProcessFlowQueryDto.builder().rankId(process.getRankId()).build()
        );

        if (CollUtil.isEmpty(rankProcessFlows)) {
            return;
        }
        // 构建映射关系用于后续查找
        Map<String, RankProcessFlow> processMap = rankProcessFlows.stream()
                .collect(Collectors.toMap(RankProcessFlow::getId, Function.identity()));

        if (!processMap.containsKey(modifyDto.getId())){
            return;
        }
        RankProcessFlow currentProcess = processMap.get(modifyDto.getId());


        // 拆分为线内线外两组
        List<RankProcessFlow> inlineProcesses = new ArrayList<>();
        List<RankProcessFlow> outlineProcesses = new ArrayList<>();

        for (RankProcessFlow flow : rankProcessFlows) {
            if (flow.getId().equals(modifyDto.getId())) {
                continue; // 单独处理当前工序
            }
            if (LineType.IN_LINE.getCode().byteValue() == flow.getLineType()) {
                inlineProcesses.add(flow);
            } else {
                outlineProcesses.add(flow);
            }
        }

        // 处理线内转线外 or 线外转线内的情况
        if (LineType.OUT_LINE.getCode().byteValue() == newLineType) {
            // 线内 -> 线外
            currentProcess.setLineType(newLineType);
            outlineProcesses.add(currentProcess);
        } else {
            // 线外 -> 线内
            currentProcess.setLineType(newLineType);
            inlineProcesses.add(currentProcess);
        }

        // 线内按原有排序排序
        inlineProcesses.sort(Comparator.comparing(RankProcessFlow::getSortNum));

        // 线外也按原有排序排序（保持原有序性）
        outlineProcesses.sort(Comparator.comparing(RankProcessFlow::getSortNum));

        // 合并为新的流程列表并重新赋值sortNum
        List<RankProcessFlow> updatedProcessList = new ArrayList<>(outlineProcesses);
        updatedProcessList.addAll(inlineProcesses);

        for (int i = 0; i < updatedProcessList.size(); i++) {
            updatedProcessList.get(i).setSortNum(i + 1);
        }

        // 更新工序流排序
        rankProcessFlowBiz.updateBatchById(updatedProcessList);

        // 更新对应的站位工序排序,这部分的逻辑是否需要实现？
        syncStationProcessSort(process.getRankId(), updatedProcessList);
    }

    /**
     * 同步更新站位工序表的排序号和线内线外类型
     *
     * @param rankId         排位ID
     * @param updatedProcessList 更新后的工序流
     */
    private void syncStationProcessSort(String rankId, List<RankProcessFlow> updatedProcessList) {
        Map<String, RankProcessFlow> processMap = updatedProcessList.stream()
                .collect(Collectors.toMap(RankProcessFlow::getProcessId, Function.identity()));

        List<RankStationProcess> stationProcesses = rankStationProcessBiz.queryList(
                RankStationProcessQueryDto.builder().eqRankId(rankId).build()
        );

        if (stationProcesses == null){
            return;
        }

        List<RankStationProcess> updateList = new ArrayList<>();

        if (CollUtil.isNotEmpty(stationProcesses)) {
            for (RankStationProcess stationProcess : stationProcesses) {
                if (processMap.containsKey(stationProcess.getProcessId())) {
                    RankProcessFlow matchedFlow = processMap.get(stationProcess.getProcessId());
                    if (!Objects.equals(stationProcess.getSortNum(), matchedFlow.getSortNum()) ||
                            !Objects.equals(stationProcess.getLineType(), matchedFlow.getLineType().intValue())) {
                        stationProcess.setSortNum(matchedFlow.getSortNum());
                        stationProcess.setLineType(matchedFlow.getLineType().intValue());
                        updateList.add(stationProcess);
                    }
                }
            }
        }

        rankStationProcessBiz.updateBatchById(updateList);
    }
}
