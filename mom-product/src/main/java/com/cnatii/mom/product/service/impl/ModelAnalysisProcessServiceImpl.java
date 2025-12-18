package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.client.RankProcessFlowClient;
import com.cnatii.mom.common.hanger.client.RankStationProcessClient;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.AnalysisProcessDraftsMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.service.ModelWorkSchemeService;
import com.cnatii.mom.product.service.ModelWorkshopAllocationService;
import com.cnatii.mom.product.vo.input.EasyPoiModelAnalysisExistProcess;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessByWorkshopPostVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessWagesExportVo;
import com.cnatii.mom.product.vo.output.ModelVersionProcessWagesExportVo;
import com.cnatii.mom.product.vo.output.ModelWorkSchemeGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessMatchRatioVo;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeAppQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式工序法分析工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
@Slf4j
public class ModelAnalysisProcessServiceImpl implements ModelAnalysisProcessService {


    private final ModelAnalysisProcessBiz biz;

    private final ModelAnalysisBiz analysisBiz;

    private final ModelAnalysisComponentBiz modelAnalysisComponentBiz;

    @Resource
    private ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;

    @Resource
    private DataProcessLibClient dataProcessLibClient;

    @Resource
    private DataProcessLibInfoDataClient dataProcessLibInfoDataClient;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private DataComponentClient dataComponentClient;

    private final CommonLogic commonLogic;

    private final WorkFileBiz workFileBiz;

    private final ModelBiz modelBiz;

    private final ModelColourGroupBiz colourGroupBiz;

    @Resource
    private ModelAnalysisArticleStatusBiz modelAnalysisArticleStatusBiz;

    @Resource
    private DataProcessLevelClient dataProcessLevelClient;

    @Resource
    private RankClient rankClient;

    @Resource
    private RankProcessFlowClient rankProcessFlowClient;

    @Resource
    private RankStationProcessClient rankStationProcessClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private AnalysisProcessDraftsBiz analysisProcessDraftsBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ModelWorkshopAllocationService modelWorkshopAllocationService;

    @Resource
    private ModelWorkSchemeService modelWorkSchemeService;

    @Resource
    private ModelTemplateBiz modelTemplateBiz;

    @Resource
    private ModelTemplateDetailBiz modelTemplateDetailBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelAnalysisVersionBiz versionBiz;

    @Resource
    private DataDeviceTypeClient dataDeviceTypeClient;

    @Resource
    private ModelAnalysisDispatchBiz modelAnalysisDispatchBiz;

    @Resource
    private ReportRecordCropBiz cropBiz;

    @Autowired
    public ModelAnalysisProcessServiceImpl(ModelAnalysisProcessBiz biz, ModelAnalysisBiz analysisBiz, ModelAnalysisComponentBiz modelAnalysisComponentBiz, ModelColourGroupBiz colourGroupBiz,
                                           CommonLogic commonLogic, WorkFileBiz workFileBiz, ModelBiz modelBiz) {
        this.biz = biz;
        this.analysisBiz = analysisBiz;
        this.modelAnalysisComponentBiz = modelAnalysisComponentBiz;
        this.commonLogic = commonLogic;
        this.workFileBiz = workFileBiz;
        this.modelBiz = modelBiz;
        this.colourGroupBiz = colourGroupBiz;
    }

    /**
     * 添加工序
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean addProcess(ModelAnalysisProcessAddDto addDto) {
        //1.拿主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(addDto.getAnalysisId());
        if (modelAnalysis == null) {
            throw new ServiceException("数据有误，找不到当前款式工序分析的数据");
        }

        int startNumber = 1;
        int costSortNumber = 1;
        List<ModelAnalysisProcess> analysisProcessList = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId()).articleNo(addDto.getArticleNo()).versionNumber(addDto.getVersionNumber()).build());
        if (CollUtil.isNotEmpty(analysisProcessList)) {
            startNumber = startNumber + analysisProcessList.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList().size();
            costSortNumber = costSortNumber + analysisProcessList.size();
        }

        //2. 查询需要关联的工序列表
        List<DataProcessLibViewDto> processList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().idList(addDto.getProcessIdList()).build());

        // 查询当前分析下的已存在工序
        List<ModelAnalysisProcess> modelAnalysisProcessList = biz.queryList(ModelAnalysisProcessQueryDto.builder().analysisId(addDto.getAnalysisId()).articleNo(addDto.getArticleNo()).versionNumber(addDto.getVersionNumber()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcessList)) {
            List<String> existProcessList = modelAnalysisProcessList.stream().map(ModelAnalysisProcess::getProcessCode).toList();
            List<DataProcessLibViewDto> newProcessList = processList.stream().filter(item -> existProcessList.contains(item.getProcessCode())).toList();
            if (CollUtil.isNotEmpty(newProcessList)) {
                throw new ServiceException("工序:" + newProcessList.stream().map(DataProcessLibViewDto::getProcessName).collect(Collectors.joining(",")) + " 已存在，请查验");
            }
        }


        //获取当前款式信息，看是否设置过款宽放以及订单系数
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        List<ModelAnalysisProcessAddDto> addList = new ArrayList<>();
        List<WorkFileAddDto> workFileAddList = new ArrayList<>();
        String code = TenantEnum.TONGAN.getCode();
        String tenantId = LoginHelper.getTenantId();
        if (CollUtil.isNotEmpty(processList)) {
            for (DataProcessLibViewDto processLibVo : processList) {
                ModelAnalysisProcessAddDto processVo = getProcessVo(processLibVo, modelAnalysis, addDto, model);
                workFileAddList.addAll(setFile(processLibVo.getImageList(), processVo.getId(), processLibVo.getVideoList()));

                processVo.setCostSortNumber(costSortNumber);
                costSortNumber++;
                if (DefaultWorkShop.DG.getName().equals(processLibVo.getWorkshopName())) {
                    processVo.setSortNumber(startNumber);
                    startNumber++;
                }
                if (code.equals(tenantId)) {
                    // 不用自动生成序号 页面进行编辑
//                    processVo.setSortNumber(processVo.getCostSortNumber());
                    processVo.setSortNumber(null);
                }
                addList.add(processVo);
            }
        }
        //工序分析在第一次增加工序，更新状态为创建中
        updateCopyAnalysisStatus(modelAnalysis);
        if (CollUtil.isNotEmpty(addList)) {
            biz.batchAdd(addList);
        }
        if (CollUtil.isNotEmpty(workFileAddList)) {
            workFileBiz.batchAdd(workFileAddList);
        }
        return true;
    }

    /**
     * 款式工序分页查询   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisProcessViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisProcessViewDto> queryPage(ModelAnalysisProcessQueryDto queryDto) {

        PageInfo<ModelAnalysisProcessViewDto> pageInfo = biz.queryModelAnalysisProcessPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList(), queryDto);
        return pageInfo;
    }


    /**
     * 修改工序   实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateProcess(ModelAnalysisProcessModifyDto modifyDto) {
        ModelAnalysisProcess process = biz.queryById(modifyDto.getId());
        // 添加空值检查
        Integer analysisTime = modifyDto.getAnalysisTime();

        if (analysisTime != null) {
            modifyDto.setStandTime(commonLogic.computeStandTime(new BigDecimal(analysisTime), modifyDto.getAbnormalTime(),
                    process.getTimeAllowance(), modifyDto.getDifficultyLevel()));
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(new BigDecimal(analysisTime), modifyDto.getAbnormalTime(),
                    process.getTimeAllowance(), modifyDto.getDifficultyLevel());
            modifyDto.setWages(commonLogic.computeWage(process.getSecondStandPrice(),
                    standTimeHasFloat, process.getOrderCoefficient(),
                    modifyDto.getAbnormalPrice()));
            modifyDto.setMeasurePrice(commonLogic.computeMeasurePrice(modifyDto.getWages(), modifyDto.getMeasureTime()));
        } else {
            // 先兼容，同安无该字段传值，如果 analysisTime 为空，使用默认值 0
            modifyDto.setStandTime(commonLogic.computeStandTime(BigDecimal.ZERO, modifyDto.getAbnormalTime(),
                    process.getTimeAllowance(), modifyDto.getDifficultyLevel()));
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(BigDecimal.ZERO, modifyDto.getAbnormalTime(),
                    process.getTimeAllowance(), modifyDto.getDifficultyLevel());
            modifyDto.setWages(commonLogic.computeWage(process.getSecondStandPrice(),
                    standTimeHasFloat, process.getOrderCoefficient(),
                    modifyDto.getAbnormalPrice()));
            modifyDto.setMeasurePrice(commonLogic.computeMeasurePrice(modifyDto.getWages(), modifyDto.getMeasureTime()));
        }

        //如果工段发生改变，冗余字段也要跟着变化
        if (StrUtil.isNotBlank(modifyDto.getWorkshop()) && !modifyDto.getWorkshop().equals(process.getWorkshop())) {
            DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryById(modifyDto.getWorkshop());
            if (dataWorkshopViewDto != null) {
                modifyDto.setWorkshopName(dataWorkshopViewDto.getName());
                modifyDto.setWorkshopNo(dataWorkshopViewDto.getCode());
            }
        }
        return biz.update(modifyDto);
    }


    /**
     * 修改工序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean taUpdate(ModelAnalysisProcessModifyDto modifyDto) {
        ModelAnalysisProcess process = biz.queryById(modifyDto.getId());
        if (process == null) {
            throw new ServiceException("工序不存在");
        }

        // 加入工序代码修改了就覆盖
        if (!Objects.equals(modifyDto.getProcessCode(), process.getProcessCode())) {
            ModelAnalysisProcessAddDto tmpAdd = getModelAnalysisProcessAddDto(modifyDto, process);
            // 先删除本工序后添加更新的工序
            biz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>()
                    .eq(ModelAnalysisProcess::getId, process.getId()));
            return biz.add(tmpAdd);
        }

        // 工序等级修改
        if (StrUtil.isNotBlank(modifyDto.getProcessLevel()) && !modifyDto.getProcessLevel().equals(process.getProcessLevel())) {
            // 查询工序等级
            DataProcessLevelViewDto processLevelViewDto = dataProcessLevelClient.queryById(modifyDto.getProcessLevel());
            if (processLevelViewDto != null) {
                modifyDto.setProcessLevelName(processLevelViewDto.getName());
                modifyDto.setProcessLevel(processLevelViewDto.getId());
            }
        }

        // 机种
        if (StrUtil.isNotBlank(modifyDto.getMachineType()) && !modifyDto.getMachineType().equals(process.getMachineType())) {
            DataDeviceTypeViewDto deviceTypeViewDto = dataDeviceTypeClient.queryDeviceTypeByModel(DataDeviceTypeQueryDto.builder()
                    .id(modifyDto.getMachineType()).build());
            if (deviceTypeViewDto != null) {
                modifyDto.setMachineTypeName(deviceTypeViewDto.getTypeName());
                modifyDto.setMachineType(deviceTypeViewDto.getId());
            }
        }

        // 工段的修改
        if (StrUtil.isNotBlank(modifyDto.getWorkshop()) && !modifyDto.getWorkshop().equals(process.getWorkshop())) {
            DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryById(modifyDto.getWorkshop());
            if (dataWorkshopViewDto != null) {
                modifyDto.setWorkshopName(dataWorkshopViewDto.getName());
                modifyDto.setWorkshopNo(dataWorkshopViewDto.getCode());
            }
        }
        return biz.update(modifyDto);
    }

    /**
     *  工序修改
     *
     * @param modifyDto 修改dto
     * @param process 工序
     * @return {@link ModelAnalysisProcessAddDto }
     */
    private ModelAnalysisProcessAddDto getModelAnalysisProcessAddDto(ModelAnalysisProcessModifyDto modifyDto, ModelAnalysisProcess process) {
        // 查询标准工序库
        DataProcessLibViewDto processLibViewDto = dataProcessLibClient.queryModel(DataProcessLibQueryDto
                .builder().eqProcessCode(modifyDto.getProcessCode()).build());
        if (processLibViewDto == null) {
            throw new ServiceException("工序代码在标准工序库中不存在：" + modifyDto.getProcessCode());
        }
        // 校验当前版本是否已经存在改工序
        ModelAnalysisProcess analysisProcess = biz.queryByModel(ModelAnalysisProcessQueryDto.builder().analysisId(modifyDto.getAnalysisId())
                .eqProcessCode(modifyDto.getProcessCode()).versionNumber(process.getVersionNumber()).build());
        if (analysisProcess != null) {
            throw new ServiceException("当前版本已存在该工序：" + modifyDto.getProcessCode());
        }

        // 查询工序等级
        DataProcessLevelViewDto processLevelViewDto = dataProcessLevelClient.queryById(processLibViewDto.getProcessLevel());

        ModelAnalysisProcessAddDto tmpAdd = ModelAnalysisProcessMapper.INSTANCE.dataDto2ProductDto(processLibViewDto);
        tmpAdd.setId(IdUtil.getSnowflakeNextIdStr());
        tmpAdd.setModelId(process.getModelId());
        tmpAdd.setVersionNumber(process.getVersionNumber());
        tmpAdd.setAnalysisId(process.getAnalysisId());
        tmpAdd.setProcessId(processLibViewDto.getId());
        tmpAdd.setMachineTypeName(processLibViewDto.getMachineName());
        tmpAdd.setAnalysisTime(processLibViewDto.getAnalysisTime() == null ? 0 : processLibViewDto.getAnalysisTime());
        tmpAdd.setCategoryName(processLibViewDto.getCategoryName());
        tmpAdd.setCategoryCode(processLibViewDto.getCategoryCode());
        tmpAdd.setCostSortNumber(process.getCostSortNumber());
        tmpAdd.setSortNumber(process.getSortNumber());
        if (processLevelViewDto != null) {
            tmpAdd.setProcessLevelName(processLevelViewDto.getName());
        }

        List<WorkFileAddDto> workFileAddList = new ArrayList<>(setFile(processLibViewDto.getImageList(), tmpAdd.getId(), processLibViewDto.getVideoList()));
        if (CollUtil.isNotEmpty(workFileAddList)) {
            workFileBiz.batchAdd(workFileAddList);
        }
        return tmpAdd;
    }

