package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.*;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowHisQueryDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.ProcessFlowHisBiz;
import com.cnatii.mom.hanger.biz.ProcessFlowLogBiz;
import com.cnatii.mom.hanger.biz.RankProcessBiz;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.entity.ProcessFlowHis;
import com.cnatii.mom.hanger.entity.ProcessFlowLog;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.mapper.ProcessFlowHisMapper;
import com.cnatii.mom.hanger.mapper.ProcessFlowLogMapper;
import com.cnatii.mom.hanger.mapper.ProcessFlowMapper;
import com.cnatii.mom.hanger.service.RankProcessFlowService;
import com.cnatii.mom.hanger.vo.output.ProcessFlowExportVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiProcessFlow;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cnatii.mom.hanger.biz.ProcessFlowBiz;
import com.cnatii.mom.hanger.service.ProcessFlowService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式信息-款式工序流 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Service
@Slf4j
public class ProcessFlowServiceImpl implements ProcessFlowService {

    private final ProcessFlowBiz biz;

    private final RankProcessBiz rankProcessBiz;

    private final ProcessFlowHisBiz processFlowHisBiz;

    private final ProcessFlowLogBiz processFlowLogBiz;

    private final RankProcessFlowService rankProcessFlowService;

    private final CommonLogic commonLogic;

    private final MesApi mesApi;

    @Autowired
    public ProcessFlowServiceImpl(ProcessFlowBiz biz, RankProcessBiz rankProcessBiz, ProcessFlowHisBiz processFlowHisBiz, ProcessFlowLogBiz processFlowLogBiz, RankProcessFlowService rankProcessFlowService, CommonLogic commonLogic, MesApi mesApi) {
        this.biz = biz;
        this.rankProcessBiz = rankProcessBiz;
        this.processFlowHisBiz = processFlowHisBiz;
        this.processFlowLogBiz = processFlowLogBiz;
        this.rankProcessFlowService = rankProcessFlowService;
        this.commonLogic = commonLogic;
        this.mesApi = mesApi;

    }


