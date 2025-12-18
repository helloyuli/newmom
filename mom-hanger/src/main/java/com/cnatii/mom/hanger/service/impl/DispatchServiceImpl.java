package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.ReportType;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.common.report.client.HangerReceiveSummaryClient;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.cnatii.mom.hanger.mapper.DispatchProcessPersonMapper;
import com.cnatii.mom.hanger.mapper.RankProcessFlowMapper;
import com.cnatii.mom.hanger.service.DispatchLogService;
import com.cnatii.mom.hanger.service.DispatchService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 派工主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchServiceImpl implements DispatchService {

    @Resource
    private DispatchBiz biz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ModelAnalysisProcessClient analysisProcessClient;

    @Resource
    private AccountDeptClient deptClient;

    @Resource
    private ProductModelColourGroupClient colourGroupClient;

    @Resource
    private DispatchProcessPersonBiz processPersonBiz;

    @Resource
    private DispatchLogService dispatchLogService;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private ReportRecordFlowBiz reportRecordFlowBiz;

    @Resource
    private ReportRecordClient reportRecordClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private OutlineSumBiz outlineSumBiz;

    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    @Resource
    private QualityInspectionReworkBiz qualityInspectionReworkBiz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ModelAnalysisClient modelAnalysisClient;

    @Resource
    private HangerReceiveSummaryClient hangerReceiveSummaryClient;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private LineBiz lineBiz;

    /**
     * 初始化派工主表
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void initDispatch(DispatchAddDto addDto) {
        //获取款式信息
            ModelViewDto modelViewDto = modelClient.queryById(addDto.getModelId());
            if (modelViewDto == null) {
                throw new CheckedException("获取不到对应的款式信息");
            }
            //获取对应货号的详细信息
            ModelColourGroupViewDto colourGroupViewDto = colourGroupClient.queryModel(ModelColourGroupQueryDto.builder().modelId(addDto.getModelId())
                    .colourArticleNo(addDto.getArticleNo()).build());
            if (colourGroupViewDto == null) {
                throw new CheckedException("获取不到对应的货号信息");
            }
            //获取部门信息
            AccountDeptViewDto deptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(addDto.getDeptId()).build());
            if (deptViewDto == null) {
                throw new CheckedException("获取不到对应的部门信息");
            }
            //获取工序分析对应货号的工序信息
            List<ModelAnalysisProcessViewDto> processList = analysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                    .analysisId(addDto.getAnalysisId()).articleNo(addDto.getArticleNo()).workshopNameList(CollUtil.toList(DefaultWorkShop.DG.getName())).build());
            if (CollUtil.isEmpty(processList)) {
                throw new CheckedException("获取不到对应的工序信息");
            }

            Integer footAgeSortNumber = processList.stream().filter(i -> DefaultProcess.FOOTAGE.getCode().equals(i.getProcessCode()))
                    .map(ModelAnalysisProcessViewDto::getSortNumber).findFirst().orElse(null);
            //检验当前货号是否生成过派工记录
            List<Dispatch> dispatches = biz.queryList(DispatchQueryDto.builder().modelId(addDto.getModelId())
                    .articleNo(addDto.getArticleNo()).deptId(addDto.getDeptId()).build());
            if (CollUtil.isNotEmpty(dispatches)) {
                throw new CheckedException("当前货号已经生成过派工记录，无法多次生成");
            }

            //获取一个主表主键
            String dispatchId = IdUtil.getSnowflakeNextIdStr();
            //添加派工主表
            DispatchAddDto dispatchAddDto = new DispatchAddDto();
            dispatchAddDto.setId(dispatchId);
            dispatchAddDto.setDeptId(addDto.getDeptId());
            dispatchAddDto.setDeptName(deptViewDto.getName());
            dispatchAddDto.setModelId(addDto.getModelId());
            dispatchAddDto.setModelCode(modelViewDto.getModelCode());
            dispatchAddDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
            dispatchAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            dispatchAddDto.setArticleNo(addDto.getArticleNo());
            dispatchAddDto.setColor(colourGroupViewDto.getColourDetails());
            dispatchAddDto.setStatus(DispatchStatus.UNASSIGNED.getCode());
            dispatchAddDto.setBrandId(modelViewDto.getId());
            dispatchAddDto.setBrandName(modelViewDto.getBrandName());
            dispatchAddDto.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
            dispatchAddDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
            dispatchAddDto.setSelectParam(modelViewDto.getModelCode() + modelViewDto.getStyleClassifyName() + addDto.getArticleNo());

            //添加派工工序表
            List<RankProcessFlowAddDto> processFlowAddList = new ArrayList<>();
            for (ModelAnalysisProcessViewDto viewDto : processList) {
                RankProcessFlowAddDto tmpAdd = new RankProcessFlowAddDto();
                tmpAdd.setRankId(dispatchId);
                tmpAdd.setModelId(addDto.getModelId());
                tmpAdd.setModelCode(modelViewDto.getModelCode());
                tmpAdd.setArticleNo(addDto.getArticleNo());
                tmpAdd.setComponentId(viewDto.getComponent());
                tmpAdd.setComponentName(viewDto.getComponentName());
                tmpAdd.setWorkshopId(viewDto.getWorkshop());
                tmpAdd.setWorkshopName(viewDto.getWorkshopName());
                tmpAdd.setProcessId(viewDto.getProcessId());
                tmpAdd.setProcessCode(viewDto.getProcessCode());
                tmpAdd.setProcessName(viewDto.getProcessName());
                tmpAdd.setStandTime(viewDto.getStandTime());
                tmpAdd.setLeadTime(viewDto.getLeadTime());
                tmpAdd.setSortNum(viewDto.getSortNumber());
                tmpAdd.setLineType(LineType.IN_LINE.getByteCode());
                if (footAgeSortNumber != null && viewDto.getSortNumber() < footAgeSortNumber) {
                    tmpAdd.setLineType(LineType.OUT_LINE.getByteCode());
                }
//            if (DefaultProcess.MID_CHECK.getCode().equals(viewDto.getProcessCode()) ||
//                    DefaultProcess.GROUP_CHECK.getCode().equals(viewDto.getProcessCode()) ||
//                    DefaultProcess.FINAL_CHECK.getCode().equals(viewDto.getProcessCode())) {
//                tmpAdd.setImportantProcessFlag(BooleanEnum.YES.getIntCode());
//            }
                tmpAdd.setImportantProcessFlag(BooleanEnum.NO.getIntCode());
                processFlowAddList.add(tmpAdd);
            }
            //添加派工主表记录
            biz.add(dispatchAddDto);
            //批量插入工序记录
            if (CollUtil.isNotEmpty(processFlowAddList)) {
                rankProcessFlowBiz.batchAdd(processFlowAddList);
        }
        //记录日志
        dispatchLogService.saveLog(dispatchId, "款号:" + modelViewDto.getModelCode() + " 货号:" + addDto.getArticleNo() + " 进行派单");
    }



    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DispatchModifyDto modifyDto) {
        Dispatch dispatch = biz.queryById(modifyDto.getId());
        if (dispatch == null) {
            throw new CheckedException("获取不到对应的派工主表信息");
        }
        if (StrUtil.isNotBlank(modifyDto.getDeptId()) && !Objects.equals(dispatch.getDeptId(), modifyDto.getDeptId())) {
            AccountDeptViewDto deptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(modifyDto.getDeptId()).build());
            if (deptViewDto != null) {
                modifyDto.setDeptName(deptViewDto.getName());
                //记录LOG
                dispatchLogService.saveLog(dispatch.getId(), "修改部门:" + dispatch.getDeptName() + " 修改为:" + deptViewDto.getName());
            }
        }
        biz.update(modifyDto);
    }

    /**
     * 根据主键查询对应派工信息
     *
     * @param id 本我
     * @return {@link DispatchViewDto }
     */
    @Override
    public DispatchViewDto queryById(String id) {
        Dispatch dispatch = biz.queryById(id);
        if (dispatch == null) {
            throw new CheckedException("查不到对应的派工记录");
        }
        DispatchViewDto dispatchViewDto = DispatchMapper.INSTANCE.entity2ViewDto(dispatch);
        initVoResult(dispatchViewDto);
        return dispatchViewDto;
    }

    /**
     * 更改流程排序
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void changeProcessSort(DispatchModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getProcessList())) {
            throw new CheckedException("排序后的工序列表不能为空");
        }
        List<RankProcessFlow> beforeDispatchProcess = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(modifyDto.getId()).build());
        if (!Objects.equals(beforeDispatchProcess.size(), modifyDto.getProcessList().size())) {
            throw new CheckedException("排序后的工序列表存在筛选，无法进行排序");
        }
        Map<String, RankProcessFlowViewDto> afterSortMap = modifyDto.getProcessList().stream().collect(Collectors.toMap(RankProcessFlowViewDto::getId, Function.identity()));
        List<RankProcessFlow> updateList = new ArrayList<>();
        List<String> logInfo = new ArrayList<>();
        for (RankProcessFlow dispatchProcess : beforeDispatchProcess) {
            RankProcessFlowViewDto afterSortDto = afterSortMap.get(dispatchProcess.getId());
            if (afterSortDto != null) {
                if (!Objects.equals(afterSortDto.getSortNum(), dispatchProcess.getSortNum())) {
                    logInfo.add(dispatchProcess.getProcessName() + "(" + dispatchProcess.getProcessCode() + ")修改顺序号(" + dispatchProcess.getSortNum() + "->" + afterSortDto.getSortNum() + ")");
                    dispatchProcess.setSortNum(afterSortDto.getSortNum());
                    updateList.add(dispatchProcess);
                }
            }
        }
        if (CollUtil.isNotEmpty(updateList)) {
            rankProcessFlowBiz.updateBatchById(updateList);
        }
        //修改状态
        commonLogic.updateDispatchStatus(modifyDto.getId());
        //记录日志
        if (CollUtil.isNotEmpty(logInfo)) {
            dispatchLogService.saveLog(modifyDto.getId(), "修改派工工序排序:" + StrUtil.join(",", logInfo));
        }
    }



    /**
     * 分也查询派工记录
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    @Override
    public PageInfo<DispatchViewDto> queryPage(DispatchQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getArticleNo())){
            queryDto.setArticleNoLike(queryDto.getArticleNo());
            queryDto.setArticleNo(null);
        }

        PageInfo<DispatchViewDto> pageInfo = biz.queryDispatchPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询报工列表界面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    @Override
    public PageInfo<DispatchViewDto> queryReportPage(DispatchQueryDto queryDto) {
//        queryDto.setUserId(LoginHelper.getUserId());
//        queryDto.setImportantProcessFlag(BooleanEnum.YES.getIntCode());

        // 这里校验工序是否禁用
        if (StrUtil.isNotBlank(queryDto.getRankProcessFlowId())){
            RankProcessFlow rankProcessFlow = rankProcessFlowBiz.queryById(queryDto.getRankProcessFlowId());
            if (rankProcessFlow.getDisableFlag().equals(BooleanEnum.YES.getIntCode())){
                throw new CheckedException("工序已禁用，请勿进行报工");
            }
        }

        PageInfo<DispatchViewDto> pageInfo = biz.queryReportPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initReportList(pageInfo.getList(), queryDto);
        return pageInfo;
    }

    /**
     * 初始化报工列表
     *
     * @param viewList 视图列表
     */
    private void initReportList(List<DispatchViewDto> viewList, DispatchQueryDto queryDto) {
        if (CollUtil.isNotEmpty(viewList)) {
           return;
        }
        //获取工序的累计报工数量
        List<String> modelIdList = viewList.stream().map(DispatchViewDto::getModelId).distinct().toList();
        List<String> articleNoList = viewList.stream().map(DispatchViewDto::getArticleNo).distinct().toList();
        List<String> processCodeList = viewList.stream().map(DispatchViewDto::getProcessCode).distinct().toList();
        OutlineSumQueryDto outlineSumQueryDto = OutlineSumQueryDto.builder().modelIdList(modelIdList).articleNoList(articleNoList).processCodeList(processCodeList).build();
        outlineSumQueryDto.setSortColumn("+reportDate");
        List<OutlineSum> alreadyReportList = outlineSumBiz.querySumByProcess(outlineSumQueryDto);
        Map<String, List<OutlineSum>> alreadyReportMap = getReportMap(alreadyReportList);
        //获取质检返工数量
        List<String> dispatchIdList = viewList.stream().map(DispatchViewDto::getId).distinct().toList();
        List<QualityInspectionRework> reworks = qualityInspectionReworkBiz.queryList(QualityInspectionReworkQueryDto.builder()
                .dispatchIdList(dispatchIdList)
                .startCreateTime(LocalDateTimeUtil.beginOfDay(LocalDateTime.now()))
                .endCreateTime(LocalDateTimeUtil.endOfDay(LocalDateTime.now())).build());
        Map<String, Integer> reworkMap = getReworkMap(reworks);
//            Map<String, List<QualityInspectionRework>> reworkMap = null;
//            if (CollUtil.isNotEmpty(reworks)) {
//                reworkMap = reworks.stream().collect(Collectors.groupingBy(QualityInspectionRework::getDispatchId, Collectors.toList()));
//            }
        //款式数据组装
        Map<String, ModelViewDto> modelMap = getModelViewDtoMap(modelIdList);

        for (DispatchViewDto dispatchViewDto : viewList) {
            dispatchViewDto.setAlreadyReportNum(0);
            if (CollUtil.isNotEmpty(alreadyReportMap) && alreadyReportMap.containsKey(dispatchViewDto.getModelId() + dispatchViewDto.getArticleNo() + dispatchViewDto.getProcessCode() + dispatchViewDto.getDeptId())) {
                List<OutlineSum> outlineSums = alreadyReportMap.get(dispatchViewDto.getModelId() + dispatchViewDto.getArticleNo() + dispatchViewDto.getProcessCode() + dispatchViewDto.getDeptId());
                dispatchViewDto.setAlreadyReportNum(outlineSums.stream().mapToInt(OutlineSum::getReportNum).sum());
            }
            //今日报工数
            if (CollUtil.isNotEmpty(queryDto.getProcessCodeList())) {
                dispatchViewDto.setCheckTodayReportNum(0);
                if (CollUtil.isNotEmpty(alreadyReportList)) {
                    List<OutlineSum> todayReportList = alreadyReportList.stream().filter(i -> Objects.equals(dispatchViewDto.getProcessCode(), i.getProcessCode())
                            && Objects.equals(dispatchViewDto.getModelId(), i.getModelId())
                            && Objects.equals(dispatchViewDto.getArticleNo(), i.getArticleNo())
                            && Objects.equals(i.getReportDate(), LocalDate.now())).toList();
                    if (CollUtil.isNotEmpty(todayReportList)) {
                        dispatchViewDto.setCheckTodayReportNum(todayReportList.stream().mapToInt(OutlineSum::getReportNum).sum());
                    }
                }
            }
            //质检今日返工数量
            if ( reworkMap.containsKey(dispatchViewDto.getId())) {
//                    List<QualityInspectionRework> qualityInspectionReworks = reworkMap.get(dispatchViewDto.getId());
                dispatchViewDto.setReworkNum(reworkMap.get(dispatchViewDto.getId()));
            }
            //阶段
            if ( modelMap.containsKey(dispatchViewDto.getModelId())) {
                dispatchViewDto.setStageName(modelMap.get(dispatchViewDto.getModelId()).getStageDictionaryDetailName());
            }
        }
    }

    private static Map<String, List<OutlineSum>> getReportMap(List<OutlineSum> alreadyReportList) {
        Map<String, List<OutlineSum>> alreadyReportMap = null;
        if (CollUtil.isNotEmpty(alreadyReportList)) {
            alreadyReportMap = alreadyReportList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + i.getArticleNo() + i.getProcessCode() + i.getReportDeptId()));
        }
        return alreadyReportMap;
    }

    private static Map<String, Integer> getReworkMap(List<QualityInspectionRework> reworks) {
        Map<String, Integer> reworkMap = new HashMap<>();
        if (CollUtil.isNotEmpty(reworks)) {
            reworkMap =  reworks.stream().collect(Collectors.groupingBy(QualityInspectionRework::getDispatchId, Collectors.summingInt(r -> r.getReworkQuantity() != null ? r.getReworkQuantity() : 0)));
        }
        return reworkMap;
    }

    /**
     *  获取款式数据
     *
     * @param modelIdList 模型id列表
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    private Map<String, ModelViewDto> getModelViewDtoMap(List<String> modelIdList) {
        List<ModelViewDto> modelList = modelClient.queryModelSimpleList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelMap;
    }

    /**
     * 查询报表详细信息
     *
     * @param id 本我
     * @return {@link DispatchViewDto }
     */
    @Override
    public DispatchViewDto queryReportDetail(String id, String rankProcessFlowId) {
        Dispatch dispatch = biz.queryById(id);
        if (dispatch == null) {
            throw new CheckedException("获取不到对应的派工主表信息");
        }
        DispatchViewDto dispatchViewDto = DispatchMapper.INSTANCE.entity2ViewDto(dispatch);
        initReportDetailVoResult(dispatchViewDto, rankProcessFlowId);
        return dispatchViewDto;
    }

    /**
     * 提交报工
     *
     * @param addDto 添加dto
     */
    @Override
    public void submitReport(ReportRecordFlowAddDto addDto) {
        //获取派工主表
        Dispatch dispatch = biz.queryById(addDto.getDispatchId());
        //获取工序流
        List<RankProcessFlow> currentFlows = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(addDto.getDispatchId()).build());
        //获取当前报工的工序
        RankProcessFlow currentProcess = currentFlows.stream().filter(i -> Objects.equals(i.getProcessCode(), addDto.getProcessCode())).findFirst().orElse(null);
        if (currentProcess == null) {
            throw new CheckedException("获取不到指定的报工工序");
        }

        if (addDto.getAllowReportNum() == null){
            throw new CheckedException("可报数量为空");
        }

        // 校验报工数量 不能大于可报数量
        if (addDto.getReportNum() > addDto.getAllowReportNum()) {
            throw new CheckedException("报工数量不能大于可报数量");
        }

        //计算是否存在上一道报工工序