    /**
     * 更新单个工序
     *
     * @param modifyDto 修改数据
     */
    public void updateSingleProcess(ModelAnalysisProcessModifyDto modifyDto) {
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder().articleNo(modifyDto.getArticleNo()).analysisId(modifyDto.getAnalysisId()).build());
        if (articleStatus == null) {
            throw new CheckedException("获取状态表数据失败，请查验");
        }
        biz.update(modifyDto);
    }

    /**
     * 批量更新工序
     *
     * @param processList 进程列表
     */
    @Override
    public void batchUpdateProcess(String analysisId, String articleNo, List<ModelAnalysisProcess> processList) {
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder()
                .eqAnalysisId(analysisId).eqArticleNo(articleNo).build());

        //批量更新工序
        if (CollUtil.isNotEmpty(processList)) {
            //更新数据
            biz.updateBatchById(processList);
            if (!Objects.isNull(articleStatus)) {
                //更新主表的更新人和更新时间
                modelAnalysisArticleStatusBiz.update(new LambdaUpdateWrapper<ModelAnalysisArticleStatus>()
                        .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                        .set(BaseEntity::getUpdateName, LoginHelper.getUsername())
                        .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                        .eq(ModelAnalysisArticleStatus::getId, articleStatus.getId()));
            }
        }
    }


    /**
     * 复制款式工序分析的工序
     *
     * @param modelAnalysisProcessAddDto 参数
     * @return {@link Boolean}
     */
    @Override
    public Boolean copyAnalysis(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto) {
        // 校验该阶段是否被冻结操作
        checkCopyParam(modelAnalysisProcessAddDto);
        String[] paramArray = modelAnalysisProcessAddDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String articleNo = paramArray[1];
        checkParam(modelAnalysisProcessAddDto, analysisId, articleNo);
        //获取当前款式工序分析主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(modelAnalysisProcessAddDto.getAnalysisId());
        //获取拷贝的工序
        List<ModelAnalysisProcess> copyProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).build());
        if (CollUtil.isEmpty(copyProcess)) {
            throw new CheckedException("复制的货号下没有工序");
        }
        //获取款式信息
        Model model = modelBiz.queryById(modelAnalysisProcessAddDto.getModelId());
        if (CollUtil.isNotEmpty(copyProcess)) {
            //拷贝工序列表的工序名称和代码去除前后空格
            copyProcess.forEach(i -> {
                i.setProcessName(StrUtil.trim(i.getProcessName()));
                i.setProcessCode(StrUtil.trim(i.getProcessCode()));
            });
            //获取当前的工序
            int startNumber = 1;
            int costSortNumber = 1;
            List<ModelAnalysisProcess> currentProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysisProcessAddDto.getAnalysisId()).articleNo(modelAnalysisProcessAddDto.getArticleNo()).build());
            List<String> currentProcessCodeList = null;
            if (CollUtil.isNotEmpty(currentProcess)) {
                //当前工序列表的工序名称和代码去除前后空格
                currentProcess.forEach(i -> {
                    i.setProcessName(StrUtil.trim(i.getProcessName()));
                    i.setProcessCode(StrUtil.trim(i.getProcessCode()));
                });
                currentProcessCodeList = currentProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
                startNumber = startNumber + currentProcess.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList().size();
                costSortNumber = costSortNumber + currentProcess.size();
            }
            //筛选拷贝工序中不在当前工序列表中的数据，如果列表为空，则无需拷贝
            if (CollUtil.isNotEmpty(currentProcessCodeList)) {
                List<String> finalCurrentProcessCodeList = currentProcessCodeList;
                copyProcess = copyProcess.stream().filter(i -> !finalCurrentProcessCodeList.contains(i.getProcessCode())).toList();
            }
            if (CollUtil.isEmpty(copyProcess)) {
                return true;
            }
            //获取图片和视频的键值对
            List<String> analysisProcessIdList = copyProcess.stream().map(ModelAnalysisProcess::getId).toList();
            Map<String, List<WorkFile>> fileMap = getFileMap(analysisProcessIdList);
            //图片和视频还有款式分析工序的维度信息进行更换，然后批量进行插入
            List<WorkFile> batchWorkFileAddList = new ArrayList<>();
            initCopyProcess(modelAnalysisProcessAddDto, copyProcess, fileMap, model, costSortNumber, startNumber, batchWorkFileAddList);
            if (CollUtil.isNotEmpty(batchWorkFileAddList)) {
                workFileBiz.saveBatch(batchWorkFileAddList);
            }
            //工序分析在第一次增加工序，更新状态为创建中
            updateCopyAnalysisStatus(modelAnalysis);

            return biz.saveBatch(copyProcess);
        }
        return true;
    }

    /**
     * 更新副本分析状态
     *
     * @param modelAnalysis 模型分析
     */
    private void updateCopyAnalysisStatus(ModelAnalysis modelAnalysis) {
        if (AnalysisStatus.MAINTENANCE.getCode().equals(modelAnalysis.getStatus()) &&
                AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())) {
            analysisBiz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                    .set(ModelAnalysis::getStatus, AnalysisStatus.CREATED.getCode())
                    .eq(ModelAnalysis::getId, modelAnalysis.getId()));
        }
    }

    /**
     * 初始化复制进程
     *
     * @param modelAnalysisProcessAddDto 模型分析过程添加dto
     * @param copyProcess                复制过程
     * @param fileMap                    文件映射
     * @param model                      模型
     * @param costSortNumber             成本排序编号
     * @param startNumber                起始编号
     * @param batchWorkFileAddList       批处理工作文件添加列表
     */
    private void initCopyProcess(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto, List<ModelAnalysisProcess> copyProcess, Map<String, List<WorkFile>> fileMap, Model model, int costSortNumber, int startNumber, List<WorkFile> batchWorkFileAddList) {
        for (ModelAnalysisProcess process : copyProcess) {
            List<WorkFile> tmpWorkFile = null;
            if (CollUtil.isNotEmpty(fileMap)) {
                tmpWorkFile = fileMap.get(process.getId());
            }

            process.setId(IdUtil.getSnowflakeNextIdStr());
            process.setAnalysisId(modelAnalysisProcessAddDto.getAnalysisId());
            process.setModelId(modelAnalysisProcessAddDto.getModelId());
            process.setArticleNo(modelAnalysisProcessAddDto.getArticleNo());
            process.setProcessStatus(AnalysisStatus.WAIT_EXAMINE.getCode());
            process.setDisableFlag(process.getDisableFlag() == null ? DisableFlag.ABLE.getCode() : process.getDisableFlag());
            if (model.getOrderCoefficient() != null && model.getTimeAllowance() != null) {
                process.setOrderCoefficient(model.getOrderCoefficient());
                process.setTimeAllowance(model.getTimeAllowance());
                process.setSecondStandPrice(model.getSecondStandPrice());
                process.setStandTime(commonLogic.computeStandTime(new BigDecimal(process.getAnalysisTime()), process.getAbnormalTime(),
                        process.getTimeAllowance(), process.getDifficultyLevel()));
                BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(new BigDecimal(process.getAnalysisTime()), process.getAbnormalTime(),
                        process.getTimeAllowance(), process.getDifficultyLevel());
                process.setWages(commonLogic.computeWage(process.getSecondStandPrice(),
                        standTimeHasFloat, process.getOrderCoefficient(),
                        process.getAbnormalPrice()));
                process.setMeasurePrice(commonLogic.computeMeasurePrice(process.getWages(), process.getMeasureTime()));
            }
            //复制的话，顺序号重新生成
            process.setCostSortNumber(costSortNumber);
            costSortNumber++;
            if (DefaultWorkShop.DG.getName().equals(process.getWorkshopName())) {
                process.setSortNumber(startNumber);
                startNumber++;
            }

            copyAnalysisSaveWorkFile(process, tmpWorkFile, batchWorkFileAddList);
        }
    }

    /**
     * 复制分析保存工作文件
     *
     * @param process              过程
     * @param tmpWorkFile          tmp工作文件
     * @param batchWorkFileAddList 批处理工作文件添加列表
     */
    private void copyAnalysisSaveWorkFile(ModelAnalysisProcess process, List<WorkFile> tmpWorkFile, List<WorkFile> batchWorkFileAddList) {
        if (CollUtil.isNotEmpty(tmpWorkFile)) {
            for (WorkFile workFile : tmpWorkFile) {
                workFile.setLinkId(process.getId());
                workFile.setId(null);
                batchWorkFileAddList.add(workFile);
            }
        }
    }

    /**
     * 检查参数
     *
     * @param modelAnalysisProcessAddDto 模型分析过程添加dto
     * @param analysisId                 分析id
     * @param articleNo                  文章编号
     */
    private void checkParam(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto, String analysisId, String articleNo) {
        if (StrUtil.isBlank(analysisId) || StrUtil.isBlank(articleNo)) {
            throw new ServiceException("参数异常，拷贝的货号/款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(modelAnalysisProcessAddDto.getAnalysisId()) || StrUtil.isBlank(modelAnalysisProcessAddDto.getArticleNo())) {
            throw new ServiceException("参数异常，货号/款式工序分析主键不能为空");
        }
    }

    /**
     * 工序编排复制工序
     *
     * @param modelAnalysisProcessAddDto 添加dto模型分析过程
     * @return {@link Boolean }
     */
    @Override
    public void copyAnalysisArrange(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto) {
        // 校验该阶段是否被冻结操作
        checkCopyParam(modelAnalysisProcessAddDto);
        String[] paramArray = modelAnalysisProcessAddDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String articleNo = paramArray[1];
        checkParam(modelAnalysisProcessAddDto, analysisId, articleNo);
        //获取拷贝的工序
        List<ModelAnalysisProcess> copyProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(analysisId).workshopNo(WorkshopCodeEnum.DG.getCode()).articleNo(articleNo).build());
        if (CollUtil.isEmpty(copyProcess)) {
            throw new CheckedException("选择的记录下无工序，请查验");
        }
        //拷贝的工序校验是否存在吊挂工序
        if (copyProcess.stream().allMatch(f -> !WorkshopCodeEnum.DG.getName().equals(f.getWorkshopName()))) {
            throw new CheckedException("选择的记录下没有吊挂工序，请选择其他记录");
        }
        //拷贝的工序列表去除工序名称和工序代码的前后空格
        copyProcess.forEach(i -> {
            i.setProcessName(StrUtil.trim(i.getProcessName()));
            i.setProcessCode(StrUtil.trim(i.getProcessCode()));
        });
        //获取所有拷贝工序的工序代码
        List<String> copyProcessCodeList = copyProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
        //拷贝的工序做键值对之前先要对工序代码做重复性校验否则会报key重复的异常
        List<String> checkCopyProcessCodeList = new ArrayList<>();
        copyProcess.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                checkCopyProcessCodeList.add(tmpProcessCode);
            }
        });
        if (CollUtil.isNotEmpty(checkCopyProcessCodeList)) {
            throw new CheckedException("选择的记录下有重复的工序代码" + StrUtil.join(",", copyProcessCodeList) + "，请查验");
        }
        //拷贝的工序做键值对
        Map<String, ModelAnalysisProcess> copyProcessMap = copyProcess.stream().collect(Collectors.toMap(ModelAnalysisProcess::getProcessCode, Function.identity()));
        //获取款式信息
        Model model = modelBiz.queryById(modelAnalysisProcessAddDto.getModelId());
        List<ModelAnalysisProcess> insertProcess = new ArrayList<>();
        List<ModelAnalysisProcess> updateProcess = new ArrayList<>();
        //获取当前的工序
        int costSortNumber = 1;
        List<ModelAnalysisProcess> currentProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysisProcessAddDto.getAnalysisId()).articleNo(modelAnalysisProcessAddDto.getArticleNo()).build());
        //如果当前没有工序则全拷贝并返回
        if (CollUtil.isEmpty(currentProcess)) {
            for (ModelAnalysisProcess process : copyProcess) {
                process.setId(null);
                process.setModelId(model.getId());
                process.setAnalysisId(modelAnalysisProcessAddDto.getAnalysisId());
                process.setArticleNo(modelAnalysisProcessAddDto.getArticleNo());
                process.setCreateTime(LocalDateTime.now());
                process.setCreator(LoginHelper.getUserId());
                process.setCreateName(LoginHelper.getUsername());
                process.setUpdater(LoginHelper.getUserId());
                process.setUpdateName(LoginHelper.getUsername());
                process.setCreateTime(LocalDateTime.now());
            }
            insertProcess.addAll(copyProcess);
            biz.saveBatch(insertProcess);
            return;
        }
        //当前工序列表的工序代码和名称前后空格删除
        currentProcess.forEach(i -> {
            i.setProcessName(StrUtil.trim(i.getProcessName()));
            i.setProcessCode(StrUtil.trim(i.getProcessCode()));
        });
        //获取当前工序的工序代码
        List<String> currentProcessCodeList = currentProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
        //成本顺序号
        costSortNumber = costSortNumber + currentProcess.size();
        //拷贝的最大顺序号
        int maxCopySortNumber = copyProcess.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).mapToInt(ModelAnalysisProcess::getSortNumber).max().orElse(0) + 1;
        //计算工序重复率重复率低于百分之八十，禁止复制
        List<ModelAnalysisProcess> existProcess = currentProcess.stream().filter(i -> copyProcessCodeList.contains(i.getProcessCode())).toList();
        List<ModelAnalysisProcess> checkProcess = currentProcess.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName()) && copyProcessCodeList.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(checkProcess)) {
            if (CollUtil.isEmpty(existProcess)) {
                throw new CheckedException("复制的记录和当前工序编排没有相同的工序记录");
            }
            if (CollUtil.isNotEmpty(existProcess)) {
                BigDecimal existRate = new BigDecimal(existProcess.size()).divide(new BigDecimal(currentProcess.size()), 4, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP);
                //todo 等后期改造
//            if (existRate.compareTo(new BigDecimal("80.00")) < 0) {
//                throw new CheckedException("复制的记录和当前工序编排的工序记录相同的工序占比小于80%,当前的相同工序比例为:" + existRate + "%");
//            }
            }
        }
        //相同工序覆盖
        updateSameProcess(existProcess, copyProcessMap, updateProcess);
        //当前有，拷贝无
        updateCurrentHasProcess(currentProcess, copyProcessCodeList, maxCopySortNumber, updateProcess);
        //拷贝有，当前无
        List<ModelAnalysisProcess> copyInsertProcess = copyProcess.stream().filter(i -> !currentProcessCodeList.contains(i.getProcessCode())).toList();
        updateCopyHasProcess(modelAnalysisProcessAddDto, copyInsertProcess, model, costSortNumber, insertProcess);
        //批量更新
        if (CollUtil.isNotEmpty(updateProcess)) {
            biz.updateBatchById(updateProcess);
        }
        //批量插入
        if (CollUtil.isNotEmpty(insertProcess)) {
            biz.saveBatch(insertProcess);
        }
    }

    /**
     * 更新副本有进程
     *
     * @param modelAnalysisProcessAddDto 模型分析过程添加dto
     * @param copyInsertProcess          复制插入过程
     * @param model                      模型
     * @param costSortNumber             成本排序编号
     * @param insertProcess              插入过程
     */
    private void updateCopyHasProcess(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto, List<ModelAnalysisProcess> copyInsertProcess, Model model, int costSortNumber, List<ModelAnalysisProcess> insertProcess) {
        if (CollUtil.isNotEmpty(copyInsertProcess)) {
            for (ModelAnalysisProcess process : copyInsertProcess) {
                process.setId(null);
                process.setModelId(model.getId());
                process.setAnalysisId(modelAnalysisProcessAddDto.getAnalysisId());
                process.setArticleNo(modelAnalysisProcessAddDto.getArticleNo());
                process.setVersionNumber(modelAnalysisProcessAddDto.getVersionNumber());
                process.setCreateTime(LocalDateTime.now());
                process.setCreator(LoginHelper.getUserId());
                process.setCreateName(LoginHelper.getUsername());
                process.setUpdater(LoginHelper.getUserId());
                process.setUpdateName(LoginHelper.getUsername());
                process.setCreateTime(LocalDateTime.now());
                process.setCostSortNumber(costSortNumber);
                costSortNumber++;
            }
            insertProcess.addAll(copyInsertProcess);
        }
    }

    /**
     * 更新当前进程
     *
     * @param currentProcess      当前流程
     * @param copyProcessCodeList 复制流程代码列表
     * @param maxCopySortNumber   最大副本排序号
     * @param updateProcess       更新过程
     */
    private void updateCurrentHasProcess(List<ModelAnalysisProcess> currentProcess, List<String> copyProcessCodeList, int maxCopySortNumber, List<ModelAnalysisProcess> updateProcess) {
        List<ModelAnalysisProcess> currentExistsProcess = currentProcess.stream().filter(i -> !copyProcessCodeList.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(currentExistsProcess)) {
            for (ModelAnalysisProcess process : currentExistsProcess) {
                if (DefaultWorkShop.DG.getName().equals(process.getWorkshopName())) {
                    process.setSortNumber(maxCopySortNumber);
                    maxCopySortNumber++;
                }
                process.setDisableFlag(DisableFlag.DISABLE.getCode());
                updateProcess.add(process);
            }
        }
    }

    /**
     * 更新同一进程
     *
     * @param existProcess   存在过程
     * @param copyProcessMap 复制流程图
     * @param updateProcess  更新过程
     */
    private void updateSameProcess(List<ModelAnalysisProcess> existProcess, Map<String, ModelAnalysisProcess> copyProcessMap, List<ModelAnalysisProcess> updateProcess) {
        if (CollUtil.isNotEmpty(existProcess)) {
            for (ModelAnalysisProcess process : existProcess) {
                if (CollUtil.isNotEmpty(copyProcessMap) && copyProcessMap.containsKey(process.getProcessCode())) {
                    ModelAnalysisProcess tmpCopyProcess = copyProcessMap.get(process.getProcessCode());
                    process.setProcessName(tmpCopyProcess.getProcessName());
                    process.setSortNumber(tmpCopyProcess.getSortNumber());
                    process.setDisableFlag(tmpCopyProcess.getDisableFlag());
                    process.setComponent(tmpCopyProcess.getComponent());
                    process.setComponentName(tmpCopyProcess.getComponentName());
                    process.setWorkshop(tmpCopyProcess.getWorkshop());
                    process.setWorkshopNo(tmpCopyProcess.getWorkshopNo());
                    process.setWorkshopName(tmpCopyProcess.getWorkshopName());
                    process.setProcessDescribe(tmpCopyProcess.getProcessDescribe());
                    updateProcess.add(process);
                }
            }
        }
    }

    /**
     * 获取工序分析相关图片
     *
     * @param analysisProcessIdList 分析进程id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link WorkFile }>>
     */
    private Map<String, List<WorkFile>> getFileMap(List<String> analysisProcessIdList) {
        Map<String, List<WorkFile>> fileMap = null;
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(analysisProcessIdList).fileNode(WorkFileNode.PROCESS_ANALYSIS.getCode()).build());
        if (CollUtil.isNotEmpty(workFiles)) {
            fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
        }
        return fileMap;
    }

    /**
     * 检查复制工序方法参数
     *
     * @param modelAnalysisProcessAddDto 添加dto模型分析过程
     */
    private void checkCopyParam(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto) {
        if (StrUtil.isBlank(modelAnalysisProcessAddDto.getParam())) {
            throw new ServiceException("参数异常,参数为空");
        }
        if (!modelAnalysisProcessAddDto.getParam().contains("+")) {
            throw new ServiceException("参数异常，拼接参数格式异常");
        }
    }


    /**
     * 批量导入已存在的工序
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析编号
     * @return {@link Boolean}
     */
    @Override
    public Boolean importExistProcessWages(MultipartFile file, String articleNo, String analysisId, Integer versionNumber) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiModelAnalysisExistProcess> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelAnalysisExistProcess.class, params);
        } catch (Exception e) {
            log.error("款式工序分析导入已存在的工序失败:" + e.getMessage());
            return false;
        }
        processList = processList.stream().filter(item -> StrUtil.isNotBlank(item.getProcessCode())).collect(Collectors.toList());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("表格内无数据，请查验");
        }
        //导入工价的工序列表的工序名称和工序代码的前后空格清除
        processList.forEach(item -> {
            item.setProcessName(StrUtil.trim(item.getProcessName()));
            item.setProcessCode(StrUtil.trim(item.getProcessCode()));
        });

        // 查询货号的信息
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessQueryDto.builder()
                .analysisId(analysisId).articleNo(articleNo).versionNumber(versionNumber).build();
        List<ModelAnalysisProcess> existsProcessList = biz.queryList(queryDto);

        List<ModelAnalysisProcess> updateList = new ArrayList<>();
        //获取已存在得工序代码列表
        List<String> existsProcessCodeList = existsProcessList.stream().map(ModelAnalysisProcess::getProcessCode).toList();

        //校验工序
        List<String> errorMsg = new ArrayList<>();
        processList.stream().filter(process -> !existsProcessCodeList.contains(process.getProcessCode())).forEach(process -> {
            errorMsg.add("工序" + StrUtil.blankToDefault(process.getProcessName(), "") + "(" + process.getProcessCode() + ")");
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException(StrUtil.join(",", errorMsg) + "的工序不存在，请查验");
        }
        //导入的工序做键值对
        Map<String, EasyPoiModelAnalysisExistProcess> importProcessMap = processList.stream().collect(Collectors.toMap(EasyPoiModelAnalysisExistProcess::getProcessCode, Function.identity()));
        //获取更新的工价和其他业务字段
        for (ModelAnalysisProcess modelAnalysisProcess : existsProcessList) {
            if (CollUtil.isNotEmpty(importProcessMap) && importProcessMap.containsKey(modelAnalysisProcess.getProcessCode())) {
                EasyPoiModelAnalysisExistProcess importProcess = importProcessMap.get(modelAnalysisProcess.getProcessCode());

                // 更新工价
                if (importProcess.getWages() != null) {
                    modelAnalysisProcess.setWages(importProcess.getWages());
                }

                // 更新基准时间
                if (importProcess.getAnalysisTime() != null) {
                    modelAnalysisProcess.setAnalysisTime(importProcess.getAnalysisTime());
                }

                // 更新标准时间
                if (importProcess.getStandTime() != null) {
                    modelAnalysisProcess.setStandTime(importProcess.getStandTime());
                }

                // 更新排流水时间(排单时间字段)
                if (importProcess.getLeadTime() != null) {
                    modelAnalysisProcess.setDrainageTime(importProcess.getLeadTime());
                }

                updateList.add(modelAnalysisProcess);
            }
        }
        VOUtil.fillUpdateList(updateList);
        biz.updateBatchById(updateList);
        //更新货号状态表的状态
        // 查询货号信息
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto
                .builder().articleNo(articleNo).versionNumber(versionNumber).analysisId(analysisId).versionNumber(versionNumber).build());

        return modelAnalysisArticleStatusBiz.update(ModelAnalysisArticleStatusModifyDto.builder().id(articleStatus.getId()).build());
    }

    /**
     * 批量导入工序
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean importProcess(MultipartFile file, String articleNo, String analysisId) {
        // 校验该阶段是否被冻结操作
//        analysisService.checkOperation(analysisId);
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiModelAnalysisExistProcess> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelAnalysisExistProcess.class, params);
        } catch (Exception e) {
            log.error("款式工序分析导入已存在的工序失败:" + e.getMessage());
            return false;
        }
        //去除空行
        processList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessCode()) && i.getSortNum() != null).toList();
        //校验导入数据
        checkImportData(processList, articleNo, analysisId);
        //解析导入并保存数据
        initImportData(processList, analysisId, articleNo);


        return true;
    }

    /**
     * 工序编排批量导入工序
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean importProcessArrange(MultipartFile file, String articleNo, String analysisId) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiModelAnalysisExistProcess> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelAnalysisExistProcess.class, params);
        } catch (Exception e) {
            log.error("款式工序分析导入已存在的工序失败:" + e.getMessage());
            return false;
        }
        //去除空行
        processList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessCode()) && i.getSortNum() != null).toList();
        //校验导入数据
        checkArrangeImportData(processList);
        //解析导入并保存数据
        initArrangeImportData(processList, analysisId, articleNo);
        return true;
    }

    /**
     * 检查导入数据
     *
     * @param processList 进程列表
     */
    private void checkImportData(List<EasyPoiModelAnalysisExistProcess> processList, String articleNo, String analysisId) {
        if (CollUtil.isEmpty(processList)) {
            throw new ServiceException("表格内无数据，请查验");
        }
        List<EasyPoiModelAnalysisExistProcess> nullPartNameList = processList.stream().filter(i -> StrUtil.isBlank(i.getProcessName())).toList();
        if (CollUtil.isNotEmpty(nullPartNameList)) {
            throw new CheckedException("存在工序名称为空的记录,请修改后重新导入");
        }
        //校验非空
        List<String> checkedField = new ArrayList<>();
        for (EasyPoiModelAnalysisExistProcess process : processList) {
            List<String> changedField = new ArrayList<>();
            checkImportFiledNotBlank(process, changedField, checkedField);
        }
        processList.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisExistProcess::getProcessName)).forEach((processName, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                checkedField.add("工序: " + processName + " 在表格内重复");
            }
        });

        if (CollUtil.isNotEmpty(checkedField)) {
            throw new CheckedException(String.join(",", checkedField) + ",请补齐数据");
        }
        List<BigDecimal> checkTimeAllowanceCount = processList.stream().map(EasyPoiModelAnalysisExistProcess::getTimeAllowance).filter(Objects::nonNull).distinct().toList();
        if (checkTimeAllowanceCount.size() > 1) {
            throw new CheckedException("存在多个宽放,请查验");
        }
        List<BigDecimal> checkOrderCoefficientCount = processList.stream().map(EasyPoiModelAnalysisExistProcess::getOrderCoefficient).filter(Objects::nonNull).distinct().toList();
        if (checkOrderCoefficientCount.size() > 1) {
            throw new CheckedException("存在多个订单系数,请查验");
        }
        List<BigDecimal> checkSecondStandPriceCount = processList.stream().map(EasyPoiModelAnalysisExistProcess::getSecondStandPrice).filter(Objects::nonNull).distinct().toList();
        if (checkSecondStandPriceCount.size() > 1) {
            throw new CheckedException("存在多个秒标准工价,请查验");
        }
        List<ModelAnalysisProcess> existProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).build());
        if (CollUtil.isNotEmpty(existProcess)) {
            List<String> existProcessCodeList = existProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
            List<EasyPoiModelAnalysisExistProcess> existImportProcess = processList.stream().filter(i -> existProcessCodeList.contains(i.getProcessCode())).toList();
            if (CollUtil.isNotEmpty(existImportProcess)) {
                throw new CheckedException("工序代码:" + existImportProcess.stream().map(EasyPoiModelAnalysisExistProcess::getProcessCode).collect(Collectors.joining(",")) + " 在当前中已存在");
            }
        }
    }

    private static void checkImportFiledNotBlank(EasyPoiModelAnalysisExistProcess process, List<String> changedField, List<String> checkedField) {
        if (StrUtil.isBlank(process.getProcessCode())) {
            changedField.add("工序代码");
        }
        if (process.getSortNum() == null) {
            changedField.add("顺序号");
        }
        if (process.getAnalysisTime() == null) {
            changedField.add("基准时间");
        }
        if (process.getAbnormalTime() == null) {
            changedField.add("异常时间");
        }
        if (process.getMeasurePrice() == null) {
            changedField.add("测时件资");
        }
        if (process.getTimeAllowance() == null) {
            changedField.add("宽放");
        }
        if (StrUtil.isBlank(process.getProcessLevelName())) {
            changedField.add("工序等级");
        }
        if (process.getDifficultyLevel() == null) {
            changedField.add("难易系数");
        }
        if (process.getStandTime() == null) {
            changedField.add("标准时间");
        }
        if (process.getWages() == null) {
            changedField.add("工价");
        }
        if (process.getSecondStandPrice() == null) {
            changedField.add("秒标准工价");
        }
        if (CollUtil.isNotEmpty(changedField)) {
            checkedField.add("工序:" + process.getProcessName() + "的(" + String.join(",", changedField) + ")列为空");
        }
    }

    /**
     * 检查导入数据
     *
     * @param processList 进程列表
     */
    private void checkArrangeImportData(List<EasyPoiModelAnalysisExistProcess> processList) {
        if (CollUtil.isEmpty(processList)) {
            throw new ServiceException("表格内无数据，请查验");
        }

        // 工序编排校验只能导入吊挂工段的工序
        List<EasyPoiModelAnalysisExistProcess> neDgProcessList = processList.stream().filter(i -> !DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList();
        if (CollUtil.isNotEmpty(neDgProcessList)) {
            throw new CheckedException("工序编排导入只能导入吊挂工段的工序,请查验");
        }

        //导入的工序数据，工序名称和工序代码去除前后空格
        processList.forEach(i -> {
            i.setProcessName(StrUtil.trim(i.getProcessName()));
            i.setProcessCode(StrUtil.trim(i.getProcessCode()));
        });
        List<EasyPoiModelAnalysisExistProcess> nullPartNameList = processList.stream().filter(i -> StrUtil.isBlank(i.getProcessName())).toList();
        if (CollUtil.isNotEmpty(nullPartNameList)) {
            throw new CheckedException("存在工序名称为空的记录,请修改后重新导入");
        }
        //校验非空
        List<String> checkedField = new ArrayList<>();
        for (EasyPoiModelAnalysisExistProcess process : processList) {
            List<String> changedField = new ArrayList<>();
            if (StrUtil.isBlank(process.getProcessCode())) {
                changedField.add("工序代码");
            }
            if (process.getSortNum() == null) {
                changedField.add("顺序号");
            }
//            if (process.getStandTime() == null) {
//                changedField.add("标准时间");
//            }
            if (CollUtil.isNotEmpty(changedField)) {
                checkedField.add("工序:" + process.getProcessName() + "的(" + String.join(",", changedField) + ")列为空");
            }
        }
        if (CollUtil.isNotEmpty(checkedField)) {
            throw new CheckedException(String.join(",", checkedField) + ",请补齐数据");
        }
        List<String> existList = new ArrayList<>();
        processList.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisExistProcess::getProcessName)).forEach((processName, tmpList) -> {
            if (tmpList.size() > 1) {
                existList.add(processName);
            }
        });
        processList.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisExistProcess::getProcessCode)).forEach((processCode, tmpList) -> {
            if (tmpList.size() > 1) {
                existList.add(processCode);
            }
        });
        if (CollUtil.isNotEmpty(existList)) {
            throw new CheckedException("工序名称/工序代码:" + String.join(",", existList) + " 在表格内存在重复");
        }
    }

    /**
     * 初始化导入数据
     *
     * @param processList 进程列表
     */
    private void initImportData(List<EasyPoiModelAnalysisExistProcess> processList, String analysisId, String articleNo) {
        List<String> processCodeList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getProcessCode).toList();

        //查询款式工序分析的数据
        ModelAnalysis modelAnalysis = analysisBiz.queryById(analysisId);

        //查看有多少是临时工序库中已经存在的
        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
        Map<String, DataProcessLibViewDto> processLibMap = null;
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
            processLibMap = processLibViewDtoList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
        }
        //查看有多少是款式工序分析中已经存在的
        List<ModelAnalysisProcess> analysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).processCodeList(processCodeList).build());
        Map<String, ModelAnalysisProcess> analysisProcessMap = null;
        if (CollUtil.isNotEmpty(analysisProcesses)) {
            analysisProcessMap = analysisProcesses.stream().collect(Collectors.toMap(ModelAnalysisProcess::getProcessCode, Function.identity()));
        }
        //获取所有基础数据
        DataProcessLibInfoDataViewDto infoData = getInfoData(processList);

        //临时工序库新增列表
        List<DataProcessLibAddDto> dataProcessLibBatchAddList = new ArrayList<>();
        //款式工序库更新列表
        List<ModelAnalysisProcess> modelAnalysisProcessBatchUpdateList = new ArrayList<>();
        //款式工序库新增列表
        List<ModelAnalysisProcessAddDto> modelAnalysisProcessBatchAddList = new ArrayList<>();
        //款式工序新增列表
        List<ModelAnalysisComponentAddDto> modelAnalysisComponentBatchAddList = new ArrayList<>();

        //遍历处理数据
        for (EasyPoiModelAnalysisExistProcess easyPoiProcess : processList) {
            //工序名称去除空格
            easyPoiProcess.setProcessName(StrUtil.trim(easyPoiProcess.getProcessName()));
            //中文数据匹配主键
            mateData(infoData, easyPoiProcess);
            //是否在临时工序库存在,存在则不处理,如果不存在则写入
            if (CollUtil.isEmpty(processLibMap) || processLibMap.get(easyPoiProcess.getProcessCode()) == null) {
                dataProcessLibBatchAddList.add(getDataProcessLibAddDto(easyPoiProcess));
            }
            //是否在款式工序分析中存在,如果存在则更新,如果不存在则新增
            if (CollUtil.isEmpty(analysisProcessMap) || analysisProcessMap.get(easyPoiProcess.getProcessCode()) == null) {
                modelAnalysisProcessBatchAddList.add(getModelAnalysisProcessAddDto(analysisId, articleNo, modelAnalysis, processLibMap, easyPoiProcess));
            } else {//更新逻辑
                modelAnalysisProcessBatchUpdateList.add(getModelAnalysisProcessUpdateVo(analysisProcessMap, easyPoiProcess));
            }
        }
        //1. 临时工序库做键值对主键
        Map<String, String> dataProcessMap = getDataProcessMap(dataProcessLibBatchAddList);

        //查询当前工序编排中的工序数量
        int costSortNumber = getCostSortNumber(analysisId, articleNo);

        //2. 款式工序分析新增记录,临时工序库没有的记录需要补临时工序库主键
        batchSaveNew(modelAnalysisProcessBatchAddList, dataProcessMap, costSortNumber);
        //3. 款式工序分析更新记录批量更新
        if (CollUtil.isNotEmpty(modelAnalysisProcessBatchUpdateList)) {
            biz.updateBatchById(modelAnalysisProcessBatchUpdateList);
        }
        //4. 保存部件数据
        saveComponent(analysisId, articleNo, modelAnalysis, modelAnalysisComponentBatchAddList);
        //5. 更新款的三个参数
        modelBiz.update(new LambdaUpdateWrapper<Model>()
                .set(Model::getSecondStandPrice, processList.get(0).getSecondStandPrice())
                .set(Model::getTimeAllowance, processList.get(0).getTimeAllowance())
                .set(Model::getOrderCoefficient, processList.get(0).getOrderCoefficient())
                .eq(Model::getId, modelAnalysis.getModelId()));

        checkAndSaveDataProcess(dataProcessLibBatchAddList);
    }

    /**
     * 检查并保存数据过程
     *
     * @param dataProcessLibBatchAddList 数据处理库批量添加列表
     */
    private void checkAndSaveDataProcess(List<DataProcessLibAddDto> dataProcessLibBatchAddList) {
        if (CollUtil.isNotEmpty(dataProcessLibBatchAddList)) {
            //对写入临时工序库的名称进行校验
            List<String> processNameList = dataProcessLibBatchAddList.stream().map(DataProcessLibAddDto::getProcessName).filter(StrUtil::isNotBlank).distinct().toList();
            List<DataProcessLibViewDto> existsProcess = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processNameList(processNameList).build());
            if (CollUtil.isNotEmpty(existsProcess)) {
                throw new CheckedException("工序: " + existsProcess.stream().map(DataProcessLibViewDto::getProcessName).collect(Collectors.joining(",")) + " 在临时工序库中已存在，请核对");
            }
            dataProcessLibClient.batchAddProcessLib(dataProcessLibBatchAddList);
        }
    }

    /**
     * 批量保存新
     *
     * @param modelAnalysisProcessBatchAddList 模型分析过程批量添加列表
     * @param dataProcessMap                   数据处理图
     * @param costSortNumber                   成本排序编号
     */
    private void batchSaveNew(List<ModelAnalysisProcessAddDto> modelAnalysisProcessBatchAddList, Map<String, String> dataProcessMap, int costSortNumber) {
        if (CollUtil.isNotEmpty(modelAnalysisProcessBatchAddList)) {
            if (CollUtil.isNotEmpty(dataProcessMap)) {
                for (ModelAnalysisProcessAddDto addDto : modelAnalysisProcessBatchAddList) {
                    String processId = dataProcessMap.get(addDto.getProcessCode());
                    if (StrUtil.isNotBlank(processId)) {
                        addDto.setProcessId(processId);
                    }
                    addDto.setCostSortNumber(costSortNumber);
                    costSortNumber++;
                }
            }
            biz.batchAdd(modelAnalysisProcessBatchAddList);
        }
    }

    /**
     * 获取数据处理图
     *
     * @param dataProcessLibBatchAddList 数据处理库批量添加列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getDataProcessMap(List<DataProcessLibAddDto> dataProcessLibBatchAddList) {
        Map<String, String> dataProcessMap = null;
        if (CollUtil.isNotEmpty(dataProcessLibBatchAddList)) {
            List<String> errorMsg = new ArrayList<>();
            dataProcessLibBatchAddList.stream().collect(Collectors.groupingBy(DataProcessLibAddDto::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    errorMsg.add(tmpProcessCode);
                }
            });
            if (CollUtil.isNotEmpty(errorMsg)) {
                throw new CheckedException("当前记录中以下工序代码不唯一:" + StrUtil.join(",", errorMsg) + "请查验");
            }
            dataProcessMap = dataProcessLibBatchAddList.stream().collect(Collectors.toMap(DataProcessLibAddDto::getProcessCode, DataProcessLibAddDto::getId));
        }
        return dataProcessMap;
    }

    /**
     * 初始化导入数据
     *
     * @param processList 进程列表
     */
    private void initArrangeImportData(List<EasyPoiModelAnalysisExistProcess> processList, String analysisId, String articleNo) {
        List<String> processCodeList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getProcessCode).toList();

        //查询款式工序分析的数据
        ModelAnalysis modelAnalysis = analysisBiz.queryById(analysisId);

        //查看有多少是临时工序库中已经存在的
        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
        Map<String, DataProcessLibViewDto> processLibMap = checkAndGetDataProcessMap(processLibViewDtoList);

        //查看有多少是款式工序分析中已经存在的
        List<ModelAnalysisProcess> analysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).processCodeList(processCodeList).build());
        Map<String, ModelAnalysisProcess> analysisProcessMap = null;
        if (CollUtil.isNotEmpty(analysisProcesses)) {
            analysisProcessMap = analysisProcesses.stream().collect(Collectors.toMap(ModelAnalysisProcess::getProcessCode, Function.identity()));
        }
        //获取所有基础数据
        DataProcessLibInfoDataViewDto infoData = getInfoData(processList);

        //临时工序库新增列表
        List<DataProcessLibAddDto> dataProcessLibBatchAddList = new ArrayList<>();
        //款式工序库更新列表
        List<ModelAnalysisProcess> modelAnalysisProcessBatchUpdateList = new ArrayList<>();
        //款式工序库新增列表
        List<ModelAnalysisProcessAddDto> modelAnalysisProcessBatchAddList = new ArrayList<>();
        //款式工序新增列表
        List<ModelAnalysisComponentAddDto> modelAnalysisComponentBatchAddList = new ArrayList<>();

        //遍历处理数据
        for (EasyPoiModelAnalysisExistProcess easyPoiProcess : processList) {
            initImportData(analysisId, articleNo, easyPoiProcess, infoData, processLibMap, dataProcessLibBatchAddList, analysisProcessMap, modelAnalysis, modelAnalysisProcessBatchAddList, modelAnalysisProcessBatchUpdateList);
        }
        //1. 先将工序新增到临时工序库,获得临时工序库主键ID
        Map<String, String> dataProcessMap = checkAndGetDataProcessMapTwo(dataProcessLibBatchAddList);
        //查询当前工序编排中的工序数量
        int costSortNumber = getCostSortNumber(analysisId, articleNo);

        //2. 款式工序分析新增记录,临时工序库没有的记录需要补临时工序库主键
        if (CollUtil.isNotEmpty(modelAnalysisProcessBatchAddList)) {
            if (CollUtil.isNotEmpty(dataProcessMap)) {
                for (ModelAnalysisProcessAddDto addDto : modelAnalysisProcessBatchAddList) {
                    String processId = dataProcessMap.get(addDto.getProcessCode());
                    if (StrUtil.isNotBlank(processId)) {
                        addDto.setProcessId(processId);
                    }
                }
            }
            //写入成本顺序号
            for (ModelAnalysisProcessAddDto addDto : modelAnalysisProcessBatchAddList) {
                addDto.setCostSortNumber(costSortNumber++);
            }
            biz.batchAdd(modelAnalysisProcessBatchAddList);
        }
        //3. 款式工序分析更新记录批量更新
        if (CollUtil.isNotEmpty(modelAnalysisProcessBatchUpdateList)) {
            biz.updateBatchById(modelAnalysisProcessBatchUpdateList);
        }
        //4. 保存部件数据
        saveComponent(analysisId, articleNo, modelAnalysis, modelAnalysisComponentBatchAddList);
        checkAndSaveDataProcess(dataProcessLibBatchAddList);
    }

    private void initImportData(String analysisId, String articleNo, EasyPoiModelAnalysisExistProcess easyPoiProcess, DataProcessLibInfoDataViewDto infoData, Map<String, DataProcessLibViewDto> processLibMap, List<DataProcessLibAddDto> dataProcessLibBatchAddList, Map<String, ModelAnalysisProcess> analysisProcessMap, ModelAnalysis modelAnalysis, List<ModelAnalysisProcessAddDto> modelAnalysisProcessBatchAddList, List<ModelAnalysisProcess> modelAnalysisProcessBatchUpdateList) {
        //工序名称去除空格
        easyPoiProcess.setProcessName(StrUtil.trim(easyPoiProcess.getProcessName()));
        //部件
        checkAndInitComponent(easyPoiProcess, infoData);
        //工段
        checkAndInitWorkShop(easyPoiProcess, infoData);
        //工序等级
        if (CollUtil.isNotEmpty(infoData.getProcessLevelList()) && StrUtil.isBlank(easyPoiProcess.getProcessLevelName())) {
            easyPoiProcess.setProcessLevel(infoData.getProcessLevelList().stream().filter(i -> "C".equals(i.getName())).map(DataProcessLevelViewDto::getId).findFirst().orElse(null));
            if (StrUtil.isNotBlank(easyPoiProcess.getProcessLevel())) {
                easyPoiProcess.setProcessLevelName("C");
            }
        }
        //是否在临时工序库存在,存在则不处理,如果不存在则写入
        if (CollUtil.isEmpty(processLibMap) || processLibMap.get(easyPoiProcess.getProcessCode()) == null) {
            dataProcessLibBatchAddList.add(getDataProcessLibAddDto(easyPoiProcess));
        }
        //是否在款式工序分析中存在,如果存在则更新,如果不存在则新增
        if (CollUtil.isEmpty(analysisProcessMap) || analysisProcessMap.get(easyPoiProcess.getProcessCode()) == null) {
            ModelAnalysisProcessAddDto modelAnalysisProcessAddDto = getModelAnalysisProcessAddDto(analysisId, articleNo, modelAnalysis, processLibMap, easyPoiProcess);
            modelAnalysisProcessBatchAddList.add(modelAnalysisProcessAddDto);
        } else {//更新逻辑
            modelAnalysisProcessBatchUpdateList.add(getModelAnalysisProcessUpdateVo(analysisProcessMap, easyPoiProcess));
        }
    }

    private int getCostSortNumber(String analysisId, String articleNo) {
        int costSortNumber = 1;
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            int maxCostSortNumber = modelAnalysisProcesses.stream().filter(i -> i.getCostSortNumber() != null).mapToInt(ModelAnalysisProcess::getCostSortNumber).max().orElse(0);
            costSortNumber = costSortNumber + maxCostSortNumber;
        }
        return costSortNumber;
    }

    private static Map<String, String> checkAndGetDataProcessMapTwo(List<DataProcessLibAddDto> dataProcessLibBatchAddList) {
        Map<String, String> dataProcessMap = null;
        if (CollUtil.isNotEmpty(dataProcessLibBatchAddList)) {
            List<String> errorMsg = new ArrayList<>();
            dataProcessLibBatchAddList.stream().collect(Collectors.groupingBy(DataProcessLibAddDto::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    errorMsg.add(tmpProcessCode);
                }
            });
            if (CollUtil.isNotEmpty(errorMsg)) {
                throw new CheckedException("当前导入，以下工序编码重复:" + CollUtil.join(errorMsg, "," + "请查验后重新导入"));
            }
            dataProcessMap = dataProcessLibBatchAddList.stream().collect(Collectors.toMap(DataProcessLibAddDto::getProcessCode, DataProcessLibAddDto::getId));
        }
        return dataProcessMap;
    }

    private static void checkAndInitWorkShop(EasyPoiModelAnalysisExistProcess easyPoiProcess, DataProcessLibInfoDataViewDto infoData) {
        if (CollUtil.isNotEmpty(infoData.getWorkshopList()) && StrUtil.isNotBlank(easyPoiProcess.getWorkshopName())) {
            easyPoiProcess.setWorkshop(infoData.getWorkshopList().stream().filter(i -> easyPoiProcess.getWorkshopName().equals(i.getName())).map(DataWorkshopViewDto::getId).findFirst().orElse(null));
        }
        if (StrUtil.isBlank(easyPoiProcess.getWorkshop())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 工段名称无法匹配");
        }
    }

    private static void checkAndInitComponent(EasyPoiModelAnalysisExistProcess easyPoiProcess, DataProcessLibInfoDataViewDto infoData) {
        if (CollUtil.isNotEmpty(infoData.getComponentList()) && StrUtil.isNotBlank(easyPoiProcess.getComponentName())) {
            easyPoiProcess.setComponent(infoData.getComponentList().stream().filter(i -> easyPoiProcess.getComponentName().equals(i.getName())).map(DataComponentViewDto::getId).findFirst().orElse(null));
        }
        if (StrUtil.isBlank(easyPoiProcess.getComponent())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 部件名称无法匹配");
        }
    }

    private static Map<String, DataProcessLibViewDto> checkAndGetDataProcessMap(List<DataProcessLibViewDto> processLibViewDtoList) {
        Map<String, DataProcessLibViewDto> processLibMap = null;
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
            List<String> errorMsg = new ArrayList<>();
            processLibViewDtoList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode)).forEach((processCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    errorMsg.add(processCode);
                }
            });
            if (CollUtil.isNotEmpty(errorMsg)) {
                throw new CheckedException("临时工序库以下工序代码 : " + StrUtil.join(",", errorMsg) + "存在多个，请处理过数据后在重新操作：");
            }
            processLibMap = processLibViewDtoList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
        }
        return processLibMap;
    }

    /**
     * 保存部件数据
     *
     * @param analysisId                         分析id
     * @param articleNo                          文章编号
     * @param modelAnalysis                      模型分析
     * @param modelAnalysisComponentBatchAddList 模型分析组件批量添加列表
     */
    private void saveComponent(String analysisId, String articleNo, ModelAnalysis modelAnalysis, List<ModelAnalysisComponentAddDto> modelAnalysisComponentBatchAddList) {
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            List<String> newComponent = modelAnalysisProcesses.stream().map(i -> i.getComponent() + "-" + i.getComponentName()).distinct().toList();
            //获取已有的部件
            List<String> existsComponent = null;
            List<ModelAnalysisComponent> modelAnalysisComponents = modelAnalysisComponentBiz.queryList(ModelAnalysisComponentQueryDto.builder().eqAnalysisId(analysisId).build());
            if (CollUtil.isNotEmpty(modelAnalysisComponents)) {
                existsComponent = modelAnalysisComponents.stream().map(i -> i.getComponentId() + "-" + i.getComponentName()).distinct().toList();
            }
            if (CollUtil.isNotEmpty(existsComponent)) {
                List<String> finalExistsComponent = existsComponent;
                List<String> insertComponent = newComponent.stream().filter(i -> !finalExistsComponent.contains(i)).toList();
                for (String param : insertComponent) {
                    modelAnalysisComponentBatchAddList.add(getModelAnalysisComponentAddDto(analysisId, modelAnalysis, param));
                }
            }
        }
        if (CollUtil.isNotEmpty(modelAnalysisComponentBatchAddList)) {
            List<String> componentIdList = modelAnalysisComponentBatchAddList.stream().map(ModelAnalysisComponentAddDto::getComponentId).toList();
            List<DataComponentViewDto> componentViewDtoList = dataComponentClient.queryList(DataComponentQueryDto.builder().idList(componentIdList).build());
            Map<String, String> componentMap = null;
            if (CollUtil.isNotEmpty(componentViewDtoList)) {
                componentMap = componentViewDtoList.stream().collect(Collectors.toMap(DataComponentViewDto::getId, DataComponentViewDto::getCode));
            }

            if (CollUtil.isNotEmpty(componentMap)) {
                for (ModelAnalysisComponentAddDto addDto : modelAnalysisComponentBatchAddList) {
                    addDto.setComponentCode(componentMap.get(addDto.getComponentId()));
                }
            }
            modelAnalysisComponentBiz.batchAdd(modelAnalysisComponentBatchAddList);
        }
    }

    /**
     * 中文数据匹配主键
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 简单然后处理
     */
    private void mateData(DataProcessLibInfoDataViewDto infoData, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        //部件
        checkAndInitComponent(easyPoiProcess, infoData);
        //工段
        mateWorkShop(infoData, easyPoiProcess);
        //针布类别
        mateClothingType(infoData, easyPoiProcess);
        //机种
        mateMachineType(infoData, easyPoiProcess);
        //工序等级
        matePProcessLevel(infoData, easyPoiProcess);
    }

    /**
     * Mate PProcess级别
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void matePProcessLevel(DataProcessLibInfoDataViewDto infoData, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getProcessLevelList()) && StrUtil.isNotBlank(easyPoiProcess.getProcessLevelName())) {
            easyPoiProcess.setProcessLevel(infoData.getProcessLevelList().stream().filter(i -> easyPoiProcess.getProcessLevelName().equals(i.getName())).map(DataProcessLevelViewDto::getId).findFirst().orElse(null));
        }
        if (StrUtil.isBlank(easyPoiProcess.getProcessLevel())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 工序等级名称无法匹配");
        }
    }

    /**
     * 机器类型
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void mateMachineType(DataProcessLibInfoDataViewDto infoData, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getDeviceTypeList()) && StrUtil.isNotBlank(easyPoiProcess.getMachineTypeName())) {
            easyPoiProcess.setMachineType(infoData.getDeviceTypeList().stream().filter(i -> easyPoiProcess.getMachineTypeName().equals(i.getTypeName())).map(DataDeviceTypeViewDto::getId).findFirst().orElse(null));
        }
        if (StrUtil.isBlank(easyPoiProcess.getMachineType())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 机种名称无法匹配");
        }
    }

    /**
     * 伴侣服装类型
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void mateClothingType(DataProcessLibInfoDataViewDto infoData, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getClothingTypeList()) && StrUtil.isNotBlank(easyPoiProcess.getClothingTypeName())) {
            easyPoiProcess.setClothingTypeCode(infoData.getClothingTypeList().stream().filter(i -> easyPoiProcess.getClothingTypeName().equals(i.getName())).map(ClothingTypeViewDto::getId).findFirst().orElse(null));
        }
        if (StrUtil.isBlank(easyPoiProcess.getClothingTypeCode())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 针布类别名称无法匹配");
        }
    }

    /**
     * 马特工作室
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void mateWorkShop(DataProcessLibInfoDataViewDto infoData, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getWorkshopList()) && StrUtil.isNotBlank(easyPoiProcess.getWorkshopName())) {
            easyPoiProcess.setWorkshop(infoData.getWorkshopList().stream().filter(i -> easyPoiProcess.getWorkshopName().equals(i.getName())).map(DataWorkshopViewDto::getId).findFirst().orElse(null));
            easyPoiProcess.setWorkshopNo(infoData.getWorkshopList().stream().filter(i -> easyPoiProcess.getWorkshopName().equals(i.getName())).map(DataWorkshopViewDto::getCode).findFirst().orElse(null));

        }
        if (StrUtil.isBlank(easyPoiProcess.getWorkshop())) {
            throw new CheckedException("工序:" + easyPoiProcess.getProcessName() + " 工段名称无法匹配");
        }
    }

    /**
     * 获取基础信息数据
     *
     * @param processList 进程列表
     * @return {@link DataProcessLibInfoDataViewDto}
     */
    private DataProcessLibInfoDataViewDto getInfoData(List<EasyPoiModelAnalysisExistProcess> processList) {
        DataProcessLibInfoDataQueryDto queryDto = new DataProcessLibInfoDataQueryDto();
        //部件
        List<String> componentNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getComponentName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setComponentNameList(componentNameList);
        //工段
        List<String> workshopNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getWorkshopName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setWorkShopNameList(workshopNameList);
        //针布类别
        List<String> clothingTypeNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getClothingTypeName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setClothingTypeNameList(clothingTypeNameList);
        //机种
        List<String> machineTypeNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getMachineTypeName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setMachineTypeNameList(machineTypeNameList);
        //工序等级
        List<String> processLevelNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getProcessLevelName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setProcessLevelNameList(processLevelNameList);
        //获取数据
        return dataProcessLibInfoDataClient.getInfoData(queryDto);
    }

    /**
     * 获取款式工序法分析部件新增的对象
     *
     * @param analysisId    分析id
     * @param modelAnalysis 模型分析
     * @param param         参数
     * @return {@link ModelAnalysisComponentAddDto}
     */
    private static ModelAnalysisComponentAddDto getModelAnalysisComponentAddDto(String analysisId, ModelAnalysis modelAnalysis, String param) {
        ModelAnalysisComponentAddDto addDto = new ModelAnalysisComponentAddDto();
        addDto.setModelId(modelAnalysis.getModelId());
        addDto.setAnalysisId(analysisId);
        addDto.setComponentId(param.split("-")[0]);
        addDto.setComponentName(param.split("-")[1]);
        return addDto;
    }

    /**
     * 获取款式工序分析更新的对象
     *
     * @param analysisProcessMap 分析过程图
     * @param easyPoiProcess     简单然后处理
     * @return {@link ModelAnalysisProcess}
     */
    private ModelAnalysisProcess getModelAnalysisProcessUpdateVo(Map<String, ModelAnalysisProcess> analysisProcessMap, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        ModelAnalysisProcess process = analysisProcessMap.get(easyPoiProcess.getProcessCode());
        process.setProcessName(easyPoiProcess.getProcessName());
        process.setProcessLevel(easyPoiProcess.getProcessLevel());
        process.setProcessLevelName(easyPoiProcess.getProcessLevelName());
        process.setClothingTypeCode(easyPoiProcess.getClothingTypeCode());
        process.setClothingTypeName(easyPoiProcess.getClothingTypeName());
        process.setComponent(easyPoiProcess.getComponent());
        process.setComponentName(easyPoiProcess.getComponentName());
        process.setWorkshop(easyPoiProcess.getWorkshop());
        process.setWorkshopNo(easyPoiProcess.getWorkshopNo());
        process.setWorkshopName(easyPoiProcess.getWorkshopName());
        process.setMachineType(easyPoiProcess.getMachineType());
        process.setMachineTypeName(easyPoiProcess.getMachineTypeName());
        process.setAnalysisTime(easyPoiProcess.getAnalysisTime());
        if (process.getAnalysisTime() != null) {
            process.setDrainageTime(new BigDecimal(process.getAnalysisTime()).multiply(new BigDecimal("0.7")).intValue());
        } else {
            process.setDrainageTime(0);
        }
        process.setStandTime(easyPoiProcess.getStandTime());
        process.setLeadTime(easyPoiProcess.getLeadTime());
        process.setWages(easyPoiProcess.getWages());
        process.setSortNumber(easyPoiProcess.getSortNum());
        process.setTimeAllowance(easyPoiProcess.getTimeAllowance());
        process.setOrderCoefficient(easyPoiProcess.getOrderCoefficient());
        process.setAbnormalTime(easyPoiProcess.getAbnormalTime());
        process.setMeasureTime(easyPoiProcess.getMeasureTime());
        process.setMeasurePrice(easyPoiProcess.getMeasurePrice());
        process.setAbnormalPrice(easyPoiProcess.getAbnormalPrice());
        process.setSecondStandPrice(easyPoiProcess.getSecondStandPrice());
        return process;
    }

    /**
     * 获取款式工序分析添加对象
     *
     * @param analysisId     分析id
     * @param articleNo      文章编号
     * @param modelAnalysis  模型分析
     * @param processLibMap  进程库映射
     * @param easyPoiProcess 简单然后处理
     * @return {@link ModelAnalysisProcessAddDto}
     */
    private ModelAnalysisProcessAddDto getModelAnalysisProcessAddDto(String analysisId, String articleNo, ModelAnalysis modelAnalysis, Map<String, DataProcessLibViewDto> processLibMap, EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        DataProcessLibViewDto dataProcessLibViewDto = null;
        if (CollUtil.isNotEmpty(processLibMap)) {
            dataProcessLibViewDto = processLibMap.get(easyPoiProcess.getProcessCode());
        }
        ModelAnalysisProcessAddDto addDto = new ModelAnalysisProcessAddDto();
        addDto.setModelId(modelAnalysis.getModelId());
        addDto.setAnalysisId(analysisId);
        addDto.setProcessCode(easyPoiProcess.getProcessCode());
        addDto.setProcessName(easyPoiProcess.getProcessName());
        addDto.setProcessLevel(easyPoiProcess.getProcessLevel());
        addDto.setProcessLevelName(easyPoiProcess.getProcessLevelName());
        addDto.setClothingTypeCode(easyPoiProcess.getClothingTypeCode());
        addDto.setClothingTypeName(easyPoiProcess.getClothingTypeName());
        addDto.setComponent(easyPoiProcess.getComponent());
        addDto.setWorkshop(easyPoiProcess.getWorkshop());
        addDto.setWorkshopNo(easyPoiProcess.getWorkshopNo());
        addDto.setMachineType(easyPoiProcess.getMachineType());
        addDto.setAnalysisTime(easyPoiProcess.getAnalysisTime() == null ? 0 : easyPoiProcess.getAnalysisTime());
        if (addDto.getAnalysisTime() != null) {
            addDto.setDrainageTime(new BigDecimal(addDto.getAnalysisTime()).multiply(new BigDecimal("0.7")).intValue());
        } else {
            addDto.setDrainageTime(0);
        }
        addDto.setStandTime(easyPoiProcess.getStandTime());
        addDto.setLeadTime(easyPoiProcess.getLeadTime());
        addDto.setWages(easyPoiProcess.getWages());
        addDto.setComponentName(easyPoiProcess.getComponentName());
        addDto.setWorkshopName(easyPoiProcess.getWorkshopName());
        addDto.setMachineTypeName(easyPoiProcess.getMachineTypeName());
        addDto.setArticleNo(articleNo);
        addDto.setSortNumber(easyPoiProcess.getSortNum());
        addDto.setProcessStatus(AnalysisStatus.WAIT_EXAMINE.getCode());
        addDto.setTimeAllowance(easyPoiProcess.getTimeAllowance());
        addDto.setOrderCoefficient(easyPoiProcess.getOrderCoefficient());
        addDto.setAbnormalTime(easyPoiProcess.getAbnormalTime());
        addDto.setMeasureTime(easyPoiProcess.getMeasureTime());
        addDto.setMeasurePrice(easyPoiProcess.getMeasurePrice());
        addDto.setAbnormalPrice(easyPoiProcess.getAbnormalPrice());
        addDto.setSecondStandPrice(easyPoiProcess.getSecondStandPrice());
        addDto.setDifficultyLevel(easyPoiProcess.getDifficultyLevel());
        addDto.setWidthSite(easyPoiProcess.getTimeAllowance());
        if (dataProcessLibViewDto != null) {
            addDto.setKnittingCode(dataProcessLibViewDto.getKnittingCode());
            addDto.setKnittingName(dataProcessLibViewDto.getKnittingName());
            addDto.setStyleType(dataProcessLibViewDto.getStyleType());
            addDto.setProcessId(dataProcessLibViewDto.getId());
        }
        return addDto;
    }

    /**
     * 临时工序库新增对象赋值
     *
     * @param easyPoiProcess 简单然后处理
     * @return {@link DataProcessLibAddDto}
     */
    private DataProcessLibAddDto getDataProcessLibAddDto(EasyPoiModelAnalysisExistProcess easyPoiProcess) {
        DataProcessLibAddDto addDto = new DataProcessLibAddDto();
        addDto.setId(IdUtil.getSnowflakeNextIdStr());
        addDto.setProcessCode(easyPoiProcess.getProcessCode());
        addDto.setProcessName(easyPoiProcess.getProcessName());
        addDto.setMachineType(easyPoiProcess.getMachineType());
        addDto.setMachineName(easyPoiProcess.getMachineTypeName());
        addDto.setWorkshop(easyPoiProcess.getWorkshop());
        addDto.setWorkshopNo(easyPoiProcess.getWorkshopNo());
        addDto.setWorkshopName(easyPoiProcess.getWorkshopName());
        addDto.setClothingTypeCode(easyPoiProcess.getClothingTypeCode());
        addDto.setClothingTypeName(easyPoiProcess.getClothingTypeName());
        addDto.setAnalysisTime(easyPoiProcess.getAnalysisTime());
        if (easyPoiProcess.getAnalysisTime() != null) {
            addDto.setDrainageTime(BigDecimal.valueOf(easyPoiProcess.getAnalysisTime()).multiply(new BigDecimal("0.7")).intValue());
        } else {
            addDto.setDrainageTime(0);
        }
        addDto.setComponent(easyPoiProcess.getComponent());
        addDto.setComponentName(easyPoiProcess.getComponentName());
        addDto.setProcessLevel(easyPoiProcess.getProcessLevel());
        addDto.setStandTime(easyPoiProcess.getStandTime());
        addDto.setWages(easyPoiProcess.getWages());
        addDto.setDifficultyLevel(easyPoiProcess.getDifficultyLevel());
        addDto.setTimeAllowance(easyPoiProcess.getTimeAllowance());
        addDto.setOrderCoefficient(easyPoiProcess.getOrderCoefficient());
        addDto.setSecondStandPrice(easyPoiProcess.getSecondStandPrice());
        addDto.setAbnormalTime(easyPoiProcess.getAbnormalTime());
        addDto.setAbnormalPrice(easyPoiProcess.getAbnormalPrice());
        addDto.setMeasureTime(easyPoiProcess.getMeasureTime());
        addDto.setMeasurePrice(easyPoiProcess.getMeasurePrice());
        return addDto;
    }


    @Override
    public List<ModelAnalysisProcessViewDto> queryList(ModelAnalysisProcessQueryDto queryDto) {
        // 增加阶段对应的工序查询
        initStageQueryDto(queryDto);
        List<ModelAnalysisProcess> analysisProcessList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(analysisProcessList)) {
            return null;
        }
        List<ModelAnalysisProcessViewDto> viewDtoList = ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(analysisProcessList);

        // 根据顺序号正序排序 并排除序号为空的排在后面
        viewDtoList.sort((p1, p2) -> {
            // 如果第一个对象的sortNumber为空，排在后面
            if (p1.getSortNumber() == null) {
                return 1;
            }
            // 如果第二个对象的sortNumber为空，排在前面
            if (p2.getSortNumber() == null) {
                return -1;
            }
            // 都不为空时按序号正序排序
            return Integer.compare(p1.getSortNumber(), p2.getSortNumber());
        });

        initListResult(viewDtoList, queryDto);
        return viewDtoList;
    }

    /**
     *  初始化阶段对应的工序查询
     *
     * @param queryDto 查询参数
     */
    private void initStageQueryDto(ModelAnalysisProcessQueryDto queryDto) {
        if (queryDto.getStage() != null && StrUtil.isNotBlank(queryDto.getModelId())) {
            // 查询工序分析
            ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder()
                    .modelId(queryDto.getModelId()).stage(queryDto.getStage()).build());
            if (modelAnalysis != null) {
                queryDto.setAnalysisId(modelAnalysis.getId());
            }
        }
    }

    /**
     * 计算工价总额
     *
     * @param viewDtoList 查看dto列表
     * @return {@link List }<{@link TotalVO }>
     */
    @Override
    public List<TotalVO> querySumWages(List<ModelAnalysisProcessViewDto> viewDtoList) {
        List<TotalVO> returnList = new ArrayList<>();
        TotalVO totalVO = new TotalVO();
        totalVO.setTitle("工价合计：");
        if (CollUtil.isNotEmpty(viewDtoList)) {
            totalVO.setNumber(viewDtoList.stream().filter(i -> i.getWages() != null && DisableFlag.ABLE.getCode().equals(i.getDisableFlag()))
                    .map(ModelAnalysisProcessViewDto::getWages).reduce(BigDecimal.ZERO, BigDecimal::add).toPlainString());
        } else {
            totalVO.setNumber("0");
        }
        returnList.add(totalVO);
        return returnList;
    }

    /**
     * 查询款式工序分析第二阶段的工序
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    @Override
    public List<ModelAnalysisProcessViewDto> queryHttpList(ModelAnalysisProcessQueryDto queryDto) {
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(queryDto.getModelId())
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (modelAnalysis == null) {
            return null;
        }
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId())
                .articleNo(queryDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
        }
        return null;
    }

    /**
     * 根据主键，实现伪删除功能(停用)
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteById(String id) {

        return biz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>()
                .set(ModelAnalysisProcess::getDisableFlag, DisableFlag.DISABLE.getCode())
                .set(ModelAnalysisProcess::getUpdater, LoginHelper.getUserId())
                .set(ModelAnalysisProcess::getUpdateName, LoginHelper.getUsername())
                .set(ModelAnalysisProcess::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisProcess::getId, id));
    }


    /**
     * @Description: 通过主键列表对工序进行批量禁用
     * @Author: sxm
     * @Date: 2024/4/8 15:43
     */
    @Override
    public Boolean batchDelete(List<String> processIdList) {
        return biz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>().set(ModelAnalysisProcess::getDisableFlag, DisableFlag
                .DISABLE.getCode()).in(ModelAnalysisProcess::getId, processIdList));
    }

    /**
     * 按id对工序进行删除
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    @Override
    public void removeById(String id) {
        ModelAnalysisProcess modelAnalysisProcess = biz.queryById(id);
        if (modelAnalysisProcess == null) {
            throw new CheckedException("找不到需要删除的数据");
        }
        ModelAnalysis modelAnalysis = analysisBiz.queryById(modelAnalysisProcess.getAnalysisId());
        if (modelAnalysis == null) {
            throw new CheckedException("找不到对应的工序编排的记录");
        }
        RankQueryDto rankQueryDto = RankQueryDto.builder().build();
        if (StrUtil.isBlank(modelAnalysisProcess.getArticleNo()) && modelAnalysisProcess.getVersionNumber() != null) {
            // 查询版本
            List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder().analysisId(modelAnalysis.getId())
                    .versionNumber(modelAnalysisProcess.getVersionNumber()).build());
            if (CollUtil.isEmpty(analysisVersionList)) {
                throw new CheckedException("删除失败，找不到对应的版本信息");
            }
            List<String> articleNoList = analysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).toList();
            // 针对版本工序删除校验
            verifyUnderReview(modelAnalysis, analysisVersionList);
            rankQueryDto.setArticleNoList(articleNoList);
        } else {
            rankQueryDto.setArticleNo(modelAnalysisProcess.getArticleNo());
        }

        List<RankViewDto> rankList = rankClient.queryList(rankQueryDto);
        if (CollUtil.isNotEmpty(rankList)) {
            //对人机排位的状态进行校验
            List<RankViewDto> checkProductList = rankList.stream().filter(i -> !RankStatus.WAIT_ALLOCATION.getCode().equals(i.getStatus())).toList();
            if (CollUtil.isNotEmpty(checkProductList)) {
                throw new CheckedException("货号:" + modelAnalysisProcess.getArticleNo() + "在以下产线: " +
                        checkProductList.stream().map(RankViewDto::getLineName).collect(Collectors.joining(",")) + " 已开始生产，无法删除当前工序");
            }
            List<String> rankIdList = rankList.stream().map(RankViewDto::getId).toList();
            //删除对应人机工序流的工序
            rankProcessFlowClient.remove(RankProcessFlowQueryDto.builder().rankIdList(rankIdList).processCode(modelAnalysisProcess.getProcessCode()).build());
            //删除对应人机排位站位工序
            rankStationProcessClient.remove(RankStationProcessQueryDto.builder().rankIdList(rankIdList).processCode(modelAnalysisProcess.getProcessCode()).build());
        }

        //工序分析删除工序
        biz.delete(id);
    }

    /**
     * 通过主键列表对工序进行批量删除
     *
     * @param processIdList 进程id列表
     * @return {@link Boolean}
     */
    @Override
    public void batchRemove(List<String> processIdList) {
        List<ModelAnalysisProcess> modelAnalysisProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().idList(processIdList).build());
        if (CollUtil.isEmpty(modelAnalysisProcess)) {
            throw new CheckedException("找不到需要删除的数据");
        }
        //因为是从同一个货号的工序编排拿的数据，因此以下取数只需要使用第一条数据即可。
        ModelAnalysisProcess demoProcess = modelAnalysisProcess.get(0);

        ModelAnalysis modelAnalysis = analysisBiz.queryById(demoProcess.getAnalysisId());
        if (modelAnalysis == null) {
            throw new CheckedException("找不到对应的工序编排的记录");
        }

        RankQueryDto rankQueryDto = RankQueryDto.builder().build();
        if (StrUtil.isBlank(demoProcess.getArticleNo()) && demoProcess.getVersionNumber() != null) {
            // 查询版本
            List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder().analysisId(modelAnalysis.getId())
                    .versionNumber(demoProcess.getVersionNumber()).build());
            if (CollUtil.isEmpty(analysisVersionList)) {
                throw new CheckedException("删除失败，找不到对应的版本信息");
            }
            if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())){
                // 针对版本工序删除校验
                verifyUnderReview(modelAnalysis, analysisVersionList);
            }
            List<String> articleNoList = analysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).toList();
            rankQueryDto.setArticleNoList(articleNoList);
        } else {
            rankQueryDto.setArticleNo(demoProcess.getArticleNo());
        }
        List<RankViewDto> rankList = rankClient.queryList(rankQueryDto);
        if (CollUtil.isNotEmpty(rankList)) {
            //对人机排位的状态进行校验
            List<RankViewDto> checkProductList = rankList.stream().filter(i -> !RankStatus.WAIT_ALLOCATION.getCode().equals(i.getStatus())).toList();
            if (CollUtil.isNotEmpty(checkProductList)) {
                throw new CheckedException("货号:" + demoProcess.getArticleNo() + "在以下产线: " +
                        checkProductList.stream().map(RankViewDto::getLineName).collect(Collectors.joining(",")) + " 已开始生产，无法删除当前工序");
            }
            List<String> rankIdList = rankList.stream().map(RankViewDto::getId).toList();
            //要删除的工序代码列表
            List<String> processCodeList = modelAnalysisProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
            //删除对应人机工序流的工序
            rankProcessFlowClient.remove(RankProcessFlowQueryDto.builder().rankIdList(rankIdList).processCodeList(processCodeList).build());
            //删除对应人机排位站位工序
            rankStationProcessClient.remove(RankStationProcessQueryDto.builder().rankIdList(rankIdList).processCodeList(processCodeList).build());
        }
        biz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().in(ModelAnalysisProcess::getId, processIdList));
    }

    /**
     * 针对版本工序删除校验
     * @param modelAnalysis 工序分析
     * @param analysisVersionList 当前版本信息
     */
    private void verifyUnderReview(ModelAnalysis modelAnalysis, List<ModelAnalysisVersion> analysisVersionList) {

        // 工序分析删除工序需要校验当前版本的工序编排是否审核
        if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())){
            List<ModelAnalysis> modelAnalysisList = analysisBiz.queryList(ModelAnalysisQueryDto.builder()
                    .modelId(modelAnalysis.getModelId())
                    .suit(modelAnalysis.getSuit())
                    .stage(AnalysisStage.PROCESS_ARRANGE.getCode())
                    .build());

            List<String> produceArticleNoList = analysisVersionList.stream().map(ModelAnalysisVersion::getProduceArticleNo).toList();
            // 查询工序分析货号审核记录
            List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto
                    .builder()
                    .analysisId(modelAnalysisList.get(0).getId())
                    .produceArticleNoList(produceArticleNoList)
                    .auditStatus(BooleanEnum.YES.getIntCode())
                    .build());
            if (CollUtil.isNotEmpty(modelAnalysisOperateAudits)) {
                throw new CheckedException("当前版本:" + modelAnalysisOperateAudits.get(0).getProduceArticleNo() + "的工序编排阶段已审核，无法删除当前工序");
            }
        }

        // 校验是否已经派工
        List<ModelAnalysisDispatch> dispatches = modelAnalysisDispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder()
                .modelId(modelAnalysis.getModelId())
                .analysisId(modelAnalysis.getId())
                .statusList(List.of(DispatchStatus.FINISH.getCode(), DispatchStatus.ASSIGNED.getCode()))
                .versionNumber(analysisVersionList.get(0).getVersionNumber()).build());
        if (CollUtil.isNotEmpty(dispatches)) {
            List<String> dispatchTypeList = dispatches.stream()
                    .map(dispatch -> dispatch.getDispatchType() ? "车缝" : "配套")
                    .collect(Collectors.toList());
            throw new CheckedException("当前版本:" + analysisVersionList.get(0).getProduceArticleNo() + "已经在" + StringUtils.join(dispatchTypeList, ",") + "进行派工，无法删除当前工序");
        }

        // 校验工价创建是否提交
        List<ModelAnalysis> modelAnalysisList = analysisBiz.queryList(ModelAnalysisQueryDto.builder()
                .modelId(modelAnalysis.getModelId())
                .suit(modelAnalysis.getSuit())
                .stage(AnalysisStage.WAGES_CREATE.getCode())
                .build());
        if (CollUtil.isNotEmpty(modelAnalysisList)) {
            List<ModelAnalysisArticleStatus> modelAnalysisArticleStatuses = modelAnalysisArticleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder()
                    .analysisId(modelAnalysisList.get(0).getId())
                    .versionNumber(analysisVersionList.get(0).getVersionNumber())
                    .auditSubmitFlag(BooleanEnum.YES.getIntCode()).build());
            if (CollUtil.isNotEmpty(modelAnalysisArticleStatuses)) {
                throw new CheckedException("当前版本:" + analysisVersionList.get(0).getProduceArticleNo() + "的工价创建阶段已提交，无法删除当前工序");
            }
        }
    }


    /**
     * 查询分析研讨会
     *
     * @param modelAnalysisProcessQueryDto 模型分析过程查询dto
     * @return {@link List}<{@link ModelAnalysisWorkshopViewDto}>
     * @Description: 查询款式工序分析下的工段
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    @Override
    public List<ModelAnalysisWorkshopViewDto> queryAnalysisWorkshop(ModelAnalysisProcessQueryDto modelAnalysisProcessQueryDto) {
        List<ModelAnalysisProcess> modelAnalysisProcessList = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(modelAnalysisProcessQueryDto.getId()).approvedFlag(modelAnalysisProcessQueryDto.getApprovedFlag()).build());
        if (CollUtil.isEmpty(modelAnalysisProcessList)) {
            return null;
        }
        List<ModelAnalysisWorkshopViewDto> resultList = new ArrayList<>();

        Map<String, List<ModelAnalysisProcess>> map = modelAnalysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getWorkshop));
        map.forEach((workshop, list) -> {
            ModelAnalysisProcess analysisProcess = list.iterator().next();
            ModelAnalysisWorkshopViewDto dto = BeanUtil.copyProperties(analysisProcess, ModelAnalysisWorkshopViewDto.class);
            dto.setStatusName(AnalysisStatus.getNameByCode(dto.getProcessStatus()));
            resultList.add(dto);
        });
        return resultList;
    }


    /**
     * @Description: 查询款式工序分析工段下的工序
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    @Override
    public List<ModelAnalysisProcessByArticleNoViewDto> queryProcessByWorkshop(ModelAnalysisProcessByWorkshopPostVo postVo) {
        List<ModelAnalysisProcess> modelAnalysisProcessList = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(postVo.getAnalysisId()).eqWorkshop(postVo.getWorkshop()).build());
        if (CollUtil.isEmpty(modelAnalysisProcessList)) {
            return null;
        }
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtoList = ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcessList);

        Map<String, String> colorMap = new HashMap<>();
        List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelAnalysisProcessViewDtoList.iterator().next().getModelId()).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            colorMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));
        }

        List<ModelAnalysisProcessByArticleNoViewDto> result = new ArrayList<>();
        Map<String, List<ModelAnalysisProcessViewDto>> map = modelAnalysisProcessViewDtoList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getArticleNo));
        Map<String, String> finalColorMap = colorMap;
        map.forEach((articleNo, list) -> {
            result.add(ModelAnalysisProcessByArticleNoViewDto.builder().articleNo(articleNo).color(finalColorMap.get(articleNo)).processList(list).build());
        });
        return result;
    }

    @Override
    public List<ModelAnalysisProcessViewDto> queryAudited(ModelAnalysisProcessQueryDto queryDto) {
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().eqModelId(queryDto.getEqModelId())
                .modelIdList(queryDto.getModelIdList())
                .stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).build();
        List<ModelAnalysis> modelAnalyses = analysisBiz.queryList(analysisQueryDto);
        if (CollUtil.isEmpty(modelAnalyses)) {
            return null;
        }
        queryDto.setAnalysisIdList(modelAnalyses.stream().map(ModelAnalysis::getId).toList());
        queryDto.setDisableFlag(DisableFlag.ABLE.getCode());
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
        }
        return null;
    }

    /**
     * 批量保存工序
     *
     * @param addDto 添加dto模型分析
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchSaveProcess(ModelAnalysisAddDto addDto) {
        checkBatchSaveProcessParam(addDto);
        checkBatchSaveProcessCodeAndName(addDto);
        //批量保存的工序代码和名称去除前后空格
        addDto.getProcessList().forEach(process -> {
            process.setProcessCode(StrUtil.trim(process.getProcessCode()));
            process.setProcessName(StrUtil.trim(process.getProcessName()));
        });
        //校验批量添加的工序，工序名称是否存在重复
        checkBatchSaveProcessExistName(addDto);
        //校验批量添加的工序，工序代码是否存在重复
        checkBatchSaveProcessExistCode(addDto);
        //1. 查询工序编排当前已有工序并做校验
        int costSortNumber = 1;
        costSortNumber = checkAndGetMaxCostSortNum(addDto, costSortNumber);

        //2. 写入工序编排
        //获取款式信息
        Model model = modelBiz.queryById(addDto.getModelId());
        DataComponentViewDto component = null;
        if (StrUtil.isNotBlank(addDto.getComponent())) {
            component = dataComponentClient.queryById(addDto.getComponent());
        }
        //获取吊挂工段的信息
        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryModel(DataWorkshopQueryDto.builder().eqName("吊挂").build());

        //2.1 从临时工序库获取键值对
        List<ModelAnalysisProcessAddDto> existProcessList = addDto.getProcessList().stream().filter(i -> Boolean.TRUE.equals(i.getExistFlag())).toList();
        Map<String, DataProcessLibViewDto> existsDataProcessMap = checkAndGetExistDataProcess(existProcessList);

        //3. 写入临时工序库
        List<ModelAnalysisProcessAddDto> processLibInsertList = addDto.getProcessList().stream().filter(i -> Boolean.FALSE.equals(i.getExistFlag())).toList();
        List<DataProcessLibAddDto> batchAddList = new ArrayList<>();
        for (ModelAnalysisProcessAddDto dto : processLibInsertList) {
            DataProcessLibAddDto tmpAdd = getDataProcessLibAddDto(dto, model, component);
            batchAddList.add(tmpAdd);
        }
        Map<String, DataProcessLibAddDto> dataProcessMap = null;
        if (CollUtil.isNotEmpty(batchAddList)) {
            dataProcessMap = batchAddList.stream().collect(Collectors.toMap(DataProcessLibAddDto::getProcessName, Function.identity()));
        }
        //插入临时数据
        for (ModelAnalysisProcessAddDto processAddDto : addDto.getProcessList()) {
            costSortNumber = getCostSortNumber(addDto, processAddDto, costSortNumber, model, component, dataWorkshopViewDto, existsDataProcessMap, dataProcessMap);
        }
        biz.batchAdd(addDto.getProcessList());
        //工序编排对应货号状态已审核同步到工价创建中去
        addProcessSyncWagesCreate(addDto);


        //重排顺序号
        resolveSortNum(addDto);
        //插入临时工序库
        if (CollUtil.isNotEmpty(batchAddList)) {
            dataProcessLibClient.batchAddProcessLib(batchAddList);
        }
        return true;
    }

    /**
     * 工序编排对应货号状态已审核同步到工价创建中去
     *
     * @param addDto
     */
    private void addProcessSyncWagesCreate(ModelAnalysisAddDto addDto) {
        //工序编排对应货号状态已审核同步到工价创建中去
        String analysisId = addDto.getAnalysisId();
        ModelAnalysis modelAnalysisCheck = analysisBiz.queryById(analysisId);
        ModelAnalysisOperateAudit analysisOperateAudit = modelAnalysisOperateAuditBiz.queryByModel(ModelAnalysisOperateAuditQueryDto.builder().articleNo(addDto.getArticleNo()).analysisId(addDto.getAnalysisId()).build());
        //工序编排新增工序校验
        if (modelAnalysisCheck.getStage().equals(AnalysisStage.PROCESS_ARRANGE.getCode()) && analysisOperateAudit.getAuditStatus().equals(AnalysisOperateAuditStatus.YES.getCode())) {
            //查询工序分析对应的工价创建货号
            ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().modelId(addDto.getModelId()).stage(AnalysisStage.WAGES_CREATE.getCode()).build());
            if (Objects.nonNull(modelAnalysis)) {
                //工价创建货号状态表
                List<ModelAnalysisArticleStatus> articleStatuses = modelAnalysisArticleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder().analysisId(modelAnalysis.getId()).articleNo(addDto.getArticleNo()).build());
                if (Objects.nonNull(articleStatuses)) {
                    //新增工价创建工序
                    List<ModelAnalysisProcessAddDto> analysisProcessAddDtos = BeanUtil.copyToList(addDto.getProcessList(), ModelAnalysisProcessAddDto.class);
                    analysisProcessAddDtos.forEach(process -> {
                        process.setAnalysisId(modelAnalysis.getId());
                    });
                    biz.batchAdd(analysisProcessAddDtos);

                    //更新工序推送状态
                    articleStatuses.forEach(f -> f.setProcessArrangeStatus(Boolean.TRUE));
                    modelAnalysisArticleStatusBiz.updateBatchById(articleStatuses);
                }
            }
        }
    }

    private static int getCostSortNumber(ModelAnalysisAddDto addDto, ModelAnalysisProcessAddDto processAddDto, int costSortNumber, Model model, DataComponentViewDto component, DataWorkshopViewDto dataWorkshopViewDto, Map<String, DataProcessLibViewDto> existsDataProcessMap, Map<String, DataProcessLibAddDto> dataProcessMap) {
        processAddDto.setAnalysisId(addDto.getAnalysisId());
        processAddDto.setArticleNo(addDto.getArticleNo());
        processAddDto.setModelId(addDto.getModelId());
        processAddDto.setCostSortNumber(costSortNumber);
        costSortNumber++;
        if (model != null) {
            processAddDto.setStyleType(model.getStyleClassifyId());
            processAddDto.setStyleTypeName(model.getStyleClassifyName());
            processAddDto.setKnittingCode(model.getKnitWovenDictionaryDetailCode());
            processAddDto.setKnittingName(model.getKnitWovenDictionaryDetailName());
        }
        if (component != null) {
            processAddDto.setComponent(component.getId());
            processAddDto.setComponentName(component.getName());
        }
        if (dataWorkshopViewDto != null) {
            processAddDto.setWorkshop(dataWorkshopViewDto.getId());
            processAddDto.setWorkshopNo(dataWorkshopViewDto.getCode());
            processAddDto.setWorkshopName(dataWorkshopViewDto.getName());
        }
        if (Boolean.TRUE.equals(processAddDto.getExistFlag())) {
            if (CollUtil.isNotEmpty(existsDataProcessMap) && existsDataProcessMap.containsKey(processAddDto.getProcessCode())) {
                processAddDto.setProcessId(existsDataProcessMap.get(processAddDto.getProcessCode()).getId());
            }
        }
        if (Boolean.FALSE.equals(processAddDto.getExistFlag())) {
            if (CollUtil.isNotEmpty(dataProcessMap)) {
                DataProcessLibAddDto dto = dataProcessMap.get(processAddDto.getProcessName());
                if (dto != null) {
                    processAddDto.setProcessId(dto.getId());
                }
            }
        }
        return costSortNumber;
    }

    private static DataProcessLibAddDto getDataProcessLibAddDto(ModelAnalysisProcessAddDto dto, Model model, DataComponentViewDto component) {
        DataProcessLibAddDto tmpAdd = new DataProcessLibAddDto();
        tmpAdd.setId(IdUtil.getSnowflakeNextIdStr());
        tmpAdd.setProcessCode(dto.getProcessCode());
        tmpAdd.setProcessName(dto.getProcessName());
        if (model != null) {
            tmpAdd.setStyleType(model.getStyleClassifyId());
            tmpAdd.setKnittingCode(model.getKnitWovenDictionaryDetailCode());
            tmpAdd.setKnittingName(model.getKnitWovenDictionaryDetailName());
        }
        if (component != null) {
            tmpAdd.setComponent(component.getId());
            tmpAdd.setComponentName(component.getName());
        }
        return tmpAdd;
    }

    private void resolveSortNum(ModelAnalysisAddDto addDto) {
        List<ModelAnalysisProcess> resolveProcessList = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).articleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(resolveProcessList)) {
            resolveProcessList = resolveProcessList.stream().filter(i -> i.getWorkshopName().equals(DefaultWorkShop.DG.getName())).toList();
            List<String> processList = addDto.getProcessList().stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList();
            boolean hasUpdates = false;
            for (ModelAnalysisProcessAddDto insertProcess : addDto.getProcessList()) {
                for (ModelAnalysisProcess tmpResolveProcess : resolveProcessList) {
                    if (processList.contains(tmpResolveProcess.getProcessCode())) {
                        continue;
                    }
                    if (tmpResolveProcess.getSortNumber() >= insertProcess.getSortNumber()) {
                        tmpResolveProcess.setSortNumber(tmpResolveProcess.getSortNumber() + 1);
                        hasUpdates = true;
                    }
                }
            }
            if (hasUpdates) {
                for (ModelAnalysisProcess process : resolveProcessList) {
                    if (process.getSortNumber() != null) {
                        biz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>()
                                .set(ModelAnalysisProcess::getSortNumber, process.getSortNumber())
                                .eq(ModelAnalysisProcess::getId, process.getId()));
                    }
                }
            }
        }
    }

    private Map<String, DataProcessLibViewDto> checkAndGetExistDataProcess(List<ModelAnalysisProcessAddDto> existProcessList) {
        Map<String, DataProcessLibViewDto> existsDataProcessMap = null;
        if (CollUtil.isNotEmpty(existProcessList)) {
            List<String> existProcessCodeList = existProcessList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList();
            if (CollUtil.isNotEmpty(existProcessCodeList)) {
                List<DataProcessLibViewDto> existDataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(existProcessCodeList).build());

                if (CollUtil.isNotEmpty(existDataProcessList)) {
                    List<String> checkErrorMsg = new ArrayList<>();
                    existDataProcessList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
                        if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                            checkErrorMsg.add(tmpProcessCode);
                        }
                    });
                    if (CollUtil.isNotEmpty(checkErrorMsg)) {
                        throw new CheckedException("工序代码:" + String.join(",", checkErrorMsg) + " 在临时工序库存在重复，请将临时工序库工序的同代码工序处理完成之后在进行后续操作");
                    }
                    existsDataProcessMap = existDataProcessList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
                }
            }
        }
        return existsDataProcessMap;
    }

    private int checkAndGetMaxCostSortNum(ModelAnalysisAddDto addDto, int costSortNumber) {
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(addDto.getAnalysisId())
                .articleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            int maxCostSortNum = modelAnalysisProcesses.stream().filter(i -> i.getCostSortNumber() != null).mapToInt(ModelAnalysisProcess::getCostSortNumber).max().orElse(0);
            costSortNumber = costSortNumber + maxCostSortNum;
            List<ModelAnalysisProcessAddDto> existProcess = addDto.getProcessList().stream().filter(i -> modelAnalysisProcesses.stream().anyMatch(j -> j.getProcessName().equals(i.getProcessName()))).toList();
            if (CollUtil.isNotEmpty(existProcess)) {
                throw new CheckedException("工序:" + existProcess.stream().map(ModelAnalysisProcessAddDto::getProcessName).collect(Collectors.joining(",")) + " 在工序编排中已存在");
            }
            List<ModelAnalysisProcessAddDto> existProcessCode = addDto.getProcessList().stream().filter(i -> modelAnalysisProcesses.stream().anyMatch(j -> j.getProcessCode().equals(i.getProcessCode()))).toList();
            if (CollUtil.isNotEmpty(existProcessCode)) {
                throw new CheckedException("工序编码:" + existProcessCode.stream().map(i -> i.getProcessName() + "(" + i.getProcessCode() + ")").collect(Collectors.joining(",")) + " 在工序编排中已存在");
            }
        }
        return costSortNumber;
    }

    private static void checkBatchSaveProcessExistCode(ModelAnalysisAddDto addDto) {
        List<String> codeErrorMsg = new ArrayList<>();
        addDto.getProcessList().stream().collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessCode)).forEach((processCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                codeErrorMsg.add(processCode);
            }
        });
        if (CollUtil.isNotEmpty(codeErrorMsg)) {
            throw new CheckedException("工序代码:" + String.join(",", codeErrorMsg) + " 批量添加时存在重复");
        }
    }

    private static void checkBatchSaveProcessExistName(ModelAnalysisAddDto addDto) {
        List<String> errorMsg = new ArrayList<>();
        addDto.getProcessList().stream().collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessName)).forEach((processName, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorMsg.add(processName);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("工序:" + String.join(",", errorMsg) + " 批量添加时存在重复");
        }
    }

    private static void checkBatchSaveProcessCodeAndName(ModelAnalysisAddDto addDto) {
        List<ModelAnalysisProcessAddDto> checkNameList = addDto.getProcessList().stream().filter(i -> i.getProcessName().toCharArray().length > 20).toList();
        if (CollUtil.isNotEmpty(checkNameList)) {
            throw new CheckedException("工序名称:" + checkNameList.stream().map(ModelAnalysisProcessAddDto::getProcessName).toList() + " 超过了20个字符，无法保存");
        }
        List<ModelAnalysisProcessAddDto> checkCodeList = addDto.getProcessList().stream().filter(i -> i.getProcessCode().toCharArray().length > 10).toList();
        if (CollUtil.isNotEmpty(checkCodeList)) {
            throw new CheckedException("工序名称:" + checkCodeList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList() + " 超过了10个字符，无法保存");
        }
    }

    private static void checkBatchSaveProcessParam(ModelAnalysisAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcessList())) {
            throw new CheckedException("批量保存工序不能为空");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId())) {
            throw new CheckedException("工序编排主键不能为空");
        }
        if (StrUtil.isBlank(addDto.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
    }

    /**
     * 查询款式工序分析部件
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisComponentViewDto }>
     */
    @Override
    public List<ModelAnalysisComponentViewDto> queryComponent(ModelAnalysisQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("工序编排主键不能为空");
        }
        if (StrUtil.isBlank(queryDto.getArticleNo()) && queryDto.getVersionNumber() == null) {
            throw new CheckedException("货号或者版本号不能为空");
        }
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(queryDto.getAnalysisId()).articleNo(queryDto.getArticleNo()).versionNumber(queryDto.getVersionNumber()).build());
        if (CollUtil.isEmpty(modelAnalysisProcesses)) {
            return null;
        }
        List<ModelAnalysisComponentViewDto> returnList = new ArrayList<>();
        modelAnalysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getComponent)).forEach((component, tmpList) -> {
            ModelAnalysisComponentViewDto tmpView = new ModelAnalysisComponentViewDto();
            tmpView.setComponentId(component);
            tmpView.setComponentName(tmpList.get(0).getComponentName());
            returnList.add(tmpView);
        });
        return returnList;
    }

    /**
     * 导出工价创建的表格
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportProcessWages(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }

        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("款式工序分析主键不能为空");
        }
        //1. 获取款式工序主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(queryDto.getAnalysisId());
        //1.1 获取款式信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //2. 获取款式工序分析当前货号的工序数据
        ModelAnalysisProcessQueryDto param = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(queryDto.getAnalysisId())
                .articleNo(queryDto.getArticleNo()).build();
        param.setEqComponent(queryDto.getComponent());
        param.setEqWorkshop(queryDto.getWorkshop());
        param.setProcessCode(queryDto.getProcessCode());
        param.setProcessName(queryDto.getProcessName());
        param.setDisableFlag(queryDto.getDisableFlag());
        param.setAnalysisId(queryDto.getAnalysisId());
        param.setVersionNumber(queryDto.getVersionNumber());
        param.setSortColumn("+disable_flag,+cost_sort_number");
        List<ModelAnalysisProcessViewDto> viewDtoList = this.queryList(param);
        //3. 拼装数据
        List<ModelAnalysisProcessWagesExportVo> exportList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2WagesExportList(viewDtoList);
        //导出excel
        ExcelUtil.exportExcel(exportList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                ModelAnalysisProcessWagesExportVo.class, response);
    }

    /**
     *  工价创建的表格
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportVersionProcessWages(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        if (queryDto.getVersionNumber() == null) {
            throw new CheckedException("版本号不能为空");
        }
        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("款式工序分析主键不能为空");
        }
        //1. 获取款式工序主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(queryDto.getAnalysisId());
        //1.1 获取款式信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //2. 获取款式工序分析当前货号的工序数据
        ModelAnalysisProcessQueryDto param = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(queryDto.getAnalysisId())
                .articleNo(queryDto.getArticleNo()).build();
        param.setEqComponent(queryDto.getComponent());
        param.setEqWorkshop(queryDto.getWorkshop());
        param.setProcessCode(queryDto.getProcessCode());
        param.setProcessName(queryDto.getProcessName());
        param.setDisableFlag(queryDto.getDisableFlag());
        param.setAnalysisId(queryDto.getAnalysisId());
        param.setVersionNumber(queryDto.getVersionNumber());
        param.setSortColumn("+disable_flag,+cost_sort_number");
        List<ModelAnalysisProcessViewDto> viewDtoList = this.queryList(param);
        //3. 拼装数据
        List<ModelVersionProcessWagesExportVo> exportList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2VersionExportList(viewDtoList);
        //导出excel
        ExcelUtil.exportExcel(exportList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                ModelVersionProcessWagesExportVo.class, response);
    }

    /**
     *  默认查询工序分析阶段的工序信息
     * @param queryDto
     * @return
     */
    @Override
    public List<ModelAnalysisProcessViewDto> queryDefaultStageProcessList(ModelAnalysisProcessQueryDto queryDto) {
        List<ModelAnalysis> modelAnalyses = analysisBiz.queryList(ModelAnalysisQueryDto.builder()
                .modelId(queryDto.getModelId())
                .stage(queryDto.getStage()).build());

        if (CollUtil.isEmpty(modelAnalyses)){
            return new ArrayList<>();
        }

        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().modelId(queryDto.getModelId())
                .articleNo(queryDto.getArticleNo())
                .analysisId(modelAnalyses.get(0).getId())
                .neWorkshopName(WorkshopCodeEnum.DG.getName())
                .workshopNo(queryDto.getWorkshopNo())
                .disableFlag(DisableFlag.ABLE.getCode())
                .build());

        if (CollUtil.isEmpty(modelAnalysisProcesses)){
            return new ArrayList<>();
        }
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
        return modelAnalysisProcessViewDtos;
    }

    /**
     * 更新款式工序法分析工序顺序号(支持顺延)
     * @param modifyDto 更新款式工序法分析工序表dto
     * @return 修改结果
     */
    @Override
    public Boolean taUpdateSortNumber(ModelAnalysisProcessModifyDto modifyDto) {
        // 查询当前款式工序分析及当前版本下的工序数据
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(modifyDto.getAnalysisId())
                .versionNumber(modifyDto.getVersionNumber())
                .build());
        // 当前提交的顺序号
        Integer sortNumber = modifyDto.getSortNumber();
        ModelAnalysisProcess analysisProcess = biz.queryById(modifyDto.getId());
        // 和原序号相等不需要更新
        if (analysisProcess.getSortNumber() == sortNumber){
            return Boolean.TRUE;
        }
        // 判断当前顺序号后面是否有相等序号的数据 (需要往后顺延)
        List<ModelAnalysisProcess> modelAnalysisProcessList = modelAnalysisProcesses.stream().filter(modelAnalysisProcess -> modelAnalysisProcess.getSortNumber() != null
                && modelAnalysisProcess.getSortNumber() == sortNumber).toList();

        if (CollUtil.isNotEmpty(modelAnalysisProcessList)) {
            List<ModelAnalysisProcess> updateSortNumberList = modelAnalysisProcesses.stream().filter(modelAnalysisProcess -> modelAnalysisProcess.getSortNumber() != null
                    && modelAnalysisProcess.getSortNumber() >= sortNumber).toList();
            updateSortNumberList.forEach(modelAnalysisProcess -> modelAnalysisProcess.setSortNumber(modelAnalysisProcess.getSortNumber() + 1));
            if (CollUtil.isNotEmpty(updateSortNumberList)) {
                biz.updateBatchById(updateSortNumberList);
            }
        }
        return biz.update(modifyDto);
    }

    /**
     *  工价创建的表格
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    private void excelProcessWages(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("款式工序分析主键不能为空");
        }
        //1. 获取款式工序主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryById(queryDto.getAnalysisId());
        //1.1 获取款式信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //2. 获取款式工序分析当前货号的工序数据
        ModelAnalysisProcessQueryDto param = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(queryDto.getAnalysisId())
                .articleNo(queryDto.getArticleNo()).build();
        param.setEqComponent(queryDto.getComponent());
        param.setEqWorkshop(queryDto.getWorkshop());
        param.setProcessCode(queryDto.getProcessCode());
        param.setProcessName(queryDto.getProcessName());
        param.setDisableFlag(queryDto.getDisableFlag());
        param.setAnalysisId(queryDto.getAnalysisId());
        param.setVersionNumber(queryDto.getVersionNumber());
        param.setSortColumn("+disable_flag,+cost_sort_number");
        List<ModelAnalysisProcessViewDto> viewDtoList = this.queryList(param);
        //3. 拼装数据
        List<ModelAnalysisProcessWagesExportVo> exportList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2WagesExportList(viewDtoList);
        //导出excel
        ExcelUtil.exportExcel(exportList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                ModelAnalysisProcessWagesExportVo.class, response);
    }

    /**
     * 清空基准时间，异常事件，测定事件，异常单价，工序等级等
     *
     * @param addDto 添加dto
     */
    @Override
    public void clearData(ModelAnalysisProcessAddDto addDto) {
        //获取货号主表数据
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder()
                .eqAnalysisId(addDto.getAnalysisId()).eqArticleNo(addDto.getArticleNo()).versionNumber(addDto.getVersionNumber()).build());
        LambdaUpdateWrapper<ModelAnalysisProcess> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.in(ModelAnalysisProcess::getId, addDto.getAnalysisProcessIdList());
        //基准时间
        if (ClearData.BASIC_TIME.getCode().equals(addDto.getClearDataType())) {
            updateWrapper.set(ModelAnalysisProcess::getAnalysisTime, null);
            updateWrapper.set(ModelAnalysisProcess::getStandTime, null);
            updateWrapper.set(ModelAnalysisProcess::getLeadTime, null);
            updateWrapper.set(ModelAnalysisProcess::getWages, null);
        }
        if (ClearData.ABNORMAL_TIME.getCode().equals(addDto.getClearDataType())) {
            updateWrapper.set(ModelAnalysisProcess::getAbnormalTime, null);
            updateWrapper.set(ModelAnalysisProcess::getStandTime, null);
            updateWrapper.set(ModelAnalysisProcess::getLeadTime, null);
            updateWrapper.set(ModelAnalysisProcess::getWages, null);
        }
        if (ClearData.MEASURE_TIME.getCode().equals(addDto.getClearDataType())) {
            updateWrapper.set(ModelAnalysisProcess::getMeasureTime, null);
            updateWrapper.set(ModelAnalysisProcess::getMeasurePrice, null);
        }
        if (ClearData.ABNORMAL_PRICE.getCode().equals(addDto.getClearDataType())) {
            updateWrapper.set(ModelAnalysisProcess::getAbnormalPrice, null);
            updateWrapper.set(ModelAnalysisProcess::getWages, null);
        }
        if (ClearData.PROCESS_LEVEL.getCode().equals(addDto.getClearDataType())) {
            updateWrapper.set(ModelAnalysisProcess::getProcessLevel, null);
            updateWrapper.set(ModelAnalysisProcess::getProcessLevelName, null);
            updateWrapper.set(ModelAnalysisProcess::getStandTime, null);
            updateWrapper.set(ModelAnalysisProcess::getWages, null);
            updateWrapper.set(ModelAnalysisProcess::getDifficultyLevel, null);
        }
        //异常时间
        biz.update(updateWrapper);
        //更新主表的更新人和更新时间
        modelAnalysisArticleStatusBiz.update(new LambdaUpdateWrapper<ModelAnalysisArticleStatus>()
                .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                .set(BaseEntity::getUpdateName, LoginHelper.getUsername())
                .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisArticleStatus::getId, articleStatus.getId()));
    }

    /**
     * 批量修改工序等级
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdateProcessLevel(ModelAnalysisProcessAddDto addDto) {
        if (StrUtil.isBlank(addDto.getProcessLevel())) {
            throw new CheckedException("请选择工序等级");
        }
        if (CollUtil.isEmpty(addDto.getAnalysisProcessIdList())) {
            throw new CheckedException("请选择工序");
        }
        DataProcessLevelViewDto dataProcessLevelViewDto = dataProcessLevelClient.queryById(addDto.getProcessLevel());
        if (null == dataProcessLevelViewDto) {
            throw new CheckedException("选择的工序等级不存在");
        }
        //获取货号主表记录
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder().eqArticleNo(addDto.getArticleNo())
                .eqAnalysisId(addDto.getAnalysisId()).versionNumber(addDto.getVersionNumber()).build());
        //1. 查询对应工序
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().idList(addDto.getAnalysisProcessIdList()).build());
        if (CollUtil.isEmpty(modelAnalysisProcesses)) {
            throw new CheckedException("选择的工序不存在");
        }
        //2. 更新工序等级，计算字段重新计算
        for (ModelAnalysisProcess process : modelAnalysisProcesses) {
            process.setProcessLevel(dataProcessLevelViewDto.getId());
            process.setProcessLevelName(dataProcessLevelViewDto.getName());
            process.setDifficultyLevel(dataProcessLevelViewDto.getCoefficient());
            process.setStandTime(commonLogic.computeStandTime(process.getStandTime() == null ? new BigDecimal(0) : new BigDecimal(process.getStandTime()), process.getAbnormalTime(), process.getTimeAllowance(), process.getDifficultyLevel()));
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(process.getStandTime() == null ? new BigDecimal(0) : new BigDecimal(process.getStandTime()), process.getAbnormalTime(), process.getTimeAllowance(), process.getDifficultyLevel());
            process.setWages(commonLogic.computeWage(process.getSecondStandPrice(), standTimeHasFloat, process.getOrderCoefficient(), process.getAbnormalPrice()));
            process.setMeasurePrice(commonLogic.computeMeasurePrice(process.getWages(), process.getMeasureTime()));
            process.setUpdater(LoginHelper.getUserId());
            process.setUpdateName(LoginHelper.getUsername());
            process.setUpdateTime(LocalDateTime.now());
        }
        //4. 做更新
        biz.updateBatchById(modelAnalysisProcesses);
        //5. 更新主表的更新人和更新时间
        modelAnalysisArticleStatusBiz.update(new LambdaUpdateWrapper<ModelAnalysisArticleStatus>()
                .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                .set(BaseEntity::getUpdateName, LoginHelper.getUsername())
                .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisArticleStatus::getId, articleStatus.getId()));
    }

    /**
     * 根据标识对需要计算的数据进行计算
     *
     * @param getVo 获取vo
     * @return {@link ModelAnalysisProcessGetVo }
     */
    @Override
    public ModelAnalysisProcessGetVo computeData(ModelAnalysisProcessGetVo getVo) {

        //基准时间||异常时间:计算排单时间，标准时间，工价，测定件资
        handleTime(getVo);
        //款宽放：计算标准时间，工价，测定件资
        if (ComputeColumn.TIME_ALLOWANCE.getCode().equals(getVo.getColumnName())) {
            handleData2(getVo);
        }
        //工序等级：计算难易系数赋值,标准时间，工价，测定件资，
        handleLevel(getVo);
        //秒标准工价 || 订单系数 || 异常单价 || 标准时间：工价，测定件资
        if (ComputeColumn.SECOND_STAND_PRICE.getCode().equals(getVo.getColumnName()) ||
                ComputeColumn.ORDER_COEFFICIENT.getCode().equals(getVo.getColumnName()) ||
                ComputeColumn.ABNORMAL_PRICE.getCode().equals(getVo.getColumnName()) ||
                ComputeColumn.STAND_TIME.getCode().equals(getVo.getColumnName())) {
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(getVo.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(getVo.getAnalysisTime()), getVo.getAbnormalTime(), getVo.getTimeAllowance(), getVo.getDifficultyLevel());
            getVo.setWages(commonLogic.computeWage(getVo.getSecondStandPrice(), standTimeHasFloat, getVo.getOrderCoefficient(), getVo.getAbnormalPrice()));
            getVo.setMeasurePrice(commonLogic.computeMeasurePrice(getVo.getWages(), getVo.getMeasureTime()));
        }
        //测定时间 || 工价：测定件资
        if (ComputeColumn.MEASURE_TIME.getCode().equals(getVo.getColumnName()) || ComputeColumn.WAGES.getCode().equals(getVo.getColumnName())) {
            getVo.setMeasurePrice(commonLogic.computeMeasurePrice(getVo.getWages(), getVo.getMeasureTime()));
        }
        return getVo;
    }

    private void handleLevel(ModelAnalysisProcessGetVo getVo) {
        if (ComputeColumn.PROCESS_LEVEL.getCode().equals(getVo.getColumnName())) {
            if (StrUtil.isBlank(getVo.getProcessLevel())) {
                throw new CheckedException("选择的工序等级存在异常，请重试");
            }
            DataProcessLevelViewDto dataProcessLevelViewDto = dataProcessLevelClient.queryById(getVo.getProcessLevel());
            if (null == dataProcessLevelViewDto) {
                throw new CheckedException("选择的工序等级不存在");
            }
            getVo.setProcessLevel(dataProcessLevelViewDto.getId());
            getVo.setProcessLevelName(dataProcessLevelViewDto.getName());
            getVo.setDifficultyLevel(dataProcessLevelViewDto.getCoefficient());
            handleData2(getVo);
        }
    }

    private void handleTime(ModelAnalysisProcessGetVo getVo) {
        if (ComputeColumn.ANALYSIS_TIME.getCode().equals(getVo.getColumnName()) || ComputeColumn.ABNORMAL_TIME.getCode().equals(getVo.getColumnName())) {
            getVo.setLeadTime(commonLogic.computeLeadTime(getVo.getAnalysisTime(), getVo.getAbnormalTime()));
            handleData2(getVo);
        }
    }

    private void handleData2(ModelAnalysisProcessGetVo getVo) {
        getVo.setStandTime(commonLogic.computeStandTime(getVo.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(getVo.getAnalysisTime()), getVo.getAbnormalTime(), getVo.getTimeAllowance(), getVo.getDifficultyLevel()));
        BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(getVo.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(getVo.getAnalysisTime()), getVo.getAbnormalTime(), getVo.getTimeAllowance(), getVo.getDifficultyLevel());
        getVo.setWages(commonLogic.computeWage(getVo.getSecondStandPrice(), standTimeHasFloat, getVo.getOrderCoefficient(), getVo.getAbnormalPrice()));
        getVo.setMeasurePrice(commonLogic.computeMeasurePrice(getVo.getWages(), getVo.getMeasureTime()));
    }

    /**
     * 工序编排一键添加默认工序
     *
     * @param addDto 添加dto
     */
    @Override
    public void simpleAddProcess(ModelAnalysisAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getDefaultProcessCodeList())) {
            throw new CheckedException("请选择默认工序");
        }
        List<String> defaultProcessCodeList = new ArrayList<>(addDto.getDefaultProcessCodeList());
        //获取款式工序分析主表数据
        ModelAnalysis modelAnalysis = analysisBiz.queryById(addDto.getAnalysisId());
        //查询款式数据
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //所有默认工序的工序列表
//        List<String> defaultProcessCodeList = Arrays.stream(DefaultProcess.values()).map(DefaultProcess::getCode).toList();

        //1.查询当前工序编排的所有工序
        List<ModelAnalysisProcess> processList = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(addDto.getAnalysisId()).articleNo(addDto.getArticleNo()).versionNumber(addDto.getVersionNumber()).build());

        int costSortNum = 1;
        int sortNum = 1;
        //2. 查询是否含有所有默认工序
        if (CollUtil.isNotEmpty(processList)) {
            costSortNum = processList.stream().mapToInt(ModelAnalysisProcess::getCostSortNumber).max().orElse(0) + 1;
            sortNum = processList.stream().filter(i -> i.getSortNumber() != null).mapToInt(ModelAnalysisProcess::getSortNumber).max().orElse(0) + 1;
            //已经存在的默认工序列表
            List<String> finalDefaultProcessCodeList = defaultProcessCodeList;
            List<String> existDefaultProcessCodeList = processList.stream().filter(i -> finalDefaultProcessCodeList.contains(i.getProcessCode())).map(ModelAnalysisProcess::getProcessCode).toList();
            //筛选出没有的默认工序
            if (CollUtil.isNotEmpty(existDefaultProcessCodeList)) {
                defaultProcessCodeList = defaultProcessCodeList.stream().filter(i -> !existDefaultProcessCodeList.contains(i)).toList();
            }
        }
        if (CollUtil.isEmpty(defaultProcessCodeList)) {
            throw new CheckedException("默认工序都已经添加过，请勿重复添加");
        }

        // 查询工段编码（吊挂的）
        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryModel(DataWorkshopQueryDto.builder()
                .code(WorkshopCodeEnum.DG.getCode()).build());
        if (workshopViewDto == null) {
            throw new CheckedException("未找到吊挂的工段编码");
        }

        //3. 筛选出没有的工序并添加
        List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(defaultProcessCodeList).build());
        List<ModelAnalysisProcessAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dataProcessList)) {
            for (DataProcessLibViewDto dataProcessLibViewDto : dataProcessList) {
                ModelAnalysisProcessAddDto tmpAddDto = new ModelAnalysisProcessAddDto();
                tmpAddDto.setModelId(modelAnalysis.getModelId());
                tmpAddDto.setAnalysisId(addDto.getAnalysisId());
                tmpAddDto.setArticleNo(addDto.getArticleNo());
                tmpAddDto.setVersionNumber(addDto.getVersionNumber());
                tmpAddDto.setProcessId(dataProcessLibViewDto.getId());
                tmpAddDto.setProcessCode(StrUtil.trim(dataProcessLibViewDto.getProcessCode()));
                tmpAddDto.setProcessName(StrUtil.trim(dataProcessLibViewDto.getProcessName()));
                tmpAddDto.setProcessLevel(dataProcessLibViewDto.getProcessLevel());
                tmpAddDto.setKnittingCode(dataProcessLibViewDto.getKnittingCode());
                tmpAddDto.setKnittingName(dataProcessLibViewDto.getKnittingName());
                tmpAddDto.setClothingTypeCode(dataProcessLibViewDto.getClothingTypeCode());
                tmpAddDto.setClothingTypeName(dataProcessLibViewDto.getClothingTypeName());
                tmpAddDto.setStyleType(model.getStyleClassifyId());
                tmpAddDto.setStyleTypeName(model.getStyleClassifyName());
                tmpAddDto.setComponent(dataProcessLibViewDto.getComponent());
                tmpAddDto.setWorkshop(workshopViewDto.getId());
                tmpAddDto.setWorkshopNo(workshopViewDto.getCode());
                tmpAddDto.setMachineType(dataProcessLibViewDto.getMachineType());
                tmpAddDto.setDifficultyLevel(dataProcessLibViewDto.getDifficultyLevel());
                tmpAddDto.setAnalysisTime(dataProcessLibViewDto.getAnalysisTime());
                tmpAddDto.setStandTime(dataProcessLibViewDto.getStandTime());
                tmpAddDto.setWages(dataProcessLibViewDto.getWages());
                tmpAddDto.setComponentName(dataProcessLibViewDto.getComponentName());
                tmpAddDto.setWorkshopName(workshopViewDto.getName());
                tmpAddDto.setMachineTypeName(dataProcessLibViewDto.getMachineName());
                tmpAddDto.setProcessLevelName(dataProcessLibViewDto.getProcessLevelName());
                tmpAddDto.setCostSortNumber(costSortNum);
                tmpAddDto.setSortNumber(sortNum);
                costSortNum++;
                sortNum++;
                tmpAddDto.setOrderCoefficient(model.getOrderCoefficient());
                tmpAddDto.setSecondStandPrice(model.getSecondStandPrice());
                tmpAddDto.setDisableFlag(DisableFlag.ABLE.getCode());
                tmpAddDto.setAbnormalTime(dataProcessLibViewDto.getAbnormalTime());
                tmpAddDto.setMeasureTime(dataProcessLibViewDto.getMeasureTime());
                tmpAddDto.setMeasurePrice(dataProcessLibViewDto.getMeasurePrice());
                tmpAddDto.setAbnormalPrice(dataProcessLibViewDto.getAbnormalPrice());
                addList.add(tmpAddDto);
            }
        }
        if (CollUtil.isNotEmpty(addList)) {
            biz.batchAdd(addList);
        }

    }

    /**
     * 配套工序维护
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void mobileAddProcess(ModelAnalysisAddDto addDto) {
        Model model = checkParam(addDto);
        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryById(addDto.getWorkshop());
        if (dataWorkshopViewDto == null) {
            throw new CheckedException("查询不到对应工段");
        }
        //查询货号
        String articleNo = addDto.getArticleNo();
        if (StrUtil.isBlank(articleNo)) {
            articleNo = getArticleNo(addDto);
            addDto.setArticleNo(articleNo);
        }
        // 校验报工时间
        checkDate(model, articleNo, dataWorkshopViewDto);

        //通过对应工段找到对应的部件
        String componentCode = getComponentCodeByWorkShopCode(dataWorkshopViewDto.getCode());

        DataComponentViewDto dataComponentViewDto = getComponentViewDto(componentCode);

        //需要添加的工序代码
        List<String> addProcessCodeList = addDto.getProcessList().stream().map(ModelAnalysisProcessAddDto::getProcessCode).filter(StrUtil::isNotBlank).toList();
        List<String> addProcessNameList = addDto.getProcessList().stream().map(ModelAnalysisProcessAddDto::getProcessName).filter(StrUtil::isNotBlank).toList();
        //通过款式查询工序分析的记录
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().stage(AnalysisStage.PROCESS_ANALYSIS.getCode())
                .eqModelId(addDto.getModelId()).build());
        if (modelAnalysis == null) {
            throw new CheckedException("查询不到对应工序分析的的记录");
        }
        List<AnalysisProcessDraftsAddDto> batchAddList = new ArrayList<>();
        //查询工序
        Map<String, DataProcessLibViewDto> dataPorcessLibMap = null;
        if (CollUtil.isNotEmpty(addProcessCodeList)) {
            List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(addProcessCodeList).build());
            if (CollUtil.isNotEmpty(dataProcessList)) {
                dataPorcessLibMap = dataProcessList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
            }
        }
        //获取工序分析草稿箱的最大成本顺序号
        int costSortNumber = 1;
        List<AnalysisProcessDrafts> processDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqArticleNo(articleNo).eqAnalysisId(modelAnalysis.getId()).build());
        if (CollUtil.isNotEmpty(processDrafts)) {
            costSortNumber = processDrafts.stream().filter(i -> i.getCostSortNumber() != null).mapToInt(AnalysisProcessDrafts::getCostSortNumber).max().orElse(1);
        }
        for (ModelAnalysisProcessAddDto saveProcess : addDto.getProcessList()) {
            AnalysisProcessDraftsAddDto tmpAdd = getAnalysisProcessDraftsAddDto(saveProcess, dataPorcessLibMap, dataWorkshopViewDto, dataComponentViewDto, articleNo, modelAnalysis, costSortNumber);
            batchAddList.add(tmpAdd);
            costSortNumber++;
        }
        //批量添加
        if (CollUtil.isNotEmpty(batchAddList)) {
            analysisProcessDraftsBiz.batchAdd(batchAddList);
        }
        //做通知
        messageNotice(addDto, dataWorkshopViewDto, model);

        // 模板和吊挂工段自动生成模板申请
        if ("MB".equals(dataWorkshopViewDto.getCode()) || "DG".equals(dataWorkshopViewDto.getCode())) {
            addTemplate(addDto, model, dataWorkshopViewDto, addProcessNameList);
        }

    }

    /**
     *  校验创建时间
     *
     * @param model 模型
     * @param articleNo 货号
     * @param dataWorkshopViewDto 工段
     */
    private void checkDate(Model model, String articleNo, DataWorkshopViewDto dataWorkshopViewDto) {
        // 校验改工段对应的工序添加是否需要冻结
        LocalDate today = LocalDate.now();
        // 根据当前的款式主键和货号查询对应的配套线外报工表
        List<ReportRecordCrop> reportRecordCropList = cropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(model.getId())
                .articleNo(articleNo).workshopCode(dataWorkshopViewDto.getCode()).build());
        if (CollUtil.isEmpty(reportRecordCropList)) {
            return;
        }
        //  默认去创建时间最早的数据然后跟当天毕竟对应，如果超过三天就提示
        ReportRecordCrop reportRecordCrop = reportRecordCropList.stream().min(Comparator.comparing(ReportRecordCrop::getCreateTime)).orElse(null);
        if (reportRecordCrop != null && reportRecordCrop.getCreateTime().toLocalDate().plusDays(3).isBefore(today)) {
            throw new CheckedException("货号：" + articleNo + "工序已被冻结不允许添加，如需添加请联系成本！");
        }

    }

    /**
     * 添加模板
     *
     * @param addDto              添加dto
     * @param model               模型
     * @param dataWorkshopViewDto 数据车间视图dto
     * @param addProcessNameList  添加进程名称列表
     * @author lifuhao
     * @date 2025/03/23 14:08:27
     */
    private void addTemplate(ModelAnalysisAddDto addDto, Model model, DataWorkshopViewDto dataWorkshopViewDto, List<String> addProcessNameList) {
        // 获取款式尺码
        List<String> sizeNameList = new ArrayList<>();
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(addDto.getModelId()).build());
        if (CollUtil.isNotEmpty(modelSizes)) {
            sizeNameList = modelSizes.stream().map(ModelSize::getDataSizeName).distinct().toList();
        }

        // 查询对应款式的加工方案分配表
        List<ModelWorkshopAllocationViewDto> modelWorkshopAllocationViewDtos = new ArrayList<>();
        List<ModelWorkSchemeGetVo> modelWorkSchemeGetVos = modelWorkSchemeService.querySchemeModelCode(ModelWorkSchemeAppQueryVo.builder().modelCode(model.getModelCode()).build());
        if (CollUtil.isNotEmpty(modelWorkSchemeGetVos)) {
            modelWorkshopAllocationViewDtos = modelWorkshopAllocationService.allocationListByWorkSchemeId(modelWorkSchemeGetVos.get(0).getId());
        }
        ModelWorkshopAllocationViewDto modelWorkshopAllocationViewDto = new ModelWorkshopAllocationViewDto();
        if ("MB".equals(dataWorkshopViewDto.getCode())) {
            modelWorkshopAllocationViewDto = modelWorkshopAllocationViewDtos.stream().filter(i -> i.getDataWorkshopCode().equals("MB")).findFirst().orElse(null);
        } else if ("DG".equals(dataWorkshopViewDto.getCode())) {
            modelWorkshopAllocationViewDto = modelWorkshopAllocationViewDtos.stream().filter(i -> i.getDataWorkshopCode().equals("DG")).findFirst().orElse(null);
        }

        //查询库里的流水号生成申请单号
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String tem = "Tem";
        int maxSerialNumber = getMaxSerialNumber(today);
        String appleNo = tem + today.format(formatter) + String.format("%03d", maxSerialNumber);

        ModelTemplateAddDto templateAddDto = ModelTemplateAddDto.builder().build();
        templateAddDto.setApplyNo(appleNo);
        templateAddDto.setModelId(model.getId());
        templateAddDto.setModelCode(model.getModelCode());
        templateAddDto.setBrandId(model.getBrandId());
        templateAddDto.setBrandName(model.getBrandName());
        templateAddDto.setStyleClassifyId(model.getStyleClassifyId());
        templateAddDto.setStyleClassifyName(model.getStyleClassifyName());
        templateAddDto.setQuarterCode(model.getQuarterDictionaryDetailCode());
        templateAddDto.setQuarterName(model.getQuarterDictionaryDetailName());
        templateAddDto.setSearchCriteria(model.getModelCode() + model.getStyleClassifyName());
        templateAddDto.setApplyType(0);
        templateAddDto.setDataStatus(TemplateStatusEnum.TO_BE_DESIGNED.getCode());
        templateAddDto.setApplyDate(LocalDate.now());
        // 计划时间默认当前时间往后推两天
        templateAddDto.setPlanFinishDate(LocalDate.now().plusDays(2));
        templateAddDto.setSerialNumber(maxSerialNumber);
        templateAddDto.setCreator(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserId() : null);
        templateAddDto.setCreateName(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserName() : null);
        templateAddDto.setUpdater(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserId() : null);
        templateAddDto.setUpdateName(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserName() : null);
        templateAddDto.setUpdateTime(LocalDateTime.now());
        modelWorkshopAllocationViewDto = modelWorkshopAllocationViewDtos.stream().filter(i -> i.getDataWorkshopCode().equals("WFYXH")).findFirst().orElse(null);
        templateAddDto.setCraftsmanId(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserId() : null);
        templateAddDto.setCreateName(modelWorkshopAllocationViewDto != null ? modelWorkshopAllocationViewDto.getAccountUserName() : null);
        String templateId = modelTemplateBiz.add(templateAddDto);


        String[] type = new String[]{"model", "machine_model"};
        List<ModelTemplateDetailAddDto> modelTemplateDetailAddDtos = new ArrayList<>();
        for (String t : type) {
            ModelTemplateDetailAddDto modelTemplateDetailAddDto = new ModelTemplateDetailAddDto();
            modelTemplateDetailAddDto.setTemplateId(appleNo);
            modelTemplateDetailAddDto.setTemplateId(templateId);
            modelTemplateDetailAddDto.setReceiveType(t);
            modelTemplateDetailAddDto.setPartCode("MB".equals(dataWorkshopViewDto.getCode()) ? "MB" : "ZJ");
            modelTemplateDetailAddDto.setPartName("MB".equals(dataWorkshopViewDto.getCode()) ? "模板机" : "专机");
            modelTemplateDetailAddDto.setMeasure(String.join(",", sizeNameList));
            modelTemplateDetailAddDto.setApplyNumber(1L);
            modelTemplateDetailAddDto.setMemo(String.join(",", addProcessNameList));
            modelTemplateDetailAddDto.setCreator(templateAddDto.getCreator());
            modelTemplateDetailAddDto.setCreateName(templateAddDto.getCreateName());
            modelTemplateDetailAddDto.setUpdater(templateAddDto.getUpdater());
            modelTemplateDetailAddDto.setUpdateName(templateAddDto.getUpdateName());
            modelTemplateDetailAddDto.setUpdateTime(templateAddDto.getUpdateTime());
            modelTemplateDetailAddDtos.add(modelTemplateDetailAddDto);
        }
        modelTemplateDetailBiz.batchAdd(modelTemplateDetailAddDtos);
    }


    /**
     * 查询主表流水号
     *
     * @param date
     * @return
     */
    private int getMaxSerialNumber(LocalDate date) {
        ModelTemplateQueryDto queryDto = ModelTemplateQueryDto.builder().applyDate(date).build();
        List<ModelTemplate> modelTemplates = modelTemplateBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelTemplates)) {
            return 1;
        } else {
            return modelTemplates.stream().mapToInt(ModelTemplate::getSerialNumber).max().orElse(0) + 1;
        }
    }

    private String getArticleNo(ModelAnalysisAddDto addDto) {
        List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(addDto.getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new CheckedException("当前款没有货号，请查验");
        }
        String articleNo = modelColourGroups.stream().min(Comparator.comparing(ModelColourGroup::getColourDictionaryDetailCode)).map(ModelColourGroup::getColourArticleNo).orElse(null);
        if (StrUtil.isBlank(articleNo)) {
            throw new CheckedException("获取不到色组一的货号");
        }
        return articleNo;
    }


    private DataComponentViewDto getComponentViewDto(String componentCode) {
        List<DataComponentViewDto> componentViewDtoList = dataComponentClient.queryList(DataComponentQueryDto.builder().eqCode(componentCode).build());
        if (CollUtil.isEmpty(componentViewDtoList)) {
            throw new CheckedException("查询不到对应的部件");
        }
        DataComponentViewDto dataComponentViewDto = componentViewDtoList.get(0);
        return dataComponentViewDto;
    }

    private void messageNotice(ModelAnalysisAddDto addDto, DataWorkshopViewDto dataWorkshopViewDto, Model model) {
        //获取通知人: 角色-成本核价、配套部经理、加工方案对应工段维护人
        List<String> recipientList = new ArrayList<>();
        //获取对应的加工方案工段的
        List<ModelWorkshopAllocation> allocationList = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqModelId(addDto.getModelId())
                .eqDataWorkshopCode(dataWorkshopViewDto.getCode()).build());
        if (CollUtil.isNotEmpty(allocationList)) {
            allocationList.sort(Comparator.comparing(BaseEntity::getCreateTime).reversed());
            if (StrUtil.isNotBlank(allocationList.get(0).getAccountUserId())) {
                recipientList.add(allocationList.get(0).getAccountUserId());
            }
        }

        List<String> noticeRoleNameList = getRoleNameList(dataWorkshopViewDto);
        //获取成本核价，配套部经理对应角色的用户
        List<AccountUserViewDto> noticeUserList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                .roleNameList(noticeRoleNameList).build());
        if (CollUtil.isNotEmpty(noticeUserList)) {
            recipientList.addAll(noticeUserList.stream().map(AccountUserViewDto::getId).toList());
        }
        //拼装消息主体
        if (CollUtil.isNotEmpty(recipientList)) {
            MessageAddDto tmpAdd = getMessageAddDto(addDto, model, dataWorkshopViewDto, recipientList);
            messageClient.addMessage(tmpAdd);
        }
    }


    private Model checkParam(ModelAnalysisAddDto addDto) {
        //校验款式
        if (StrUtil.isBlank(addDto.getModelId())) {
            throw new CheckedException("请选择款式");
        }
        //校验工段
        if (StrUtil.isBlank(addDto.getWorkshop())) {
            throw new CheckedException("请选择工段");
        }
        //校验工序
        if (CollUtil.isEmpty(addDto.getProcessList())) {
            throw new CheckedException("请添加工序");
        }
        //校验添加的是否存在重复工序
        List<ModelAnalysisProcessAddDto> checkRepetList = addDto.getProcessList().stream().filter(i -> StrUtil.isNotBlank(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(checkRepetList)) {
            List<String> errorMessage = new ArrayList<>();
            checkRepetList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessCode)).forEach((processCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    errorMessage.add(processCode);
                }
            });
            if (CollUtil.isNotEmpty(errorMessage)) {
                throw new CheckedException("工序:" + String.join(",", errorMessage) + "存在重复，请检查");
            }
        }
        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null) {
            throw new CheckedException("查询不到对应款式");
        }
        return model;
    }

    private MessageAddDto getMessageAddDto(ModelAnalysisAddDto addDto, Model model, DataWorkshopViewDto dataWorkshopViewDto, List<String> recipientList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(model.getTenantId());
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic("工序代码维护");
        String content = model.getModelCode() + " 款" + addDto.getArticleNo() + " 货号" + dataWorkshopViewDto.getName() + " 工段由" + LoginHelper.getNickname() +
                "人" + LocalDateTimeUtil.format(LocalDateTime.now(), "yyyy-MM-dd HH:mm:ss") + "时间维护完毕,请及时审核\n" +
                "工序信息:" + addDto.getProcessList().stream().map(i -> i.getProcessName() + "工序").collect(Collectors.joining("、"));
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.MAIL.getCode(), Channel.DING_TALK.getCode()));
        tmpAdd.setRecipientList(recipientList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        return tmpAdd;
    }

    private static List<String> getRoleNameList(DataWorkshopViewDto dataWorkshopViewDto) {
        List<String> noticeRoleNameList = new ArrayList<>();
        //默认的通知角色
        noticeRoleNameList.add(RoleEnum.CBH.getName());
        noticeRoleNameList.add(RoleEnum.PTBJL.getName());
        if (DefaultWorkShop.MB.getCode().equals(dataWorkshopViewDto.getCode())) {
            noticeRoleNameList.add(RoleEnum.MBZZ.getName());
            noticeRoleNameList.add(RoleEnum.GYS.getName());
            noticeRoleNameList.add(RoleEnum.MJY.getName());
        }
        if (DefaultWorkShop.PTZXW.getCode().equals(dataWorkshopViewDto.getCode())) {
            noticeRoleNameList.add(RoleEnum.GYS.getName());
        }
        return noticeRoleNameList;
    }

    private static AnalysisProcessDraftsAddDto getAnalysisProcessDraftsAddDto(ModelAnalysisProcessAddDto saveProcess, Map<String, DataProcessLibViewDto> dataPorcessLibMap, DataWorkshopViewDto dataWorkshopViewDto, DataComponentViewDto dataComponentViewDto, String articleNo, ModelAnalysis modelAnalysis, int costSortNumber) {
        AnalysisProcessDraftsAddDto tmpAdd = new AnalysisProcessDraftsAddDto();
        tmpAdd.setErrorFlag(1);
        tmpAdd.setErrorMessage("请补全缺失的属性。");
        if (StrUtil.isNotBlank(saveProcess.getProcessCode())) {
            if (CollUtil.isNotEmpty(dataPorcessLibMap) && dataPorcessLibMap.containsKey(saveProcess.getProcessCode())) {
                DataProcessLibViewDto tmpProcess = dataPorcessLibMap.get(saveProcess.getProcessCode());
                tmpAdd = AnalysisProcessDraftsMapper.INSTANCE.dataDto2ProductDto(tmpProcess);
                tmpAdd.setProcessId(tmpProcess.getId());
                tmpAdd.setErrorMessage(null);
                tmpAdd.setErrorFlag(0);
            }
        }
        tmpAdd.setProcessName(saveProcess.getProcessName());
        tmpAdd.setWorkshopCode(dataWorkshopViewDto.getId());
        tmpAdd.setWorkshopNo(dataWorkshopViewDto.getCode());
        tmpAdd.setWorkshopName(dataWorkshopViewDto.getName());
        tmpAdd.setComponentCode(dataComponentViewDto.getId());
        tmpAdd.setComponentName(dataComponentViewDto.getName());
        tmpAdd.setArticleNo(articleNo);
        tmpAdd.setAnalysisId(modelAnalysis.getId());
        tmpAdd.setCostSortNumber(costSortNumber);
        return tmpAdd;
    }

    /**
     * 工序维护查询
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @Override
    public List<ModelAnalysisProcessViewDto> queryProcessList(ModelAnalysisProcessQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getModelCode()) && StrUtil.isBlank(queryDto.getModelId())) {
            throw new CheckedException("款号不能为空");
        }
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        //通过款号获取款信息
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().notStageDictionaryDetailCodeList(
                dictCodeList).eqModelCode(queryDto.getModelCode()).id(queryDto.getModelId()).build());
        if (model == null) {
            throw new CheckedException("获取不到对应款号的信息");
        }
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(model.getId()).stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).build());
        if (modelAnalysis == null) {
            throw new CheckedException("获取不到对应款式工序分析的记录");
        }
        //通过款号获取第一个款号
        String articleNo = queryDto.getArticleNo();
        if (StrUtil.isBlank(articleNo)) {
            articleNo = getFirstArticleNo(model);
        }
        if (StrUtil.isBlank(articleNo)) {
            throw new CheckedException("当前款获取不到对应货号");
        }
        List<ModelAnalysisProcess> processList = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId())
                .articleNo(articleNo).eqWorkshopName(queryDto.getWorkshopName()).neWorkshopName(DefaultWorkShop.DG.getName()).build());
        //获取工序分析得记录
        return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(processList);
    }


    private String getFirstArticleNo(Model model) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .eqModelId(model.getId()).build());
        String articleNo = null;
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            articleNo = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getSort)).map(ModelColourGroup::getColourArticleNo).findFirst().orElse(null);
        }
        return articleNo;
    }

    @Override
    public void fixNewProcessTableData() {
        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().build());
        Map<String, DataWorkshopViewDto> dataWorkshopViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataWorkshopViewDtos)){
            dataWorkshopViewDtoMap = dataWorkshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));
        }

        // 分配修复工序编号为空的历史数据
        PageInfo<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtoPageInfo = biz.queryModelAnalysisProcessPage(ModelAnalysisProcessQueryDto.builder().isNullWorkshopNo(Boolean.TRUE).index(1).size(2000).build());
        if (modelAnalysisProcessViewDtoPageInfo != null){
            List<ModelAnalysisProcessViewDto> list = modelAnalysisProcessViewDtoPageInfo.getList();
            for (ModelAnalysisProcessViewDto modelAnalysisProcessViewDto : list) {
                if (dataWorkshopViewDtoMap.containsKey(modelAnalysisProcessViewDto.getWorkshop())){
                    modelAnalysisProcessViewDto.setWorkshopNo(dataWorkshopViewDtoMap.get(modelAnalysisProcessViewDto.getWorkshop()).getCode());
                }
            }
            List<ModelAnalysisProcess> modelAnalysisProcesses = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2EntityList(list);
            biz.updateBatchById(modelAnalysisProcesses);
        }

    }

    @Override
    public RestResult<String> fixNewProcessTableDataRemain() {
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().isNullWorkshopNo(Boolean.TRUE).build());
        return RestResult.success("剩下" + modelAnalysisProcesses.size()+ "条");
    }

    /**
     * 匹配对应的订单系数
     *
     * @param matchRatioVo
     * @return
     */
