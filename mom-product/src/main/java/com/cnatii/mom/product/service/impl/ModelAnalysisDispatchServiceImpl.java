package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.data.WorkshopPhaseEnum;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchService;
import com.cnatii.mom.product.service.ModelAnalysisService;
import com.cnatii.mom.product.vo.output.DispatchBaoGongGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工序派工货号表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchServiceImpl implements ModelAnalysisDispatchService {

    @Resource
    private ModelAnalysisDispatchBiz dispatchBiz;
    @Resource
    private ModelAnalysisDispatchProcessBiz dispatchProcessBiz;

    @Resource
    private ModelAnalysisDispatchProcessPersonBiz dispatchProcessPersonBiz;

    @Resource
    private ModelAnalysisProcessBiz analysisProcessBiz;

    @Resource
    private ModelBiz modelBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private AccountDeptClient deptClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private ModelAnalysisService analysisService;

    @Resource
    private ModelAnalysisBiz analysisBiz;

    @Resource
    private ModelAnalysisVersionBiz modelAnalysisVersionBiz;


    @Resource
    private ReportRecordBiz reportRecordBiz;


    @Resource
    private DataWorkshopClient dataWorkshopClient;



    @Override
    public void initDispatch(ModelAnalysisDispatchAddDto dispatchAddDto) {

        //获取款式信息
        Model model = modelBiz.queryById(dispatchAddDto.getModelId());
        if (model == null) {
            throw new CheckedException("获取不到对应的款式信息:modelId");
        }

        if (dispatchAddDto.getVersionNumber() == null){
            throw new CheckedException("获取不到对应的分析版本信息:versionNumber");
        }

        List<ModelAnalysisVersion> modelAnalysisVersions = modelAnalysisVersionBiz.queryList(ModelAnalysisVersionQueryDto.builder()
                .analysisId(dispatchAddDto.getAnalysisId())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .build());
        if (CollUtil.isEmpty(modelAnalysisVersions)){
            throw new CheckedException("获取不到对应的分析版本信息");
        }

        //获取部门信息
        if (StrUtil.isNotBlank(dispatchAddDto.getDeptId())){
            AccountDeptViewDto deptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(dispatchAddDto.getDeptId()).build());
            if (deptViewDto == null) {
                throw new CheckedException("获取不到对应的部门信息");
            }
            dispatchAddDto.setDeptName(deptViewDto.getName());
        }

        //获取工序分析对应货号的工序信息
        ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder()
                .analysisId(dispatchAddDto.getAnalysisId())
//                .articleNo(dispatchAddDto.getArticleNo())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .build();
        List<String> arrayList = new ArrayList<>();
        if (!dispatchAddDto.getDispatchType()){
            //配套
            List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().workshopPhase(WorkshopPhaseEnum.CUSTOM.getCode()).build());
            if (CollUtil.isEmpty(workshopViewDtos)){
                throw new ServiceException("工段管理未维护配套工段");
            }
            arrayList.addAll(workshopViewDtos.stream().map(DataWorkshopViewDto::getName).toList());
            processQueryDto.setWorkshopNameList(arrayList);
        }else {
            //车缝
            List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().workshopPhase(WorkshopPhaseEnum.SUPPLIER.getCode()).build());
            if (CollUtil.isEmpty(workshopViewDtos)){
                throw new ServiceException("工段管理未维护车缝工段");
            }
            arrayList.addAll(workshopViewDtos.stream().map(DataWorkshopViewDto::getName).toList());
            processQueryDto.setWorkshopNameList(arrayList);
        }

        List<ModelAnalysisProcess> analysisProcesses = analysisProcessBiz.queryList(processQueryDto);
        if (CollUtil.isEmpty(analysisProcesses)) {
            throw new CheckedException("当前版本获取不到对应的工序信息,"+ JSON.toJSONString(arrayList));
        }
        //获取工序信息(判断车缝是线内|线外)
        Integer footAgeSortNumber = analysisProcesses.stream().filter(i -> DefaultProcess.FOOTAGE.getCode().equals(i.getProcessCode()))
                .map(ModelAnalysisProcess::getSortNumber).findFirst().orElse(null);

        //检验当前货号是否生成过派工记录  有于存在套装的工序编排数据 不能只用款式id去关联，只能用工序分析主键关联
        List<ModelAnalysisDispatch> dispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().modelId(dispatchAddDto.getModelId())
                .analysisId(dispatchAddDto.getAnalysisId())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .dispatchType(dispatchAddDto.getDispatchType()).build());
        if (CollUtil.isNotEmpty(dispatches)) {
//            throw new CheckedException("当前版本号、货号已经生成过派工记录，无法多次生成");
            throw new CheckedException("当前版本号已经生成过派工记录，无法多次生成");
        }

        //处理新增、保存派工信息
        handleBatchAddDispatch(dispatchAddDto, modelAnalysisVersions, model, analysisProcesses, footAgeSortNumber);

    }

    private void handleBatchAddDispatch(ModelAnalysisDispatchAddDto dispatchAddDto, List<ModelAnalysisVersion> modelAnalysisVersions, Model model, List<ModelAnalysisProcess> analysisProcesses, Integer footAgeSortNumber) {
        //查询配套
        modelAnalysisVersions.forEach(modelAnalysisVersion -> {

            if (!dispatchAddDto.getDispatchType()){
                //配套
                //按照工段继续分组
                Map<String, List<ModelAnalysisProcess>> workshopNameGroup = analysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getWorkshopName));
                workshopNameGroup.forEach((workshopName, tmpProcessList) -> {
                    //处理新增派工数据
                    handleAddDispatch(dispatchAddDto, model, tmpProcessList, footAgeSortNumber, modelAnalysisVersion);
                });
            }else {
                //车缝
                //处理新增派工数据
                handleAddDispatch(dispatchAddDto, model, analysisProcesses, footAgeSortNumber, modelAnalysisVersion);
            }


        });
    }

    private void handleAddDispatch(ModelAnalysisDispatchAddDto dispatchAddDto, Model model, List<ModelAnalysisProcess> analysisProcesses, Integer footAgeSortNumber, ModelAnalysisVersion modelAnalysisVersion) {
        //获取一个主表主键
        String dispatchId = IdUtil.getSnowflakeNextIdStr();
        //添加派工主表
        ModelAnalysisDispatchAddDto analysisDispatchAddDto = new ModelAnalysisDispatchAddDto();
        analysisDispatchAddDto.setId(dispatchId);
        analysisDispatchAddDto.setModelId(model.getId());
        analysisDispatchAddDto.setModelCode(model.getModelCode());
        analysisDispatchAddDto.setStyleClassifyId(model.getStyleClassifyId());
        analysisDispatchAddDto.setStyleClassifyName(model.getStyleClassifyName());
        analysisDispatchAddDto.setQuarterCode(model.getQuarterDictionaryDetailCode());
        analysisDispatchAddDto.setQuarterName(model.getQuarterDictionaryDetailName());
        analysisDispatchAddDto.setStageCode(model.getStageDictionaryDetailCode());
        analysisDispatchAddDto.setStageName(model.getStageDictionaryDetailName());
        analysisDispatchAddDto.setBrandId(model.getBrandId());
        analysisDispatchAddDto.setBrandName(model.getBrandName());
        analysisDispatchAddDto.setArticleNo(modelAnalysisVersion.getArticleNo());
        analysisDispatchAddDto.setColor(modelAnalysisVersion.getColourDetails());
        analysisDispatchAddDto.setStatus(DispatchStatus.UNASSIGNED.getCode());
        //车缝|配套
        analysisDispatchAddDto.setDispatchType(dispatchAddDto.getDispatchType());
        analysisDispatchAddDto.setAnalysisId(dispatchAddDto.getAnalysisId());
        ModelAnalysisProcess analysisProcess = analysisProcesses.get(0);
        analysisDispatchAddDto.setVersionNumber(modelAnalysisVersion.getVersionNumber());

        if (!dispatchAddDto.getDispatchType()){
            //配套
            analysisDispatchAddDto.setWorkshopId(analysisProcess.getWorkshop());
            analysisDispatchAddDto.setWorkshopName(analysisProcess.getWorkshopName());
            analysisDispatchAddDto.setWorkshopCode(analysisProcess.getWorkshopNo());

        }

        //添加派工工序表
        List<ModelAnalysisDispatchProcessAddDto> dispatchProcessAddDtos = new ArrayList<>();
        for (ModelAnalysisProcess process : analysisProcesses) {
            ModelAnalysisDispatchProcessAddDto tmpAdd = new ModelAnalysisDispatchProcessAddDto();
            tmpAdd.setDispatchId(dispatchId);
            tmpAdd.setModelId(model.getId());
            tmpAdd.setModelCode(model.getModelCode());
            tmpAdd.setArticleNo(modelAnalysisVersion.getArticleNo());
            tmpAdd.setWorkshopName(process.getWorkshopName());
            tmpAdd.setWorkshopCode(process.getWorkshopNo());
            tmpAdd.setWorkshopId(process.getWorkshop());
            tmpAdd.setWorkshopName(process.getWorkshopName());
            tmpAdd.setProcessId(process.getProcessId());
            tmpAdd.setProcessCode(process.getProcessCode());
            tmpAdd.setProcessName(process.getProcessName());
            tmpAdd.setSortNum(process.getSortNumber() == null ? 0 : process.getSortNumber());
            tmpAdd.setComponent(process.getComponent());
            tmpAdd.setComponentName(process.getComponentName());

            if (dispatchAddDto.getDispatchType()) {
                //车缝线内
                tmpAdd.setLineType(LineType.IN_LINE.getByteCode());
                if (footAgeSortNumber != null && process.getSortNumber() < footAgeSortNumber) {
                    //车缝线外
                    tmpAdd.setLineType(LineType.OUT_LINE.getByteCode());
                }
            } else {
                //配套线外
                tmpAdd.setLineType(LineType.OUT_LINE.getByteCode());
            }
            dispatchProcessAddDtos.add(tmpAdd);
        }
        //添加派工主表记录
        dispatchBiz.add(analysisDispatchAddDto);
        //批量插入工序记录
        if (CollUtil.isNotEmpty(dispatchProcessAddDtos)) {
            dispatchProcessBiz.batchAdd(dispatchProcessAddDtos);
        }
        // 更新状态
        updateExistStatus(analysisDispatchAddDto);
    }


    /**
     * 更新状态
     *
     * @param addDto 添加数据
     */
    private void updateExistStatus(ModelAnalysisDispatchAddDto addDto) {
        List<ModelAnalysisDispatch> dispatchList = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto
                .builder().modelId(addDto.getModelId()).build());
        int size = CollUtil.isEmpty(dispatchList) ? 0 :
                (int) dispatchList.stream().map(ModelAnalysisDispatch::getArticleNo).distinct().count();
        analysisService.modifyAnalysisFlag(ModelAnalysisModifyDto.builder()
                .modelId(addDto.getModelId()).allocationNum(size).statusFlag(BooleanEnum.YES.getIntCode()).build());
    }

    /**
     * 查询派工记录
     * @param queryDto 查询dto
     * @return
     */
    @Override
    public PageInfo<ModelAnalysisDispatchViewDto> queryDispatchPage(ModelAnalysisDispatchQueryDto queryDto) {

        //查询派工记录
        PageInfo<ModelAnalysisDispatchViewDto> pageInfo = dispatchBiz.queryModelAnalysisDispatchPage(queryDto);
        if (pageInfo == null){
            return null;
        }
        List<ModelAnalysisDispatchViewDto> list = pageInfo.getList();

        //查询工序版本
        Map<String, String> produceArticleNoMap = getProduceArticleNoMap(list);

        //查询工序分析
        List<String> analysisIdList = list.stream().map(ModelAnalysisDispatchViewDto::getAnalysisId).filter(Objects::nonNull).distinct().toList();
        Map<String, String> analySisSuitMap = getAnalySisSuitMap(analysisIdList);

        //派工状态更新
        list.forEach(f ->{
            f.setDispatchCode(ScanCodeType.AD.getCode() + f.getId());
            //派工状态名称
            f.setStatusName(DispatchStatus.getNameByCode(f.getStatus()));

            //派工列表按钮
            //1-工序派工
            //2-工序派工、确认完成
            //3-返回派工
            if (f.getStatus().equals(DispatchStatus.UNASSIGNED.getCode())){
                f.setBtnsStatus(1);
            }else if (f.getStatus().equals(DispatchStatus.ASSIGNED.getCode())){
                f.setBtnsStatus(2);
            }else if (f.getStatus().equals(DispatchStatus.FINISH.getCode())){
                f.setBtnsStatus(3);
            }
            if (analySisSuitMap.containsKey(f.getAnalysisId())){
                f.setModelCode(f.getModelCode()+"/"+analySisSuitMap.get(f.getAnalysisId()));
            }
            f.setProduceArticleNo(produceArticleNoMap.get(f.getAnalysisId() + "," + f.getVersionNumber()));

        });

        return pageInfo;
    }

    /**
     * 查询工序分析的套装标识
     * @param analysisIdList 工序分析主键集合
     * @return 套装标识键值对
     */
    private Map<String, String> getAnalySisSuitMap(List<String> analysisIdList) {
        Map<String, String> analysisSuitMap = new HashMap<>();
        if (CollUtil.isEmpty(analysisIdList)){
            return new HashMap<>();
        }
        List<ModelAnalysis> modelAnalyses = analysisBiz.queryList(ModelAnalysisQueryDto.builder().idList(analysisIdList).build());
        if (CollUtil.isNotEmpty(modelAnalyses)){
            analysisSuitMap = modelAnalyses.stream().filter(s -> StrUtil.isNotBlank(s.getSuit()))
                    .collect(Collectors.toMap(ModelAnalysis::getId, ModelAnalysis::getSuit));
        }
        return analysisSuitMap;
    }

    private Map<String, String> getProduceArticleNoMap(List<ModelAnalysisDispatchViewDto> list) {
        List<String> analysisIdList = list.stream().map(ModelAnalysisDispatchViewDto::getAnalysisId).filter(Objects::nonNull).distinct().toList();
        if (CollUtil.isEmpty(analysisIdList)){
            return new HashMap<>();
        }
        Map<String, String> produceArticleNoMap;
        List<ModelAnalysisVersion> modelAnalysisVersions = modelAnalysisVersionBiz.queryList(ModelAnalysisVersionQueryDto.builder().analysisIdList(analysisIdList).build());
        if (CollUtil.isNotEmpty(modelAnalysisVersions)){
            produceArticleNoMap = modelAnalysisVersions.stream()
                    .collect(Collectors.toMap(m -> m.getAnalysisId() + "," + m.getVersionNumber(), ModelAnalysisVersion::getProduceArticleNo,(k1,k2)->k2));
        }else {
            produceArticleNoMap = new HashMap<>();
        }
        return produceArticleNoMap;
    }

    /**
     * 查询派工明细(查询工序)
     * @param id 派工id
     * @return
     */
    @Override
    public ModelAnalysisDispatchViewDto queryDetailById(String id) {
        ModelAnalysisDispatch modelAnalysisDispatch = dispatchBiz.queryById(id);
        if (modelAnalysisDispatch == null){
            return null;
        }
        //查询转换
        ModelAnalysisDispatchViewDto viewDto = ModelAnalysisDispatchMapper.INSTANCE.entity2ViewDto(modelAnalysisDispatch);

        //查询工序
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto.builder().dispatchId(id).build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);
        if (CollUtil.isNotEmpty(dispatchProcesses)){
            List<ModelAnalysisDispatchProcessViewDto> processViewDtos = ModelAnalysisDispatchProcessMapper.INSTANCE.entityList2ViewDtoList(dispatchProcesses);
            processViewDtos.forEach(f-> {
                f.setDispatchProcessCode(ScanCodeType.DP.getCode() + f.getId());
            });
            viewDto.setProcessList(processViewDtos);
        }

        return viewDto;
    }

    /**
     * 确认派工
     * @param modifyDto 修改dto
     */
    @Override
    public void confirmDispatch(ModelAnalysisDispatchModifyDto modifyDto) {
        //查询主数据
        ModelAnalysisDispatch modelAnalysisDispatch = dispatchBiz.queryById(modifyDto.getId());
        if (modelAnalysisDispatch == null || !modelAnalysisDispatch.getStatus().equals(DispatchStatus.ASSIGNED.getCode())){
            throw new ServiceException("已派工才可确认");
        }

        dispatchBiz.update(ModelAnalysisDispatchModifyDto.builder().id(modifyDto.getId()).status(DispatchStatus.FINISH.getCode()).build());
    }

    /**
     * 退回派工
     * @param modifyDto 退回dto
     */
    @Override
    public void revertDispatch(ModelAnalysisDispatchModifyDto modifyDto) {
        //查询主数据
        ModelAnalysisDispatch modelAnalysisDispatch = dispatchBiz.queryById(modifyDto.getId());
        if (modelAnalysisDispatch == null || !modelAnalysisDispatch.getStatus().equals(DispatchStatus.FINISH.getCode())){
            throw new ServiceException("已完成才可回退");
        }
        dispatchBiz.update(ModelAnalysisDispatchModifyDto.builder().id(modifyDto.getId()).status(DispatchStatus.ASSIGNED.getCode()).build());
    }

    /**
     * 车缝派工派工主数据列表-查询自己的派工数据
     * @param queryDto 查询dto
     * @return
     */
    @Override
    public PageInfo<ModelAnalysisDispatchGetVo> sewingReportRecordPage(ModelAnalysisDispatchQueryDto queryDto) {

        //查询自己所在的班组
        AccountUserViewDto userViewDto = accountUserClient.getUserById(LoginHelper.getUserId());
        queryDto.setDeptId(userViewDto.getDeptId());
        PageInfo<ModelAnalysisDispatchViewDto> pageInfo = dispatchBiz.queryModelAnalysisDispatchPage(queryDto);
        if (pageInfo == null){
            return null;
        }

        //查询指派工序
        List<String> dispatchIdList = pageInfo.getList().stream().map(ModelAnalysisDispatchViewDto::getId).toList();
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().userId(LoginHelper.getUserId()).dispatchIdList(dispatchIdList).build());
        if (CollUtil.isEmpty(processPersonList)){
            return null;
        }
        Map<String, Long> dispatchProcessNumMap = processPersonList.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPerson::getDispatchId, Collectors.counting()));

        //报工数量
        Map<String, Integer> reportRecordNumMap = getReportRecordNumMap(processPersonList, dispatchIdList);

        //转换
        List<ModelAnalysisDispatchGetVo> modelAnalysisDispatchGetVos = ModelAnalysisDispatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

        //查询工序分析套装标识键值对
        Map<String, String> analySisSuitMap = getAnalySisSuitMap(modelAnalysisDispatchGetVos.stream().map(ModelAnalysisDispatchGetVo::getAnalysisId).distinct().toList());

        for (ModelAnalysisDispatchGetVo getVo : modelAnalysisDispatchGetVos) {
            //已报数量
            getVo.setAllReportRecordNum(reportRecordNumMap.get(getVo.getId()));
            //指派工序数
            getVo.setDispatchProcessNum(dispatchProcessNumMap.get(getVo.getId()));

            if (analySisSuitMap.containsKey(getVo.getAnalysisId())){
                getVo.setModelCode(getVo.getModelCode()+"/"+analySisSuitMap.get(getVo.getAnalysisId()));
            }
        }

        //返回转换
        PageInfo<ModelAnalysisDispatchGetVo> pageInfoVo = new PageInfo<>();
        BeanUtil.copyProperties(pageInfo, pageInfoVo);
        pageInfoVo.setList(modelAnalysisDispatchGetVos);
        return pageInfoVo;
    }

    private Map<String, Integer> getReportRecordNumMap(List<ModelAnalysisDispatchProcessPerson> processPersonList, List<String> dispatchIdList) {
        List<String> pispatchProcessIdList = processPersonList.stream().map(ModelAnalysisDispatchProcessPerson::getDispatchProcessId).distinct().toList();
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().idList(pispatchProcessIdList).build());
        List<String> processIdList = dispatchProcesses.stream().map(ModelAnalysisDispatchProcess::getProcessId).distinct().toList();
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder().userId(LoginHelper.getUserId()).instructFormIdList(dispatchIdList).processLibIdList(processIdList).build();
        List<ReportRecord> reportRecords = reportRecordBiz.queryList(recordQueryDto);
        Map<String, Integer> reportRecordNumMap;
        if (CollUtil.isNotEmpty(reportRecords)){
            reportRecordNumMap = reportRecords.stream().collect(Collectors.groupingBy(ReportRecord::getInstructFormId, Collectors.summingInt(ReportRecord::getReportCount)));
        }else {
            reportRecordNumMap = new HashMap<>();
        }
        return reportRecordNumMap;
    }

    /**
     * 查询派工报工工序数据
     * @param vo
     * @return
     */
    @Override
    public DispatchBaoGongGetVo queryDispatchProcessList(ModelAnalysisDispatchProcessQueryVo vo) {

        if (StrUtil.isBlank(vo.getDispatchId()) && StrUtil.isBlank(vo.getDispatchProcessId())){
            throw new ServiceException("派工主表或者派工工序必填:dispatchId、dispatchProcessId");
        }
        //查询派工数据

        //查询派工工序数据
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto.builder().build();
        processQueryDto.setDispatchId(vo.getDispatchId());
        processQueryDto.setId(vo.getDispatchProcessId());
        ModelAnalysisDispatchProcess analysisDispatchProcess = dispatchProcessBiz.queryByModel(processQueryDto);
        if (Objects.isNull(analysisDispatchProcess)){
            throw new ServiceException("查询不到派工数据");
        }

        //查询派工主表
        ModelAnalysisDispatch analysisDispatch = dispatchBiz.queryById(analysisDispatchProcess.getDispatchId());
        //派工主表数据
        DispatchBaoGongGetVo baoGongGetVo = new DispatchBaoGongGetVo();
        baoGongGetVo.setModelId(analysisDispatch.getModelId());
        baoGongGetVo.setModelCode(analysisDispatch.getModelCode());
        baoGongGetVo.setDispatchId(analysisDispatch.getId());
        baoGongGetVo.setArticleNo(analysisDispatch.getArticleNo());
        baoGongGetVo.setColor(analysisDispatch.getColor());
        baoGongGetVo.setStyleClassifyName(analysisDispatch.getStyleClassifyName());
        baoGongGetVo.setDeptName(analysisDispatch.getDeptName());
        baoGongGetVo.setDeptId(analysisDispatch.getDeptId());


        //查询匹配对呀分配员工的工序数据
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto
                .builder()
                .dispatchId(analysisDispatchProcess.getDispatchId())
                .dispatchProcessId(vo.getDispatchProcessId())
                .userId(LoginHelper.getUserId())
                .build());
        if (CollUtil.isNotEmpty(processPersonList)){
            List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder()
                    .idList(processPersonList.stream().map(ModelAnalysisDispatchProcessPerson::getDispatchProcessId).toList())
                    .build());
            //组装数据
            ArrayList<DispatchBaoGongGetVo.ProcessInfo> processInfos = new ArrayList<>();
            dispatchProcesses.forEach(dispatchProcess -> {
                DispatchBaoGongGetVo.ProcessInfo processInfo = new DispatchBaoGongGetVo.ProcessInfo();
                processInfos.add(processInfo);
                processInfo.setSorNum(dispatchProcess.getSortNum());
                processInfo.setProcessLibId(dispatchProcess.getProcessId());
                processInfo.setProcessLibCode(dispatchProcess.getProcessCode());
                processInfo.setProcessLibName(dispatchProcess.getProcessName());
                processInfo.setComponent(dispatchProcess.getComponent());
                processInfo.setComponentName(dispatchProcess.getComponentName());
                processInfo.setProcessLibName(dispatchProcess.getProcessName());

            });
            baoGongGetVo.setProcessInfoList(processInfos);
        }


        return baoGongGetVo;
    }

    /**
     * 初始化更新派工数据
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean initUpdateDispatch(ModelAnalysisDispatchModifyDto modifyDto) {
        //主键校验
        if (StrUtil.isBlank(modifyDto.getId())){
            throw new ServiceException("主键不能为空");
        }
        //派工主数据校验
        //获取工序分析主键、获取版本号
        ModelAnalysisDispatch modelAnalysisDispatch = dispatchBiz.queryById(modifyDto.getId());
        if (Objects.isNull(modelAnalysisDispatch)){
            throw new ServiceException("查询不到派工主数据");
        }

        //获取工序最新数据
        List<ModelAnalysisProcess> analysisProcesses = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .analysisId(modelAnalysisDispatch.getAnalysisId())
                .versionNumber(modelAnalysisDispatch.getVersionNumber())
                .workshopNo(modelAnalysisDispatch.getWorkshopCode())
                .build());

        //查询工序分析数据
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().dispatchId(modelAnalysisDispatch.getId()).build());
        if (CollUtil.isEmpty(analysisProcesses)){
            //工序编排工序全部被删除，暂定所有派工工序
            List<ModelAnalysisDispatchProcess> analysisDispatchProcesses = dispatchProcesses.stream().map(m -> ModelAnalysisDispatchProcess.builder().id(m.getId()).disableFlag(Boolean.TRUE).build()).toList();
            return dispatchProcessBiz.updateBatchById(analysisDispatchProcesses);
        }

        //派工工序解析
        Map<String, ModelAnalysisDispatchProcess> dispatchProcessMap = dispatchProcesses.stream().collect(Collectors.toMap(ModelAnalysisDispatchProcess::getProcessId, Function.identity()));
        //新增工序
        List<ModelAnalysisDispatchProcessAddDto> dispatchProcessAddDtos = new ArrayList<>();

        for (ModelAnalysisProcess analysisProcess : analysisProcesses) {

            ModelAnalysisDispatchProcess modelAnalysisDispatchProcess = dispatchProcessMap.get(analysisProcess.getProcessId());
            if (Objects.isNull(modelAnalysisDispatchProcess)){
                //新增派工工序
                ModelAnalysisDispatchProcessAddDto tmpAdd = new ModelAnalysisDispatchProcessAddDto();
                tmpAdd.setDispatchId(modelAnalysisDispatch.getId());
                tmpAdd.setModelId(modelAnalysisDispatch.getModelId());
                tmpAdd.setModelCode(modelAnalysisDispatch.getModelCode());
                tmpAdd.setArticleNo(modelAnalysisDispatch.getArticleNo());
                tmpAdd.setWorkshopName(modelAnalysisDispatch.getWorkshopName());
                tmpAdd.setWorkshopCode(modelAnalysisDispatch.getWorkshopCode());
                tmpAdd.setWorkshopId(modelAnalysisDispatch.getWorkshopId());
                tmpAdd.setWorkshopName(modelAnalysisDispatch.getWorkshopName());
                tmpAdd.setProcessId(analysisProcess.getProcessId());
                tmpAdd.setProcessCode(analysisProcess.getProcessCode());
                tmpAdd.setProcessName(analysisProcess.getProcessName());
                tmpAdd.setSortNum(analysisProcess.getSortNumber() == null ? 0 : analysisProcess.getSortNumber());
                tmpAdd.setComponent(analysisProcess.getComponent());
                tmpAdd.setComponentName(analysisProcess.getComponentName());
                //线外类型
                if (modelAnalysisDispatch.getDispatchType()) {
                    //车缝线内
                    tmpAdd.setLineType(LineType.IN_LINE.getByteCode());
                } else {
                    //配套线外
                    tmpAdd.setLineType(LineType.OUT_LINE.getByteCode());
                }
                //派工新增数
                dispatchProcessAddDtos.add(tmpAdd);
            }else if (analysisProcess.getDisableFlag().equals(0)){
                //禁用的也需要处理,这里只处理不禁用的
                //不处理删除
                dispatchProcessMap.remove(modelAnalysisDispatchProcess.getProcessId());
            }
        }


        Boolean returnFlag = true;
        if (CollUtil.isNotEmpty(dispatchProcessMap)){
            List<ModelAnalysisDispatchProcess> analysisDispatchProcesses = dispatchProcessMap.values().stream().map(m -> ModelAnalysisDispatchProcess.builder().id(m.getId()).disableFlag(Boolean.TRUE).build()).toList();
            returnFlag = dispatchProcessBiz.updateBatchById(analysisDispatchProcesses);
        }
        if (CollUtil.isNotEmpty(dispatchProcessAddDtos)) {
            returnFlag = dispatchProcessBiz.batchAdd(dispatchProcessAddDtos);
        }

        return returnFlag;
    }

    /**
     * 配套同步派工-查询当前货号工序下的配套工段(同安)
     *
     * @param queryDto 查询参数
     * @return
     */
    @Override
    public List<JSONObject> queryDataWorkshopList(ModelAnalysisDispatchQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getAnalysisId()) || queryDto.getVersionNumber() == null
                || StrUtil.isBlank(queryDto.getModelId())) {
            throw new ServiceException("参数不能为空:analysisId、versionNumber、modelId");
        }

        // 查询工序分析对应版本的工序信息
        List<ModelAnalysisProcess> modelAnalysisProcesses = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .analysisId(queryDto.getAnalysisId())
                .versionNumber(queryDto.getVersionNumber())
                .modelId(queryDto.getModelId())
                .build());
        if (CollUtil.isEmpty(modelAnalysisProcesses)){
            throw new ServiceException("查询不到工序信息");
        }

        // 查询配套下的工段信息
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().workshopPhase(WorkshopPhaseEnum.CUSTOM.getCode()).build());
        if (CollUtil.isEmpty(workshopViewDtos)){
            throw new ServiceException("工段管理未维护配套工段");
        }
        List<String> workShopNameList = workshopViewDtos.stream().map(DataWorkshopViewDto::getName).distinct().toList();
        List<String> processWorkShopNameList = modelAnalysisProcesses.stream()
                .filter(modelAnalysisProcess -> workShopNameList.contains(modelAnalysisProcess.getWorkshopName()))
                .map(ModelAnalysisProcess::getWorkshopName).distinct().toList();
        if (CollUtil.isEmpty(processWorkShopNameList)){
            throw new ServiceException("暂无配套工段工序，请维护后再进行操作!");
        }

        // 查询当前版本下已经同步配套派工的数据
        List<ModelAnalysisDispatch> dispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder()
                .modelId(queryDto.getModelId())
                .analysisId(queryDto.getAnalysisId())
                .versionNumber(queryDto.getVersionNumber())
                .dispatchType(Boolean.FALSE).build());
        List<String> isSyncWorkshopNameList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dispatches)) {
            isSyncWorkshopNameList = dispatches.stream().map(ModelAnalysisDispatch::getWorkshopName).distinct().toList();
        }

        List<JSONObject> result = new ArrayList<>();
        for (String workshopName : processWorkShopNameList) {
            JSONObject object = new JSONObject();
            // 工段名称
            object.put("workshopName", workshopName);
            // 配套同步标志
            object.put("synchronizeFlag", isSyncWorkshopNameList.contains(workshopName) ? "已同步" : "未同步");
            result.add(object);
        }

        return result;
    }

    /**
     * 工序编排-按工段同步配套派工(新)(同安)
     * @param dispatchAddDto 添加dto
     */
    @Override
    public void initPtDispatchNew(ModelAnalysisDispatchAddDto dispatchAddDto) {

        if (CollUtil.isEmpty(dispatchAddDto.getWorkshopNameList())){
            throw new ServiceException("请选择要同步的工段");
        }
        if (dispatchAddDto.getVersionNumber() == null){
            throw new CheckedException("获取不到对应的分析版本信息:versionNumber");
        }
        //获取款式信息
        Model model = modelBiz.queryById(dispatchAddDto.getModelId());
        if (model == null) {
            throw new CheckedException("获取不到对应的款式信息:modelId");
        }
        List<ModelAnalysisVersion> modelAnalysisVersions = modelAnalysisVersionBiz.queryList(ModelAnalysisVersionQueryDto.builder()
                .analysisId(dispatchAddDto.getAnalysisId())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .build());
        if (CollUtil.isEmpty(modelAnalysisVersions)){
            throw new CheckedException("获取不到对应的分析版本信息");
        }
        //获取部门信息
        if (StrUtil.isNotBlank(dispatchAddDto.getDeptId())){
            AccountDeptViewDto deptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(dispatchAddDto.getDeptId()).build());
            if (deptViewDto == null) {
                throw new CheckedException("获取不到对应的部门信息");
            }
            dispatchAddDto.setDeptName(deptViewDto.getName());
        }

        List<ModelAnalysisProcess> modelAnalysisProcesses = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .analysisId(dispatchAddDto.getAnalysisId())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .modelId(dispatchAddDto.getModelId())
                .workshopNameList(dispatchAddDto.getWorkshopNameList())
                .build());
        if (CollUtil.isEmpty(modelAnalysisProcesses)){
            throw new ServiceException("获取不到工序信息");
        }

        //获取工序信息(判断车缝是线内|线外)
        Integer footAgeSortNumber = modelAnalysisProcesses.stream().filter(i -> DefaultProcess.FOOTAGE.getCode().equals(i.getProcessCode()))
                .map(ModelAnalysisProcess::getSortNumber).findFirst().orElse(null);

        // 获取配套派工下工序明细数据
        Map<String, List<ModelAnalysisDispatchProcess>> workShopNameDispatchProcessMap = getworkShopNameDispatchProcessMap(dispatchAddDto);

        //处理新增、修改、保存派工信息
        modelAnalysisVersions.forEach(modelAnalysisVersion -> {
            //按照工段继续分组
            Map<String, List<ModelAnalysisProcess>> workshopNameGroup = modelAnalysisProcesses.stream()
                    .collect(Collectors.groupingBy(ModelAnalysisProcess::getWorkshopName));
            workshopNameGroup.forEach((workshopName, tmpProcessList) -> {
                if (workShopNameDispatchProcessMap.containsKey(workshopName)) {
                    // 修改逻辑 只修改派工工序明细表 主表不动
                    updateAndAddDispatchProcess(modelAnalysisVersion, workshopName, tmpProcessList, workShopNameDispatchProcessMap, model);
                } else {
                    //处理新增派工数据
                    handleAddDispatch(dispatchAddDto, model, tmpProcessList, footAgeSortNumber, modelAnalysisVersion);
                }
            });
        });
    }

    /**
     * 获取配套派工下工序明细数据
     * @param dispatchAddDto
     * @return
     */
    private Map<String, List<ModelAnalysisDispatchProcess>> getworkShopNameDispatchProcessMap(ModelAnalysisDispatchAddDto dispatchAddDto) {
        // 查询配套派工主表
        List<ModelAnalysisDispatch> dispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().modelId(dispatchAddDto.getModelId())
                .analysisId(dispatchAddDto.getAnalysisId())
                .versionNumber(dispatchAddDto.getVersionNumber())
                .dispatchType(dispatchAddDto.getDispatchType()).build());

        Map<String, List<ModelAnalysisDispatchProcess>> workShopNameDispatchProcessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatches)) {
            // 获取配套派工工序明细数据 并根据工段分组
            List<ModelAnalysisDispatchProcess> modelAnalysisDispatchProcesses = dispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder()
                    .dispatchIdList(dispatches.stream().map(ModelAnalysisDispatch::getId).distinct().toList()).build());
            if (CollUtil.isNotEmpty(modelAnalysisDispatchProcesses)){
                workShopNameDispatchProcessMap = modelAnalysisDispatchProcesses.stream()
                        .collect(Collectors.groupingBy(ModelAnalysisDispatchProcess::getWorkshopName));
            }
        }
        return workShopNameDispatchProcessMap;
    }


    /**
     *  修改或新增配套派工明细工序数据  (同步配套派工)
     */
    private void updateAndAddDispatchProcess(ModelAnalysisVersion modelAnalysisVersion, String workshopName, List<ModelAnalysisProcess> tmpProcessList,
                                             Map<String, List<ModelAnalysisDispatchProcess>> finalWorkShopNameDispatchProcessMap, Model model) {

        // 工段下已经存在配套派工工序数据 并按照工序code分组
        List<ModelAnalysisDispatchProcess> modelAnalysisDispatchProcesses = finalWorkShopNameDispatchProcessMap.get(workshopName);
        Map<String, ModelAnalysisDispatchProcess> modelAnalysisDispatchProcessMap = modelAnalysisDispatchProcesses.stream()
                .collect(Collectors.toMap(ModelAnalysisDispatchProcess::getProcessCode, Function.identity()));

        // 提交过来的工序数据
        List<ModelAnalysisDispatchProcessAddDto> dispatchProcessAddDtos = new ArrayList<>();
        List<ModelAnalysisDispatchProcess> dispatchProcessUpdateDtos = new ArrayList<>();
        for (ModelAnalysisProcess process : tmpProcessList) {
            // 存在当前提交工序则更新
            if (modelAnalysisDispatchProcessMap.containsKey(process.getProcessCode())) {
                ModelAnalysisDispatchProcess tmpAdd = modelAnalysisDispatchProcessMap.get(process.getProcessCode());
                tmpAdd.setWorkshopName(process.getWorkshopName());
                tmpAdd.setWorkshopCode(process.getWorkshopNo());
                tmpAdd.setWorkshopId(process.getWorkshop());
                tmpAdd.setWorkshopName(process.getWorkshopName());
                tmpAdd.setProcessId(process.getProcessId());
                tmpAdd.setProcessCode(process.getProcessCode());
                tmpAdd.setProcessName(process.getProcessName());
                tmpAdd.setSortNum((byte) (process.getSortNumber() == null ? 0 : process.getSortNumber()));
                dispatchProcessUpdateDtos.add(tmpAdd);
            } else {
                // 新增
                ModelAnalysisDispatchProcessAddDto tmpAdd = new ModelAnalysisDispatchProcessAddDto();
                tmpAdd.setDispatchId(modelAnalysisDispatchProcesses.get(0).getDispatchId());
                tmpAdd.setModelId(model.getId());
                tmpAdd.setModelCode(model.getModelCode());
                tmpAdd.setArticleNo(modelAnalysisVersion.getArticleNo());
                tmpAdd.setWorkshopName(process.getWorkshopName());
                tmpAdd.setWorkshopCode(process.getWorkshopNo());
                tmpAdd.setWorkshopId(process.getWorkshop());
                tmpAdd.setWorkshopName(process.getWorkshopName());
                tmpAdd.setProcessId(process.getProcessId());
                tmpAdd.setProcessCode(process.getProcessCode());
                tmpAdd.setProcessName(process.getProcessName());
                tmpAdd.setSortNum(process.getSortNumber() == null ? 0 : process.getSortNumber());
                tmpAdd.setLineType(LineType.OUT_LINE.getByteCode());
                tmpAdd.setComponent(process.getComponent());
                tmpAdd.setComponentName(process.getComponentName());
                dispatchProcessAddDtos.add(tmpAdd);
            }
        }

        if (CollUtil.isNotEmpty(dispatchProcessAddDtos)) {
            dispatchProcessBiz.batchAdd(dispatchProcessAddDtos);
        }
        if (CollUtil.isNotEmpty(dispatchProcessUpdateDtos)) {
            dispatchProcessBiz.updateBatchById(dispatchProcessUpdateDtos);
        }
    }

}