    /**
     * 款式工序流同步接口
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean syncProcess(ProcessFlowSyncAddDto addDto) {
        this.syncAddProcessFlow(addDto.getModelId(), addDto.getArticleNo(), addDto.getProcessList());
        return true;
    }

    /**
     * 删除工序同步  实现方法
     *
     * @param deleteSyncDto 删除同步dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteSyncProcess(ProcessFlowDeleteSyncDto deleteSyncDto) {
        //款式工序流的图
        List<ProcessFlow> processFlows = biz.queryList(ProcessFlowQueryDto.builder().articleNo(deleteSyncDto.getArticleNo()).eqModelId(deleteSyncDto.getModelId()).build());
        //需要删除的对应节点
        ProcessFlow processFlow = biz.queryByModel(ProcessFlowQueryDto.builder().eqModelId(deleteSyncDto.getModelId()).articleNo(deleteSyncDto.getArticleNo()).eqProcessId(deleteSyncDto.getProcessId()).build());
        if (CollUtil.isEmpty(processFlows)) {
            throw new ServiceException("数据异常");
        }
        if (processFlow == null) {
            throw new ServiceException("数据异常");
        }
        if (processFlow.getSortNum() == 0) {
            biz.delete(processFlow.getId());
        } else {
            List<ProcessFlow> updateList = new ArrayList<>();
            List<ProcessFlow> beforePointList = new ArrayList<>();
            ProcessFlow nextPoint = null;
            //获取所有的上级节点
            if (StrUtil.isNotBlank(processFlow.getBeforeProcessIdStr())) {
                List<String> processIdList = new ArrayList<>();
                if (processFlow.getBeforeProcessIdStr().contains(",")) {
                    for (String string : processFlow.getBeforeProcessIdStr().split(",")) {
                        processIdList.add(string.split("-")[1]);
                    }
                } else {
                    processIdList.add(processFlow.getBeforeProcessIdStr().split("-")[1]);
                }
                //查询所有的上级节点
                beforePointList = processFlows.stream().filter(i -> processIdList.contains(i.getProcessId())).toList();
            }
            //获取下级节点
            if (StrUtil.isNotBlank(processFlow.getNextProcessId())) {
                nextPoint = processFlows.stream().filter(i -> i.getProcessId().equals(processFlow.getNextProcessId())).findFirst().orElse(null);
            }
            //修改相关的节点
            if (CollUtil.isNotEmpty(beforePointList)) {
//                if (beforePointList.size() > 1) {
                for (ProcessFlow flow : beforePointList) {
                    if (flow.getComponentId().equals(processFlow.getComponentId())) {
                        if (nextPoint != null) {
                            if (!nextPoint.getComponentId().equals(processFlow.getComponentId())) {
                                flow.setNextProcessId(null);
                                flow.setNextComponentProcessId(null);
                                List<String> tmpList = new ArrayList<>(Arrays.stream(nextPoint.getBeforeProcessIdStr().split(",")).toList());
                                tmpList.removeIf(i -> i.contains(processFlow.getProcessId()));
                                nextPoint.setBeforeProcessIdStr(StrUtil.join(",", tmpList));
                            } else {
                                flow.setNextProcessId(nextPoint.getProcessId());
                                flow.setNextComponentProcessId(nextPoint.getComponentId());
                                nextPoint.setBeforeProcessIdStr(nextPoint.getBeforeProcessIdStr().replace(processFlow.getProcessId(), flow.getProcessId()));
                            }

                        } else {
                            flow.setNextProcessId(null);
                            flow.setNextComponentProcessId(null);
                        }
                        updateList.add(flow);
                        updateList.add(nextPoint);
                    } else {
                        flow.setNextProcessId(null);
                        flow.setNextComponentProcessId(null);
                        updateList.add(flow);
                    }
                }
//                }
            }
            if (CollUtil.isNotEmpty(updateList)) {
                biz.updateBatchById(updateList);
            }
            biz.delete(processFlow.getId());

        }
        return true;
    }

    /**
     * 阶段同步工序
     *
     * @param syncDto 同步到
     * @return {@link Boolean}
     */
    @Override
    public Boolean stageSyncProcess(ProcessFlowSyncAddDto syncDto) {
        log.info("同步款式工序流请求数据:{}", JSONUtil.toJsonStr(syncDto));
        //1. 对条件先进行判断
        if (StrUtil.isBlank(syncDto.getModelId()) || StrUtil.isBlank(syncDto.getStageName())) {
            throw new FeignCatchException("同步款式工序流异常，款式主键/阶段名称存在空值");
        }
        if (CollUtil.isEmpty(syncDto.getProcessList())) {
            throw new FeignCatchException("同步款式工序流异常，同步数据列表为空");
        }
        //2. 对当前款式工序流进行获取
        List<ProcessFlow> processFlows = biz.queryList(ProcessFlowQueryDto.builder().eqModelId(syncDto.getModelId()).build());
        //2.1 对传递的工序进行货号维度的分组
        Map<String, List<ProcessFlowAddDto>> addProcessMap = syncDto.getProcessList().stream().collect(Collectors.groupingBy(ProcessFlowAddDto::getArticleNo));
        //3. 对传递过来的这一批工序进行分类，需要新增的，需要更新的，需要删除的
        Map<String, List<ProcessFlowAddDto>> addMap = new HashMap<>();
        List<ProcessFlow> updateList = new ArrayList<>();
        List<ProcessFlow> deleteList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processFlows)) {
            Map<String, List<ProcessFlow>> beforeMap = processFlows.stream().collect(Collectors.groupingBy(ProcessFlow::getArticleNo));
            for (String articleNo : addProcessMap.keySet()) {
                // 如果之前该货号之前没有工序流数据
                List<ProcessFlow> beforeList = beforeMap.get(articleNo);
                List<ProcessFlowAddDto> addFlowList = addProcessMap.get(articleNo);
                if (CollUtil.isEmpty(beforeList)) {
                    addMap.put(articleNo, addFlowList);
                    continue;
                }
                //3.1之前的工序主键列表,款式工序之前的键值对
                List<String> beforeProcessIdList = beforeList.stream().map(ProcessFlow::getProcessId).toList();
                Map<String, ProcessFlow> processMap = beforeList.stream().collect(Collectors.toMap(ProcessFlow::getProcessId, Function.identity()));
                List<String> afterProcessIdList = addFlowList.stream().map(ProcessFlowAddDto::getProcessId).toList();
                //3.2 筛选出新增的
                addMap.put(articleNo, addFlowList.stream().filter(i -> !beforeProcessIdList.contains(i.getProcessId())).toList());
                //3.3 筛选出要做更新的数据
                for (ProcessFlowAddDto processFlowAddDto : addFlowList.stream().filter(i -> beforeProcessIdList.contains(i.getProcessId())).toList()) {
                    if (CollUtil.isNotEmpty(processMap)) {
                        ProcessFlow processFlow = processMap.get(processFlowAddDto.getProcessId());
                        if (processFlow != null) {
                            ProcessFlow cloneProcessFlow = ObjectUtil.clone(processFlow);
                            cloneProcessFlow.setComponentId(processFlow.getComponentId());
                            cloneProcessFlow.setComponentCode(processFlow.getComponentCode());
                            cloneProcessFlow.setComponentName(processFlow.getComponentName());
                            cloneProcessFlow.setProcessId(processFlow.getProcessId());
                            cloneProcessFlow.setProcessName(processFlow.getProcessName());
                            cloneProcessFlow.setStandTime(processFlow.getStandTime());
                            cloneProcessFlow.setWorkshopId(processFlow.getWorkshopId());
                            cloneProcessFlow.setWorkshopName(processFlow.getWorkshopName());
                            updateList.add(cloneProcessFlow);
                        }
                    }
                }
                //3.4 筛选出需要做删除的数据
                deleteList.addAll(beforeList.stream().filter(i -> !afterProcessIdList.contains(i.getProcessId())).toList());
            }
        } else {//如果是首次更新，则全量插入
            syncDto.getProcessList().stream().collect(Collectors.groupingBy(ProcessFlowAddDto::getArticleNo)).forEach((articleNo, processList) -> {
                syncAddProcessFlow(syncDto.getModelId(), articleNo, processList);
            });
        }
        //3.5 记录历史表
        //3.5.1 确认logNo
        String logNo = "LOG" + DateUtil.current();
        //3.5.2 保存历史
        saveHis(syncDto.getModelId(), syncDto.getArticleNo(), processFlows, logNo);
        //4. 分批对数据进行操作。
        //4.1 对新增的数据进行处理
        if (CollUtil.isNotEmpty(addMap)) {
            addMap.forEach((articleNo, list) -> {
                syncAddProcessFlow(syncDto.getModelId(), articleNo, list);
            });
        }
        //4.2 对更新的数据进行处理
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
        //4.3 对删除的数据进行处理
        if (CollUtil.isNotEmpty(deleteList)) {
            List<String> deleteIdList = deleteList.stream().map(ProcessFlow::getId).toList();
            biz.remove(new LambdaQueryWrapper<ProcessFlow>().in(ProcessFlow::getId, deleteIdList));
        }
        //5. 记录Log
        saveLog(syncDto, logNo);

        // 新增同步人机排位工序流
        rankProcessFlowService.syncHangerRankProcessFlow(syncDto.getModelId(), null);
        return true;
    }


    /**
     * 拷贝其他款式货号下的工序顺序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean copyOtherModelProcessLib(ProcessFlowModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getArticleNo())) {
            throw new ServiceException("当前需要复制工序的货号未传递");
        }

        // 因为弹窗列表是款式维度，无法判断复制的货号，所以这里先根据款式id查询复制来源的所有货号的数据，根据货号分组，匹配货号下工序相同的货号，来进行同步
        List<ProcessFlow> copyModelProcessLibList = biz.queryList(ProcessFlowQueryDto.builder().eqModelId(modifyDto.getCopyModelId()).build());
        if (CollUtil.isEmpty(copyModelProcessLibList)) {
            throw new ServiceException("拷贝的款式货号下无工序");
        }

        //current process lib
        List<ProcessFlow> modelProcessLibList = biz.queryList(ProcessFlowQueryDto.builder().articleNo(modifyDto.getArticleNo()).eqModelId(modifyDto.getModelId()).build());
        if (CollUtil.isEmpty(modelProcessLibList)) {
            throw new ServiceException("当前款式当前货号下无工序");
        }
        List<String> modelProcessIdList = modelProcessLibList.stream().map(ProcessFlow::getProcessId).filter(StrUtil::isNotBlank).distinct().toList();

        List<ProcessFlow> reallyCopyList = new ArrayList<>();
        Map<String, List<ProcessFlow>> map = copyModelProcessLibList.stream().collect(Collectors.groupingBy(ProcessFlow::getArticleNo));
        for (String articleNo : map.keySet()) {
            List<ProcessFlow> list = map.get(articleNo);
            if (list.size() == modelProcessLibList.size()) {
                List<String> copyModelProcessIdList = list.stream().map(ProcessFlow::getProcessId).filter(StrUtil::isNotBlank).distinct().toList();
                if (CollUtil.isEmpty(CollectionUtils.subtract(modelProcessIdList, copyModelProcessIdList)) && CollUtil.isEmpty(CollectionUtils.subtract(copyModelProcessIdList, modelProcessIdList))) {
                    reallyCopyList = list;
                    break;
                }
            }
        }
        if (CollUtil.isEmpty(reallyCopyList)) {
            throw new ServiceException("当前款式的所有货号下工序不相同");
        }

        // 根据部位分组
        Map<String, List<ProcessFlow>> peocessFlowMap = reallyCopyList.stream().collect(Collectors.groupingBy(ProcessFlow::getComponentId));

        for (ProcessFlow modelProcessLib : modelProcessLibList) {
            if (peocessFlowMap.containsKey(modelProcessLib.getComponentId())) {
                List<ProcessFlow> processFlowList = peocessFlowMap.get(modelProcessLib.getComponentId());
                Map<String, ProcessFlow> copyProcessLibMap = processFlowList.stream().collect(Collectors.toMap(ProcessFlow::getProcessId, Function.identity()));
                ProcessFlow tmpProcessLib = copyProcessLibMap.get(modelProcessLib.getProcessId());
                if (tmpProcessLib != null) {
                    modelProcessLib.setSortNum(tmpProcessLib.getSortNum());
                    modelProcessLib.setBeforeProcessIdStr(tmpProcessLib.getBeforeProcessIdStr());
                    modelProcessLib.setNextProcessId(tmpProcessLib.getNextProcessId());
                    modelProcessLib.setNextComponentProcessId(tmpProcessLib.getNextComponentProcessId());
                    modelProcessLib.setLineType(tmpProcessLib.getLineType());
                    modelProcessLib.setProcessCode(tmpProcessLib.getProcessCode());
                }
            }
        }
        return biz.updateBatchById(modelProcessLibList);
    }

    /**
     * 查询款式工序流
     *
     * @param modelProcessLibQueryDto 模型进程库查询dto
     */
    @Override
    public List<ProcessFlowShowViewDto> queryProcessLibFlow(ProcessFlowQueryDto modelProcessLibQueryDto) {

        if (StrUtil.isBlank(modelProcessLibQueryDto.getModelId())) {
            throw new ServiceException("款式主键不能为空");
        }
        if (StrUtil.isBlank(modelProcessLibQueryDto.getArticleNo())) {
            throw new ServiceException("货号不能为空");
        }
        List<ProcessFlow> modelProcessLibs = biz.queryList(modelProcessLibQueryDto);
        if (CollUtil.isEmpty(modelProcessLibs)) {
            return null;
        }
        List<ProcessFlowViewDto> processLibViewDtoList = ProcessFlowMapper.INSTANCE.entityList2ViewDtoList(modelProcessLibs);
        return initFlow(processLibViewDtoList);
    }

    /**
     * 款式工序流，跨部件连线方法
     *
     * @param addDto 添加dto
     */
    @Override
    public List<ProcessFlowShowViewDto> lineTo(ProcessFlowToAddDto addDto) {
        return commonLogic.lineTo(addDto);
    }

    /**
     * 删除跨行节点的连线
     *
     * @param deleteDto 删除dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    @Override
    public List<ProcessFlowShowViewDto> deleteLine(ModelProcessSortDeleteLineViewDto deleteDto) {
        return commonLogic.deleteLine(deleteDto);
    }


    /**
     * 修改节点
     *
     * @param addDto 添加dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    @Override
    public List<ProcessFlowShowViewDto> modifyPoint(ProcessFlowToAddDto addDto) {
        return commonLogic.modifyPoint(addDto);
    }


    /**
     * 款式工序流保存接口
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean allSave(ProcessFlowToAddDto addDto) {

        List<ProcessFlowShowViewDto> allLineList = addDto.getAllLineList();
        if (CollUtil.isEmpty(allLineList)) {
            throw new ServiceException("数据异常");
        }
        //记录之前的历史


        List<ProcessFlow> batchUpdateList = new ArrayList<>();
        for (ProcessFlowShowViewDto processFlowShowViewDto : allLineList) {
            if (CollUtil.isNotEmpty(processFlowShowViewDto.getProcessLibList())) {
                List<ProcessFlow> processFlows = ProcessFlowMapper.INSTANCE.viewDtoList2EntityList(processFlowShowViewDto.getProcessLibList());
                batchUpdateList.addAll(processFlows);
            }
        }

        boolean bool = biz.updateBatchById(batchUpdateList);
        if (bool && addDto.getFlowLogGetVo() != null) {
            String logNo = "LOG" + DateUtil.current();
            ProcessFlowLogViewDto flowLogViewDto = addDto.getFlowLogGetVo();
            saveUserChangeLog(flowLogViewDto, logNo);
            // 保存历史
            List<ProcessFlow> processFlows = biz.queryList(ProcessFlowQueryDto.builder().eqModelId(flowLogViewDto.getModelId()).articleNo(flowLogViewDto.getArticleNo()).build());
            saveHis(flowLogViewDto.getModelId(), flowLogViewDto.getArticleNo(), processFlows, logNo);
        }
        return bool;
    }

    /**
     * 记录用户更新工序流日志
     *
     * @param flowLogViewDto 流日志视图dto
     * @param logNo          日志编号
     * @author sxm
     * @date 2023/12/26 17:13
     */
    private void saveUserChangeLog(ProcessFlowLogViewDto flowLogViewDto, String logNo) {
        ProcessFlowLogAddDto logAddDto = ProcessFlowLogMapper.INSTANCE.viewVo2addDto(flowLogViewDto);

        // 1、 查询是否是第一次编辑
        ProcessFlowLog processFlowLog = processFlowLogBiz.queryByModel(ProcessFlowLogQueryDto.builder().eqModelId(logAddDto.getModelId()).eqArticleNo(logAddDto.getArticleNo()).build());
        if (processFlowLog == null) {
            // 用户首次编辑工序流并保存，变更类型显示为工序流创建
            logAddDto.setChangeType(ChangeType.USER_CREATE.getCode().byteValue());
            logAddDto.setChangeField("工序流");
            logAddDto.setChangeBefore("工序编排阶段工序流");
            logAddDto.setChangeBefore("创建工价创建阶段工序流");
        }
        logAddDto.setLogNo(logNo);
        logAddDto.setChengeTime(LocalDateTime.now());
        logAddDto.setChengePersonId(LoginHelper.getUserId());
        logAddDto.setChangePersonName(LoginHelper.getUsername());
        processFlowLogBiz.add(logAddDto);
    }

    /**
     * 款式工序流数据分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ProcessFlowViewDto}>
     */
    @Override
    public PageInfo<ProcessFlowViewDto> queryPage(ProcessFlowQueryDto queryDto) {
        if (initQuery(queryDto)) {
            return null;
        }

        PageInfo<ProcessFlowViewDto> pageInfo = biz.queryProcessFlowPage(queryDto);

        if (Optional.ofNullable(pageInfo).isPresent()) {
            initListResult(queryDto, pageInfo.getList());
        }

        return pageInfo;
    }

    /**
     * 初始化列表查询结果
     *
     * @param queryDto 查询dto
     * @param infoList 页面信息
     */
    private void initListResult(ProcessFlowQueryDto queryDto, List<ProcessFlowViewDto> infoList) {
        if (StrUtil.isNotEmpty(queryDto.getRankId()) && CollUtil.isNotEmpty(infoList)) {
            List<RankProcess> rankProcesses = rankProcessBiz.queryList(RankProcessQueryDto.builder().eqRankId(queryDto.getRankId()).build());
            Map<String, RankProcess> rankProcessMap = new HashMap<>();
            if (CollUtil.isNotEmpty(rankProcesses)) {
                rankProcessMap = rankProcesses.stream().collect(Collectors.toMap(RankProcess::getProcessId, Function.identity(), (k1, k2) -> k1));
            }

            if (CollUtil.isNotEmpty(rankProcessMap)) {
                for (ProcessFlowViewDto processFlowViewDto : infoList) {
                    RankProcess rankProcess = rankProcessMap.get(processFlowViewDto.getProcessId());
                    if (rankProcess != null) {
                        processFlowViewDto.setLineType(rankProcess.getLineType());
                    }
                }
            }

        }
    }

    /**
     * 初始化查询列表
     *
     * @param queryDto 查询dto
     * @return boolean
     */
    private boolean initQuery(ProcessFlowQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getRankId()) && queryDto.getLineType() != null) {
            List<RankProcess> rankProcesses = rankProcessBiz.queryList(RankProcessQueryDto.builder().eqRankId(queryDto.getRankId()).build());
            if (CollUtil.isNotEmpty(rankProcesses)) {
                List<String> processIdList = rankProcesses.stream().filter(i -> Objects.equals(i.getLineType(), queryDto.getLineType())).map(RankProcess::getProcessId).toList();
                if (CollUtil.isNotEmpty(processIdList)) {
                    queryDto.setLineType(null);
                    queryDto.setProcessIdList(processIdList);
                } else {
                    return true;
                }

            }

        }
        return false;
    }

    /**
     * 列表查询接口
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProcessFlowViewDto}>
     */
    @Override
    public List<ProcessFlowViewDto> queryList(ProcessFlowQueryDto queryDto) {
        if (initQuery(queryDto)) {
            return null;
        }
        List<ProcessFlow> processFlows = biz.queryList(queryDto);
        if (CollUtil.isEmpty(processFlows)) {
            return null;
        }
        List<ProcessFlowViewDto> viewDtoList = ProcessFlowMapper.INSTANCE.entityList2ViewDtoList(processFlows);
        initListResult(queryDto, viewDtoList);
        return viewDtoList;
    }

    /**
     * 导出款式工序流
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportExcel(ProcessFlowQueryDto queryDto, HttpServletResponse response) {
        //1. 校验参数
        checkExportQueryVo(queryDto);
        ProcessFlowQueryDto flowQueryDto = ProcessFlowQueryDto.builder().eqModelId(queryDto.getModelId()).articleNo(queryDto.getArticleNo()).build();
        flowQueryDto.setSortColumn("+sortNum,-createTime,-id");
        //2. 查询款式工序流数据
        List<ProcessFlow> processFlows = biz.queryList(flowQueryDto);
        //3. 组装数据
        List<ProcessFlowExportVo> processFlowExportVoList = initExportVo(processFlows, queryDto.getModelId(), queryDto.getArticleNo());
        //4. 导出表格
        ExcelUtil.exportExcel(processFlowExportVoList, "款式工序流导出", ProcessFlowExportVo.class, response);
    }

    /**
     * 校验导出查询的对象
     *
     * @param queryDto 查询dto
     */
    private void checkExportQueryVo(ProcessFlowQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getModelId())) {
            throw new CheckedException("款式主键不能为空");
        }
        if (StrUtil.isBlank(queryDto.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
    }


    /**
     * @Description: 款式工序流导入（仅更新顺序号）
     * @Author: sxm
     * @Date: 2024/4/2 11:08
     */
    @Override
    public Boolean importExcel(MultipartFile file, String modelId, String articleNo) {
        InputStream inputStream;
        try {
            inputStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏");
        }
        List<EasyPoiProcessFlow> easyPoiProcessFlowList;
        try {
            easyPoiProcessFlowList = ExcelUtil.importExcel(inputStream, EasyPoiProcessFlow.class);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        List<String> colorList = easyPoiProcessFlowList.stream().map(EasyPoiProcessFlow::getColor).distinct().collect(Collectors.toList());
        if (colorList.size() > 1) {
            throw new ServiceException("一次仅能导入单个货号的工序流数据");
        }
        Map<String, List<EasyPoiProcessFlow>> easyPoiModelMap = easyPoiProcessFlowList.stream().collect(Collectors.groupingBy(item -> item.getComponentName() + "/" + item.getSortNum()));
        easyPoiModelMap.forEach((key, list) -> {
            if (list.size() > 1) {
                throw new ServiceException("部件/顺序号:" + key + ",包含重复顺序号");
            }
        });
        Map<Integer, List<EasyPoiProcessFlow>> checkRepeatSortNumMap = easyPoiProcessFlowList.stream().collect(Collectors.groupingBy(EasyPoiProcessFlow::getSortNum));
        List<Integer> repeatSortNum = new ArrayList<>();
        checkRepeatSortNumMap.forEach((sortNum, list) -> {
            if (CollUtil.isNotEmpty(list) && list.size() > 1) {
                repeatSortNum.add(sortNum);
            }
        });
        if (CollUtil.isNotEmpty(repeatSortNum)) {
            throw new CheckedException("顺序号("+repeatSortNum.stream().map(String::valueOf).collect(Collectors.joining(",")) + ")重复");
        }
        // 获取这个款式货号下的工序
        List<ProcessFlow> oldProcessFlowList = biz.queryList(ProcessFlowQueryDto.builder().eqModelId(modelId).articleNo(articleNo).build());
        if (CollUtil.isEmpty(oldProcessFlowList)) {
            throw new ServiceException("当前款号货号下无工序流");
        }
        if (oldProcessFlowList.size() != easyPoiProcessFlowList.size()) {
            throw new ServiceException("与该货号下现有工序流数量不匹配");
        }
        List<ProcessFlow> modifyDtoList = new ArrayList<>();
        easyPoiProcessFlowList.forEach(item -> {
            ProcessFlow processFlow = oldProcessFlowList.stream().filter(oldModel -> oldModel.getComponentName().equals(StrUtil.nullToDefault(item.getComponentName(), "")) && oldModel.getProcessCode().equals(item.getProcessCode())).findFirst().orElse(null);
            if (processFlow == null) {
                throw new ServiceException("该货号下没有该工序编码：" + item.getProcessCode());
            }
            modifyDtoList.add(ProcessFlow.builder().id(processFlow.getId()).sortNum(item.getSortNum()).build());
        });
        biz.updateBatchById(modifyDtoList);
        // 新增同步人机排位工序流
        rankProcessFlowService.syncHangerRankProcessFlow(modelId, articleNo);
        return true;
    }


    /**
     * 初始化导出列表
     *
     * @param processFlows 工艺流程
     * @param modelId      型号id
     * @param articleNo    文章编号
     * @return {@link List}<{@link ProcessFlowExportVo}>
     */
    private List<ProcessFlowExportVo> initExportVo(List<ProcessFlow> processFlows, String modelId, String articleNo) {
        List<ProcessFlowExportVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processFlows)) {
            //获取款式信息
            ModelViewDto modelViewDto = mesApi.queryModelById(modelId);
            //获取款式颜色
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("eqModelId", modelId);
            List<ModelColourGroupViewDto> colorGroup = mesApi.queryColourGroupList(paramMap);
            ModelColourGroupViewDto modelColourGroupViewDto = null;
            if (CollUtil.isNotEmpty(colorGroup)) {
                modelColourGroupViewDto = colorGroup.stream().filter(i -> i.getColourArticleNo().equals(articleNo)).findFirst().orElse(null);
            }
            //获取所有工序详细信息
            paramMap = new HashMap<>();
            paramMap.put("eqModelId", modelId);
            paramMap.put("articleNo", articleNo);
            List<ModelProcessLibViewDto> processLibViewDtoList = mesApi.queryProcessLibAllList(paramMap);
            Map<String, List<ModelProcessLibViewDto>> processMap = new HashMap<>();
            if (CollUtil.isNotEmpty(processLibViewDtoList)) {
                processMap = processLibViewDtoList.stream().collect(Collectors.groupingBy(ModelProcessLibViewDto::getProcessLibId));
            }

            for (ProcessFlow processFlow : processFlows) {
                //确认款式中的最后一个阶段的工序
                ModelProcessLibViewDto finalProcess = null;
                if (CollUtil.isNotEmpty(processMap)) {
                    List<ModelProcessLibViewDto> stageList = processMap.get(processFlow.getProcessId());
                    if (CollUtil.isNotEmpty(stageList)) {
                        finalProcess = stageList.stream().reduce((i, j) -> i.getStage() > j.getStage() ? i : j).orElse(null);
                    }
                }

                ProcessFlowExportVo exportVo = new ProcessFlowExportVo();
                exportVo.setSortNum(processFlow.getSortNum());
                exportVo.setModelCode(processFlow.getModelCode());
                exportVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                exportVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                if (modelColourGroupViewDto != null) {
                    exportVo.setColor(modelColourGroupViewDto.getColourDetails());
                }
                exportVo.setProcessCode(processFlow.getProcessCode());
                exportVo.setProcessName(processFlow.getProcessName());
                if (finalProcess != null) {
                    exportVo.setProcessLevelName(finalProcess.getProcessLevelName());
                    exportVo.setComponentName(finalProcess.getComponentName());
                    exportVo.setWorkshopName(finalProcess.getWorkshopName());
                    exportVo.setMachineTypeName(finalProcess.getMachineTypeName());
                    exportVo.setClothingTypeName(finalProcess.getClothingTypeName());
                    exportVo.setAnalysisTime(finalProcess.getAnalysisTime());
                    exportVo.setDrainageTime(finalProcess.getDrainageTime());
                    exportVo.setWidthSite(finalProcess.getWidthSite());
                    exportVo.setDifficultyLevel(finalProcess.getDifficultyLevel());
                    exportVo.setStandTime(finalProcess.getStandTime());
                    exportVo.setWages(finalProcess.getWages());
                }
                exportVo.setCreateName(processFlow.getCreateName());
                exportVo.setCreateTime(processFlow.getCreateTime());
                returnList.add(exportVo);
            }
        }
        return returnList;
    }


    /**
     * 初始化工序流
     *
     * @param processLibViewDtoList 进程库视图dto列表
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    private List<ProcessFlowShowViewDto> initFlow(List<ProcessFlowViewDto> processLibViewDtoList) {
        List<ProcessFlowShowViewDto> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {

            Map<String, String> componentMap = processLibViewDtoList.stream().collect(Collectors.toMap(i -> i.getComponentId() + "-" + i.getProcessId(), y -> y.getComponentName() + "-" + y.getProcessName()));

            Map<String, List<ProcessFlowViewDto>> componentIdMap = processLibViewDtoList.stream().collect(Collectors.groupingBy(ProcessFlowViewDto::getComponentId));
            //通过部件分组拼装对应的数据结构。
            componentIdMap.forEach((componentId, processLibList) -> {
                ProcessFlowShowViewDto showViewDto = new ProcessFlowShowViewDto();
                showViewDto.setComponentId(componentId);
                ProcessFlowComponentViewDto componentViewDto = new ProcessFlowComponentViewDto();
                componentViewDto.setComponentId(componentId);
                if (CollUtil.isNotEmpty(processLibList)) {
                    String componentCode = processLibList.stream().map(ProcessFlowViewDto::getComponentCode).findFirst().orElse(null);
                    String componentName = processLibList.stream().map(ProcessFlowViewDto::getComponentName).findFirst().orElse(null);
                    showViewDto.setComponentCode(componentCode);
                    showViewDto.setComponentName(componentName);
                    componentViewDto.setComponentCode(componentCode);
                    componentViewDto.setComponentName(componentName);
                    //初始化上级节点和下级节点的名称
                    for (ProcessFlowViewDto processFlowViewDto : processLibList) {
                        initName(componentMap, processFlowViewDto);
                    }
                }
                showViewDto.setComponentVo(componentViewDto);
                showViewDto.setProcessLibList(processLibList.stream().sorted(Comparator.comparing(ProcessFlowViewDto::getSortNum)).toList());
                returnList.add(showViewDto);
            });
        }
        return returnList;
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
     * 保存日志
     *
     * @param syncDto 同步到
     * @param logNo   日志编号
     */
    private void saveLog(ProcessFlowSyncAddDto syncDto, String logNo) {
        ProcessFlowLogAddDto logAddDto = new ProcessFlowLogAddDto();
        logAddDto.setLogNo(logNo);
        logAddDto.setModelId(syncDto.getModelId());
        logAddDto.setArticleNo(syncDto.getArticleNo());
        logAddDto.setChengeTime(LocalDateTime.now());
        logAddDto.setChangeType(ChangeType.SYS_UPDATE.getCode().byteValue());
        logAddDto.setChangeField("款式工序库");
        // 获取上一个阶段的名称
        String beForStageName = AnalysisStage.getBeForStageByName(syncDto.getStageName());
        logAddDto.setChangeBefore(beForStageName + "阶段工序");
        logAddDto.setChangeAfter("同步" + syncDto.getStageName() + "阶段工序");
        processFlowLogBiz.add(logAddDto);
    }

    /**
     * 保存历史
     *
     * @param modelId      款式ID
     * @param articleNo    货号
     * @param processFlows 工艺流程
     * @param logNo        日志编号
     */
    private void saveHis(String modelId, String articleNo, List<ProcessFlow> processFlows, String logNo) {
        int version = 1;
        List<ProcessFlowHis> processFlowHis = processFlowHisBiz.queryList(ProcessFlowHisQueryDto.builder()
                .modelId(modelId)
                .articleNo(articleNo)
                .build());
        if (CollUtil.isNotEmpty(processFlowHis)) {
            version = processFlowHis.stream().mapToInt(ProcessFlowHis::getVersion).max().orElse(0) + 1;
        }

        List<ProcessFlowHisAddDto> hisAddList = new ArrayList<>();
        for (ProcessFlow processFlow : processFlows) {
            ProcessFlowHisAddDto addDto = ProcessFlowHisMapper.INSTANCE.flowEntity2AddDto(processFlow);
            addDto.setProcessFlowId(processFlow.getId());
            addDto.setVersion(version);
            addDto.setLogNo(logNo);
            hisAddList.add(addDto);
        }
        processFlowHisBiz.batchAdd(hisAddList);
    }

    /**
     * 同步新增的款式工序流工序
     *
     * @param modelId        型号id
     * @param articleNo      文章编号
     * @param processAddList 进程列表
     */
    private void syncAddProcessFlow(String modelId, String articleNo, List<ProcessFlowAddDto> processAddList) {

        List<ProcessFlow> processFlows = biz.queryList(ProcessFlowQueryDto.builder().articleNo(articleNo).eqModelId(modelId).build());
        List<ProcessFlowAddDto> addList = new ArrayList<>();
        Map<String, List<ProcessFlow>> componentMap = new HashMap<>();
        if (CollUtil.isNotEmpty(processFlows)) {
            componentMap = processFlows.stream().collect(Collectors.groupingBy(ProcessFlow::getComponentId));

        }
        if (CollUtil.isNotEmpty(processAddList)) {
            List<String> processIdList = processFlows.stream().map(ProcessFlow::getProcessId).toList();
            addList = processAddList.stream().filter(i -> !processIdList.contains(i.getProcessId())).toList();
        }
        if (CollUtil.isNotEmpty(addList)) {
            Map<String, List<ProcessFlow>> finalComponentMap = componentMap;
            addList.stream().collect(Collectors.groupingBy(ProcessFlowAddDto::getComponentId)).forEach((componentId, processList) -> {
                if (CollUtil.isNotEmpty(finalComponentMap)) {
                    List<ProcessFlow> existsList = finalComponentMap.get(componentId);
                    if (CollUtil.isNotEmpty(existsList)) {
                        for (ProcessFlowAddDto processFlowAddDto : processList) {
                            processFlowAddDto.setSortNum(0);
                        }
                    } else {
                        for (int i = 0; i < processList.size(); i++) {
                            processList.get(i).setSortNum(i + 1);
                            if (i + 1 < processList.size()) {
                                processList.get(i).setNextProcessId(processList.get(i + 1).getProcessId());
                                processList.get(i).setNextComponentProcessId(processList.get(i + 1).getComponentId());
                            }
                            if (i > 0) {
                                processList.get(i).setBeforeProcessIdStr(processList.get(i - 1).getComponentId() + "-" + processList.get(i - 1).getProcessId());
                            }
                        }
                    }
                } else {
                    for (int i = 0; i < processList.size(); i++) {
                        processList.get(i).setSortNum(i + 1);
                        if (i + 1 < processList.size()) {
                            processList.get(i).setNextProcessId(processList.get(i + 1).getProcessId());
                            processList.get(i).setNextComponentProcessId(processList.get(i + 1).getComponentId());
                        }
                        if (i > 0) {
                            processList.get(i).setBeforeProcessIdStr(processList.get(i - 1).getComponentId() + "-" + processList.get(i - 1).getProcessId());
                        }
                    }
                }
            });
            biz.batchAdd(addList);
        }
    }
}