//    @Override
//    public Boolean matchOrderRatio(ModelAnalysisProcessMatchRatioVo matchRatioVo) {
//        //1.根据款式ID获取所有工序分析得记录
//        List<ModelAnalysisProcess> processList = biz.queryList(ModelAnalysisProcessQueryDto.builder()
//                .modelId(matchRatioVo.getModelId())
//                .build());
//        if (CollUtil.isEmpty(processList)){
//            throw new CheckedException("当前款暂无需要匹配的工段工序");
//        }
//
//        //2.查询当前款对应生产订单数量
//        Model model = modelBiz.queryById(matchRatioVo.getModelId());
//        if (model == null){
//            throw new CheckedException("获取不到对应款号信息");
//        }
//
//        //3.匹配工段工序对应订单系数
//        int orderCount = 0;
//        BigDecimal orderRatio = BigDecimal.ONE;
//
//        //后续补逻辑
////        if (1 == 0){
////            orderRatio = BigDecimal.ONE;
////        }
//
//        //4.初始化赋值订单系数
//        processList.forEach(process -> {
//            process.setOrderCoefficient(orderRatio);
//        });
//
//        //5.更新对应的工段工序系数
//        return biz.updateBatchById(processList);
//    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<ModelAnalysisProcessViewDto> list, ModelAnalysisProcessQueryDto queryDto) {
        if (CollUtil.isNotEmpty(list)) {

            List<String> idList = list.stream().map(ModelAnalysisProcessViewDto::getId).toList();
            Map<String, List<WorkFile>> workFileMap = commonLogic.getWorkFileMap(idList, WorkFileNode.PROCESS_ANALYSIS.getCode());

            boolean productRankFlag = true;
            if (StrUtil.isNotBlank(queryDto.getAnalysisId())) {
                //获取工序编排主表信息
                ModelAnalysis modelAnalysis = analysisBiz.queryById(queryDto.getAnalysisId());
                RankQueryDto rankQueryDto = RankQueryDto.builder().eqModelId(modelAnalysis.getModelId()).build();
                if (StrUtil.isBlank(queryDto.getArticleNo()) && queryDto.getVersionNumber() != null) {
                    // 查询版本
                    List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto
                            .builder().analysisId(queryDto.getAnalysisId()).versionNumber(queryDto.getVersionNumber()).build());
                    if (CollUtil.isNotEmpty(analysisVersionList)) {
                        List<String> articleNoList = analysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).distinct().toList();
                        rankQueryDto.setArticleNoList(articleNoList);
                    }
                } else {
                    rankQueryDto.setArticleNo(queryDto.getArticleNo());
                }
                if (modelAnalysis != null) {
                    //获取人机所有记录的键值对
                    List<RankViewDto> rankList = rankClient.queryList(rankQueryDto);
                    if (CollUtil.isNotEmpty(rankList)) {
                        List<RankViewDto> checkList = rankList.stream().filter(i -> !RankStatus.WAIT_ALLOCATION.getCode().equals(i.getStatus())).toList();
                        if (CollUtil.isNotEmpty(checkList)) {
                            productRankFlag = false;
                        }
                    }
                }
            }
            for (ModelAnalysisProcessViewDto viewDto : list) {
                initModelAnalysisProcessViewDto(viewDto, productRankFlag, workFileMap);
            }
        }
    }

    private static void initModelAnalysisProcessViewDto(ModelAnalysisProcessViewDto viewDto, boolean productRankFlag, Map<String, List<WorkFile>> workFileMap) {
        if (viewDto.getSortNumber() == null || viewDto.getSortNumber() == 0) {
            viewDto.setSortNumber(null);
        }
        if (viewDto.getDisableFlag() != null) {
            viewDto.setDisableFlagName(DisableFlag.getNameByCode(viewDto.getDisableFlag()));
        }
        if (viewDto.getProcessStatus() != null) {
            viewDto.setProcessStatusName(AnalysisStatus.getNameByCode(viewDto.getProcessStatus()));
        }
        if (viewDto.getSyncType() != null) {
            viewDto.setRowColorType(viewDto.getSyncType());
            viewDto.setRowBgColor(viewDto.getSyncType());
            viewDto.setSyncTypeName(AnalysisSyncType.getNameByCode(viewDto.getSyncType()));
        }
        if (DisableFlag.ABLE.getCode().equals(viewDto.getDisableFlag())) {
            viewDto.setBtnsStatus(0);
            viewDto.setColTextType(0);
            if (productRankFlag) {
                viewDto.setBtnsStatus(3);
            }
        }

        //工序类别
        if (StrUtil.isNotBlank(viewDto.getCategoryCode())) {
            viewDto.setCategoryCodeName(viewDto.getCategoryCode() + "-" + viewDto.getCategoryName());
        }

        if (DisableFlag.DISABLE.getCode().equals(viewDto.getDisableFlag())) {
            viewDto.setBtnsStatus(1);
            viewDto.setColTextType(1);
            if (productRankFlag) {
                viewDto.setBtnsStatus(4);
            }
        }
        if (CollUtil.isNotEmpty(workFileMap)) {
            List<WorkFile> workFiles = workFileMap.get(viewDto.getId());
            if (CollUtil.isNotEmpty(workFiles)) {
                viewDto.setImageList(workFiles.stream().filter(i -> WorkFileType.IMAGE.getCode().equals(i.getFileType())).map(WorkFile::getUrl).toList());
                viewDto.setVideoList(workFiles.stream().filter(i -> WorkFileType.VIDEO.getCode().equals(i.getFileType())).map(WorkFile::getUrl).toList());
            }
        }

        // 倍率工价= 工价*订单系数
        if (viewDto.getWages() != null && viewDto.getOrderCoefficient() != null) {
            viewDto.setMultipleWages(viewDto.getWages().multiply(viewDto.getOrderCoefficient()));
        }
    }

    /**
     * 填充工序对象
     *
     * @param processLibVo  进程lib-vo
     * @param modelAnalysis 模型分析
     * @return {@link ModelAnalysisProcessAddDto}
     */
    private ModelAnalysisProcessAddDto getProcessVo(DataProcessLibViewDto processLibVo, ModelAnalysis modelAnalysis, ModelAnalysisProcessAddDto addDto, Model model) {
        // 区分版本号，款式工序分析工序对应的货号字段有值，但是同安货号无值，但是版本号有值
        ModelAnalysisProcessAddDto tmpAdd = ModelAnalysisProcessMapper.INSTANCE.dataDto2ProductDto(processLibVo);
        tmpAdd.setModelId(modelAnalysis.getModelId());
        tmpAdd.setArticleNo(addDto.getArticleNo());
        tmpAdd.setVersionNumber(addDto.getVersionNumber());
        tmpAdd.setAnalysisId(modelAnalysis.getId());
        tmpAdd.setProcessId(processLibVo.getId());
        tmpAdd.setMachineTypeName(processLibVo.getMachineName());
        tmpAdd.setAnalysisTime(processLibVo.getAnalysisTime() == null ? 0 : processLibVo.getAnalysisTime());
        tmpAdd.setId(IdUtil.getSnowflakeNextIdStr());
        tmpAdd.setCategoryCode(processLibVo.getCategoryCode());
        tmpAdd.setCategoryName(processLibVo.getCategoryName());
        if (model.getTimeAllowance() != null && model.getOrderCoefficient() != null && model.getSecondStandPrice() != null) {
            tmpAdd.setOrderCoefficient(model.getOrderCoefficient());
            tmpAdd.setTimeAllowance(model.getTimeAllowance());
            tmpAdd.setSecondStandPrice(model.getSecondStandPrice());
            tmpAdd.setStandTime(commonLogic.computeStandTime(new BigDecimal(tmpAdd.getAnalysisTime()), tmpAdd.getAbnormalTime(),
                    tmpAdd.getTimeAllowance(), tmpAdd.getDifficultyLevel()));
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(new BigDecimal(tmpAdd.getAnalysisTime()), tmpAdd.getAbnormalTime(),
                    tmpAdd.getTimeAllowance(), tmpAdd.getDifficultyLevel());
            tmpAdd.setWages(commonLogic.computeWage(tmpAdd.getSecondStandPrice(),
                    standTimeHasFloat, tmpAdd.getOrderCoefficient(),
                    tmpAdd.getAbnormalPrice()));
            tmpAdd.setMeasurePrice(commonLogic.computeMeasurePrice(tmpAdd.getWages(), tmpAdd.getMeasureTime()));
        }
        return tmpAdd;
    }


    /**
     * 设置文件对象列表
     *
     * @param imageList 图像列表
     * @param id        id
     * @param videoList 视频列表
     * @return {@link List}<{@link WorkFileAddDto}>
     */
    private List<WorkFileAddDto> setFile(List<String> imageList, String id, List<String> videoList) {
        List<WorkFileAddDto> fileAddList = new ArrayList<>();
        if (CollUtil.isNotEmpty(imageList)) {
            for (String url : imageList) {
                fileAddList.add(initWorkFileVo(id, WorkFileType.IMAGE.getCode(), url));
            }
        }
        if (CollUtil.isNotEmpty(videoList)) {
            for (String url : videoList) {
                fileAddList.add(initWorkFileVo(id, WorkFileType.VIDEO.getCode(), url));
            }
        }
        return fileAddList;
    }

    /**
     * 初始化文件对象
     *
     * @param linkId   关联主键
     * @param fileType 文件类型
     * @param url      url
     * @return {@link WorkFileAddDto}
     */
    private static WorkFileAddDto initWorkFileVo(String linkId, String fileType, String url) {
        WorkFileAddDto workFileAddDto = new WorkFileAddDto();
        workFileAddDto.setLinkId(linkId);
        workFileAddDto.setFileNode(WorkFileNode.PROCESS_ANALYSIS.getCode());
        workFileAddDto.setFileType(fileType);
        workFileAddDto.setUrl(url);
        return workFileAddDto;
    }


    /**
     * 通过默认的工段代码来匹配默认的部件代码
     *
     * @param workshopCode 车间代码
     * @return {@link String }
     */
    private String getComponentCodeByWorkShopCode(String workshopCode) {
        if (DefaultWorkShop.CR.getCode().equals(workshopCode)) {
            return DefaultComponent.CR.getCode();
        } else if (DefaultWorkShop.MB.getCode().equals(workshopCode)) {
            return DefaultComponent.MB.getCode();
        } else if (DefaultWorkShop.PTZXW.getCode().equals(workshopCode)) {
            return DefaultComponent.XW.getCode();
        } else if (DefaultWorkShop.CKXWZ.getCode().equals(workshopCode)) {
            return DefaultComponent.XW.getCode();
        } else {
            throw new CheckedException("无法根据工段代码匹配到对应的部件代码");
        }
    }

    /**
     * 匹配对应的订单系数
     *
     * @param matchRatioVo
     * @return
     */
    @Override
    public Boolean matchOrderRatio(ModelAnalysisProcessMatchRatioVo matchRatioVo) {
        //1.根据款式ID获取所有工序分析得记录
        List<ModelAnalysisProcess> processList = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .modelId(matchRatioVo.getModelId())
                .build());
        if (CollUtil.isEmpty(processList)){
            throw new CheckedException("当前款暂无需要匹配的工段工序");
        }

        //2.查询当前款对应生产订单数量
        Model model = modelBiz.queryById(matchRatioVo.getModelId());
        if (model == null){
            throw new CheckedException("获取不到对应款号信息");
        }

        //3.匹配工段工序对应订单系数
        int orderCount = 0;
        BigDecimal orderRatio = BigDecimal.ONE;

        //后续补逻辑