//        RankProcessFlow lastImportProcess = currentFlows.stream().filter(i -> i.getSortNum() < currentProcess.getSortNum() &&
//                Objects.equals(i.getImportantProcessFlag(), BooleanEnum.YES.getIntCode())).max(Comparator.comparing(RankProcessFlow::getSortNum)).orElse(null);
        //计算需要报工的非关键工序
//        List<RankProcessFlow> needReportProcess = new ArrayList<>();
//        if (lastImportProcess == null) {
//            needReportProcess = currentFlows.stream().filter(i -> Objects.equals(i.getImportantProcessFlag(), BooleanEnum.NO.getIntCode())
//                    && i.getSortNum() < currentProcess.getSortNum() && LineType.IN_LINE.getByteCode().equals(i.getLineType())).toList();
//        } else {
//            needReportProcess = currentFlows.stream().filter(i -> Objects.equals(i.getImportantProcessFlag(), BooleanEnum.NO.getIntCode())
//                    && i.getSortNum() > lastImportProcess.getSortNum() && i.getSortNum() < currentProcess.getSortNum()
//                    && LineType.IN_LINE.getByteCode().equals(i.getLineType())).toList();
//        }
        //获取当前报工人的信息
        AccountUserViewDto reportUser = accountUserClient.getUserById(LoginHelper.getUserId());
        AccountDeptViewDto accountDeptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(reportUser.getDeptId()).build());

        //查询工段code
        String workshopId = currentProcess.getWorkshopId();
        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryById(workshopId);
        //整体报工
        List<ReportRecordFlowAddDto> batchSaveReportList = new ArrayList<>();
        initCurrentReport(addDto, dispatch, currentProcess, reportUser,accountDeptViewDto,workshopViewDto);
        // 如果是大烫工序提交的报工 校验报工数量不能超过组检的报工数量
        if (DefaultProcess.MAJOR_PRESSING.getCode().equals(addDto.getProcessCode())){
            majorpressing(addDto, dispatch);
        }
        reportRecordFlowBiz.add(addDto);
        //异步写入报工记录表
        saveSumReport(addDto, batchSaveReportList, dispatch, reportUser);
    }
    /**
     * 大烫报工校验
     * @param addDto
     * @param dispatch
     */
    private void majorpressing(ReportRecordFlowAddDto addDto, Dispatch dispatch) {
        //1. 查询组检报工和大烫报工的工序记录
        List<OutlineSum> outlineSumList = outlineSumBiz.queryList(OutlineSumQueryDto.builder()
                .modelId(dispatch.getModelId()).articleNo(addDto.getArticleNo())
                .processCodeList(Arrays.asList(DefaultProcess.GROUP_CHECK.getCode(), addDto.getProcessCode()))
                .reportDeptId(addDto.getReportDeptId()).build());
        if (CollUtil.isEmpty(outlineSumList)){
            throw new ServiceException("组检未报工 暂无法进行大烫工序报工");
        }
        Map<String, List<OutlineSum>> processOutlineSumMap = outlineSumList.stream().collect(Collectors.groupingBy(OutlineSum::getProcessCode));
        if (!processOutlineSumMap.containsKey(DefaultProcess.GROUP_CHECK.getCode())){
            throw new ServiceException("组检未报工 暂无法进行大烫工序报工");
        }
        // 组检报工数数量合计
        Integer jReportNum = processOutlineSumMap.get(DefaultProcess.GROUP_CHECK.getCode())
                .stream().filter(s -> s.getReportNum() != null)
                .map(OutlineSum::getReportNum).reduce(Integer::sum).get();
        // 大烫报工数数量
        Integer tReportNum = 0;
        if (processOutlineSumMap.containsKey(addDto.getProcessCode())){
            tReportNum = processOutlineSumMap.get(addDto.getProcessCode())
                    .stream().filter(s -> s.getReportNum() != null)
                    .map(OutlineSum::getReportNum).reduce(Integer::sum).get();
        }
        if (jReportNum < addDto.getReportNum() + tReportNum) {
            throw new ServiceException("当前报工数量超过对应组检报工数量:" + jReportNum+"剩余可报数量为:"+ (jReportNum - tReportNum));
        }
    }

    /**
     * 提交质检报工
     *
     * @param addDto 添加dto
     */
    @Override
    public void submitCheckReport(ReportRecordFlowAddDto addDto) {
        submitReport(addDto);
    }

    /**
     * 查询零件装配
     *
     * @param queryDto 查询dto
     * @return {@link DispatchViewDto }
     */
    @Override
    public DispatchViewDto queryPartFitting(DispatchQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getInstructFormPrintId())) {
            throw new CheckedException("获取不到对应的菲票");
        }
        InstructFormPrintViewDto printViewDto = instructFormPrintClient.queryBySimpleId(queryDto.getInstructFormPrintId());
        if (printViewDto == null) {
            throw new CheckedException("获取不到对应的菲票");
        }
        List<DispatchViewDto> dispatchView = biz.queryReportList(DispatchQueryDto.builder().modelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo())
                .processCode(DefaultProcess.FOOTAGE.getCode()).build());
        if (CollUtil.isEmpty(dispatchView)) {
            throw new CheckedException("当前货号并没有分配您做配片工序");
        }
        return initPartFittingVo(printViewDto, dispatchView);
    }

    /**
     * 修改派工状态
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void updateStatus(DispatchModifyDto modifyDto) {
        Dispatch dispatch = biz.queryById(modifyDto.getId());
        //修改派工状态更新派工时间
        if(modifyDto.getStatus() != null
                && modifyDto.getStatus().equals(DispatchStatus.ASSIGNED.getCode())
                && dispatch.getProductStartDate() == null){
            //老厂派工状态变更为已派工，开始生产时间更改为派工时间
            modifyDto.setProductStartDate(LocalDateTime.now());
        }
        biz.update(modifyDto);
        dispatchLogService.saveLog(dispatch.getId(), "状态修改为:" + DispatchStatus.getNameByCode(modifyDto.getStatus()));
    }

    /**
     * 同步工序流
     *
     * @param dispatchId 调度ID
     */
    @Override
    public void syncRankProcessFlow(String dispatchId) {
        Dispatch dispatch = biz.queryById(dispatchId);
        if (dispatch == null) {
            throw new CheckedException("获取不到对应的派工主表记录");
        }
        commonLogic.syncRankProcessFlow(dispatchId, dispatch.getModelId(), dispatch.getModelCode(), dispatch.getArticleNo(), 2);
    }

    /**
     * 查询老厂报工部门列表
     * @return
     */
    @Override
    public List<JSONObject> queryReportDeptList() {
        List<AccountDeptViewDto> accountDeptViewDtos = deptClient.queryDeptOneList(AccountDeptQueryDto.builder().eqDeptCode("TBC").build());
        if (CollUtil.isEmpty(accountDeptViewDtos)){
            return null;
        }

        //查询老厂部门数据
        return accountDeptViewDtos.stream().map(m -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", m.getId());
            jsonObject.put("deptCode", m.getDeptCode());
            jsonObject.put("name", m.getName());
            jsonObject.put("deptId", m.getId());
            return jsonObject;
        }).toList();
    }

    @Override
    public void submitTotalCheckReport(ReportRecordFlowAddDto dto) {
        // Step 1: 校验参数合法性
        if (dto == null || dto.getSizeCounts() == null || dto.getSizeCounts().isEmpty()) {
            throw new ServiceException("报工明细不能为空");
        }

        // Step 2: 获取派工主表和工序流信息
        Dispatch dispatch = biz.queryById(dto.getDispatchId());
        List<RankProcessFlow> currentFlows = rankProcessFlowBiz.queryList(
                RankProcessFlowQueryDto.builder()
                        .eqRankId(dto.getDispatchId())
                        .build());

        RankProcessFlow currentProcess = currentFlows.stream()
                .filter(i -> Objects.equals(i.getProcessCode(), dto.getProcessCode()))
                .findFirst()
                .orElseThrow(() -> new ServiceException("获取不到指定的报工工序"));

        AccountUserViewDto reportUser = accountUserClient.getUserById(LoginHelper.getUserId());
        AccountDeptViewDto accountDeptViewDto = deptClient.queryById(
                AccountDeptQueryDto.builder().id(reportUser.getDeptId()).build());

        String workshopId = currentProcess.getWorkshopId();
        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryById(workshopId);

        // Step 3: 遍历每个尺码并生成独立的报工记录
        for (ReportRecordFlowAddDto.SizeCount detail : dto.getSizeCounts()) {
            String size = detail.getSize();
            Integer submitQty = detail.getTotalCheckCount();

            Integer remainingQty = detail.getRemainingCount();

            if (submitQty > remainingQty) {
                throw new ServiceException("尺码 [" + size + "] 的总检报工数量超过剩余可报工数量，最多允许报工：" + remainingQty);
            }

            // 创建新的 DTO 实例用于单个尺码报工
            ReportRecordFlowAddDto singleDto = new ReportRecordFlowAddDto();
            BeanUtils.copyProperties(singleDto, dto); // 复制公共字段
            singleDto.setMeasure(size); // 设置当前尺码
            singleDto.setProcessCode(currentProcess.getProcessCode());
            singleDto.setReportNum(submitQty); // 设置当前尺码的报工数量

            // 初始化报工相关字段
            initCurrentReport(singleDto, dispatch, currentProcess, reportUser, accountDeptViewDto, workshopViewDto);

            // 提交单个尺码的报工
            reportRecordFlowBiz.add(singleDto);

            // 异步写入报工汇总表
            saveSumReport(singleDto, Collections.singletonList(singleDto), dispatch, reportUser);
        }
    }

    /**
     * 初始化配片报工查询
     *
     * @param viewDto      查看dto
     * @param dispatchView 调度视图
     * @return {@link DispatchViewDto }
     */
    private DispatchViewDto initPartFittingVo(InstructFormPrintViewDto viewDto, List<DispatchViewDto> dispatchView) {
        DispatchViewDto result = dispatchView.get(0);

        //写入款式数据
        ModelViewDto modelViewDto = modelClient.queryById(result.getModelId());
        result.setStageName(modelViewDto.getStageDictionaryDetailName());
        //写入菲票数据
        result.setNextId(viewDto.getNextId());
        result.setMeasure(viewDto.getMeasures());
        result.setPrintNum(viewDto.getNumber());
        result.setInstructFormPrintId(viewDto.getId());
        //写入已报数据
        ReportRecordViewDto reportSum = reportRecordClient.querySumCountByProcess(ReportRecordQueryDto.builder()
                .processLibCode(DefaultProcess.FOOTAGE.getCode()).articleNo(viewDto.getArticleNo())
                .modelId(result.getModelId()).nextId(viewDto.getNextId()).build());
        result.setAlreadyReportNum(0);
        if (reportSum != null) {
            result.setAlreadyReportNum(reportSum.getReportCount());
        }
        return result;
    }

    private void saveSumReport(ReportRecordFlowAddDto addDto, List<ReportRecordFlowAddDto> batchSaveReportList, Dispatch dispatch, AccountUserViewDto reportUser) {
        //所有的报工工序
        List<String> reportProcessCodeList = batchSaveReportList.stream().map(ReportRecordFlowAddDto::getProcessCode).distinct().toList();
        //所有的报工人
        List<String> userIdList = batchSaveReportList.stream().map(ReportRecordFlowAddDto::getReportPersonId).distinct().toList();
        //1. 查询当天是否有已经报工的工序记录
        OutlineSum outlineSum = outlineSumBiz.queryByModel(OutlineSumQueryDto.builder()
                .modelId(dispatch.getModelId()).articleNo(addDto.getArticleNo())
                .processCode(addDto.getProcessCode()).reportDate(LocalDate.now())
                .measures(addDto.getMeasure())
                .reportPersonId(addDto.getReportPersonId()).build());
//        Map<String, OutlineSum> outLineSumMap = null;
//        if (CollUtil.isNotEmpty(outlineSumList)) {
//            outLineSumMap = outlineSumList.stream().collect(Collectors.toMap(i->i.getReportPersonId() + i.getProcessCode(), Function.identity()));
//        }
        if (outlineSum != null) {
            outlineSum.setReportNum(outlineSum.getReportNum() + addDto.getReportNum());
            outlineSumBiz.updateById(outlineSum);
        }else {
            OutlineSumAddDto tmpAdd = new OutlineSumAddDto();
            tmpAdd.setModelId(dispatch.getModelId());
            tmpAdd.setModelCode(dispatch.getModelCode());
            tmpAdd.setArticleNo(dispatch.getArticleNo());
            tmpAdd.setColor(dispatch.getColor());
            tmpAdd.setMeasures(addDto.getMeasure());
            tmpAdd.setReportType(ReportType.SINGLE.getCode());
            tmpAdd.setWorkshopId(addDto.getWorkshopId());
            tmpAdd.setWorkshopCode(addDto.getWorkshopCode());
            tmpAdd.setWorkshopName(addDto.getWorkshopName());
            tmpAdd.setProcessId(addDto.getProcessId());
            tmpAdd.setProcessCode(addDto.getProcessCode());
            tmpAdd.setProcessName(addDto.getProcessName());
            tmpAdd.setReportDeptId(addDto.getReportDeptId());
            tmpAdd.setReportDeptName(addDto.getReportDeptName());
            tmpAdd.setReportPersonId(addDto.getReportPersonId());
            tmpAdd.setReportPersonWorkNo(addDto.getReportPersonWorkNo());
            tmpAdd.setReportPersonName(addDto.getReportPersonName());
            tmpAdd.setReportNum(addDto.getReportNum());
            tmpAdd.setReportDate(LocalDate.now());
            outlineSumBiz.add(tmpAdd);
        }
        //2. 如果有做更新，如果没有，做新增
//        List<OutlineSumAddDto> batchAddList = new ArrayList<>();
//        List<OutlineSum> batchModifyList = new ArrayList<>();
//        Map<String, OutlineSum> finalOutLineSumMap = outLineSumMap;
//        batchSaveReportList.stream().collect(Collectors.groupingBy(i->i.getReportPersonId() + i.getProcessCode())).forEach((processCodeParam, tmpList) -> {
//            if (CollUtil.isNotEmpty(finalOutLineSumMap) && finalOutLineSumMap.containsKey(processCodeParam)) {
//                OutlineSum tmpoutlineSum = finalOutLineSumMap.get(processCodeParam);
//                tmpoutlineSum.setReportNum(tmpoutlineSum.getReportNum() + tmpList.stream().mapToInt(ReportRecordFlowAddDto::getReportNum).sum());
//                batchModifyList.add(tmpoutlineSum);
//            } else {
//                OutlineSumAddDto tmpAdd = new OutlineSumAddDto();
//                tmpAdd.setModelId(dispatch.getModelId());
//                tmpAdd.setModelCode(dispatch.getModelCode());
//                tmpAdd.setArticleNo(dispatch.getArticleNo());
//                tmpAdd.setColor(dispatch.getColor());
//                tmpAdd.setMeasures(tmpList.get(0).getMeasure());
//                tmpAdd.setReportType(ReportType.SINGLE.getCode());
//                tmpAdd.setWorkshopId(tmpList.get(0).getWorkshopId());
//                tmpAdd.setWorkshopName(tmpList.get(0).getWorkshopName());
//                tmpAdd.setProcessId(tmpList.get(0).getProcessId());
//                tmpAdd.setProcessCode(tmpList.get(0).getProcessCode());
//                tmpAdd.setProcessName(tmpList.get(0).getProcessName());
//                tmpAdd.setReportDeptId(tmpList.get(0).getReportDeptId());
//                tmpAdd.setReportDeptName(tmpList.get(0).getReportDeptName());
//                tmpAdd.setReportPersonId(tmpList.get(0).getReportPersonId());
//                tmpAdd.setReportPersonWorkNo(tmpList.get(0).getReportPersonWorkNo());
//                tmpAdd.setReportPersonName(tmpList.get(0).getReportPersonName());
//                tmpAdd.setReportNum(tmpList.stream().mapToInt(ReportRecordFlowAddDto::getReportNum).sum());
//                tmpAdd.setReportDate(LocalDate.now());
//                batchAddList.add(tmpAdd);
//            }
//        });
//        if (CollUtil.isNotEmpty(batchModifyList)) {
//            outlineSumBiz.updateBatchById(batchModifyList);
//        }
//        if (CollUtil.isNotEmpty(batchAddList)) {
//            outlineSumBiz.batchAdd(batchAddList);
//        }
    }

    private List<ReportRecordFlowAddDto> initReportProcess(ReportRecordFlowAddDto addDto, RankProcessFlow process,
                                                            Dispatch dispatch, AccountUserViewDto reportUser,
                                                            Map<String, List<DispatchProcessPerson>> personMap) {
        List<ReportRecordFlowAddDto> resultList = new ArrayList<>();
        if (CollUtil.isNotEmpty(personMap) && personMap.containsKey(process.getId())) {
            //获取当前工序的分配人
            List<DispatchProcessPerson> personList = personMap.get(process.getId());
            //总分配因子
            BigDecimal ratio = personList.stream().map(DispatchProcessPerson::getAllocationRatio).reduce(BigDecimal.ZERO, BigDecimal::add);
            //已分配报工数量
            Integer reportNum = 0;
            for (int i = 0; i < personList.size(); i++) {
                DispatchProcessPerson person = personList.get(i);
                ReportRecordFlowAddDto tmpAdd = new ReportRecordFlowAddDto();
                tmpAdd.setModelId(dispatch.getModelId());
                tmpAdd.setModelCode(dispatch.getModelCode());
                tmpAdd.setArticleNo(dispatch.getArticleNo());
                tmpAdd.setColor(dispatch.getColor());
                if (DefaultProcess.GROUP_CHECK.getCode().equals(process.getProcessCode()) ||
                        DefaultProcess.MID_CHECK.getCode().equals(process.getProcessCode()) ||
                        DefaultProcess.FINAL_CHECK.getCode().equals(process.getProcessCode())) {
                    tmpAdd.setMeasure(addDto.getMeasure());
                }
                tmpAdd.setWorkshopId(process.getWorkshopId());
                tmpAdd.setWorkshopName(process.getWorkshopName());
                tmpAdd.setProcessId(process.getProcessId());
                tmpAdd.setProcessCode(process.getProcessCode());
                tmpAdd.setProcessName(process.getProcessName());
                tmpAdd.setReportDeptId(person.getDeptId());
                tmpAdd.setReportDeptName(person.getDeptName());
                tmpAdd.setReportPersonId(person.getId());
                tmpAdd.setReportPersonWorkNo(person.getUserWorkNo());
                tmpAdd.setReportPersonName(person.getUserName());
                if (i == personList.size() - 1) {
                    tmpAdd.setReportNum(addDto.getReportNum() - reportNum);
                }else {
                    tmpAdd.setReportNum(NumberUtil.mul(NumberUtil.div(person.getAllocationRatio(), ratio, 2), addDto.getReportNum(), 0).intValue());
                    reportNum += tmpAdd.getReportNum();
                }
                tmpAdd.setReportDate(LocalDate.now());
                tmpAdd.setReportTime(LocalDateTime.now());
                resultList.add(tmpAdd);
            }
        }
        return resultList;
    }

    private static void initCurrentReport(ReportRecordFlowAddDto addDto, Dispatch dispatch, RankProcessFlow currentProcess, AccountUserViewDto reportUser,AccountDeptViewDto accountDeptViewDto,DataWorkshopViewDto workshopViewDto) {
        addDto.setModelId(dispatch.getModelId());
        addDto.setModelCode(dispatch.getModelCode());
        addDto.setArticleNo(dispatch.getArticleNo());
        addDto.setColor(dispatch.getColor());
        addDto.setWorkshopId(currentProcess.getWorkshopId());
        if (Objects.nonNull(workshopViewDto)){
            addDto.setWorkshopCode(workshopViewDto.getCode());
        }
        addDto.setWorkshopName(currentProcess.getWorkshopName());
        addDto.setProcessId(currentProcess.getProcessId());
        addDto.setProcessName(currentProcess.getProcessName());
        addDto.setProcessCode(currentProcess.getProcessCode());
        addDto.setReportDeptId(dispatch.getDeptId());
        addDto.setReportDeptName(dispatch.getDeptName());
        addDto.setReportPersonId(reportUser.getId());
        addDto.setReportPersonWorkNo(reportUser.getWorkNo());
        addDto.setReportPersonName(reportUser.getName());
        addDto.setReportDate(LocalDate.now());
        addDto.setReportTime(LocalDateTime.now());
    }


    /**
     * 初始化列表结果
     *
     * @param result 后果
     */
    private void initListResult(List<DispatchViewDto> result) {
        if (CollUtil.isNotEmpty(result)) {
            // 提取款式信息
            List<String> modelIdList = result.stream().map(DispatchViewDto::getModelId).distinct().toList();
            Map<String, ModelViewDto> modelViewDtoMap = getModelViewDtoMap(modelIdList);


            for (DispatchViewDto dispatchViewDto : result) {
                dispatchViewDto.setStatusName(DispatchStatus.getNameByCode(dispatchViewDto.getStatus()));
                dispatchViewDto.setBtnsStatus(dispatchViewDto.getStatus());
                //阶段
                if (CollUtil.isNotEmpty(modelViewDtoMap) && modelViewDtoMap.containsKey(dispatchViewDto.getModelId())) {
                    dispatchViewDto.setStageName(modelViewDtoMap.get(dispatchViewDto.getModelId()).getStageDictionaryDetailName());
                }
            }
        }
    }


    /**
     * 报工详情初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initReportDetailVoResult(DispatchViewDto viewDto, String rankProcessFlowId) {
        //获取当前用户的关键工序
        RankProcessFlow importantProcess = rankProcessFlowBiz.queryById(rankProcessFlowId);
        if (importantProcess == null) {
            throw new CheckedException("获取不到当前扫描的工序");
        }

        //今日累计报工数量
        ReportRecordFlow reportRecordFlow = reportRecordFlowBiz.queryTodayReportNum(ReportRecordFlowQueryDto.builder()
                .reportPersonId(LoginHelper.getUserId()).reportDate(LocalDate.now()).articleNo(viewDto.getArticleNo()).processCode(importantProcess.getProcessCode()).build());
        viewDto.setTodayReportNum(0);
        if (reportRecordFlow != null) {
            viewDto.setTodayReportNum(reportRecordFlow.getReportNum());
        }
        //款累计报工数
        ReportRecordFlow modelReportFlow = reportRecordFlowBiz.queryTodayReportNum(ReportRecordFlowQueryDto.builder()
                .reportPersonId(LoginHelper.getUserId()).modelId(viewDto.getModelId()).articleNo(viewDto.getArticleNo()).processCode(importantProcess.getProcessCode()).build());
        viewDto.setModelReportNum(0);
        if (modelReportFlow != null) {
            viewDto.setModelReportNum(modelReportFlow.getReportNum());
        }
        //最后一次报工时间
        ReportRecordFlowQueryDto queryDto = ReportRecordFlowQueryDto.builder().reportPersonId(LoginHelper.getUserId()).build();
        queryDto.setSortColumn("-reportTime");
        ReportRecordFlow lastReportVo = reportRecordFlowBiz.queryByModel(queryDto);
        viewDto.setLastReportTime(null);
        if (lastReportVo != null) {
            viewDto.setLastReportTime(lastReportVo.getReportTime());
        }
        RankProcessFlowViewDto rankProcessFlowViewDto = RankProcessFlowMapper.INSTANCE.entity2ViewDto(importantProcess);
        //获取当前报工人
        AccountUserViewDto user = accountUserClient.getUserById(LoginHelper.getUserId());
        if (user != null) {
            viewDto.setDispatchUserId(user.getId());
            viewDto.setDispatchUserName(user.getName());
        }
        //关键工序的报工数量
        ReportRecordFlow importantProcessFlow = reportRecordFlowBiz.queryTodayReportNum(ReportRecordFlowQueryDto.builder()
                .modelId(viewDto.getModelId()).articleNo(viewDto.getArticleNo()).processCode(importantProcess.getProcessCode()).build());
        rankProcessFlowViewDto.setAlreadyReportNum(0);
        if (importantProcessFlow != null) {
            rankProcessFlowViewDto.setAlreadyReportNum(importantProcessFlow.getReportNum());
        }

        // 获取领裁汇总数据
        Integer receiveQuantity = 0;
        if (StrUtil.isNotBlank(viewDto.getArticleNo())){
            HangerReceiveSummaryQueryDto hangerReceiveSummaryQueryDto = HangerReceiveSummaryQueryDto.builder()
                    .articleNo(viewDto.getArticleNo()).build();
            // 领裁数区分产线
            if (StrUtil.isNotBlank(viewDto.getDeptId())) {
                List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().deptId(viewDto.getDeptId()).build());
                if (CollUtil.isNotEmpty(lineList)) {
                    hangerReceiveSummaryQueryDto.setLineId(lineList.get(0).getId());
                }
            }

            List<HangerReceiveSummaryViewDto> hangerReceiveSummaryViewDtos = hangerReceiveSummaryClient.queryList(hangerReceiveSummaryQueryDto);
            if (CollUtil.isNotEmpty(hangerReceiveSummaryViewDtos)){
                receiveQuantity = hangerReceiveSummaryViewDtos.stream().map(HangerReceiveSummaryViewDto::getReceiveQuantity).reduce(Integer::sum).orElse(0);
            }
        }

        // 允许报工数量 = 领裁日志(领材数)-已报数量
        if (rankProcessFlowViewDto.getAlreadyReportNum() > receiveQuantity) {
            // 工序报工数量 大于领裁 就默认可报0
            rankProcessFlowViewDto.setAllowReportNum(0);
        } else {
            rankProcessFlowViewDto.setAllowReportNum(receiveQuantity - rankProcessFlowViewDto.getAlreadyReportNum());
        }

        //获取上一道关键工序
//        List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(viewDto.getId()).build());
//        if (CollUtil.isEmpty(rankProcessFlows)) {
//            throw new CheckedException("获取不到对应货号的工序流");
//        }
//        List<RankProcessFlow> beforeProcessList = rankProcessFlows.stream().filter(i -> i.getSortNum() < importantProcess.getSortNum())
//                .sorted(Comparator.comparing(RankProcessFlow::getSortNum)).toList();
//        //如果存在上一道关键工序则获取上一道关键工序的报工数量，如果没有取配片工序的报工数量
//        rankProcessFlowViewDto.setAllowReportNum(0);
//        if (CollUtil.isNotEmpty(beforeProcessList)) {
//            RankProcessFlow beforeProcess = beforeProcessList.get(0);
//            ReportRecordFlow lastProcessReportNumModel = reportRecordFlowBiz.queryTodayReportNum(ReportRecordFlowQueryDto.builder()
//                    .modelId(viewDto.getModelId()).articleNo(viewDto.getArticleNo()).processCode(beforeProcess.getProcessCode()).build());
//            if (lastProcessReportNumModel != null) {
//                importantProcess.setAllowReportNum(lastProcessReportNumModel.getReportNum() - importantProcess.getAlreadyReportNum());
//            }
//        } else {
//            ReportRecordViewDto reportRecordViewDto = reportRecordClient.querySumCountByProcess(ReportRecordQueryDto.builder()
//                    .modelId(viewDto.getModelId()).articleNo(viewDto.getArticleNo())
//                    .processLibCode(DefaultProcess.FOOTAGE.getCode()).reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).build());
//            if (reportRecordViewDto != null) {
//                importantProcess.setAllowReportNum(reportRecordViewDto.getReportCount() - importantProcess.getAlreadyReportNum());
//            }
//        }
        viewDto.setReportProcess(rankProcessFlowViewDto);
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(DispatchViewDto viewDto) {
        //获取当前款，当前货号，所有员工，工序的报工数量
        List<OutlineSum> outlineSums = outlineSumBiz.queryList(OutlineSumQueryDto.builder()
                .modelId(viewDto.getModelId()).articleNo(viewDto.getArticleNo()).build());
        Map<String, List<OutlineSum>> reportSumMap = null;
        if (CollUtil.isNotEmpty(outlineSums)) {
            reportSumMap = outlineSums.stream().collect(Collectors.groupingBy(OutlineSum::getProcessCode));
        }
        //获取派工工序员工的信息
        List<DispatchProcessPerson> personList = processPersonBiz.queryList(DispatchProcessPersonQueryDto.builder().dispatchId(viewDto.getId()).build());
        Map<String, List<DispatchProcessPersonViewDto>> personMap = null;
        if (CollUtil.isNotEmpty(personList)) {
            List<DispatchProcessPersonViewDto> personViewList = DispatchProcessPersonMapper.INSTANCE.entityList2ViewDtoList(personList);
            personMap = personViewList.stream().collect(Collectors.groupingBy(DispatchProcessPersonViewDto::getDispatchProcessId));
        }
        //获取派工工序的信息
        List<RankProcessFlow> processList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(viewDto.getId()).build());
        if (CollUtil.isNotEmpty(processList)) {
            List<RankProcessFlowViewDto> processViewDtoList = RankProcessFlowMapper.INSTANCE.entityList2ViewDtoList(processList);
            processViewDtoList.sort(Comparator.comparing(RankProcessFlowViewDto::getSortNum));
            for (RankProcessFlowViewDto tmpProcess : processViewDtoList) {
//                if (DefaultProcess.GROUP_CHECK.getCode().equals(tmpProcess.getProcessCode()) ||
//                        DefaultProcess.MID_CHECK.getCode().equals(tmpProcess.getProcessCode())||
//                        DefaultProcess.FINAL_CHECK.getCode().equals(tmpProcess.getProcessCode())) {
//                    tmpProcess.setDefaultImportantProcessFlag(BooleanEnum.YES.getIntCode());
//                }
                //写入每道工序的报工数量
                tmpProcess.setReportNum(0);
                Map<String, List<OutlineSum>> personReportMap = null;
                if (CollUtil.isNotEmpty(reportSumMap) && reportSumMap.containsKey(tmpProcess.getProcessCode())) {
                    List<OutlineSum> processReportList = reportSumMap.get(tmpProcess.getProcessCode());
                    tmpProcess.setReportNum(processReportList.stream().mapToInt(OutlineSum::getReportNum).sum());
//                    personReportMap = processReportList.stream().collect(Collectors.groupingBy(OutlineSum::getReportPersonId));
                    List<DispatchProcessPersonViewDto> reportList = new ArrayList<>();
                    processReportList.stream().collect(Collectors.groupingBy(OutlineSum::getReportPersonId)).forEach((personId, tmpList)->{
                        OutlineSum tmpSum = tmpList.get(0);
                        DispatchProcessPersonViewDto tmpReportVo = new DispatchProcessPersonViewDto();
                        tmpReportVo.setId(IdUtil.simpleUUID());
                        tmpReportVo.setUserId(personId);
                        tmpReportVo.setUserName(tmpSum.getReportPersonName());
                        tmpReportVo.setUserWorkNo(tmpSum.getReportPersonWorkNo());
                        tmpReportVo.setPersonReportNum(tmpList.stream().mapToInt(OutlineSum::getReportNum).sum());
                        reportList.add(tmpReportVo);
                    });
                    tmpProcess.setPersonList(reportList);
                }

                //禁用颜色
                if (tmpProcess.getDisableFlag() == BooleanEnum.YES.getIntCode()){
                    tmpProcess.setRowColorType(tmpProcess.getDisableFlag());

                }

//                if (CollUtil.isNotEmpty(personMap) && personMap.containsKey(tmpProcess.getId())) {
//                    List<DispatchProcessPersonViewDto> personViewList = personMap.get(tmpProcess.getId());
//                    for (DispatchProcessPersonViewDto tmpPersonView : personViewList) {
//                        if (CollUtil.isNotEmpty(personReportMap) && personReportMap.containsKey(tmpPersonView.getUserId())) {
//                            tmpPersonView.setPersonReportNum(personReportMap.get(tmpPersonView.getUserId()).stream().mapToInt(OutlineSum::getReportNum).sum());
//                        }
//                    }
//                    tmpProcess.setPersonList(personViewList);
//                }
                tmpProcess.setColor(viewDto.getColor());
                tmpProcess.setDeptName(viewDto.getDeptName());
            }
            viewDto.setProcessList(processViewDtoList);
        }
    }
}