//        if (1 == 0){
//            orderRatio = BigDecimal.ONE;
//        }

        //4.初始化赋值订单系数
        processList.forEach(process -> {
            process.setOrderCoefficient(orderRatio);
        });

        //5.更新对应的工段工序系数
        return biz.updateBatchById(processList);
    }

    /**
     *  工序编排复制工序-同安
     *
     * @param addDto 工序信息
     */
    @Override
    public void taCopyAnalysisArrange(ModelAnalysisProcessAddDto addDto) {
        // 校验该阶段是否被冻结操作
        checkCopyParam(addDto);
        String[] paramArray = addDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String versionNumber = paramArray[1];
        checkVersionParam(addDto, analysisId, versionNumber);
        //获取拷贝的工序
        List<ModelAnalysisProcess> copyProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(analysisId).versionNumber(Integer.valueOf(versionNumber)).build());
        if (CollUtil.isEmpty(copyProcess)) {
            throw new CheckedException("选择的记录下无工序，请查验");
        }

        //拷贝的工序列表去除工序名称和工序代码的前后空格
        copyProcess.forEach(i -> {
            i.setProcessName(StrUtil.trim(i.getProcessName()));
            i.setProcessCode(StrUtil.trim(i.getProcessCode()));
        });
        //获取所有拷贝工序的工序代码
        List<String> copyProcessCodeList = copyProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
        //拷贝的工序做键值对之前先要对工序代码做重复性校验否则会报key重复的异常
        List<String> checkCopyProcessCodeList = new ArrayList<>();
        copyProcess.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                checkCopyProcessCodeList.add(tmpProcessCode);
            }
        });
        if (CollUtil.isNotEmpty(checkCopyProcessCodeList)) {
            throw new CheckedException("选择的记录下有重复的工序代码" + StrUtil.join(",", copyProcessCodeList) + "，请查验");
        }
        //拷贝的工序做键值对
        Map<String, ModelAnalysisProcess> copyProcessMap = copyProcess.stream().collect(Collectors.toMap(ModelAnalysisProcess::getProcessCode, Function.identity()));
        //获取款式信息
        Model model = modelBiz.queryById(addDto.getModelId());
        List<ModelAnalysisProcess> insertProcess = new ArrayList<>();
        List<ModelAnalysisProcess> updateProcess = new ArrayList<>();
        //获取当前的工序
        List<ModelAnalysisProcess> currentProcess = biz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).versionNumber(addDto.getVersionNumber()).build());
        //如果当前没有工序则全拷贝并返回
        if (CollUtil.isEmpty(currentProcess)) {
            for (ModelAnalysisProcess process : copyProcess) {
                process.setId(null);
                process.setModelId(model.getId());
                process.setAnalysisId(addDto.getAnalysisId());
                process.setVersionNumber(addDto.getVersionNumber());
                process.setCreateTime(LocalDateTime.now());
                process.setCreator(LoginHelper.getUserId());
                process.setCreateName(LoginHelper.getUsername());
                process.setUpdater(LoginHelper.getUserId());
                process.setUpdateName(LoginHelper.getUsername());
                process.setCreateTime(LocalDateTime.now());
            }
            insertProcess.addAll(copyProcess);
            biz.saveBatch(insertProcess);
            return;
        }

        //获取当前工序的工序代码
        List<String> currentProcessCodeList = currentProcess.stream().map(ModelAnalysisProcess::getProcessCode).toList();
        //成本顺序号
        int costSortNumber = currentProcess.size() + 1;
        //计算工序重复率重复率低于百分之八十，禁止复制
        List<ModelAnalysisProcess> existProcess = currentProcess.stream().filter(i -> copyProcessCodeList.contains(i.getProcessCode())).toList();
        List<ModelAnalysisProcess> checkProcess = currentProcess.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName()) && copyProcessCodeList.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(checkProcess)) {
            if (CollUtil.isEmpty(existProcess)) {
                throw new CheckedException("复制的记录和当前工序编排没有相同的工序记录");
            }
        }
        //相同工序覆盖
        updateSameProcess(existProcess, copyProcessMap, updateProcess);
        //当前有，拷贝无
        taUpdateCurrentHasProcess(currentProcess, copyProcessCodeList, costSortNumber, updateProcess);
        //拷贝有，当前无
        List<ModelAnalysisProcess> copyInsertProcess = copyProcess.stream().filter(i -> !currentProcessCodeList.contains(i.getProcessCode())).toList();
        updateCopyHasProcess(addDto, copyInsertProcess, model, costSortNumber, insertProcess);
        //批量更新
        if (CollUtil.isNotEmpty(updateProcess)) {
            biz.updateBatchById(updateProcess);
        }
        //批量插入
        if (CollUtil.isNotEmpty(insertProcess)) {
            biz.saveBatch(insertProcess);
        }

    }

    /**
     * 更新当前进程
     *
     * @param currentProcess      当前流程
     * @param copyProcessCodeList 复制流程代码列表
     * @param maxCopySortNumber   最大副本排序号
     * @param updateProcess       更新过程
     */
    private void taUpdateCurrentHasProcess(List<ModelAnalysisProcess> currentProcess, List<String> copyProcessCodeList, int maxCopySortNumber, List<ModelAnalysisProcess> updateProcess) {
        List<ModelAnalysisProcess> currentExistsProcess = currentProcess.stream().filter(i -> !copyProcessCodeList.contains(i.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(currentExistsProcess)) {
            for (ModelAnalysisProcess process : currentExistsProcess) {
                process.setSortNumber(maxCopySortNumber);
                process.setCostSortNumber(maxCopySortNumber);
                maxCopySortNumber++;

                process.setDisableFlag(DisableFlag.ABLE.getCode());
                updateProcess.add(process);
            }
        }
    }

    /**
     *  拷贝分析
     *
     * @param modelAnalysisProcessAddDto 添加参数
     * @param analysisId 分析id
     * @param versionNumber 版本号
     */
    private void checkVersionParam(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto, String analysisId, String versionNumber) {
        if (StrUtil.isBlank(analysisId) || StrUtil.isBlank(versionNumber)) {
            throw new ServiceException("参数异常，拷贝的版本/款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(modelAnalysisProcessAddDto.getAnalysisId()) || modelAnalysisProcessAddDto.getVersionNumber() == null) {
            throw new ServiceException("参数异常，版本/款式工序分析主键不能为空");
        }
    }
}
