package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUserRole;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataOrderLevelClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.*;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.service.ModelAnalysisService;
import com.cnatii.mom.product.vo.input.ModelAnalysisPushVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyModelAnalysisExportVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessArrangeExportVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessExportVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessTaExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式工序法分析表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Slf4j
@Service
public class ModelAnalysisServiceImpl implements ModelAnalysisService {

    @Resource
    private ModelAnalysisBiz biz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelColourGroupBiz colourGroupBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private ModelAnalysisComponentBiz componentBiz;

    @Resource
    private ModelAnalysisProcessBiz processBiz;

    @Resource
    private ThirdWageClient thirdWageClient;

    @Resource
    private ModelAnalysisArticleStatusBiz articleStatusBiz;

    @Resource
    private ModelAnalysisProcessService modelAnalysisProcessService;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private RankClient rankClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private ModelAnalysisOperateAuditBiz analysisOperateAuditBiz;
    @Autowired
    private ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Autowired
    private ModelAnalysisArticleWorkshopStatusBiz modelAnalysisArticleWorkshopStatusBiz;

    @Resource
    private ProductionOrderBiz productionOrderBiz;

    @Resource
    private DataOrderLevelClient dataOrderLevelClient;

    @Resource
    private ModelColourGroupBiz groupBiz;

    @Resource
    private ModelAnalysisVersionBiz versionBiz;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private ModelAnalysisArticleWorkshopStatusBiz workshopStatusBiz;

    @Resource
    private ModelAnalysisArticleAuditHisBiz articleAuditHisBiz;

    @Resource
    private ModelAnalysisDispatchBiz dispatchBiz;

    /**
     * 创建款式工序分析    实现方法
     *
     * @param addDto 添加dto
     */
    @Override
    public void createAnalysis(ModelAnalysisAddDto addDto) {
        createAnalysisOperateAudit(addDto, Boolean.FALSE);
    }

    /**
     * 同安-创建款式工序分析
     *
     * @param addDto 添加dto
     */
    @Override
    public void taCreateAnalysis(ModelAnalysisAddDto addDto) {
        createAnalysisOperateAudit(addDto, Boolean.TRUE);
    }

    /**
     * 工价创建-创建款式工序分析任务校验和创建
     *
     * @param addDto
     */
    private void createAnalysisOperateAudit(ModelAnalysisAddDto addDto, Boolean isTaFlag) {
        //创建款式工序分析任务校验
        ModelAnalysisQueryDto queryDto = ModelAnalysisQueryDto.builder().eqModelId(addDto.getModelId()).build();
        List<ModelAnalysis> checkList = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("该款式已存在工序分析任务");
        }
        //获取款式对象
        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null) {
            throw new CheckedException("获取不到对应的款式信息");
        }
        //创建工序分析审核表记录
        List<ModelColourGroup> colourGroupList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .eqModelId(addDto.getModelId()).build());

        addDto.setStage(AnalysisStage.PROCESS_ANALYSIS.getCode());
        if (isTaFlag) {
            addDto.setStatus(AnalysisStatus.CREATED.getCode());
        } else {
            addDto.setStatus(AnalysisStatus.MAINTENANCE.getCode());
        }

        List<ModelAnalysisVersionAddDto> versionAddList = new ArrayList<>();
        List<ModelAnalysisOperateAuditAddDto> batchAddList = new ArrayList<>();
        // 创建工序分析和默认版本
        createAnalySisAndVersionList(addDto, isTaFlag, model, colourGroupList, batchAddList, versionAddList);

        if (CollUtil.isNotEmpty(batchAddList)) {
            analysisOperateAuditBiz.batchAdd(batchAddList);
        }
        if (CollUtil.isNotEmpty(versionAddList)) {
            versionBiz.batchAdd(versionAddList);
        }

    }

    /**
     * 创建工序分析和默认版本
     * @param addDto
     * @param isTaFlag
     * @param model
     * @param colourGroupList
     * @param batchAddList
     * @param versionAddList
     */
    private void createAnalySisAndVersionList(ModelAnalysisAddDto addDto, Boolean isTaFlag, Model model, List<ModelColourGroup> colourGroupList, List<ModelAnalysisOperateAuditAddDto> batchAddList, List<ModelAnalysisVersionAddDto> versionAddList) {
        // 如果是套装需要生成拆分套装生成套装的工序分析
        if (isTaFlag && model.getSuitFlag()){
            createSuitAnalysis(addDto, colourGroupList, batchAddList, versionAddList);
        } else {
            // 非套装
            createNotSuitAnalysis(addDto, isTaFlag, model, colourGroupList, batchAddList, versionAddList);
        }
    }

    /**
     * 创建非套装的工序分析
     * @param addDto 添加dto
     * @param isTaFlag 租户标识
     * @param model 款式
     * @param colourGroupList 颜色组
     * @param batchAddList 版本审核数据
     * @param versionAddList 版本数据
     */
    private void createNotSuitAnalysis(ModelAnalysisAddDto addDto, Boolean isTaFlag, Model model, List<ModelColourGroup> colourGroupList, List<ModelAnalysisOperateAuditAddDto> batchAddList, List<ModelAnalysisVersionAddDto> versionAddList) {
        ModelAnalysis currentInsertAnalysisInfo = biz.add(addDto);
        if (currentInsertAnalysisInfo == null) {
            throw new CheckedException("创建失败");
        }
        int versionNumber = 1;
        if (isTaFlag) {
            // 添加版本和审核信息
            addVersionAndOperateAudiList(addDto, currentInsertAnalysisInfo, batchAddList, colourGroupList, versionAddList);
        } else {
            if (CollUtil.isNotEmpty(colourGroupList)) {
                for (ModelColourGroup modelColourGroup : colourGroupList) {
                    ModelAnalysisOperateAuditAddDto tmpAdd = getAnalysisOperateAuditAddDto(modelColourGroup,
                            currentInsertAnalysisInfo, model);
                    tmpAdd.setVersionNumber(versionNumber);
                    ModelAnalysisVersionAddDto versionAddDto = new ModelAnalysisVersionAddDto();
                    versionAddDto.setModelId(modelColourGroup.getModelId());
                    versionAddDto.setAnalysisId(currentInsertAnalysisInfo.getId());
                    versionAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                    versionAddDto.setVersionNumber(versionNumber++);
                    versionAddDto.setProduceArticleNo(modelColourGroup.getColourArticleNo());
                    versionAddDto.setColourDetails(modelColourGroup.getColourDetails());
                    versionAddList.add(versionAddDto);
                    batchAddList.add(tmpAdd);
                }
            }
        }
    }

    /**
     *  创建套装的工序分析和默认版本
     * @param addDto 工序分析
     * @param colourGroupList 货号集合
     * @param batchAddList 版本审核数据
     * @param versionAddList 默认版本数据
     */
    private void createSuitAnalysis(ModelAnalysisAddDto addDto, List<ModelColourGroup> colourGroupList, List<ModelAnalysisOperateAuditAddDto> batchAddList, List<ModelAnalysisVersionAddDto> versionAddList) {
        //套装标识名称查询
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.SUIT_TYPE.getCode()).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);

        if (CollUtil.isEmpty(dataDictionaryDetailViewDtoList)){
            throw new CheckedException("获取不到套装标识名称");
        }

        dataDictionaryDetailViewDtoList.forEach(dataDictionaryDetailViewDto -> {
            addDto.setSuit(dataDictionaryDetailViewDto.getDictCode());
            ModelAnalysis currentInsertAnalysisInfo = biz.add(addDto);
            if (currentInsertAnalysisInfo == null) {
                throw new CheckedException("创建失败");
            }

            // 获取套装货号
            List<ModelColourGroup> suitModelColourGroupList = getModelColourGroups(colourGroupList, dataDictionaryDetailViewDto);

            // 添加版本和审核信息
            addVersionAndOperateAudiList(addDto, currentInsertAnalysisInfo, batchAddList, suitModelColourGroupList, versionAddList);
        });
    }

    /**
     * 获取套装货号
     * @param colourGroupList
     * @param dataDictionaryDetailViewDto
     * @return
     */
    private static List<ModelColourGroup> getModelColourGroups(List<ModelColourGroup> colourGroupList, DataDictionaryDetailViewDto dataDictionaryDetailViewDto) {
        // 如果当前款已经生成订单 就会拆分套装货号 T1/T2  这里就要匹配对应的套装货号生成数据  默认版本货号只获取当前套装的
        List<ModelColourGroup> suitModelColourGroupList = colourGroupList.stream().filter(s -> dataDictionaryDetailViewDto.getDictCode().equals(s.getSuit())).toList();
        if (CollUtil.isEmpty(suitModelColourGroupList)){
            // 但是有的不会拆分 匹配不到就不匹配了
            suitModelColourGroupList = colourGroupList;
        }
        return suitModelColourGroupList;
    }

    /**
     * 添加版本和审核信息
     * @param addDto 工序分析添加dto
     * @param currentInsertAnalysisInfo 工序分析
     * @param batchAddList 数据收集集合
     * @param colourGroupList 颜色组
     * @param versionAddList 版本信息集合
     */
    private static void addVersionAndOperateAudiList(ModelAnalysisAddDto addDto, ModelAnalysis currentInsertAnalysisInfo,
                                                     List<ModelAnalysisOperateAuditAddDto> batchAddList,
                                                     List<ModelColourGroup> colourGroupList, List<ModelAnalysisVersionAddDto> versionAddList) {
        ModelAnalysisOperateAuditAddDto auditAddDto = ModelAnalysisOperateAuditAddDto
                .builder()
                .analysisId(currentInsertAnalysisInfo.getId())
                .modelId(currentInsertAnalysisInfo.getModelId())
                .modelCode(addDto.getModelCode())
                .stage(currentInsertAnalysisInfo.getStage())
                .auditStatus(BooleanEnum.NO.getIntCode())
                .versionNumber(1)
                .produceArticleNo("默认版本")
                .build();
        batchAddList.add(auditAddDto);
        // 生成默认版本
        for (ModelColourGroup colourGroup : colourGroupList) {
            ModelAnalysisVersionAddDto versionAddDto = new ModelAnalysisVersionAddDto();
            versionAddDto.setModelId(auditAddDto.getModelId());
            versionAddDto.setAnalysisId(auditAddDto.getAnalysisId());
            versionAddDto.setArticleNo(colourGroup.getColourArticleNo());
            versionAddDto.setVersionNumber(auditAddDto.getVersionNumber());
            versionAddDto.setProduceArticleNo("默认版本");
            versionAddDto.setColourDetails(colourGroup.getColourDetails());
            versionAddList.add(versionAddDto);
        }
    }

    @Override
    public Boolean createAnalysisToOrder(ModelAnalysisAddDto addDto) {
        //创建款式工序分析任务校验
        addDto.setStage(AnalysisStage.PROCESS_ANALYSIS.getCode());
        addDto.setStatus(AnalysisStatus.MAINTENANCE.getCode());
        ModelAnalysis currentInsertAnalysisInfo = biz.add(addDto);
        if (currentInsertAnalysisInfo == null) {
            return false;
        }
        //获取款式对象
        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null) {
            return false;
        }
        //创建工序分析审核表记录
        List<ModelColourGroup> colourGroupList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(currentInsertAnalysisInfo.getModelId()).build());
        if (CollUtil.isNotEmpty(colourGroupList)) {
            List<ModelAnalysisOperateAuditAddDto> batchAddList = new ArrayList<>();
            for (ModelColourGroup modelColourGroup : colourGroupList) {
                ModelAnalysisOperateAuditAddDto tmpAdd = getAnalysisOperateAuditAddDto(modelColourGroup, currentInsertAnalysisInfo, model);
                batchAddList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(batchAddList)) {
                analysisOperateAuditBiz.batchAdd(batchAddList);
            }
        }
        return true;
    }

    /**
     * 创建系统款式工序分析
     *
     * @param addDto 添加dto
     */
    @Override
    public void createSysModelAnalysis(ModelAnalysisAddDto addDto) {
        //创建款式工序分析任务校验
        ModelAnalysisQueryDto queryDto = ModelAnalysisQueryDto.builder().eqModelId(addDto.getModelId()).build();
        List<ModelAnalysis> checkList = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(checkList)) {
            return;
        }
        addDto.setStage(AnalysisStage.PROCESS_ANALYSIS.getCode());
        addDto.setStatus(AnalysisStatus.MAINTENANCE.getCode());
        ModelAnalysis currentInsertAnalysisInfo = biz.add(addDto);
        if (currentInsertAnalysisInfo == null) {
            return;
        }
        //创建工序分析审核表记录
        String tenantId = LoginHelper.getTenantId();

        List<ModelColourGroup> colourGroupList = colourGroupBiz.queryList(ModelColourGroupQueryDto
                .builder().eqModelId(currentInsertAnalysisInfo.getModelId()).build());
        if (CollUtil.isEmpty(colourGroupList)) {
            return;
        }

        // 同安需要生成一个默认版本，长汀货号的个数版本；
        List<ModelAnalysisOperateAuditAddDto> batchAddList = new ArrayList<>();
        List<ModelAnalysisVersionAddDto> versionAddList = new ArrayList<>();
        int versionNumber = 1;
        if (TenantEnum.CHANGTING.getCode().equals(tenantId)) {
            for (ModelColourGroup modelColourGroup : colourGroupList) {
                ModelAnalysisOperateAuditAddDto tmpAdd = new ModelAnalysisOperateAuditAddDto();
                tmpAdd.setModelId(currentInsertAnalysisInfo.getModelId());
                tmpAdd.setModelCode(addDto.getModelCode());
                tmpAdd.setAnalysisId(currentInsertAnalysisInfo.getId());
                tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
                tmpAdd.setStage(currentInsertAnalysisInfo.getStage());
                tmpAdd.setAuditStatus(BooleanEnum.NO.getIntCode());
                tmpAdd.setVersionNumber(versionNumber);
                tmpAdd.setProduceArticleNo(modelColourGroup.getColourArticleNo());
                batchAddList.add(tmpAdd);

                ModelAnalysisVersionAddDto versionAddDto = new ModelAnalysisVersionAddDto();
                versionAddDto.setModelId(modelColourGroup.getModelId());
                versionAddDto.setAnalysisId(currentInsertAnalysisInfo.getId());
                versionAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                versionAddDto.setVersionNumber(versionNumber++);
                versionAddDto.setProduceArticleNo(modelColourGroup.getColourArticleNo());
                versionAddDto.setColourDetails(modelColourGroup.getColourDetails());
                versionAddList.add(versionAddDto);
            }

        } else {
            addVersionAndOperateAudiList(addDto, currentInsertAnalysisInfo, batchAddList, colourGroupList, versionAddList);
        }

        if (CollUtil.isNotEmpty(batchAddList)) {
            analysisOperateAuditBiz.batchAdd(batchAddList);
        }
        if (CollUtil.isNotEmpty(versionAddList)) {
            versionBiz.batchAdd(versionAddList);
        }
    }

    /**
     * 获取款式工序分析审核添加对象
     *
     * @param modelColourGroup          模型颜色组
     * @param currentInsertAnalysisInfo 当前插入分析信息
     * @param model                     模型
     * @return {@link ModelAnalysisOperateAuditAddDto }
     */
    private ModelAnalysisOperateAuditAddDto getAnalysisOperateAuditAddDto(ModelColourGroup modelColourGroup,
                                                                          ModelAnalysis currentInsertAnalysisInfo,
                                                                          Model model) {
        ModelAnalysisOperateAuditAddDto tmpAdd = new ModelAnalysisOperateAuditAddDto();
        tmpAdd.setModelId(currentInsertAnalysisInfo.getModelId());
        tmpAdd.setModelCode(model.getModelCode());
        tmpAdd.setAnalysisId(currentInsertAnalysisInfo.getId());
        tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
        tmpAdd.setProduceArticleNo(modelColourGroup.getColourArticleNo());
        tmpAdd.setStage(currentInsertAnalysisInfo.getStage());
        tmpAdd.setAuditStatus(BooleanEnum.NO.getIntCode());

        return tmpAdd;
    }

    /**
     * 分页查询款式工序分析   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryPage(ModelAnalysisQueryDto queryDto) {
        //初始化条件
        if (initQuery(queryDto)) {
            return null;
        }
        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryModelAnalysisPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    @Override
    public ModelAnalysisViewDto queryById(String id, Integer functionType) {

        ModelAnalysis modelAnalysis = biz.queryById(id);
        if (modelAnalysis == null) {
            return null;
        }
        ModelAnalysisViewDto viewDto = ModelAnalysisMapper.INSTANCE.entity2ViewDto(modelAnalysis);
        initVoResult(viewDto, functionType, null);
        return viewDto;
    }


    /**
     * 查询款式工序分析
     *
     * @param queryDto 查询dto
     * @return {@link ModelAnalysisViewDto }
     */
    @Override
    public ModelAnalysisViewDto queryByCropModel(ModelAnalysisQueryDto queryDto) {
        String articleStatusId = queryDto.getArticleStatusId();
        if (StrUtil.isBlank(articleStatusId)) {
            throw new ServiceException("参数错误：货号状态主键未传");
        }
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = workshopStatusBiz.queryById(articleStatusId);
        if (articleWorkshopStatus == null) {
            return null;
        }

        ModelAnalysis modelAnalysis = biz.queryById(articleWorkshopStatus.getAnalysisId());
        if (modelAnalysis == null) {
            return null;
        }

        ModelAnalysisViewDto viewDto = ModelAnalysisMapper.INSTANCE.entity2ViewDto(modelAnalysis);
        int functionType = queryDto.getFunctionType() == null ? 2 : queryDto.getFunctionType();
        initVoResult(viewDto, functionType, articleWorkshopStatus.getSuit());
        return viewDto;
    }

    /**
     *  冻结工序编排
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean freezeProcessArrange(ModelAnalysisModifyDto modifyDto) {
        String id = modifyDto.getId();
        ModelAnalysis modelAnalysis = biz.queryById(id);
        if (modelAnalysis == null) {
            throw new CheckedException("未查询到工序编排数据");
        }
        if (modelAnalysis.getFreezeStatus()) {
            throw new CheckedException("该工序已冻结, 请勿重复操作！");
        }
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        // 1. 更新对应的状态
        modelAnalysis.setFreezeStatus(true);
        //2. 查询款式工序分析工序数据
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .workshopNo(WorkshopCodeEnum.DG.getCode()).eqAnalysisId(id).build());
        //3. 同步工序分析
        syncProcess(modelAnalysis, modelAnalysisProcesses, AnalysisStage.PROCESS_ANALYSIS.getCode());
        //4. 同步工价创建
        syncProcess(modelAnalysis, modelAnalysisProcesses, AnalysisStage.WAGES_CREATE.getCode());
        // 5.添加日志
        saveLogFreezeSingle(modelAnalysis.getId(), model, AnalysisArticleHisType.FREEZE.getCode(),
                AnalysisArticleHisActionType.FREEZE.getCode(), LoginHelper.getNickname() + "进行冻结操作");
        return biz.updateById(modelAnalysis);
    }


    /**
     *  解冻工序编排
     *
     * @param modifyDto 更新
     * @return {@link Boolean }
     */
    @Override
    public Boolean unfreezeProcessArrange(ModelAnalysisModifyDto modifyDto) {
        String id = modifyDto.getId();
        ModelAnalysis modelAnalysis = biz.queryById(id);
        if (modelAnalysis == null) {
            throw new CheckedException("未查询到工序编排数据");
        }
        if (!modelAnalysis.getFreezeStatus()) {
            throw new CheckedException("该工序已解冻, 请勿重复操作！");
        }
        // 1.更新状态
        modelAnalysis.setFreezeStatus(false);
        // 2.添加操作日志
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        saveLogFreezeSingle(modelAnalysis.getId(), model, AnalysisArticleHisType.FREEZE.getCode(),
                AnalysisArticleHisActionType.UNFREEZE.getCode(), LoginHelper.getNickname() + "进行解冻操作");
        return biz.updateById(modelAnalysis);
    }


    /**
     * 保存单条冻结日志
     *
     * @param model         模型
     * @param type          类型
     * @param actionType    动作类型
     */
    private void saveLogFreezeSingle(String analysisId, Model model, Integer type,
                                     Integer actionType, String memo) {
        articleAuditHisBiz.add(initLogFreezeInfo(analysisId, model, type, actionType, memo));
    }

    /**
     *  冻结日志信息
     *
     * @param analysisId 分析id
     * @param model 模型
     * @param type  类型
     * @param actionType 动作类型
     * @param memo 描述
     * @return {@link ModelAnalysisArticleAuditHisAddDto }
     */
    private ModelAnalysisArticleAuditHisAddDto initLogFreezeInfo(String analysisId, Model model, Integer type, Integer actionType, String memo) {
        ModelAnalysisArticleAuditHisAddDto logAddDto = ModelAnalysisArticleAuditHisAddDto.builder().build();
        if (model != null) {
            logAddDto.setModelId(model.getId());
            logAddDto.setModelCode(model.getModelCode());
        }

        logAddDto.setAnalysisId(analysisId);
        logAddDto.setType(type);
        logAddDto.setAuditPerson(LoginHelper.getUserId());
        logAddDto.setAuditPersonName(LoginHelper.getNickname());
        logAddDto.setAuditTime(LocalDateTime.now());
        // 操作类型：0 - 冻结，1 - 解冻
        logAddDto.setActionType(actionType);
        logAddDto.setMemo(memo);
        return logAddDto;
    }


    /**
     * 校验提交
     *
     * @param id 身份证件
     * @return {@link String}
     */
    @Override
    public String checkSubmit(String id) {
        String returnMsg = "";
        //获取所有工序
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(id).build());
        //获取款式工序分析主表信息
        ModelAnalysis modelAnalysis = biz.queryById(id);
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {

            //获取所有的货号
            List<String> articleNoList = modelAnalysisProcesses.stream().map(ModelAnalysisProcess::getArticleNo).filter(StrUtil::isNotBlank).toList();
            Map<String, String> articleNoMap = null;
            //货号键值对
            if (CollUtil.isNotEmpty(articleNoList)) {
                List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelAnalysis.getModelId()).colourArticleNoList(articleNoList).build());
                if (CollUtil.isNotEmpty(modelColourGroups)) {
                    articleNoMap = modelColourGroups.stream().filter(i -> StrUtil.isNotBlank(i.getColourArticleNo())).collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));
                }

            }


            List<String> returnMsgList = new ArrayList<>();
            Map<String, String> finalArticleNoMap = articleNoMap;
            modelAnalysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo)).forEach((articleNo, list) -> {
                List<Integer> repeatSortNumList = new ArrayList<>();
                if (CollUtil.isNotEmpty(list)) {
                    list.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getCostSortNumber)).forEach((sortNum, sortList) -> {
                        if (CollUtil.isNotEmpty(sortList) && sortList.size() > 1) {
                            repeatSortNumList.add(sortNum);
                        }
                    });
                }
                if (CollUtil.isNotEmpty(repeatSortNumList)) {
                    returnMsgList.add((CollUtil.isNotEmpty(finalArticleNoMap) ? "颜色:" + finalArticleNoMap.get(articleNo) : "货号:" + articleNo) + ",顺序号(" + repeatSortNumList.stream().map(String::valueOf).collect(Collectors.joining(",")) + ")存在重复");
                }
            });
            if (CollUtil.isNotEmpty(returnMsgList)) {
                return String.join(",", returnMsgList) + ",请确认是否提交审核";
            }
        }
        return returnMsg;
    }


    private boolean initQuery(ModelAnalysisQueryDto queryDto) {

        ModelQueryDto build = ModelQueryDto.builder().build();
        boolean hasParamFlag = false;
        //款号
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            build.setModelCode(queryDto.getModelCode());
            hasParamFlag = true;
        }
        // 款号模糊查询
        if (StrUtil.isNotBlank(queryDto.getLikeModelCode())) {
            build.setLikeModelCode(queryDto.getLikeModelCode());
            hasParamFlag = true;
        }
        //品名
        if (StrUtil.isNotBlank(queryDto.getStyleClassifyId())) {
            build.setEqStyleClassifyId(queryDto.getStyleClassifyId());
            hasParamFlag = true;
        }
        //品牌
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            build.setEqBrandId(queryDto.getBrandId());
            hasParamFlag = true;
        }
        //季度
        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            build.setEqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode());
            hasParamFlag = true;
        }
        //阶段
        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {
            build.setEqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode());
            hasParamFlag = true;
        }
        if (hasParamFlag) {
            List<Model> models = modelBiz.queryList(build);
            if (CollUtil.isEmpty(models)) {
                return true;
            }
            queryDto.setModelIdList(models.stream().map(Model::getId).toList());
        }

        return false;
    }


    /**
     * 查询货号维度的款式工序分析数据
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryArticleList(ModelAnalysisQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getRangeDatetime())) {
            queryDto.setStartCreateTime(queryDto.getRangeDatetime().get(0));
            queryDto.setEndCreateTime(queryDto.getRangeDatetime().get(1));
        }
        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryArticleList(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initArticleResultList(pageInfo.getList(), Boolean.FALSE);
        return pageInfo;
    }

    /**
     * 工价创建分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryPriceCreatePage(ModelAnalysisQueryDto queryDto) {
        if (ieManageAndProductDirectorCheck(queryDto)) {
            return null;
        }
        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryPriceCreatePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initArticleResultList(pageInfo.getList(), Boolean.FALSE);


//        List<ModelAnalysisViewDto> list = pageInfo.getList();
//        if (CollUtil.isNotEmpty(list)) {
//            //工序列表键值对
//            List<String> analysisIdList = list.stream().map(ModelAnalysisViewDto::getId).distinct().toList();
//            Map<String, List<ModelAnalysisProcess>> processMap = null;
//            if (CollUtil.isNotEmpty(analysisIdList)) {
//                List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).build());
//                if (CollUtil.isNotEmpty(processList)) {
//                    processMap = processList.stream().collect(Collectors.groupingBy(i -> i.getAnalysisId() + "-" + i.getWorkshopName()));
//                }
//            }
//            //重新写入工序-按照工段
//            for (ModelAnalysisViewDto modelAnalysisViewDto : list) {
//                if (CollUtil.isNotEmpty(processMap) && processMap.containsKey(modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getWorkshopName())) {
//                    List<ModelAnalysisProcess> tmpProcessList = processMap.get(modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getArticleNo());
//                    modelAnalysisViewDto.setSumWages(tmpProcessList.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).map(ModelAnalysisProcess::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
//                }
//
//            }
//        }


        initArticleBtnStatus(pageInfo.getList(), queryDto.getAuditFlag());
        return pageInfo;
    }

    /**
     * 配套工段工价创建分页查询
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link PageInfo}<{@link ModelAnalysisViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryCropPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto) {
        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryCropPriceCreatePage(queryModelAnalysisDto);
        if (pageInfo == null) {
            return null;
        }
        initArticleResultList(pageInfo.getList(), Boolean.TRUE);
        initArticleBtnStatus(pageInfo.getList(), queryModelAnalysisDto.getAuditFlag());
        return pageInfo;
    }

    /**
     * 版本工价创建分页查询
     *
     * @param list 列表
     */
    private void initVersionResultList(List<ModelAnalysisViewDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<String> modelIdList = list.stream().map(ModelAnalysisViewDto::getModelId).distinct().toList();
        Map<String, List<WorkFile>> fileMap = null;
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().fileNode(WorkFileNode.MODEL.getCode())
                    .fileType(FileType.IMAGE.getCode()).linkIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(workFiles)) {
                fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }

            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }

        //工序列表键值对
        List<String> analysisIdList = list.stream().map(ModelAnalysisViewDto::getId).distinct().toList();
        Map<String, List<ModelAnalysisProcess>> processMap = new HashMap<>();

        if (CollUtil.isEmpty(analysisIdList)) {
            return;
        }

        // 车缝工价创建 只查询吊挂工序
        List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).build());
        if (CollUtil.isNotEmpty(processList)) {
            processMap = processList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + "-" + i.getAnalysisId() + "-" + i.getVersionNumber()));
        }

        initAnalysisResult(list, fileMap, processMap, modelMap);
    }

    /**
     * 工价创建结果初始化
     *
     * @param list       列表
     * @param fileMap    文件键值对
     * @param processMap 工序键值对
     * @param modelMap   模型键值对
     */
    private void initAnalysisResult(List<ModelAnalysisViewDto> list, Map<String, List<WorkFile>> fileMap, Map<String, List<ModelAnalysisProcess>> processMap, Map<String, Model> modelMap) {
        for (ModelAnalysisViewDto modelAnalysisViewDto : list) {
            modelAnalysisViewDto.setStatusName(AnalysisArticleStatus.getNameByCode(modelAnalysisViewDto.getArticleStatus()));
            if (modelAnalysisViewDto.getSyncFlag() != null) {
                modelAnalysisViewDto.setSyncFlagName(AnalysisArticleSyncFlag.getNameByCode(modelAnalysisViewDto.getSyncFlag()));
            }
            if (modelAnalysisViewDto.getArticleAuditStatus() != null) {
                modelAnalysisViewDto.setArticleAuditStatusName(AnalysisArticleAudiStatus.getNameByCode(modelAnalysisViewDto.getArticleAuditStatus()));
            }
            modelAnalysisViewDto.setStageName(AnalysisStage.getNameByCode(modelAnalysisViewDto.getStage()));
            if (CollUtil.isNotEmpty(fileMap) && StrUtil.isNotBlank(modelAnalysisViewDto.getModelId()) && fileMap.containsKey(modelAnalysisViewDto.getModelId())) {
                modelAnalysisViewDto.setImageList(fileMap.get(modelAnalysisViewDto.getModelId()).stream().map(WorkFile::getUrl).toList());
            }

            if (CollUtil.isNotEmpty(processMap) && processMap.containsKey(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getVersionNumber())) {
                List<ModelAnalysisProcess> tmpProcessList = processMap.get(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getVersionNumber());
                modelAnalysisViewDto.setSumWages(tmpProcessList.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).map(ModelAnalysisProcess::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            }

            if (modelMap.containsKey(modelAnalysisViewDto.getModelId())) {
                Model model = modelMap.get(modelAnalysisViewDto.getModelId());
                modelAnalysisViewDto.setModelCode(model.getModelCode());
                modelAnalysisViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
            if (modelAnalysisViewDto.getSplitArticleNoStatus() != null) {
                modelAnalysisViewDto.setSplitArticleNoStatusName(modelAnalysisViewDto.getSplitArticleNoStatus() ? "是" : "否");
            }

            // 针对套装的工序分析货号展示重新赋值
            if (modelAnalysisViewDto.getSuit() != null && StrUtil.isNotBlank(modelAnalysisViewDto.getArticleNo())) {
                List<String> articleNoList = new ArrayList<>();
                for (String articleNo : modelAnalysisViewDto.getArticleNo().split(",")) {
                    articleNoList.add(articleNo+"/"+modelAnalysisViewDto.getSuit());
                }
                modelAnalysisViewDto.setArticleNo(StringUtils.join(articleNoList, ","));
            }
        }
    }


    /**
     * 同安-工价创建分页查询
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> taQueryPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto) {
        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryPriceCreatePage(queryModelAnalysisDto);

        if (pageInfo == null) {
            return null;
        }

        initVersionResultList(pageInfo.getList());

        initTsArticleBtnStatus(pageInfo.getList(), queryModelAnalysisDto);
        return pageInfo;
    }

    /**
     * 同安-工价创建按钮状态
     *
     * @param modifyDto 修改参数
     */
    @Override
    public void modifyAnalysisFlag(ModelAnalysisModifyDto modifyDto) {
        if (modifyDto.getAllocationNum() == null || modifyDto.getStatusFlag() == null) {
            return;
        }

        // 查询对应的工序比编排
        ModelAnalysis analysis = biz.queryByModel(ModelAnalysisQueryDto.builder()
                .eqModelId(modifyDto.getModelId()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (analysis == null) {
            return;
        }
        // 查询款式对应的色域信息
        List<ModelColourGroup> modelColourGroupList = groupBiz.queryList(ModelColourGroupQueryDto
                .builder().modelId(analysis.getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            return;
        }

        int size = modelColourGroupList.size();
        Integer syncStatus = modifyDto.getAllocationNum() >= size
                ? SyncStatus.SYNCHRONIZED.getCode()
                : SyncStatus.PARTIAL_SYNCHRONIZATION.getCode();

        if (BooleanEnum.NO.getIntCode().equals(modifyDto.getStatusFlag())) {
            modifyDto.setExistRankFlag(syncStatus);
        } else {
            modifyDto.setExistDispatchFlag(syncStatus);
        }

        biz.update(ModelAnalysisModifyDto.builder().id(analysis.getId())
                .existDispatchFlag(modifyDto.getExistDispatchFlag())
                .existRankFlag(modifyDto.getExistRankFlag()).build());

    }

    /**
     * 款式工序分析版本审核(仅用于生成下一阶段的任务)
     *
     * @param modify 修改
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean reviewVersion(ModelAnalysisModifyDto modify) {
        List<String> productionArticleNoList = modify.getProduceArticleNoList();
        if (CollUtil.isEmpty(productionArticleNoList)) {
            throw new CheckedException("请选择需要审核的生产货号");
        }

        // 查询当前的款式工序分析
        ModelAnalysis analysis = biz.queryById(modify.getId());
        if (analysis == null) {
            throw new CheckedException("未查询到对应的款式工序分析");
        }

        List<ModelAnalysisOperateAudit> operateAuditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(modify.getId()).build());
        if (CollUtil.isEmpty(operateAuditList)) {
            throw new CheckedException("未查询到对应的款式工序审核记录表");
        }

        // 查询款式版本数据
        List<ModelAnalysisVersion> analysisVersions = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder()
                .analysisId(analysis.getId()).build());
        if (CollUtil.isEmpty(analysisVersions)) {
            throw new CheckedException("未查询到对应的款式工序分析版本数据");
        }
        Map<Integer, List<ModelAnalysisVersion>> analysisVersionGroup = analysisVersions.stream()
                .collect(Collectors.groupingBy(ModelAnalysisVersion::getVersionNumber));
        List<String> auditPersonArticleNoList = new ArrayList<>();
        List<ModelAnalysisOperateAudit> noAuditPersonList = new ArrayList<>();
        // 校验是否已经审核的生产货号
        validateProductionArticleNos(operateAuditList, productionArticleNoList, auditPersonArticleNoList, noAuditPersonList);

        // 查询款式工序数据
        List<ModelAnalysisProcess> analysisProcessList = processBiz.queryList(
                ModelAnalysisProcessQueryDto.builder().analysisId(modify.getId()).build());
        Map<Integer, List<ModelAnalysisProcess>> analysisProcessGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(analysisProcessList)) {
            analysisProcessGroup = analysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getVersionNumber));
            // 校验版本工序是否存在重复
            checkRepetitiveVersionProcess(analysisProcessList, noAuditPersonList);
        }

        // 检查当前款式工序分析对应的货号是否已经全部审核完成
//        List<ModelColourGroup> modelColourGroups = getModelColourGroups(analysis);

        // 查询当前工序分析的版本名称数据
        List<String> produceArticleNoList = analysisVersions.stream().map(ModelAnalysisVersion::getProduceArticleNo).distinct().toList();

        // 修改款式工序分析版本审核
        List<String> auditArticleNoList = new ArrayList<>();
        // 已经审核的版本名称集合
        List<String> reviewProduceArticleNoList = new ArrayList<>();
        updateAuditStatusAndCollectArticleNos(productionArticleNoList, operateAuditList, analysisVersionGroup, auditArticleNoList, reviewProduceArticleNoList);
        // 对比货号，如果货号全部包含就是更新审核完成状态
//        List<String> allColourList = modelColourGroups.stream().map(ModelColourGroup::getColourArticleNo).toList();
//        if (!(new HashSet<>(auditArticleNoList).equals(new HashSet<>(allColourList)))) {
//            modify.setStatus(AnalysisStatus.PART_APPROVED.getCode());
//        } else {
//            modify.setStatus(AnalysisStatus.APPROVED.getCode());
//        }
        if (!new HashSet<>(produceArticleNoList).containsAll(new HashSet<>(reviewProduceArticleNoList))){
            modify.setStatus(AnalysisStatus.PART_APPROVED.getCode());
        }else {
            modify.setStatus(AnalysisStatus.APPROVED.getCode());
        }

        Integer nextStageCode = AnalysisStage.getNextStageCode(analysis.getStage());
        if (nextStageCode == null) {
            return true;
        }
        String nextId = getNextId(analysis, nextStageCode);

        // 只有工序编排和工序分析才会生成工序分析审核记录表
        if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(nextStageCode)) {
            addModelAnalysisOpAudit(nextStageCode, noAuditPersonList, productionArticleNoList, nextId, analysisVersionGroup, analysisProcessGroup);
        }

        // 下一阶段是工价创建
        if (AnalysisStage.WAGES_CREATE.getCode().equals(nextStageCode)) {
            addPriceCreation(nextId, noAuditPersonList, analysisProcessGroup, nextStageCode, analysisVersionGroup);
        }

        return biz.update(modify);
    }

    /**
     * 获取货号数据
     * @param analysis
     * @return
     */
    private List<ModelColourGroup> getModelColourGroups(ModelAnalysis analysis) {
        List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().
                modelId(analysis.getModelId()).build());
        if (StrUtil.isNotBlank(analysis.getSuit())) {
            List<ModelColourGroup> modelColourGroupList = modelColourGroups.stream().filter(modelColourGroup -> analysis.getSuit().equals(modelColourGroup.getSuit())).toList();
            if (CollUtil.isNotEmpty(modelColourGroupList)) {
                modelColourGroups = modelColourGroupList;
            }
        }
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new CheckedException("未查询到对应的款式色域数据");
        }
        return modelColourGroups;
    }

    /**
     * 工序版本回退
     *
     * @param modifyDto 修改
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void backProcessVersion(ModelAnalysisModifyDto modifyDto) {
        List<String> productionArticleNoList = modifyDto.getProduceArticleNoList();
        if (CollUtil.isEmpty(productionArticleNoList)) {
            throw new CheckedException("请选择需要回退的生产货号！");
        }
        // 查询当前的款式工序分析表(当前阶段)
        ModelAnalysis analysis = biz.queryById(modifyDto.getId());
        // 获取下一阶段
        Integer nextStageCode = AnalysisStage.getNextStageCode(analysis.getStage());

        // 查询当前的下一阶段对应的款式工序分析表
        ModelAnalysis nextAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder()
                .modelId(modifyDto.getModelId()).stage(nextStageCode).build());
        if (nextAnalysis == null) {
            throw new CheckedException(AnalysisStage.getNameByCode(nextStageCode) + "对应的数据查询不到!");
        }

        // 当前工段是工序分析，反审核对应的是工序编排
        if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(analysis.getStage())) {
            // 工序分析反审核就要通过版本名称=生产货号是否有一致的，有一致的就反审核
            backProcessArrange(nextAnalysis, productionArticleNoList, nextStageCode);
        } else if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(analysis.getStage())) {
            // 这个时候直接查工序编排对应的审核状态记录表，因为工价创建不去创建对应的审核记录和版本记录表
            List<ModelAnalysisOperateAudit> analysisOperateAuditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto
                    .builder().analysisId(analysis.getId()).stage(analysis.getStage()).produceArticleNoList(productionArticleNoList).build());
            if (CollUtil.isEmpty(analysisOperateAuditList)) {
                throw new CheckedException("未查询到对应的审核记录");
            }
            List<Integer> versionNumberList = analysisOperateAuditList.stream().map(ModelAnalysisOperateAudit::getVersionNumber).distinct().toList();

            //校验当前工价创建审核表的状态
            List<ModelAnalysisArticleStatus> articleStatusList = articleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder()
                    .analysisId(nextAnalysis.getId()).versionNumberList(versionNumberList).build());
            List<String> produceArticleNoList = new ArrayList<>();
            for (ModelAnalysisArticleStatus articleStatus : articleStatusList) {
                // 如果存在 审核中或已审核或已经上传工价 则不能反审
                if (Objects.equals(articleStatus.getAuditStatus(), AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode()) ||
                        Objects.equals(articleStatus.getAuditStatus(), AnalysisArticleStatus.CREATED_UPLOADED.getCode())
                || Objects.equals(articleStatus.getStatus(), AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode())) {
                    produceArticleNoList.add(articleStatus.getProduceArticleNo());
                }
            }
            if (CollUtil.isNotEmpty(produceArticleNoList)) {
                throw new CheckedException(String.join(",", produceArticleNoList) + "：已经在流程审核中，无法反审核");
            }
            // 符合条件的直接删除
            articleStatusBiz.removeBatchByIds(articleStatusList);

            // 工序编排反审核就是删除对应的工价创建
            processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, nextAnalysis.getId())
                    .in(ModelAnalysisProcess::getVersionNumber, versionNumberList));

            // 删除版本
            versionBiz.remove(new LambdaQueryWrapper<ModelAnalysisVersion>().
                    eq(ModelAnalysisVersion::getAnalysisId, nextAnalysis.getId()).in(ModelAnalysisVersion::getVersionNumber, versionNumberList));

            // 校验是否要删除主数据
            List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisId(nextAnalysis.getId()).build());
            if (CollUtil.isEmpty(processList)) {
                biz.remove(new LambdaQueryWrapper<ModelAnalysis>().eq(ModelAnalysis::getId, nextAnalysis.getId()));
            }
        }

        // 更新工序分析的状态
        updateModelAnalysis(analysis, productionArticleNoList);
    }

    /**
     * 工更新对应的工序分析
     *
     * @param analysis                工序分析
     * @param productionArticleNoList 生产货号
     */
    private void updateModelAnalysis(ModelAnalysis analysis, List<String> productionArticleNoList) {
        List<ModelAnalysisOperateAudit> operateAuditList = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(analysis.getId()).stage(analysis.getStage()).build());

        if (CollUtil.isEmpty(operateAuditList)) {
            return;
        }

        if (CollUtil.isNotEmpty(operateAuditList)) {
            operateAuditList.forEach(operateAudit -> {
                if (productionArticleNoList.contains(operateAudit.getProduceArticleNo())) {
                    operateAudit.setAuditStatus(BooleanEnum.NO.getIntCode());
                    operateAudit.setAuditTime(null);
                    operateAudit.setAuditPerson(null);
                    operateAudit.setAuditPersonName(null);
                }
            });
            modelAnalysisOperateAuditBiz.updateBatchById(operateAuditList);
        }

        Integer analysisStatusCode = AnalysisStatus.PART_APPROVED.getCode();
        if (operateAuditList.size() == operateAuditList.stream().filter(operateAudit -> BooleanEnum.NO.getIntCode().equals(operateAudit.getAuditStatus())).count()) {
            analysisStatusCode = AnalysisStatus.CREATED.getCode();
        }

        biz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                .set(ModelAnalysis::getStatus, analysisStatusCode)
                .eq(ModelAnalysis::getId, analysis.getId()));
    }

    /**
     * 款式工序分析-已有款式复制查询列表接口（版本）
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryVersionArticlePage(ModelAnalysisQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getRangeDatetime())) {
            queryDto.setStartCreateTime(queryDto.getRangeDatetime().get(0));
            queryDto.setEndCreateTime(queryDto.getRangeDatetime().get(1));
        }

        // 前端组件影响过生产货号过滤不出
        if (StrUtil.isNotBlank(queryDto.getProduceArticleNo())
                && StrUtil.isNotBlank(queryDto.getNeModelId())) {
            queryDto.setProduceArticleNo(null);
        }

        PageInfo<ModelAnalysisViewDto> pageInfo = biz.queryVersionArticleList(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initVersionResultList(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 回退工序编排
     *
     * @param nextAnalysis            下一个分析
     * @param productionArticleNoList 审核记录表
     */
    private void backProcessArrange(ModelAnalysis nextAnalysis, List<String> productionArticleNoList, Integer nextStageCode) {
        List<ModelAnalysisOperateAudit> analysisOperateAuditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(nextAnalysis.getId()).stage(nextStageCode).build());
        if (CollUtil.isEmpty(analysisOperateAuditList)) {
            throw new CheckedException("未查询到对应的款式工序审核记录表");
        }
        List<ModelAnalysisOperateAudit> matchedAudits = new ArrayList<>();
        List<String> auditedRecords = new ArrayList<>();

        // 历完成匹配和审核状态检查
        for (ModelAnalysisOperateAudit audit : analysisOperateAuditList) {
            if (productionArticleNoList.contains(audit.getProduceArticleNo())) {
                matchedAudits.add(audit);
                if (BooleanEnum.YES.getIntCode().equals(audit.getAuditStatus())) {
                    auditedRecords.add(audit.getProduceArticleNo());
                }
            }
        }

        // 检查是否匹配到生产货号
        if (CollUtil.isEmpty(matchedAudits)) {
            throw new CheckedException("工序编排未匹配出对应的生产货号");
        }

        // 检查是否存在已审核的记录
        if (CollUtil.isNotEmpty(auditedRecords)) {
            throw new CheckedException(String.join(",", auditedRecords) + "对应的工序编排已审核，无法进行反审核！");
        }

        // 提取版本号列表
        List<Integer> versionNumberList = matchedAudits.stream().map(ModelAnalysisOperateAudit::getVersionNumber).distinct().toList();
        // 如果存在一致的情况就删除对应的版本工序和版本表
        List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder()
                .analysisId(nextAnalysis.getId()).versionNumberList(versionNumberList).build());
        if (CollUtil.isNotEmpty(analysisVersionList)) {
            versionBiz.removeBatchByIds(analysisVersionList);
        }

        // 删除审核记录表
        analysisOperateAuditBiz.removeBatchByIds(matchedAudits);
        // 删除对应的版本工序
        processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, nextAnalysis.getId())
                .in(ModelAnalysisProcess::getVersionNumber, versionNumberList));

        if (analysisOperateAuditList.size() == matchedAudits.size()) {
            biz.remove(new LambdaQueryWrapper<ModelAnalysis>().eq(ModelAnalysis::getId, nextAnalysis.getId()));
        }

    }

    /**
     * 获取下一阶段的任务ID
     *
     * @param analysis      款式分析
     * @param nextStageCode 下一阶段code
     * @return {@link String }
     */
    private String getNextId(ModelAnalysis analysis, Integer nextStageCode) {
        ModelAnalysis nextModelAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(analysis.getModelId())
                .stage(nextStageCode).suit(analysis.getSuit()).build());

        //生成下一阶段的任务
        String nextId;
        if (nextModelAnalysis == null) {
            nextId = IdUtil.getSnowflakeNextIdStr();
            analysis.setStage(nextStageCode);
            analysis.setId(nextId);
            analysis.setStatus(AnalysisStatus.MAINTENANCE.getCode());
            analysis.setCreateTime(null);
            analysis.setCreateName(null);
            analysis.setCreator(null);
            analysis.setUpdateTime(null);
            analysis.setUpdateName(null);
            analysis.setUpdater(null);

            biz.save(analysis);
        } else {
            nextId = nextModelAnalysis.getId();
        }
        return nextId;
    }

    /**
     * 新增对应的版本号
     *
     * @param nextStageCode           阶段
     * @param noAuditPersonList       未审核记录
     * @param productionArticleNoList 生产货号列表
     * @param nextId                  下一阶段主键
     * @param analysisVersionGroup    版本号
     */
    private void addModelAnalysisOpAudit(Integer nextStageCode, List<ModelAnalysisOperateAudit> noAuditPersonList,
                                         List<String> productionArticleNoList, String nextId,
                                         Map<Integer, List<ModelAnalysisVersion>> analysisVersionGroup, Map<Integer, List<ModelAnalysisProcess>> processGroup) {
        List<ModelAnalysisOperateAudit> batchOperateAuditSaveList = new ArrayList<>();
        List<ModelAnalysisVersionAddDto> batchVersionSaveList = new ArrayList<>();
        Map<String, String> nextAnalysisVersionMap = getNextAnalysisVersionMap(nextId);
        List<String> checkArticleNoList = new ArrayList<>();
        for (ModelAnalysisOperateAudit arrangeAuditAddDto : noAuditPersonList) {
            if (productionArticleNoList.contains(arrangeAuditAddDto.getProduceArticleNo())) {
                arrangeAuditAddDto.setId(null);
                arrangeAuditAddDto.setAnalysisId(nextId);
                arrangeAuditAddDto.setStage(nextStageCode);
                arrangeAuditAddDto.setAuditStatus(AnalysisOperateAuditStatus.NO.getCode());
                arrangeAuditAddDto.setAuditPersonName(null);
                arrangeAuditAddDto.setProduceArticleNo(arrangeAuditAddDto.getProduceArticleNo());
                arrangeAuditAddDto.setVersionNumber(arrangeAuditAddDto.getVersionNumber());
                batchOperateAuditSaveList.add(arrangeAuditAddDto);

                // 工序新增
                addModelProcess(nextId, arrangeAuditAddDto, processGroup, nextStageCode);

                // 版本明细
                List<ModelAnalysisVersion> analysisVersionList = analysisVersionGroup.get(arrangeAuditAddDto.getVersionNumber());
                if (CollUtil.isEmpty(analysisVersionList)) {
                    continue;
                }
                addModelAnalysisVersion(nextId, analysisVersionList, nextAnalysisVersionMap, checkArticleNoList, batchVersionSaveList);
            }
        }

        if (CollUtil.isNotEmpty(checkArticleNoList)) {
            throw new ServiceException(String.join("/n", checkArticleNoList));
        }


        if (CollUtil.isNotEmpty(batchOperateAuditSaveList)) {
            analysisOperateAuditBiz.saveBatch(batchOperateAuditSaveList);
        }
        if (CollUtil.isNotEmpty(batchVersionSaveList)) {
            versionBiz.batchAdd(batchVersionSaveList);
        }
    }

    /**
     * 添加对应的版本明细
     *
     * @param nextId                 下一阶段
     * @param analysisVersionList    版本
     * @param nextAnalysisVersionMap 下一阶段版本
     * @param checkArticleNoList     检测货号
     * @param batchVersionSaveList   批量保存版本
     */
    private void addModelAnalysisVersion(String nextId, List<ModelAnalysisVersion> analysisVersionList, Map<String, String> nextAnalysisVersionMap, List<String> checkArticleNoList, List<ModelAnalysisVersionAddDto> batchVersionSaveList) {
        if (CollUtil.isEmpty(analysisVersionList)) {
            return;
        }
        List<ModelAnalysisVersionAddDto> analysisVersionAddDos = ModelAnalysisVersionMapper.INSTANCE.entityList2AddDtoList(analysisVersionList);
        for (ModelAnalysisVersionAddDto analysisVersionAddDto : analysisVersionAddDos) {

            // 由于改版成 工序分析下版本可以关联相同的货号 所以这里不能进行货号重复校验
//            String produceArticleNo = nextAnalysisVersionMap.get(analysisVersionAddDto.getArticleNo());
//            if (StrUtil.isNotBlank(produceArticleNo)) {
//                checkArticleNoList.add("下一阶段的款式工序分析中" + produceArticleNo + "版本的" + analysisVersionAddDto.getArticleNo() + "货号已存在");
//                continue;
//            }

            analysisVersionAddDto.setAnalysisId(nextId);
            analysisVersionAddDto.setProduceArticleNo(analysisVersionAddDto.getProduceArticleNo());
        }
        batchVersionSaveList.addAll(analysisVersionAddDos);
    }

    /**
     * 获取下一阶段的版本表
     *
     * @param nextId 下一阶段ID
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getNextAnalysisVersionMap(String nextId) {
        // 查询下一阶段的版本表
        List<ModelAnalysisVersion> nextAnalysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder().analysisId(nextId).build());
        Map<String, String> nextAnalysisVersionMap = new HashMap<>();
        if (CollUtil.isNotEmpty(nextAnalysisVersionList)) {
            nextAnalysisVersionMap = nextAnalysisVersionList.stream().collect(Collectors.toMap(ModelAnalysisVersion::getArticleNo, ModelAnalysisVersion::getProduceArticleNo));
        }
        return nextAnalysisVersionMap;
    }


    /**
     * 工序创建
     *
     * @param nextId               下一阶段ID
     * @param operateAudit         记录
     * @param analysisProcessGroup 工序
     * @param nextStageCode        下一阶段
     */
    private void addModelProcess(String nextId, ModelAnalysisOperateAudit operateAudit,
                                 Map<Integer, List<ModelAnalysisProcess>> analysisProcessGroup, Integer nextStageCode) {
        List<ModelAnalysisProcess> processList = analysisProcessGroup.get(operateAudit.getVersionNumber());
        if (CollUtil.isEmpty(processList)) {
            if (AnalysisStage.WAGES_CREATE.getCode().equals(nextStageCode)) {
                throw new ServiceException("下一阶段为工价创建，请检查该款: " + operateAudit.getProduceArticleNo() + "的版本明细对应的工序是否为空");
            }
            return;
        }
        List<ModelAnalysisProcessAddDto> batchAddList = new ArrayList<>();
        for (ModelAnalysisProcess analysisProcess : processList) {
            analysisProcess.setAnalysisId(nextId);
            analysisProcess.setId(null);
            analysisProcess.setSortNumber(analysisProcess.getCostSortNumber());
            if (AnalysisStage.WAGES_CREATE.getCode().equals(nextStageCode)) {
                analysisProcess.setWages(BigDecimal.ZERO);
            }
            batchAddList.add(ModelAnalysisProcessMapper.INSTANCE.entity2AddDto(analysisProcess));
        }


        if (CollUtil.isNotEmpty(batchAddList)) {
            processBiz.batchAdd(batchAddList);
        }
    }


    /**
     * 工价创建
     *
     * @param nextId            下一阶段ID
     * @param noAuditPersonList 未审核货号
     */
    private void addPriceCreation(String nextId,
                                  List<ModelAnalysisOperateAudit> noAuditPersonList,
                                  Map<Integer, List<ModelAnalysisProcess>> analysisProcessGroup,
                                  Integer nextStageCode, Map<Integer, List<ModelAnalysisVersion>> analysisVersionGroup) {
        if (CollUtil.isEmpty(noAuditPersonList)) {
            return;
        }
        // 查询下一阶段的版本号对应货号是否存在重复
        List<String> checkArticleNoList = new ArrayList<>();
        Map<String, String> nextAnalysisVersionMap = getNextAnalysisVersionMap(nextId);
        List<ModelAnalysisArticleStatusAddDto> batchAddList = new ArrayList<>();
        List<ModelAnalysisVersionAddDto> batchVersionSaveList = new ArrayList<>();
        for (ModelAnalysisOperateAudit operateAudit : noAuditPersonList) {
            List<ModelAnalysisVersion> modelAnalysisVersionList = analysisVersionGroup.get(operateAudit.getVersionNumber());
            ModelAnalysisArticleStatusAddDto statusAddDto = getAnalysisArticleStatusAddDto(nextId, operateAudit, modelAnalysisVersionList);
            batchAddList.add(statusAddDto);

            addModelProcess(nextId, operateAudit, analysisProcessGroup, nextStageCode);
            addModelAnalysisVersion(nextId, modelAnalysisVersionList, nextAnalysisVersionMap, checkArticleNoList, batchVersionSaveList);
        }
        if (CollUtil.isNotEmpty(batchAddList)) {
            articleStatusBiz.batchAdd(batchAddList);
        }
        if (CollUtil.isNotEmpty(batchVersionSaveList)) {
            versionBiz.batchAdd(batchVersionSaveList);

        }
    }

    /**
     * 工价创建状态审核表数据封装
     *
     * @param nextId       下一阶段ID
     * @param operateAudit 审核记录
     * @return {@link ModelAnalysisArticleStatusAddDto }
     */
    private ModelAnalysisArticleStatusAddDto getAnalysisArticleStatusAddDto(String nextId, ModelAnalysisOperateAudit operateAudit, List<ModelAnalysisVersion> modelAnalysisVersionList) {
        ModelAnalysisArticleStatusAddDto statusAddDto = new ModelAnalysisArticleStatusAddDto();
        statusAddDto.setAnalysisId(nextId);
        statusAddDto.setModelId(operateAudit.getModelId());
        statusAddDto.setModelId(operateAudit.getModelId());
        statusAddDto.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
        statusAddDto.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
        statusAddDto.setSyncFlag(AnalysisArticleSyncFlag.NOT_SYNC.getCode());
        statusAddDto.setVersionNumber(operateAudit.getVersionNumber());
        statusAddDto.setProduceArticleNo(operateAudit.getProduceArticleNo());

        if (CollUtil.isNotEmpty(modelAnalysisVersionList)) {
            String articleNo = modelAnalysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).collect(Collectors.joining(","));
            statusAddDto.setArticleNo(articleNo);
        }

        return statusAddDto;
    }

    /**
     * 验证生产货号
     *
     * @param operateAuditList         审核记录
     * @param productionArticleNoList  生产货号
     * @param auditPersonArticleNoList 审核货号
     * @param noAuditPersonList        未审核货号
     */
    private void validateProductionArticleNos(List<ModelAnalysisOperateAudit> operateAuditList, List<String> productionArticleNoList, List<String> auditPersonArticleNoList, List<ModelAnalysisOperateAudit> noAuditPersonList) {
        for (ModelAnalysisOperateAudit operateAudit : operateAuditList) {
            if (productionArticleNoList.contains(operateAudit.getProduceArticleNo())) {
                if (BooleanEnum.YES.getIntCode().equals(operateAudit.getAuditStatus())) {
                    auditPersonArticleNoList.add(operateAudit.getProduceArticleNo());
                } else {
                    noAuditPersonList.add(operateAudit);
                }
            }
        }
        if (CollUtil.isNotEmpty(auditPersonArticleNoList)) {
            throw new CheckedException(auditPersonArticleNoList + "已经审核请检查。");
        }
    }


    /**
     * 修改款式工序分析版本审核
     *
     * @param productionArticleNoList 生产货号
     * @param operateAuditList        操作审核列表
     * @param analysisVersionGroup    模型分析版本组
     * @param auditArticleNoList      审核货号列表
     */
    private void updateAuditStatusAndCollectArticleNos(List<String> productionArticleNoList,
                                                       List<ModelAnalysisOperateAudit> operateAuditList,
                                                       Map<Integer, List<ModelAnalysisVersion>> analysisVersionGroup,
                                                       List<String> auditArticleNoList,List<String> reviewProduceArticleNoList) {

        List<ModelAnalysisOperateAudit> batchUpdate = new ArrayList<>();

        for (ModelAnalysisOperateAudit operateAudit : operateAuditList) {
            boolean isAudited = BooleanEnum.YES.getIntCode().equals(operateAudit.getAuditStatus());
            boolean isTargetArticleNo = productionArticleNoList.contains(operateAudit.getProduceArticleNo());

            // 收集已审核的货号
            if (isAudited) {
                reviewProduceArticleNoList.add(operateAudit.getProduceArticleNo());
//                List<ModelAnalysisVersion> versionArticleNos = analysisVersionGroup.get(operateAudit.getVersionNumber());
//                if (CollUtil.isNotEmpty(versionArticleNos)) {
//                    auditArticleNoList.addAll(versionArticleNos.stream().map(ModelAnalysisVersion::getArticleNo).toList());
//                }
            }

            // 更新目标货号的审核状态
            if (isTargetArticleNo) {
//                List<ModelAnalysisVersion> versionArticleNos = analysisVersionGroup.get(operateAudit.getVersionNumber());
                reviewProduceArticleNoList.add(operateAudit.getProduceArticleNo());
//                if (CollUtil.isNotEmpty(versionArticleNos)) {
//                    auditArticleNoList.addAll(versionArticleNos.stream().map(ModelAnalysisVersion::getArticleNo).toList());
//                }
                operateAudit.setAuditPerson(LoginHelper.getUserId());
                operateAudit.setAuditPersonName(LoginHelper.getNickname());
                operateAudit.setAuditTime(LocalDateTime.now());
                operateAudit.setAuditStatus(AnalysisOperateAuditStatus.YES.getCode());
                batchUpdate.add(operateAudit);
            }

        }

        // 批量更新审核状态
        if (CollUtil.isNotEmpty(batchUpdate)) {
            analysisOperateAuditBiz.updateBatchById(batchUpdate);
        }
    }

    /**
     * 校验版本工序是否存在重复
     *
     * @param analysisProcessList 款式工序
     * @param operateAuditList    工序审核
     */
    private void checkRepetitiveVersionProcess(List<ModelAnalysisProcess> analysisProcessList, List<ModelAnalysisOperateAudit> operateAuditList) {
        if (CollUtil.isEmpty(analysisProcessList)) {
            throw new CheckedException("没有对应的工序数据");
        }

        // 按版本号分组
        Map<Integer, List<ModelAnalysisProcess>> processByVersion = analysisProcessList.stream()
                .collect(Collectors.groupingBy(ModelAnalysisProcess::getVersionNumber));

        // 校验逻辑
        List<String> errorMessages = new ArrayList<>();
        for (ModelAnalysisOperateAudit audit : operateAuditList) {
            String produceArticleNo = audit.getProduceArticleNo();
            List<ModelAnalysisProcess> versionProcessList = processByVersion.get(audit.getVersionNumber());
            if (CollUtil.isEmpty(versionProcessList)) {
//                errorMessages.add("生产货号：" + produceArticleNo + " 没有对应的工序");
                continue;
            }

            // 校验重复项
            checkProcessDuplicates(versionProcessList, produceArticleNo, errorMessages);
        }

        // 如果存在错误信息，抛出异常
        if (CollUtil.isNotEmpty(errorMessages)) {
            throw new CheckedException(String.join("\n", errorMessages));
        }
    }


    /**
     * 校验工序的重复项
     *
     * @param processList      工序列表
     * @param produceArticleNo 生产货号
     * @param errorMessages    错误信息收集器
     */
    private void checkProcessDuplicates(List<ModelAnalysisProcess> processList, String produceArticleNo, List<String> errorMessages) {
        // 校验同名同代码的工序
        Set<String> uniqueCodeAndName = new HashSet<>();
        List<String> duplicateCodeAndName = processList.stream().map(p -> p.getProcessCode() + "-" + p.getProcessName())
                .filter(codeAndName -> !uniqueCodeAndName.add(codeAndName)).distinct().toList();
        if (CollUtil.isNotEmpty(duplicateCodeAndName)) {
            errorMessages.add("生产货号：" + produceArticleNo + "，同名同代码的工序：" + String.join(",", duplicateCodeAndName));
        }

        // 校验重复工序代码
        Set<String> uniqueCode = new HashSet<>();
        List<String> duplicateCode = processList.stream().map(ModelAnalysisProcess::getProcessCode).filter(code -> !uniqueCode.add(code))
                .distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(duplicateCode)) {
            errorMessages.add("生产货号：" + produceArticleNo + "，重复工序代码：" + String.join(",", duplicateCode));
        }

        // 校验重复工序名称
        Set<String> uniqueName = new HashSet<>();
        List<String> duplicateName = processList.stream().map(ModelAnalysisProcess::getProcessName).filter(name -> !uniqueName.add(name))
                .distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(duplicateName)) {
            errorMessages.add("生产货号：" + produceArticleNo + "，重复工序名称：" + String.join(",", duplicateName));
        }
    }

    /**
     * 同安工价创建按钮状态
     *
     * @param list 列表
     */
    private void initTsArticleBtnStatus(List<ModelAnalysisViewDto> list, ModelAnalysisQueryDto queryModelAnalysisDto) {
        if (CollUtil.isEmpty(list)) {
            return;
        }

        // 提取颜色信息主键
        Map<String, String> modelColourGroupMap = getModelColourGroupMap(list);

        // 财务
        boolean finance = false;
        // 成本
        boolean cost = false;
        if (Objects.equals(AnalysisArticleStatus.CREATED_UPLOADED.getCode(), queryModelAnalysisDto.getArticleStatus())
                && Objects.equals(AnalysisArticleAudiStatus.FINISH_AUDIT.getCode(), queryModelAnalysisDto.getAuditStatus())) {
            LoginUserRole loginUserRole = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + LoginHelper.getUserId());
            // 获取角色名称
            if (loginUserRole != null) {
                List<String> roleNames = loginUserRole.getRoleNames();
                finance = CollUtil.contains(roleNames, RoleEnum.FINANCE.getName());
                cost = CollUtil.containsAny(roleNames, Arrays.asList(RoleEnum.CBIE.getName(), RoleEnum.IE_MANAGER.getName()));
            }
        }

        for (ModelAnalysisViewDto modelAnalysisViewDto : list) {
            initColourDetails(modelAnalysisViewDto, modelColourGroupMap);
            setButtonStatus(modelAnalysisViewDto, finance, cost);
        }
    }


    /**
     * 同安工价设置按钮状态
     *
     * @param viewDto   模型分析视图
     * @param isFinance 是否是财务
     * @param isCost    是否是成本
     */
    private void setButtonStatus(ModelAnalysisViewDto viewDto, boolean isFinance, boolean isCost) {
        Integer syncFlag = viewDto.getSyncFlag();
        Integer articleStatus = viewDto.getArticleStatus();

        if (AnalysisArticleSyncFlag.NOT_SYNC.getCode().equals(syncFlag)) {
            if (AnalysisArticleStatus.NO_CREATED.getCode().equals(articleStatus)
                    || AnalysisArticleStatus.BACK.getCode().equals(articleStatus)) {
                viewDto.setBtnsStatus(0);
            } else if (AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode().equals(articleStatus)) {
                viewDto.setBtnsStatus(1);
            } else if (AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(articleStatus)) {
                viewDto.setBtnsStatus(determineUploadedStatus(isFinance, isCost));
            }
        } else if (AnalysisArticleSyncFlag.SYNC.getCode().equals(syncFlag)) {
            viewDto.setBtnsStatus(isFinance ? 3 : 1);
        }
    }


    /**
     * 确定已上传状态下的按钮状态
     *
     * @param isFinance 是否为财务角色
     * @param isCost    是否为成本角色
     * @return 按钮状态
     */
    private int determineUploadedStatus(boolean isFinance, boolean isCost) {
        if (isCost) {
            return 2;
        }
        if (isFinance) {
            return 4;
        }

        return 1;
    }

    /**
     * 获取颜色信息
     *
     * @param modelAnalysisViewDto 模型分析视图
     * @param modelColourGroupMap  模型颜色组
     */
    private void initColourDetails(ModelAnalysisViewDto modelAnalysisViewDto, Map<String, String> modelColourGroupMap) {
        String articleNo = modelAnalysisViewDto.getArticleNo();
        if (StrUtil.isNotBlank(articleNo) && CollUtil.isNotEmpty(modelColourGroupMap)) {
            List<String> colourDetails = Arrays.stream(articleNo.split(","))
                    .map(article -> modelColourGroupMap.get(modelAnalysisViewDto.getModelId() + "-" + article))
                    .filter(Objects::nonNull)
                    .toList();
            if (CollUtil.isNotEmpty(colourDetails)) {
                modelAnalysisViewDto.setColourDetails(String.join(",", colourDetails));
            }
        }
    }

    private Map<String, String> getModelColourGroupMap(List<ModelAnalysisViewDto> list) {
        List<String> modelIdList = list.stream().map(ModelAnalysisViewDto::getModelId).distinct().toList();
        List<ModelColourGroup> modelColourGroups = groupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, String> modelColourGroupMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            modelColourGroupMap = modelColourGroups.stream().collect(Collectors.toMap(group -> group.getModelId() + "-" + group.getColourArticleNo(), ModelColourGroup::getColourDetails, (old, newOne) -> old));
        }
        return modelColourGroupMap;
    }

    /**
     * 配套工序推送
     *
     * @param putVo 推送vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/06/26 11:15:45
     */
    @Override
    public Boolean pushProcessCrop(ModelAnalysisPutVo putVo) {

        if (CollUtil.isEmpty(putVo.getIdList())) {
            throw new CheckedException("请选择需要推送的数据！");
        }

        List<ModelAnalysis> modelAnalysisList = biz.queryList(ModelAnalysisQueryDto.builder().idList(putVo.getIdList()).build());
        if (CollUtil.isEmpty(modelAnalysisList)) {
            return false;
        }

        List<String> modelIdList = modelAnalysisList.stream().map(ModelAnalysis::getModelId).distinct().toList();

        // 1.查询是否已生成过的工价创建工序分析
        List<ModelAnalysis> wagesModelAnalysisList = biz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList)
                .stage(AnalysisStage.WAGES_CREATE.getCode()).build());

        if (CollUtil.isEmpty(wagesModelAnalysisList)) {
            throw new CheckedException("勾选数据工价创建工序分析未生成数据，请先进行工价创建审核！");
        }

        // 2.查询工价创建货号工段状态表
        List<ModelAnalysisArticleWorkshopStatus> workshopStatusesList = modelAnalysisArticleWorkshopStatusBiz
                .queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder()
                        .analysisIdList(wagesModelAnalysisList.stream().map(ModelAnalysis::getId).toList())
                        .build());
        if (CollUtil.isEmpty(workshopStatusesList)) {
            throw new CheckedException("勾选数据配套工价创建未生成数据，请先进行配套工价审核！");
        }
        if (CollUtil.isNotEmpty(workshopStatusesList)) {
            List<String> workshopModelIdList = workshopStatusesList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
            // 过滤出 没有生成配套工价创建的款式
            List<String> notGenerateModelIdList = modelIdList.stream().filter(i -> !workshopModelIdList.contains(i)).toList();
            if (CollUtil.isNotEmpty(notGenerateModelIdList)) {
                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(notGenerateModelIdList).build());
                throw new CheckedException("以下款式没有配套工价创建未生成数据，请先进行配套工价审核：" + models.stream().map(Model::getModelCode).collect(Collectors.joining(",")));
            }
        }
        // 3.开始处理数据
        Map<String, List<ModelAnalysisArticleWorkshopStatus>> modelWorkshopMap = workshopStatusesList.stream().collect(Collectors.groupingBy(ModelAnalysisArticleWorkshopStatus::getModelId));
        Map<String, List<ModelAnalysis>> wagesModelAnalysisMap = wagesModelAnalysisList.stream().collect(Collectors.groupingBy(ModelAnalysis::getModelId));
        List<ModelAnalysisProcess> updateProcessList = new ArrayList<>();
        List<ModelAnalysisProcess> addProcessList = new ArrayList<>();

        for (ModelAnalysis modelAnalysis : modelAnalysisList) {
            processCropListHandleInit(modelAnalysis, modelWorkshopMap, wagesModelAnalysisMap, updateProcessList, addProcessList, wagesModelAnalysisList);

        }

        // 4.数据入库
        if (CollUtil.isNotEmpty(updateProcessList)) {
            processBiz.updateBatchById(updateProcessList);
        }
        if (CollUtil.isNotEmpty(addProcessList)) {
            processBiz.saveBatch(addProcessList);
        }
        return Boolean.TRUE;
    }

    private void processCropListHandleInit(ModelAnalysis modelAnalysis, Map<String, List<ModelAnalysisArticleWorkshopStatus>> modelWorkshopMap, Map<String, List<ModelAnalysis>> wagesModelAnalysisMap, List<ModelAnalysisProcess> updateProcessList, List<ModelAnalysisProcess> addProcessList, List<ModelAnalysis> wagesModelAnalysisList) {
        if (!modelWorkshopMap.containsKey(modelAnalysis.getModelId()) || !wagesModelAnalysisMap.containsKey(modelAnalysis.getModelId())) {
            return;
        }
        List<ModelAnalysisArticleWorkshopStatus> workshopStatuses = modelWorkshopMap.get(modelAnalysis.getModelId());
        ModelAnalysis wagesModelAnalysis = wagesModelAnalysisMap.get(modelAnalysis.getModelId()).get(0);
        List<String> wrokshopList = workshopStatuses.stream().map(ModelAnalysisArticleWorkshopStatus::getWorkshop).distinct().toList();

        // 工序分析工序
        List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().workShopIdList(wrokshopList).eqAnalysisId(modelAnalysis.getId()).build());
        Map<String, List<ModelAnalysisProcess>> modelAnalysisProcessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(processList)) {
            modelAnalysisProcessMap = processList.stream().collect(Collectors.groupingBy(s -> s.getWorkshop() + "-" + s.getArticleNo()));
        }

        // 配套工价创建工序
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().workShopIdList(wrokshopList).eqAnalysisId(wagesModelAnalysis.getId()).build());
        Map<String, List<ModelAnalysisProcess>> cropProcessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            cropProcessMap = modelAnalysisProcesses.stream().collect(Collectors.groupingBy(s -> s.getWorkshop() + "-" + s.getArticleNo()));
        }

        Map<String, List<ModelAnalysisProcess>> finalCropProcessMap = cropProcessMap;
        modelAnalysisProcessMap.forEach((workshop, modelAnalysisProcessList) -> {
            if (finalCropProcessMap.containsKey(workshop)) {
                List<ModelAnalysisProcess> soureProcessList = finalCropProcessMap.get(workshop);
                List<String> moelProcessIdList = modelAnalysisProcessList.stream().map(ModelAnalysisProcess::getProcessId).distinct().toList();
                // 过滤要禁用的工序
                List<ModelAnalysisProcess> disableAnalysisProcessList = soureProcessList.stream().filter(i -> !moelProcessIdList.contains(i.getProcessId())).toList();
                for (ModelAnalysisProcess modelAnalysisProcess : disableAnalysisProcessList) {
                    modelAnalysisProcess.setDisableFlag(DisableFlag.DISABLE.getCode());
                    updateProcessList.add(modelAnalysisProcess);
                }
                // 过滤要新增的工序
                List<String> tagerProcessIdList = soureProcessList.stream().map(ModelAnalysisProcess::getProcessId).distinct().toList();
                List<ModelAnalysisProcess> addAnalysisProcessList = modelAnalysisProcessList.stream().filter(i -> !tagerProcessIdList.contains(i.getProcessId())).toList();
                addModelAnalysisProcess(addAnalysisProcessList, addProcessList, wagesModelAnalysisList.get(0).getId());
            } else {
                // 配套工价创建工序下没有 则直接新增
                addModelAnalysisProcess(modelAnalysisProcessList, addProcessList, wagesModelAnalysisList.get(0).getId());
            }
        });
    }

    private static void addModelAnalysisProcess(List<ModelAnalysisProcess> modelAnalysisProcessList, List<ModelAnalysisProcess> addProcessList, String analysisId) {
        for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcessList) {
            ModelAnalysisProcess addModelAnalysisProcess = new ModelAnalysisProcess();
            BeanUtils.copyProperties(modelAnalysisProcess, addModelAnalysisProcess);
            addModelAnalysisProcess.setId(null);
            addModelAnalysisProcess.setAnalysisId(analysisId);
            addModelAnalysisProcess.setSyncType(AnalysisSyncType.INSERT.getCode());
            addModelAnalysisProcess.setCreateName(null);
            addModelAnalysisProcess.setCreateTime(null);
            addModelAnalysisProcess.setCreator(null);
            addModelAnalysisProcess.setUpdateName(null);
            addModelAnalysisProcess.setUpdateTime(null);
            addModelAnalysisProcess.setUpdater(null);
            addProcessList.add(addModelAnalysisProcess);
        }
    }

    /**
     * 同安-同步订单系数
     *
     * @param modifyDto 修改参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean taSyncOrderLevel(ModelAnalysisModifyDto modifyDto) {
        // 查询分析信息
        ModelAnalysis analysis = biz.queryById(modifyDto.getId());
        if (analysis == null) {
            throw new ServiceException("分析信息不存在");
        }

        // 查询款式信息
        Model model = modelBiz.queryById(analysis.getModelId());

        // 查询工序分析对应工序
        List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto
                .builder().eqAnalysisId(analysis.getId()).articleNo(modifyDto.getArticleNo()).versionNumber(modifyDto.getVersionNumber()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new ServiceException("工序分析对应工序为空");
        }

        // 查询对应生产计划总数
        int orderQuantity = getOrderQuantity(model);
        if (orderQuantity <= 0) {
            throw new ServiceException("生产订单数量为0");
        }

        // 查询订单系数
        List<DataOrderLevelViewDto> orderLevelViewDtoList = dataOrderLevelClient
                .queryList(DataOrderLevelQueryDto.builder().brandId(model.getBrandId()).build());
        if (CollUtil.isEmpty(orderLevelViewDtoList)) {
            throw new ServiceException("基础数据订单系数为空");
        }

        List<DataOrderLevelViewDto> matchedList = orderLevelViewDtoList.stream()
                .peek(dto -> {
                    if (dto.getOrderNumberEnd() == null) {
                        dto.setOrderNumberEnd(orderQuantity);
                    }
                }).filter(dto -> dto.getOrderNumberBegin() != null
                        && dto.getOrderNumberBegin() <= orderQuantity
                        && dto.getOrderNumberEnd() >= orderQuantity).toList();

        Map<String, BigDecimal> orderLevelMap = new HashMap<>();
        for (DataOrderLevelViewDto levelViewDto : matchedList) {
            List<String> workshopIdList = Arrays.asList(levelViewDto.getWorkshopId().split(","));
            if (CollUtil.isNotEmpty(workshopIdList)) {
                for (String workshopId : workshopIdList) {
                    orderLevelMap.put(workshopId, levelViewDto.getOrderLevel());
                }
            }
        }

        List<ModelAnalysisProcess> updateProcessList = processList.stream()
                .map(analysisProcess -> {
                    BigDecimal orderCoefficient = orderLevelMap.get(analysisProcess.getWorkshop());
                    return orderCoefficient != null ?
                            ModelAnalysisProcess.builder().id(analysisProcess.getId()).orderCoefficient(orderCoefficient).build() : null;
                })
                .filter(Objects::nonNull)
                .toList();

        if (CollUtil.isNotEmpty(updateProcessList)) {
            processBiz.updateBatchById(updateProcessList);
        }

        return Boolean.TRUE;
    }

    /**
     * 获取生产计划总数
     *
     * @param model 款式
     * @return int
     */
    private int getOrderQuantity(Model model) {
        ProductionOrder productionOrder = getProductionOrderList(model);
        if (productionOrder == null) {
            throw new ServiceException("未找到对应的生产计划");
        }

        return productionOrder.getOrderQuantity();
    }

    /**
     * 校验当前登录人是否为对应角色的人
     *
     * @param queryDto 查询dto
     * @return boolean
     */
    private boolean ieManageAndProductDirectorCheck(ModelAnalysisQueryDto queryDto) {
        if (queryDto.getAuditStatus() != null && (AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode().equals(queryDto.getAuditStatus()) ||
                AnalysisArticleAudiStatus.PRODUCT_DIRECTOR_AUDIT.getCode().equals(queryDto.getAuditStatus()) ||
                AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode().equals(queryDto.getAuditStatus()))) {
            List<String> roleNameList = new ArrayList<>();
            if (AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode().equals(queryDto.getAuditStatus())) {
                roleNameList.add(RoleEnum.PRODUCT_MANAGER.getName());
            }
            if (AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode().equals(queryDto.getAuditStatus())) {
                roleNameList.add(RoleEnum.IE_MANAGER.getName());
            }
            if (AnalysisArticleAudiStatus.PRODUCT_DIRECTOR_AUDIT.getCode().equals(queryDto.getAuditStatus())) {
                roleNameList.add(RoleEnum.CBH.getName());
                roleNameList.add(RoleEnum.CBJL.getName());
                roleNameList.add(RoleEnum.SYSTEM_MANAGER.getName());
            }
            List<AccountUserViewDto> userViewDtoList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder().roleNameList(roleNameList).build());
            if (CollUtil.isEmpty(userViewDtoList)) {
                return true;
            }
            List<AccountUserViewDto> userList = userViewDtoList.stream().filter(i -> i.getId().equals(LoginHelper.getUserId())).toList();
            return CollUtil.isEmpty(userList);
        }
        return false;
    }

    /**
     * 初始化工序分析货号状态表按钮类型
     * 工价创建
     * 待创建 待审核   编辑
     * 已驳回 待审核   编辑
     * 已驳回 已驳回   编辑
     * 待确认 待审核   编辑   确认
     * 已确认 待审核   编辑
     * 已确认 审核中   编辑
     * 已确认 已审核 没有同步  编辑
     * 已确认 已审核  同步  编辑
     * 工价审核
     * 已确认  待审核  编辑  审批
     * 已确认  审核中  编辑  审核
     * 已确认  已审核  编辑  同步
     * 已确认  已审核  已同步  没有按钮
     * <p>
     * 编辑 1
     * 编辑 确认 2
     * 编辑 审核 3
     * 编辑  同步 4
     * 没有按钮 5
     *
     * @param list      列表
     * @param auditFlag 审核标志
     */
    private void initArticleBtnStatus(List<ModelAnalysisViewDto> list, Integer auditFlag) {
        if (CollUtil.isNotEmpty(list)) {
            for (ModelAnalysisViewDto modelAnalysisViewDto : list) {
                //工序编排新增工序自动同步(0-无新增,1-有新增)
                if (modelAnalysisViewDto.getSyncFlag() != null && BooleanEnum.YES.getIntCode().equals(modelAnalysisViewDto.getSyncFlag())) {
                    modelAnalysisViewDto.setRowColorType(RowColorType.RED.getCode());
                }
                if (BooleanEnum.NO.getIntCode().equals(modelAnalysisViewDto.getAuditSubmitFlag())) {
                    if (AnalysisArticleStatus.NO_CREATED.getCode().equals(modelAnalysisViewDto.getArticleStatus())
                            || AnalysisArticleStatus.BACK.getCode().equals(modelAnalysisViewDto.getArticleStatus())) {
                        modelAnalysisViewDto.setBtnsStatus(1);
                    }
                    if (AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode().equals(modelAnalysisViewDto.getArticleStatus())) {
                        modelAnalysisViewDto.setBtnsStatus(2);
                    }
                    if (AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(modelAnalysisViewDto.getArticleStatus())) {
                        modelAnalysisViewDto.setBtnsStatus(3);
                    }
                }
                if (BooleanEnum.YES.getIntCode().equals(modelAnalysisViewDto.getAuditSubmitFlag())) {
                    if (!AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(modelAnalysisViewDto.getArticleAuditStatus())) {
                        modelAnalysisViewDto.setBtnsStatus(4);
                    }
                    if (AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(modelAnalysisViewDto.getArticleAuditStatus())) {
                        modelAnalysisViewDto.setBtnsStatus(5);
                    }
                    if (AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(modelAnalysisViewDto.getArticleAuditStatus()) &&
                            BooleanEnum.YES.getIntCode().equals(modelAnalysisViewDto.getSyncFlag())) {
                        modelAnalysisViewDto.setBtnsStatus(6);
                    }
                }
            }
        }
    }


    /**
     * 初始化货号维度款式工序分析查询结果
     *
     * @param list 列表
     */
    private void initArticleResultList(List<ModelAnalysisViewDto> list, Boolean source) {
        if (CollUtil.isNotEmpty(list)) {
            List<String> modelIdList = list.stream().map(ModelAnalysisViewDto::getModelId).distinct().toList();
            Map<String, List<WorkFile>> fileMap = null;
            Map<String, Model> modelMap = new HashMap<>();
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().fileNode(WorkFileNode.MODEL.getCode())
                        .fileType(FileType.IMAGE.getCode()).linkIdList(modelIdList).build());
                if (CollUtil.isNotEmpty(workFiles)) {
                    fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
                }

                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(models)) {
                    modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
                }
            }
            //工序列表键值对
            List<String> analysisIdList = list.stream().map(ModelAnalysisViewDto::getId).distinct().toList();
            Map<String, List<ModelAnalysisProcess>> processMap = new HashMap<>();
            Map<String, List<ModelAnalysisProcess>> modelProcessMap = new HashMap<>();
            if (CollUtil.isNotEmpty(analysisIdList)) {
                // 判断是配套工价进来的还是 工价创建进来的 判断是否有货号
                if (source) {
                    // 配套工价创建 只查询非吊挂工序
                    List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).neWorkshopNo(WorkshopCodeEnum.DG.getCode()).build());
                    if (CollUtil.isNotEmpty(processList)) {
                        // 根据款式分组
                        List<String> articleNoList = new ArrayList<>();
                        processList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getModelId)).forEach((modelId, processList1) -> {
                            // 排序后取第一个货号的工序数据
                            String articleNo = processList1.stream().filter(i -> StrUtil.isNotBlank(i.getArticleNo())).sorted(Comparator.comparing(ModelAnalysisProcess::getArticleNo)).toList().get(0).getArticleNo();
                            articleNoList.add(articleNo);
                        });
                        modelProcessMap = processList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo));
                        processMap = processList.stream().filter(i -> articleNoList.contains(i.getArticleNo())).collect(Collectors.groupingBy(i -> i.getModelId() + "-" + i.getAnalysisId() + "-" + i.getWorkshop()));
                    }
                } else {
                    // 车缝工价创建 只查询吊挂工序
                    List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).workshopNo(WorkshopCodeEnum.DG.getCode()).build());
                    if (CollUtil.isNotEmpty(processList)) {
                        processMap = processList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + "-" + i.getAnalysisId() + "-" + i.getArticleNo()));
                    }
                }

            }
            // 循环处理数据
            encapsulationModelAnalysis(list, source, fileMap, modelProcessMap, processMap, modelMap);
        }
    }

    /**
     * 封装工序分析数据
     * @param list
     * @param source
     * @param fileMap
     * @param modelProcessMap
     * @param processMap
     * @param modelMap
     */
    private static void encapsulationModelAnalysis(List<ModelAnalysisViewDto> list, Boolean source, Map<String, List<WorkFile>> fileMap,
                                                   Map<String, List<ModelAnalysisProcess>> modelProcessMap, Map<String, List<ModelAnalysisProcess>> processMap,
                                                   Map<String, Model> modelMap) {
        for (ModelAnalysisViewDto modelAnalysisViewDto : list) {
            modelAnalysisViewDto.setStatusName(AnalysisArticleStatus.getNameByCode(modelAnalysisViewDto.getArticleStatus()));
            modelAnalysisViewDto.setSyncFlagName(AnalysisArticleSyncFlag.getNameByCode(modelAnalysisViewDto.getSyncFlag()));
            modelAnalysisViewDto.setArticleAuditStatusName(AnalysisArticleAudiStatus.getNameByCode(modelAnalysisViewDto.getArticleAuditStatus()));
            modelAnalysisViewDto.setStageName(AnalysisStage.getNameByCode(modelAnalysisViewDto.getStage()));
            if (CollUtil.isNotEmpty(fileMap) && StrUtil.isNotBlank(modelAnalysisViewDto.getModelId()) && fileMap.containsKey(modelAnalysisViewDto.getModelId())) {
                modelAnalysisViewDto.setImageList(fileMap.get(modelAnalysisViewDto.getModelId()).stream().map(WorkFile::getUrl).toList());
            }
            //工价总额设置
            setSumWages(source, modelProcessMap, processMap, modelAnalysisViewDto);

            if (modelMap.containsKey(modelAnalysisViewDto.getModelId())) {
                Model model = modelMap.get(modelAnalysisViewDto.getModelId());
                modelAnalysisViewDto.setModelCode(model.getModelCode());
                modelAnalysisViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
            if (modelAnalysisViewDto.getSplitArticleNoStatus() != null) {
                modelAnalysisViewDto.setSplitArticleNoStatusName(modelAnalysisViewDto.getSplitArticleNoStatus() ? "是" : "否");
            }


        }
    }

    /**
     * 工价总额设置
     * @param source
     * @param modelProcessMap
     * @param processMap
     * @param modelAnalysisViewDto
     */
    private static void setSumWages(Boolean source, Map<String, List<ModelAnalysisProcess>> modelProcessMap, Map<String, List<ModelAnalysisProcess>> processMap, ModelAnalysisViewDto modelAnalysisViewDto) {
        if (source) {
            if (StrUtil.isNotBlank(modelAnalysisViewDto.getSuit())) {
                // 套装
                modelProcessMap.forEach((articleNo, processList1) -> {
                    if (articleNo.contains("/")) {
                        String suit = articleNo.split("/")[1];
                        if (modelAnalysisViewDto.getSuit().equals(suit)) {
                            modelAnalysisViewDto.setSumWages(processList1.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).map(ModelAnalysisProcess::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
                        }
                    }
                });
            } else {
                // 非套装
                if (CollUtil.isNotEmpty(processMap) && processMap.containsKey(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getWorkshop())) {
                    List<ModelAnalysisProcess> tmpProcessList = processMap.get(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getWorkshop());
                    modelAnalysisViewDto.setSumWages(tmpProcessList.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).map(ModelAnalysisProcess::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
                }
            }

        } else {
            if (CollUtil.isNotEmpty(processMap) && processMap.containsKey(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getArticleNo())) {
                List<ModelAnalysisProcess> tmpProcessList = processMap.get(modelAnalysisViewDto.getModelId() + "-" + modelAnalysisViewDto.getId() + "-" + modelAnalysisViewDto.getArticleNo());
                modelAnalysisViewDto.setSumWages(tmpProcessList.stream().filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag())).map(ModelAnalysisProcess::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
        }
    }

    /**
     * 款式工序分析审核接口
     *
     * @param modify 修改
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void examine(ModelAnalysisModifyDto modify) {
        checkRepetitiveProcess(modify.getId());
        //工序审核初始化数据
        AnalysisExamineInitResult analysisExamineInitResult = getAnalysisExamineInitResult(modify);
        //1. 审核成功，更新状态。
        biz.update(modify);

        //1.1 同步更新审核状态表
        List<ModelAnalysisOperateAudit> batchUpdate = new ArrayList<>();
        if (CollUtil.isNotEmpty(analysisExamineInitResult.auditList())) {
            for (ModelAnalysisOperateAudit operateAudit : analysisExamineInitResult.auditList()) {
                if (modify.getArticleNoList().contains(operateAudit.getArticleNo())) {
                    operateAudit.setAuditStatus(AnalysisOperateAuditStatus.YES.getCode());
                    if (modify.getJobFlag() != null && modify.getJobFlag()) {
                        operateAudit.setAuditPerson("system");
                        operateAudit.setAuditPersonName("system");
                    } else {
                        operateAudit.setAuditPerson(LoginHelper.getUserId());
                        operateAudit.setAuditPersonName(LoginHelper.getNickname());
                    }
                    operateAudit.setAuditTime(LocalDateTime.now());
                    batchUpdate.add(operateAudit);
                }
            }
        }
        if (CollUtil.isNotEmpty(batchUpdate)) {
            analysisOperateAuditBiz.updateBatchById(batchUpdate);
        }
        //2. 审核成功，同步款式工序库,生成下一阶段的款式工序分析任务，更新状态
        List<ModelAnalysisComponent> componentList = componentBiz.queryList(ModelAnalysisComponentQueryDto.builder()
                .eqAnalysisId(analysisExamineInitResult.modelAnalysis().getId()).build());
        List<ModelAnalysisProcess> processesList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(analysisExamineInitResult.modelAnalysis().getId()).articleNoList(modify.getArticleNoList()).build());
        // 只保留吊挂工段的工序
        List<ModelAnalysisProcess> dgOnlyProcessesList = processesList.stream()
                .filter(process -> "吊挂".equals(process.getWorkshopName()))
                .collect(Collectors.toList());

        Integer nextStageCode = AnalysisStage.getNextStageCode(analysisExamineInitResult.modelAnalysis().getStage());

        if (nextStageCode == null) {
            return ;
        }
//        ModelAnalysis nextModelAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(modelAnalysis.getModelId())
//                .stage(nextStageCode).build());

        //处理新增下一阶段工序状态
         handleAddSetNextStageCode(modify, analysisExamineInitResult, nextStageCode, dgOnlyProcessesList, componentList);
    }

    /**
     * 处理新增下一阶段工序状态
     * @param modify
     * @param analysisExamineInitResult
     * @param nextStageCode
     * @param dgOnlyProcessesList
     * @param componentList
     * @return
     */
    private boolean handleAddSetNextStageCode(ModelAnalysisModifyDto modify, AnalysisExamineInitResult analysisExamineInitResult, Integer nextStageCode, List<ModelAnalysisProcess> dgOnlyProcessesList, List<ModelAnalysisComponent> componentList) {
        //生成下一阶段的任务
        String nextId = getNextId(analysisExamineInitResult.modelAnalysis(), nextStageCode);
        //如果下个阶段是工序编排，则生成工序分析审核表记录
        List<ModelAnalysisOperateAuditAddDto> batchOperateAuditSaveList = new ArrayList<>();
        List<ModelAnalysisVersionAddDto> batchVersionSaveList = new ArrayList<>();
        if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(nextStageCode)) {
            List<ModelAnalysisOperateAuditAddDto> batchAddList = ModelAnalysisOperateAuditMapper.INSTANCE.entityList2AddDtoList(analysisExamineInitResult.auditList());
            for (ModelAnalysisOperateAuditAddDto arrangeAuditAddDto : batchAddList) {
                if (modify.getArticleNoList().contains(arrangeAuditAddDto.getArticleNo())) {
                    arrangeAuditAddDto.setAnalysisId(nextId);
                    arrangeAuditAddDto.setStage(nextStageCode);
                    arrangeAuditAddDto.setAuditStatus(AnalysisOperateAuditStatus.NO.getCode());
                    batchOperateAuditSaveList.add(arrangeAuditAddDto);

                    // 添加版本记录表
                    ModelAnalysisVersionAddDto versionAddDto = new ModelAnalysisVersionAddDto();
                    versionAddDto.setAnalysisId(nextId);
                    versionAddDto.setModelId(analysisExamineInitResult.modelAnalysis().getModelId());
                    versionAddDto.setProduceArticleNo(arrangeAuditAddDto.getArticleNo());
                    versionAddDto.setVersionNumber(arrangeAuditAddDto.getVersionNumber());
                    versionAddDto.setArticleNo(arrangeAuditAddDto.getArticleNo());
                    versionAddDto.setColourDetails(analysisExamineInitResult.articleNoMap().getOrDefault(arrangeAuditAddDto.getArticleNo(), ""));
                    batchVersionSaveList.add(versionAddDto);
                }
            }
            if (CollUtil.isNotEmpty(batchOperateAuditSaveList)) {
                analysisOperateAuditBiz.batchAdd(batchOperateAuditSaveList);
            }

            if (CollUtil.isNotEmpty(batchVersionSaveList)) {
                versionBiz.batchAdd(batchVersionSaveList);
            }
        }
        //如果下个阶段是工价创建，则生成工价创建货号状态表的数据
        if (AnalysisStage.WAGES_CREATE.getCode().equals(nextStageCode)) {
            addModelAnalysisArticleStatus(modify, analysisExamineInitResult.modelAnalysis(), nextId);
        }
        //todo 如果该阶段没有部件和工序，则返回false，是否需要报错提示还需要确认
        if (CollUtil.isEmpty(dgOnlyProcessesList)) {
            throw new CheckedException("没有维护工序，无法提交");
        } else {
            //工序新增
            handleAddSetNextStageCodeProcessAdd(modify, nextStageCode, dgOnlyProcessesList, componentList, nextId);
            return true;
        }
    }

    /**
     * 工序新增
     * @param modify
     * @param nextStageCode
     * @param dgOnlyProcessesList
     * @param componentList
     * @param nextId
     */
    private void handleAddSetNextStageCodeProcessAdd(ModelAnalysisModifyDto modify, Integer nextStageCode, List<ModelAnalysisProcess> dgOnlyProcessesList, List<ModelAnalysisComponent> componentList, String nextId) {
        //同步上一阶段的部件以及工序
        if (CollUtil.isNotEmpty(dgOnlyProcessesList)) {
            //先删后插
            componentBiz.remove(new LambdaQueryWrapper<ModelAnalysisComponent>().eq(ModelAnalysisComponent::getAnalysisId, nextId));

            for (ModelAnalysisComponent modelAnalysisComponent : componentList) {
                modelAnalysisComponent.setAnalysisId(nextId);
                modelAnalysisComponent.setId(null);
            }
            componentBiz.saveBatch(componentList);
        }
        if (CollUtil.isNotEmpty(dgOnlyProcessesList)) {
            // 下一阶段是工价创建  这里不能删除工价创建下的工序，因为车缝工价创建和配套工价创建共用一个工序分析，所以要保留存非吊挂工段的工序
//                processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, nextId)
//                        .in(ModelAnalysisProcess::getArticleNo, modify.getArticleNoList()));
            List<ModelAnalysisProcess> batchProcessSave = new ArrayList<>();
            for (ModelAnalysisProcess process : dgOnlyProcessesList) {
                if (modify.getArticleNoList().contains(process.getArticleNo())) {
                    process.setAnalysisId(nextId);
                    process.setId(null);
                    if (AnalysisStage.WAGES_CREATE.getCode().equals(nextStageCode)) {
                        process.setWages(BigDecimal.ZERO);
                    }
                    batchProcessSave.add(process);
                }
            }
            if (CollUtil.isNotEmpty(batchProcessSave)) {
                processBiz.saveBatch(batchProcessSave);
            }
        }
        //如果下个阶段是工序编排，则顺序号重排
        if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(nextStageCode)) {
            initSortNumber(nextId);
        }
    }

    private AnalysisExamineInitResult getAnalysisExamineInitResult(ModelAnalysisModifyDto modify) {
        //对提交的审核状态进行校验
        if (!AnalysisStatus.APPROVED.getCode().equals(modify.getStatus())) {
            throw new CheckedException("审核状态异常，请查验");
        }
        if (CollUtil.isEmpty(modify.getArticleNoList())) {
            throw new CheckedException("请勾选想要审核的货号");
        }
        //是否为所有货号提交
        boolean auditFlag = true;
        //获取当前款式工序分析的记录
        ModelAnalysis modelAnalysis = biz.queryById(modify.getId());
        if (modelAnalysis == null) {
            throw new CheckedException("数据异常，款式工序分析主键找不到对应数据");
        }
        //获取所有的货号
        List<ModelColourGroup> colourList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelAnalysis.getModelId()).build());
        if (CollUtil.isEmpty(colourList)) {
            throw new CheckedException("获取不到款式主键对应的货号列表");
        }

        Map<String, String> articleNoMap = colourList.stream().collect(Collectors.
                toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails, (k1, k2) -> k1));

        List<String> allColourList = colourList.stream().map(ModelColourGroup::getColourArticleNo).toList();
        //获取之前的审核记录
        List<ModelAnalysisOperateAudit> auditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(modify.getId()).build());
        if (CollUtil.isNotEmpty(auditList)) {
            List<String> checkArticleNoAllowList = auditList.stream().filter(i -> AnalysisOperateAuditStatus.YES.getCode().equals(i.getAuditStatus()) &&
                    modify.getArticleNoList().contains(i.getArticleNo())).map(ModelAnalysisOperateAudit::getArticleNo).toList();
            if (CollUtil.isNotEmpty(checkArticleNoAllowList)) {
                throw new CheckedException("货号" + String.join(",", checkArticleNoAllowList) + "已审核通过，请勿重复审核");
            }
            List<String> alreadyAllowArticleNoList = auditList.stream().filter(i -> AnalysisOperateAuditStatus.YES.getCode().equals(i.getAuditStatus()))
                    .map(ModelAnalysisOperateAudit::getArticleNo).toList();
            List<String> mixArticleNoList = CollUtil.union(alreadyAllowArticleNoList, modify.getArticleNoList()).stream().toList();

            if (!(new HashSet<>(mixArticleNoList).equals(new HashSet<>(allColourList)))) {
                auditFlag = false;
            }
        }

        if (!auditFlag) {
            modify.setStatus(AnalysisStatus.PART_APPROVED.getCode());
        }
        AnalysisExamineInitResult analysisExamineInitResult = new AnalysisExamineInitResult(modelAnalysis, articleNoMap, auditList);
        return analysisExamineInitResult;
    }

    private record AnalysisExamineInitResult(ModelAnalysis modelAnalysis, Map<String, String> articleNoMap, List<ModelAnalysisOperateAudit> auditList) {
    }


    /**
     * 工配工段序创建审核
     *
     * @param modify 修改
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cropExamine(ModelAnalysisModifyDto modify) {

        if (CollUtil.isEmpty(modify.getIdList())) {
            throw new ServiceException("工序分析主键为空");
        }

        modify.getIdList().forEach(id -> {
            modify.setId(id);
            handleCropExamine(modify);
        });

        return true;
    }


    private void handleCropExamine(ModelAnalysisModifyDto modify) {
        checkRepetitiveProcess(modify.getId());
        //对提交的审核状态进行校验
//        if (!AnalysisStatus.APPROVED.getCode().equals(modify.getStatus())) {
//            throw new CheckedException("审核状态异常，请查验");
//        }
//        if (CollUtil.isEmpty(modify.getArticleNoList())) {
//            throw new CheckedException("请勾选想要审核的货号");
//        }
        //是否为所有货号提交
        boolean auditFlag = true;
        //获取当前款式工序分析的记录
        ModelAnalysis modelAnalysis = biz.queryById(modify.getId());
        if (modelAnalysis == null) {
            throw new CheckedException("数据异常，款式工序分析主键找不到对应数据");
        }
        //获取所有的货号
        List<ModelColourGroup> colourList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelAnalysis.getModelId()).build());
        if (CollUtil.isEmpty(colourList)) {
            throw new CheckedException("获取不到款式主键对应的货号列表");
        }
        List<String> suitList = colourList.stream().map(ModelColourGroup::getSuit).filter(StrUtil::isNotBlank).distinct().toList();
//        Map<String, ModelColourGroup> colourGroupMap = colourList.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(), (k1, k2) -> k2));

        //查询款式
        Model model = modelBiz.queryById(modelAnalysis.getModelId());


        //查询工序工价
        ModelAnalysis wagesModelAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(modelAnalysis.getModelId())
                .stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        if (wagesModelAnalysis == null) {
            wagesModelAnalysis = ModelAnalysis.builder().build();
            wagesModelAnalysis.setId(IdUtil.getSnowflakeNextIdStr());
            wagesModelAnalysis.setStage(AnalysisStage.WAGES_CREATE.getCode());
            wagesModelAnalysis.setStatus(AnalysisStatus.MAINTENANCE.getCode());
            wagesModelAnalysis.setModelId(modelAnalysis.getModelId());
            biz.save(wagesModelAnalysis);
        }
        //查询已生成过的配套工段工价
        Boolean isFristCreate = false;
        List<ModelAnalysisArticleWorkshopStatus> workshopStatuses = modelAnalysisArticleWorkshopStatusBiz
                .queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder()
//                        .articleNoList(modify.getArticleNoList())
                        .analysisId(wagesModelAnalysis.getId())
                        .build());
        if (CollUtil.isNotEmpty(workshopStatuses)) {
//            throw new CheckedException("已审核通过，请勿重复审核");
            isFristCreate = true;
        }

//        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryByCode(WorkshopCodeEnum.DG.getCode());
//        if (workshopViewDto == null){
//            throw new ServiceException("获取不到工配工段信息");
//        }
        //生成工序工价表
        List<ModelAnalysisProcess> analysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().neWorkshopName(WorkshopCodeEnum.DG.getName()).articleNoList(modify.getArticleNoList()).eqAnalysisId(modify.getId()).build());
        if (CollUtil.isEmpty(analysisProcesses)) {
            throw new ServiceException("没有非吊挂工段工序明细");
        }
        if (isFristCreate) {
            analysisProcesses = getModelAnalysisProcesses(isFristCreate, analysisProcesses, modelAnalysis, wagesModelAnalysis);
        }
        if (CollUtil.isEmpty(analysisProcesses)) {
            return;
        }
        // 新增工段状态表
        addWorkShopStatus(analysisProcesses, wagesModelAnalysis, model, modelAnalysis, suitList);
    }

    private void addWorkShopStatus(List<ModelAnalysisProcess> analysisProcesses, ModelAnalysis wagesModelAnalysis, Model model, ModelAnalysis modelAnalysis, List<String> suitList) {

        // 新增之前先删除 旧工序数据 查询历史工价创建的工序
        List<ModelAnalysisProcess> oldProcessList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .neWorkshopName(WorkshopCodeEnum.DG.getName())
                .workShopIdList(analysisProcesses.stream().map(ModelAnalysisProcess::getWorkshop).toList())
                .eqAnalysisId(wagesModelAnalysis.getId()).build());
        if (CollUtil.isNotEmpty(oldProcessList)) {
            for (ModelAnalysisProcess modelAnalysisProcess : oldProcessList) {
                modelAnalysisProcess.setDelFlag(Boolean.TRUE);
            }
            //直接逻辑删除
            processBiz.updateBatchById(oldProcessList);
        }

        //工价创建工序明细数据
        List<ModelAnalysisProcess> batchProcessSave = new ArrayList<>();
        for (ModelAnalysisProcess process : analysisProcesses) {
            process.setAnalysisId(wagesModelAnalysis.getId());
            process.setId(null);
            process.setWages(BigDecimal.ZERO);
            process.setCreateTime(null);
            process.setUpdateTime(null);
            process.setCreator(null);
            process.setUpdater(null);
            process.setCreateName(null);
            process.setUpdateName(null);
            process.setSyncType(null);
            batchProcessSave.add(process);
        }
        //工价创建新增
        processBiz.saveBatch(batchProcessSave);

        //按照工段进行分组
        Map<String, List<ModelAnalysisProcess>> workshopNoGroup = analysisProcesses.stream()
                .filter(s -> StrUtil.isNotBlank(s.getWorkshop()))
                .collect(Collectors.groupingBy(g -> g.getWorkshop()));

        List<ModelAnalysisArticleWorkshopStatusAddDto> workshopStatusAddDtos = new ArrayList<>();
        ModelAnalysis finalWagesModelAnalysis = wagesModelAnalysis;
        workshopNoGroup.forEach((workshop, tmpProcessList) -> {

            ModelAnalysisProcess analysisProcess = tmpProcessList.get(0);
            ModelAnalysisArticleWorkshopStatusAddDto statusAddDto = ModelAnalysisArticleWorkshopStatusAddDto.builder().build();
            statusAddDto.setAnalysisId(finalWagesModelAnalysis.getId());
            statusAddDto.setModelCode(model.getModelCode());
            statusAddDto.setModelId(modelAnalysis.getModelId());
            statusAddDto.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
            statusAddDto.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
            statusAddDto.setSyncFlag(AnalysisArticleSyncFlag.NOT_SYNC.getCode());
            statusAddDto.setWorkshop(analysisProcess.getWorkshop());
            statusAddDto.setWorkshopNo(analysisProcess.getWorkshopNo() == null ? WorkshopCodeEnum.getCodeByName(analysisProcess.getWorkshopName()) : analysisProcess.getWorkshopNo());
            statusAddDto.setWorkshopName(analysisProcess.getWorkshopName());

            //按照套装设置工价
            if (CollUtil.isNotEmpty(suitList)) {
                suitList.forEach(suit -> {
                    ModelAnalysisArticleWorkshopStatusAddDto workshopStatusAddDto = BeanUtil.copyProperties(statusAddDto, ModelAnalysisArticleWorkshopStatusAddDto.class);
                    workshopStatusAddDto.setSuit(suit);
                    workshopStatusAddDtos.add(workshopStatusAddDto);
                });
            } else {
                statusAddDto.setSuit("");
                workshopStatusAddDtos.add(statusAddDto);
            }
        });
        //新增工段审核数据
        modelAnalysisArticleWorkshopStatusBiz.batchAdd(workshopStatusAddDtos);
    }

    private List<ModelAnalysisProcess> getModelAnalysisProcesses(Boolean isFristCreate, List<ModelAnalysisProcess> analysisProcesses, ModelAnalysis modelAnalysis, ModelAnalysis wagesModelAnalysis) {
        List<String> workshopList = analysisProcesses.stream().map(ModelAnalysisProcess::getWorkshop).filter(StrUtil::isNotBlank).distinct().toList();
        // 重复审核 需要判断是否有新增工段 有新增工段的 就在走一遍新增
        List<ModelAnalysisArticleWorkshopStatus> modelAnalysisArticleWorkshopStatuses = modelAnalysisArticleWorkshopStatusBiz.queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder()
                .modelId(modelAnalysis.getModelId())
                .workshopList(workshopList)
                .analysisId(wagesModelAnalysis.getId()).build());

        List<String> oldWorkshopList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelAnalysisArticleWorkshopStatuses)) {
            oldWorkshopList = modelAnalysisArticleWorkshopStatuses.stream().map(ModelAnalysisArticleWorkshopStatus::getWorkshop).distinct().toList();
        }

        List<String> finalOldWorkshopList = oldWorkshopList;
        return analysisProcesses.stream().filter(modelAnalysisProcess -> !finalOldWorkshopList.contains(modelAnalysisProcess.getWorkshop())).toList();
    }

    private void initSortNumber(String nextId) {
        List<ModelAnalysisProcess> processList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(nextId).build());
        if (CollUtil.isNotEmpty(processList)) {
            processList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo)).forEach((articleNo, tmpProcessList) -> {
                //重排顺序号
                int sortNumber = 1;
                for (ModelAnalysisProcess modelAnalysisProcess : tmpProcessList.stream().sorted(Comparator.comparing(ModelAnalysisProcess::getCostSortNumber)).toList()) {
                    if (DefaultWorkShop.DG.getName().equals(modelAnalysisProcess.getWorkshopName())) {
                        modelAnalysisProcess.setSortNumber(sortNumber);
                        sortNumber++;
                    } else {
                        modelAnalysisProcess.setSortNumber(0);
                    }
                }
            });
            processBiz.updateBatchById(processList);
        }
    }

    private void addModelAnalysisArticleStatus(ModelAnalysisModifyDto modify, ModelAnalysis modelAnalysis, String nextId) {
        List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelAnalysis.getModelId()).build());
        // 查询当前阶段版本号
        List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.
                builder().analysisId(modelAnalysis.getId()).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            List<ModelAnalysisArticleStatusAddDto> addDtoList = new ArrayList<>();
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                if (!modify.getArticleNoList().contains(modelColourGroup.getColourArticleNo())) {
                    continue;
                }
                ModelAnalysisArticleStatusAddDto addDto = new ModelAnalysisArticleStatusAddDto();
                addDto.setAnalysisId(nextId);
                addDto.setArticleNo(modelColourGroup.getColourArticleNo());
                addDto.setModelId(modelAnalysis.getModelId());
                addDto.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
                addDto.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
                addDto.setSyncFlag(AnalysisArticleSyncFlag.NOT_SYNC.getCode());
                if (Boolean.TRUE.equals(modify.getJobFlag())) {
                    addDto.setTenantId(TenantEnum.CHANGTING.getCode());
                    addDto.setCreator("system");
                    addDto.setCreateName("system");
                    addDto.setUpdater("system");
                    addDto.setUpdateName("system");
                    addDto.setUpdateTime(LocalDateTime.now());
                    addDto.setCreateTime(LocalDateTime.now());
                }
                addDtoList.add(addDto);
            }

            List<ModelAnalysisVersionAddDto> addVersionAddDtoList = new ArrayList<>();
            if (CollUtil.isNotEmpty(analysisVersionList)) {
                List<ModelAnalysisVersionAddDto> versionAddDtoList = ModelAnalysisVersionMapper.INSTANCE.entityList2AddDtoList(analysisVersionList);
                for (ModelAnalysisVersionAddDto analysisVersion : versionAddDtoList) {
                    if (!modify.getArticleNoList().contains(analysisVersion.getArticleNo())) {
                        continue;
                    }
                    analysisVersion.setAnalysisId(nextId);
                    addVersionAddDtoList.add(analysisVersion);
                }
            }
            if (CollUtil.isNotEmpty(addDtoList)) {
                articleStatusBiz.batchAdd(addDtoList);
            }

            if (CollUtil.isNotEmpty(addVersionAddDtoList)) {
                versionBiz.batchAdd(addVersionAddDtoList);
            }
        }
    }


    @Override
    public Boolean submitWage(ModelAnalysisPushVo putVo) {
        ModelAnalysis modelAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().id(putVo.getAnalysisId()).build());
        if (modelAnalysis == null) {
            throw new CheckedException("找不到款式工序法分析表,id：" + putVo.getAnalysisId());
        }
        if (StrUtil.isBlank(putVo.getDeptId())) {
            throw new CheckedException("请选择部门");
        }
        // 获取部门信息
        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(putVo.getDeptId()).build());
        if (accountDeptViewDto == null) {
            throw new CheckedException("找不到部门信息");
        }

        //获取款式工序分析货号状态表的数据，判断是否审核完成
        ModelAnalysisArticleStatus articleStatus = articleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder().eqAnalysisId(putVo.getAnalysisId())
                .eqArticleNo(putVo.getArticleNo()).versionNumber(putVo.getVersionNumber()).build());
        if (articleStatus == null) {
            throw new CheckedException("找不到款式工序分析货号状态表,id：" + putVo.getAnalysisId());
        }

        List<ModelAnalysisProcess> list = processBiz.list(new LambdaQueryWrapper<ModelAnalysisProcess>()
                .eq(ModelAnalysisProcess::getAnalysisId, putVo.getAnalysisId())
                .eq(ModelAnalysisProcess::getArticleNo, putVo.getArticleNo())
                .eq(ModelAnalysisProcess::getWorkshopName, "吊挂")
                .eq(ModelAnalysisProcess::getDisableFlag, DisableFlag.ABLE.getCode())
                .orderByAsc(ModelAnalysisProcess::getSortNumber));
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("款式工序不存在");
        }
        //生产货号没值就填写货号
        if (StrUtil.isBlank(putVo.getProduceArticleNo())) {
            putVo.setProduceArticleNo(putVo.getArticleNo());
        }
        List<ThirdWageRoutePriceDto> wageRoutePriceList = list.stream()
                .map(s -> {
                    ThirdWageRoutePriceDto build = ThirdWageRoutePriceDto.builder()
                            .dataKey(s.getId())
                            .articleNo(putVo.getProduceArticleNo())
                            .price(s.getWages())
                            .routeNo(s.getProcessCode())
                            .routeExplain(s.getProcessName())
                            .deptNo(accountDeptViewDto.getDeptCode())
                            .deptNm(accountDeptViewDto.getName())
                            .routeType("1")
                            .routeTypeNm("车缝")
                            .disabled("0")
                            .build();
                    //禁用工价改成0
                    if (DisableFlag.DISABLE.getCode().equals(s.getDisableFlag())) {
                        build.setPrice(BigDecimal.ZERO);
                        build.setRouteNm(s.getProcessName() + "（禁用）");
                    }
                    return build;
                }).collect(Collectors.toList());
        //未确认，工价改成0
        Integer syncFlag = AnalysisArticleSyncFlag.SYNC.getCode();
        if (!AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(articleStatus.getAuditStatus())
                || !AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(articleStatus.getStatus())) {
            wageRoutePriceList.forEach(s -> s.setPrice(BigDecimal.ZERO));
            syncFlag = AnalysisArticleSyncFlag.NOT_SYNC.getCode();
        }
        //提交工资系统
        thirdWageClient.pushWageRoutePrice(LoginHelper.getTenantId(), wageRoutePriceList);
        //更新货号状态表的记录
        articleStatusBiz.update(new LambdaUpdateWrapper<ModelAnalysisArticleStatus>()
                .set(ModelAnalysisArticleStatus::getProduceArticleNo, putVo.getProduceArticleNo())
                .set(ModelAnalysisArticleStatus::getSyncFlag, syncFlag)
                .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                .set(BaseEntity::getUpdateName, LoginHelper.getUsername())
                .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisArticleStatus::getAnalysisId, putVo.getAnalysisId())
                .eq(ModelAnalysisArticleStatus::getArticleNo, putVo.getArticleNo()));

        return true;
    }

    /**
     * 款式工序分析导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportExcel(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        exportData(queryDto, response, Boolean.FALSE);
    }

    /**
     * 款式工序分析导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void taExportExcel(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        exportData(queryDto, response, Boolean.TRUE);
    }

    /**
     * 工序分析导出工序
     *
     * @param queryDto 搜索参数
     * @param response 响应
     */
    private void exportData(ModelAnalysisQueryDto queryDto, HttpServletResponse response, Boolean isTaExport) {
        //1. 检查导出所需参数
        checkExportData(queryDto);
        //1.1 查询款式工序分析主表数据
        ModelAnalysis modelAnalysis = biz.queryById(queryDto.getAnalysisId());
        //1.2 查询款式的主表数据信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //2. 获取款式工序分析当前货号的工序数据
        ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(queryDto.getAnalysisId())
                .articleNo(queryDto.getArticleNo())
                .build();
        processQueryDto.setEqComponent(queryDto.getComponent());
        processQueryDto.setEqWorkshop(queryDto.getWorkshop());
        processQueryDto.setProcessCode(queryDto.getProcessCode());
        processQueryDto.setProcessName(queryDto.getProcessName());
        processQueryDto.setDisableFlag(queryDto.getDisableFlag());
        processQueryDto.setSortColumn("+disable_flag,+cost_sort_number");
        List<ModelAnalysisProcess> processList = processBiz.queryList(processQueryDto);

        List<ModelAnalysisProcessViewDto> viewDtoList = ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(processList);

        if (isTaExport) {
            //3. 拼装数据
            List<ModelAnalysisProcessTaExportVo> exportVoList = initTaExportList(viewDtoList);
            //导出excel
            ExcelUtil.exportExcel(exportVoList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                    ModelAnalysisProcessTaExportVo.class, response);
        } else {
            //3. 拼装数据
            List<ModelAnalysisProcessExportVo> exportVoList = initExportList(viewDtoList);
            //导出excel
            ExcelUtil.exportExcel(exportVoList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                    ModelAnalysisProcessExportVo.class, response);
        }
    }

    /**
     * 初始化导出列表
     *
     * @param processList 进程列表
     * @return {@link List }<{@link ModelAnalysisProcessExportVo }>
     */
    private List<ModelAnalysisProcessExportVo> initExportList(List<ModelAnalysisProcessViewDto> processList) {
        if (CollUtil.isNotEmpty(processList)) {
            for (ModelAnalysisProcessViewDto viewDto : processList) {
                viewDto.setDisableFlagName(DisableFlag.getNameByCode(viewDto.getDisableFlag()));
                viewDto.setSyncTypeName(AnalysisSyncType.getNameByCode(viewDto.getSyncType()));
            }
        }

        return ModelAnalysisProcessMapper.INSTANCE.viewDtoList2ExportList(processList);
    }

    /**
     * 初始化导出列表
     *
     * @param processList 进程列表
     * @return {@link List }<{@link ModelAnalysisProcessExportVo }>
     */
    private List<ModelAnalysisProcessTaExportVo> initTaExportList(List<ModelAnalysisProcessViewDto> processList) {
        if (CollUtil.isNotEmpty(processList)) {
            for (ModelAnalysisProcessViewDto viewDto : processList) {
                viewDto.setDisableFlagName(DisableFlag.getNameByCode(viewDto.getDisableFlag()));
                viewDto.setSyncTypeName(AnalysisSyncType.getNameByCode(viewDto.getSyncType()));
            }
        }
        return ModelAnalysisProcessMapper.INSTANCE.viewDtoList2ExportTaList(processList);
    }

    /**
     * 工序编排导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportProcessArrange(ModelAnalysisQueryDto queryDto, HttpServletResponse response) {
        //1. 检查导出所需参数
        checkExportData(queryDto);
        //1.1 款式工序分析主表信息
        ModelAnalysis modelAnalysis = biz.queryById(queryDto.getAnalysisId());
        //1.2 款式主表信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //2. 获取款式工序分析当前货号的工序数据
        ModelAnalysisProcessQueryDto param = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(queryDto.getAnalysisId())
                .articleNo(queryDto.getArticleNo()).build();
        param.setEqComponent(queryDto.getComponent());
        param.setEqWorkshop(queryDto.getWorkshop());
        param.setProcessCode(queryDto.getProcessCode());
        param.setProcessName(queryDto.getProcessName());
        param.setDisableFlag(queryDto.getDisableFlag());
        param.setSortColumn("+disable_flag,+sort_number");
        List<ModelAnalysisProcess> processList = processBiz.queryList(param);
        //3. 拼装数据
        List<ModelAnalysisProcessArrangeExportVo> returnList = initArrangeExportList(processList, queryDto.getAnalysisId(), queryDto.getArticleNo());
        //导出excel
        ExcelUtil.exportExcel(returnList, model.getModelCode() + AnalysisStage.getNameByCode(modelAnalysis.getStage()),
                ModelAnalysisProcessArrangeExportVo.class, response);
    }


    /**
     * 初始化工序编排导出列表
     *
     * @param processList 进程列表
     * @return {@link List }<{@link ModelAnalysisProcessArrangeExportVo }>
     */
    private List<ModelAnalysisProcessArrangeExportVo> initArrangeExportList(List<ModelAnalysisProcess> processList,
                                                                            String analysisId, String articleNo) {
        List<ModelAnalysisProcessArrangeExportVo> returnExportList = new ArrayList<>();
        //获取工序编排主表信息
        ModelAnalysis modelAnalysis = biz.queryById(analysisId);
        //获取款式主表信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //获取颜色信息
        ModelColourGroup modelColourGroup = colourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().colourArticleNo(articleNo).build());
        if (CollUtil.isNotEmpty(processList)) {
            for (ModelAnalysisProcess processVo : processList) {
                ModelAnalysisProcessArrangeExportVo exportVo = new ModelAnalysisProcessArrangeExportVo();
                exportVo.setCostSortNumber(processVo.getCostSortNumber());
                exportVo.setSortNumber(processVo.getSortNumber());
                exportVo.setModelCode(model.getModelCode());
                exportVo.setStyleClassifyName(model.getStyleClassifyName());
                exportVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                exportVo.setColourDetails(modelColourGroup.getColourDetails());
                exportVo.setProcessCode(processVo.getProcessCode());
                exportVo.setLineType(LineType.OUT_LINE.getName());
                exportVo.setDisableFlagName(DisableFlag.getNameByCode(processVo.getDisableFlag()));
                exportVo.setProcessName(processVo.getProcessName());
                exportVo.setProcessLevelName(processVo.getProcessLevelName());
                exportVo.setComponentName(processVo.getComponentName());
                exportVo.setWorkshopName(processVo.getWorkshopName());
                exportVo.setMachineTypeName(processVo.getMachineTypeName());
                exportVo.setClothingTypeName(processVo.getClothingTypeName());
                exportVo.setLeadTime(processVo.getLeadTime());
                exportVo.setCreateName(processVo.getCreateName());
                exportVo.setCreateTime(processVo.getCreateTime());
                exportVo.setUpdateName(processVo.getUpdateName());
                exportVo.setUpdateTime(processVo.getUpdateTime());
                exportVo.setDisableFlagName(DisableFlag.getNameByCode(processVo.getDisableFlag()));
                returnExportList.add(exportVo);
            }
        }

        return returnExportList;
    }


    /**
     * 修改款式中的宽放及订单系数
     *
     * @param modelAnalysisModifyDto 模型分析修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyModel(ModelAnalysisModifyDto modelAnalysisModifyDto) {
        //1. 修改款式的宽放以及系数,秒标准工价
        modelBiz.update(new LambdaUpdateWrapper<Model>()
                .set(Model::getTimeAllowance, modelAnalysisModifyDto.getTimeAllowance())
                .set(Model::getOrderCoefficient, modelAnalysisModifyDto.getOrderCoefficient())
                .set(Model::getSecondStandPrice, modelAnalysisModifyDto.getSecondStandPrice())
                .eq(Model::getId, modelAnalysisModifyDto.getModelId()));
        //2. 查询当前款式工序分析是否存在工序，存在工序的话，更新款式的两个指数，并计算标准时间及工价
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysisModifyDto.getId()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            for (ModelAnalysisProcess process : modelAnalysisProcesses) {
                process.setTimeAllowance(modelAnalysisModifyDto.getTimeAllowance());
                process.setOrderCoefficient(modelAnalysisModifyDto.getOrderCoefficient());
                process.setSecondStandPrice(modelAnalysisModifyDto.getSecondStandPrice());
                process.setStandTime(commonLogic.computeStandTime(process.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(process.getAnalysisTime()),
                        process.getAbnormalTime(), modelAnalysisModifyDto.getTimeAllowance(), process.getDifficultyLevel()));
                BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(process.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(process.getAnalysisTime()),
                        process.getAbnormalTime(), modelAnalysisModifyDto.getTimeAllowance(), process.getDifficultyLevel());
                process.setWages(commonLogic.computeWage(modelAnalysisModifyDto.getSecondStandPrice(),
                        standTimeHasFloat, modelAnalysisModifyDto.getOrderCoefficient(),
                        process.getAbnormalPrice()));
                process.setMeasurePrice(commonLogic.computeMeasurePrice(process.getWages(), process.getMeasureTime()));
            }
            processBiz.updateBatchById(modelAnalysisProcesses);
        }

        return true;
    }

    /**
     * 推送工序
     *
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean pushProcess(String analysisId) {
        //1. 查询款式工序分析主表
        ModelAnalysis modelAnalysis = biz.queryById(analysisId);
        //2. 查询款式工序分析工序数据
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().workshopNo(WorkshopCodeEnum.DG.getCode()).eqAnalysisId(analysisId).build());
        //3. 同步工序分析
        syncProcess(modelAnalysis, modelAnalysisProcesses, AnalysisStage.PROCESS_ANALYSIS.getCode());
        //4. 同步工价创建
        syncProcess(modelAnalysis, modelAnalysisProcesses, AnalysisStage.WAGES_CREATE.getCode());

        return true;
    }

    /**
     * 清空工价
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean clearWages(ModelAnalysisAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcessIdList())) {
            throw new CheckedException("请选择要清空的工序");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId())) {
            throw new CheckedException("工价创建主键不能为空，请核验");
        }
        if (StrUtil.isBlank(addDto.getArticleNo())) {
            throw new CheckedException("货号不能为空，请核验");
        }
        List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(addDto.getAnalysisId())
                .articleNo(addDto.getArticleNo())
                .idList(addDto.getProcessIdList()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcesses) {
                modelAnalysisProcess.setWages(new BigDecimal(0));
            }
            processBiz.updateBatchById(modelAnalysisProcesses);
        }

        return true;
    }

    /**
     * 拷贝工价
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean copyWages(ModelAnalysisAddDto addDto) {
        if (StrUtil.isBlank(addDto.getParam())) {
            throw new ServiceException("参数异常,参数为空");
        }
        if (!addDto.getParam().contains("+")) {
            throw new ServiceException("参数异常，拼接参数格式异常");
        }
        String[] paramArray = addDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String articleNo = paramArray[1];
        if (StrUtil.isBlank(analysisId) || StrUtil.isBlank(articleNo)) {
            throw new ServiceException("参数异常，拷贝的货号/款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId()) || StrUtil.isBlank(addDto.getArticleNo())) {
            throw new ServiceException("参数异常，货号/款式工序分析主键不能为空");
        }
        //获取货号状态表的数据
        ModelAnalysisArticleStatus articleStatus = articleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).eqArticleNo(addDto.getArticleNo()).build());
        if (articleStatus == null) {
            throw new ServiceException("货号状态表数据不存在,请核对数据");
        }
        ModelAnalysisProcessQueryDto copyQueryDto = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).articleNo(articleNo).build();
        ModelAnalysisProcessQueryDto currentProcessQueryDto = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).articleNo(addDto.getArticleNo()).build();
        if (0 == addDto.getSource()) {
            // 车缝工价 工价复制 只复制吊挂工序
            copyQueryDto.setWorkshopNo(WorkshopCodeEnum.DG.getCode());
            currentProcessQueryDto.setWorkshopNo(WorkshopCodeEnum.DG.getCode());
        } else {
            // 配套工价创建 工价复制 只复制非吊挂工序
            copyQueryDto.setNeWorkshopNo(WorkshopCodeEnum.DG.getCode());
            currentProcessQueryDto.setNeWorkshopNo(WorkshopCodeEnum.DG.getCode());
        }
        //获取拷贝的工价列表
        updateModelAnalysisProcess(copyQueryDto, currentProcessQueryDto, articleStatus);
        articleStatusBiz.updateById(articleStatus);
        return true;
    }

    /**
     * 工价拷贝更新工序
     *
     * @param copyQueryDto           当前工序查询参数
     * @param currentProcessQueryDto 复制工序查询参数
     * @param articleStatus          工价状态
     */
    private void updateModelAnalysisProcess(ModelAnalysisProcessQueryDto copyQueryDto, ModelAnalysisProcessQueryDto currentProcessQueryDto, ModelAnalysisArticleStatus articleStatus) {
        List<ModelAnalysisProcess> copyProcessList = processBiz.queryList(copyQueryDto);
        //获取当前工序列表
        List<ModelAnalysisProcess> currentProcessList = processBiz.queryList(currentProcessQueryDto);
        //获取需要更新工价的列表
        List<ModelAnalysisProcess> updateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(currentProcessList)) {
            for (ModelAnalysisProcess tmpCurrentProcess : currentProcessList) {
                if (CollUtil.isNotEmpty(copyProcessList)) {
                    for (ModelAnalysisProcess tmpCopyProcess : copyProcessList) {
                        if (StrUtil.equals(tmpCurrentProcess.getProcessName(), tmpCopyProcess.getProcessName())) {
                            tmpCurrentProcess.setWages(tmpCopyProcess.getWages());
                            updateList.add(tmpCurrentProcess);
                        }
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(updateList)) {
            processBiz.updateBatchById(updateList);
        }

//        if (AnalysisArticleStatus.NO_CREATED.getCode().equals(articleStatus.getStatus())) {
//            articleStatus.setStatus(AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
//        }
        articleStatus.setUpdater(LoginHelper.getUserId());
        articleStatus.setUpdateName(LoginHelper.getUsername());
        articleStatus.setUpdateTime(LocalDateTime.now());
    }


    /**
     * 拷贝工价-同安
     *
     * @param addDto 添加参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean taCopyWages(ModelAnalysisAddDto addDto) {
        if (StrUtil.isBlank(addDto.getParam())) {
            throw new ServiceException("参数异常,参数为空");
        }
        if (!addDto.getParam().contains("+")) {
            throw new ServiceException("参数异常，拼接参数格式异常");
        }
        String[] paramArray = addDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String versionNumber = paramArray[1];
        if (StrUtil.isBlank(analysisId) || StrUtil.isBlank(versionNumber)) {
            throw new ServiceException("参数异常，拷贝的货号/款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId()) || addDto.getVersionNumber() == null) {
            throw new ServiceException("参数异常，货号/款式工序分析主键不能为空");
        }
        //获取货号状态表的数据
        ModelAnalysisArticleStatus articleStatus = articleStatusBiz.queryByModel(ModelAnalysisArticleStatusQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).versionNumber(addDto.getVersionNumber()).build());
        if (articleStatus == null) {
            throw new ServiceException("货号状态表数据不存在,请核对数据");
        }
        ModelAnalysisProcessQueryDto copyQueryDto = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(analysisId).versionNumber(Integer.valueOf(versionNumber)).build();
        ModelAnalysisProcessQueryDto currentProcessQueryDto = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).versionNumber(addDto.getVersionNumber()).build();
        //获取拷贝的工价列表
        updateModelAnalysisProcess(copyQueryDto, currentProcessQueryDto, articleStatus);
        return articleStatusBiz.updateById(articleStatus);
    }

    /**
     * 退回工序分析
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void backProcessAnalysis(ModelAnalysisModifyDto modifyDto) {
        //1. 查询款式工序分析的记录
        ModelAnalysis modelAnalysis = biz.queryById(modifyDto.getId());
        if (modelAnalysis == null) {
            throw new CheckedException("获取工序分析记录失败，请核查参数");
        }
        //1.1 获取工序分析的审核记录
        List<ModelAnalysisOperateAudit> operateAuditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(modelAnalysis.getId()).build());
        //2. 查询款式工序编排的记录
        ModelAnalysis arrange = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(modelAnalysis.getModelId())
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (arrange == null) {
            throw new CheckedException("无法获取到工序编排的记录，请查验");
        }
        //2.1 获取款式工序编排的审核记录
        List<ModelAnalysisOperateAudit> arrangeOperateAuditList = analysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(arrange.getId()).build());
        //3. 如果工序编排存在人机，则无法退回，如果工序编排不存在人机，则退回
        if (Objects.equals(arrange.getExistRankFlag(), BooleanEnum.YES.getCode().intValue())) {
            throw new CheckedException("工序编排存在人机，无法退回");
        }
        List<Integer> versionNumberList = arrangeOperateAuditList.stream().filter(audit -> modifyDto.getArticleNoList().contains(audit.getArticleNo()))
                .map(ModelAnalysisOperateAudit::getVersionNumber).toList();
        //4. 删除工序编排和工价创建的记录
        //4.1 获取工价创建的记录
        ModelAnalysis wagesCreate = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(modelAnalysis.getModelId())
                .stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        //4.2 删除工价创建的记录
        delWagesCreate(modifyDto, wagesCreate, versionNumberList);
        //4.3 删除工序编排的记录
        processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, arrange.getId())
                .eq(ModelAnalysisProcess::getWorkshopNo, WorkshopCodeEnum.DG.getCode())
                .in(ModelAnalysisProcess::getArticleNo, modifyDto.getArticleNoList()));
        analysisOperateAuditBiz.remove(new LambdaQueryWrapper<ModelAnalysisOperateAudit>().eq(ModelAnalysisOperateAudit::getAnalysisId, arrange.getId())
                .in(ModelAnalysisOperateAudit::getArticleNo, modifyDto.getArticleNoList()));
        // 删除对应的版本
        if (CollUtil.isNotEmpty(versionNumberList)) {
            versionBiz.remove(new LambdaQueryWrapper<ModelAnalysisVersion>().eq(ModelAnalysisVersion::getAnalysisId, arrange.getId()).in(ModelAnalysisVersion::getVersionNumber, versionNumberList));
        }

        List<String> arrangeArticleNoList = arrangeOperateAuditList.stream().map(ModelAnalysisOperateAudit::getArticleNo).toList();
        //如果全退则全删，如果部分退，则更新状态
        if (CollUtil.isEqualList(arrangeArticleNoList, modifyDto.getArticleNoList())) {
            componentBiz.remove(new LambdaQueryWrapper<ModelAnalysisComponent>().eq(ModelAnalysisComponent::getAnalysisId, arrange.getId()));
            biz.remove(new LambdaQueryWrapper<ModelAnalysis>().eq(ModelAnalysis::getId, arrange.getId()));
        } else {
            biz.update(new LambdaUpdateWrapper<ModelAnalysis>().set(ModelAnalysis::getStatus, AnalysisStatus.PART_APPROVED.getCode())
                    .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                    .set(BaseEntity::getUpdateName, LoginHelper.getNickname())
                    .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                    .eq(ModelAnalysis::getId, arrange.getId()));
        }

        //4.4 当前记录修改为待处理
        List<ModelAnalysisOperateAudit> batchUpdateOperateList = new ArrayList<>();
        for (ModelAnalysisOperateAudit modelAnalysisOperateAudit : operateAuditList) {
            if (modifyDto.getArticleNoList().contains(modelAnalysisOperateAudit.getArticleNo())) {
                modelAnalysisOperateAudit.setAuditStatus(AnalysisOperateAuditStatus.NO.getCode());
                batchUpdateOperateList.add(modelAnalysisOperateAudit);
            }
        }
        if (CollUtil.isNotEmpty(batchUpdateOperateList)) {
            analysisOperateAuditBiz.updateBatchById(batchUpdateOperateList);
        }
        List<ModelAnalysisOperateAudit> operateArticleAuditList = operateAuditList.stream().filter(i -> AnalysisOperateAuditStatus.YES.getCode().equals(i.getAuditStatus())).toList();
        Integer analysisStatusCode = AnalysisStatus.CREATED.getCode();
        if (CollUtil.isNotEmpty(operateArticleAuditList)) {
            analysisStatusCode = AnalysisStatus.PART_APPROVED.getCode();
        }
        biz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                .set(ModelAnalysis::getStatus, analysisStatusCode)
                .eq(ModelAnalysis::getId, modelAnalysis.getId()));
    }

    /**
     * 工价创建的删除
     *
     * @param modifyDto   修改参数
     * @param wagesCreate 工价创建
     */
    private void delWagesCreate(ModelAnalysisModifyDto modifyDto, ModelAnalysis wagesCreate, List<Integer> versionNumberList) {
        if (wagesCreate != null) {
            processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, wagesCreate.getId())
                    .eq(ModelAnalysisProcess::getWorkshopNo, WorkshopCodeEnum.DG.getCode())
                    .in(ModelAnalysisProcess::getArticleNo, modifyDto.getArticleNoList()));
            articleStatusBiz.remove(new LambdaQueryWrapper<ModelAnalysisArticleStatus>().eq(ModelAnalysisArticleStatus::getAnalysisId, wagesCreate.getId())
                    .in(ModelAnalysisArticleStatus::getArticleNo, modifyDto.getArticleNoList()));
            if (CollUtil.isNotEmpty(versionNumberList)) {
                versionBiz.remove(new LambdaQueryWrapper<ModelAnalysisVersion>().eq(ModelAnalysisVersion::getAnalysisId, wagesCreate.getId())
                        .in(ModelAnalysisVersion::getVersionNumber, versionNumberList));
            }

            //4.2.1 重新查询工价创建审核记录表
            List<ModelAnalysisArticleStatus> existArticleList = articleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder().analysisId(wagesCreate.getId()).build());
            if (CollUtil.isEmpty(existArticleList)) {
                componentBiz.remove(new LambdaQueryWrapper<ModelAnalysisComponent>().eq(ModelAnalysisComponent::getAnalysisId, wagesCreate.getId()));
//                biz.remove(new LambdaQueryWrapper<ModelAnalysis>().eq(ModelAnalysis::getId, wagesCreate.getId()));
            }
        }
    }

    /**
     * 工价预览
     *
     * @param modifyDto 修改数据
     * @author lifuhao
     * @date 2024/08/14 09:21:05
     */
    @Override
    public JSONObject pricePreview(ModelAnalysisModifyDto modifyDto) {

        // 校验提交的参数
        checkParam(modifyDto);

        ModelAnalysis modelAnalysis = biz.queryById(modifyDto.getId());
        // 获取款式信息
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        // 工价创建货号状态表
        ModelAnalysisArticleStatus articleStatus = articleStatusBiz.queryById(modifyDto.getArticleStatusId());
        if (Objects.isNull(model) || Objects.isNull(articleStatus)) {
            return new JSONObject();
        }
        // 获取款式图片
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(model.getId()).build());

        // 获取订单数量
        Long numberTotal = getOrderNumber(articleStatus, model);

        // 获取工段基础信息表数据 并封装键值对 (用工段id去匹配款式工序表)key: workshopCode value: workshopId
        Map<String, String> dataWorkshopViewDtoMap = new HashMap<>();
        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataWorkshopViewDtos)) {
            dataWorkshopViewDtoMap = dataWorkshopViewDtos.stream().collect(Collectors.toMap(s -> s.getCode(), s -> s.getId()));
        }

        // 获取当前款式，货号组检完成的产量
        List<YieldDayViewDto> yieldDayViewDtoList = yieldDayClient.queryList(YieldDayQueryDto.builder().modelId(model.getId())
                .eqArticleNo(articleStatus.getArticleNo()).processLibCode("J01").lineId(articleStatus.getLineId()).build());

        // 产量统计时间正序，及按照时间进行分组
        List<YieldDayViewDto> yieldDayViewDtos;
        Map<LocalDate, List<YieldDayViewDto>> LocalDateListMap = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldDayViewDtoList)) {
            // 按照时间正序排序
            yieldDayViewDtos = yieldDayViewDtoList.stream().sorted(Comparator.comparing(YieldDayViewDto::getDayDate)).collect(Collectors.toList());
            // 按照时间进行分组
            LocalDateListMap = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
        }

        // 然后取前7条 也就是前七天的产量信息
        List<Integer> oneDayNumList = getIntegerList(LocalDateListMap);

        return fillData(modifyDto, articleStatus, model, numberTotal, workFiles, dataWorkshopViewDtoMap, oneDayNumList);
    }

    /**
     * 工序分析导入预估工价
     *
     * @param file 文件
     * @author lifuhao
     * @date 2025/06/03 11:18:17
     */
    @Override
    public Boolean importEstimateWages(MultipartFile file) {
        InputStream inputStream;
        ImportParams params = new ImportParams();
        List<EasyModelAnalysisExportVo> modelAnalysisExportVos = new ArrayList<>();
        try {
            inputStream = file.getInputStream();
            modelAnalysisExportVos = ExcelImportUtil.importExcel(inputStream, EasyModelAnalysisExportVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("文件导入失败，文件错误");
        }
        if (CollUtil.isEmpty(modelAnalysisExportVos)) {
            throw new CheckedException("导入数据为空，请查验");
        }
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        Map<String, List<EasyModelAnalysisExportVo>> modelAnalysisExportVoMap = modelAnalysisExportVos.stream().collect(Collectors.groupingBy(EasyModelAnalysisExportVo::getModelCode));


        List<String> modelCodeList = modelAnalysisExportVos.stream().map(EasyModelAnalysisExportVo::getModelCode).distinct().toList();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).notStageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(models)) {
            return false;
        }
        Map<String, Model> modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));


        List<ModelAnalysis> modelAnalyses = biz.queryList(ModelAnalysisQueryDto.builder().modelIdList(models.stream().map(Model::getId).toList()).build());
        for (ModelAnalysis modelAnalysis : modelAnalyses) {
            if (modelMap.containsKey(modelAnalysis.getModelId())) {
                String modelCode = modelMap.get(modelAnalysis.getModelId()).getModelCode();
                if (modelAnalysisExportVoMap.containsKey(modelCode)) {
                    modelAnalysis.setEstimateWages(modelAnalysisExportVoMap.get(modelCode).get(0).getEstimateWages());
                }
            }
        }
        return biz.updateBatchById(modelAnalyses);
    }


    private JSONObject fillData(ModelAnalysisModifyDto modifyDto, ModelAnalysisArticleStatus articleStatus, Model model, Long numberTotal, List<WorkFile> workFiles, Map<String, String> dataWorkshopViewDtoMap, List<Integer> oneDayNumList) {
        // 1.封装基础信息
        JSONObject detailJb = new JSONObject();
        detailJb.put("articleNo", articleStatus.getArticleNo());
        detailJb.put("brandName", model.getBrandName());
        detailJb.put("styleClassifyName", model.getStyleClassifyName());
        detailJb.put("orderQuantity", numberTotal); //订单数量
        detailJb.put("lineName", articleStatus.getLineName()); //生产班组
        detailJb.put("costAnalyst", LoginHelper.getUsername()); //成本分析员
        JSONObject responseJb = new JSONObject();
        responseJb.put("basicInformation", detailJb);

        // 2.封装款式图片信息
        if (CollUtil.isNotEmpty(workFiles)) {
            String url = workFiles.get(0).getUrl();
            responseJb.put("styleImage", url);
        } else {
            responseJb.put("styleImage", "");
        }


        // 3.封装工序信息
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto =
                ModelAnalysisProcessQueryDto.builder().analysisId(modifyDto.getId())
                        .modelId(model.getId())
                        .articleNo(articleStatus.getArticleNo())
                        .disableFlag(DisableFlag.ABLE.getCode())
                        .build();
        queryModelAnalysisProcessDto.setSortColumn("+cost_sort_number");
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = modelAnalysisProcessService.queryList(queryModelAnalysisProcessDto);
        responseJb.put("modelAnalysisProcess", modelAnalysisProcessViewDtos);

        // 车缝工时 = 车缝工段 基准时间+异常时间
        int sewingHours = 0;
        if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)) {
            if (dataWorkshopViewDtoMap.containsKey(WorkshopCodeEnum.DG.getCode())) {
                sewingHours = getDgSewingHours(dataWorkshopViewDtoMap, modelAnalysisProcessViewDtos);
            }
        }

        // 4.封装工段工价
        detailJb = new JSONObject();
        // 合计工价
        BigDecimal wagesAll = BigDecimal.ZERO;
        // 车缝工价
        BigDecimal dgWages = BigDecimal.ZERO;
        List<BigDecimal> wagesAllList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)) {
            JSONObject sectionLaborPrice = getJsonObject(modelAnalysisProcessViewDtos, detailJb, articleStatus, dataWorkshopViewDtoMap, wagesAllList);
            dgWages = new BigDecimal(String.valueOf(sectionLaborPrice.get("dg")));
            wagesAll = wagesAllList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

            // 后道工价和裁剪工价去查询 货号状态表里的数据
            sectionLaborPrice.put("backEndWages", articleStatus.getBackEndWages());
            sectionLaborPrice.put("wagesAll", wagesAll);
            responseJb.put("sectionLaborPrice", sectionLaborPrice);
        }

        // 5.封装生产分析表信息
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(getDetailJb(articleStatus, oneDayNumList, dgWages));

        detailJb = new JSONObject();

        Integer savenDaySum = getInteger(articleStatus, oneDayNumList, detailJb, dgWages);
        jsonArray.add(detailJb);
        responseJb.put("yieldAnalysis", jsonArray);


        // 6.封装生产分析信息
        int tcapacity = getTcapacity(sewingHours, articleStatus, wagesAll, responseJb);

        // 7.封装生产分析二
        detailJb = new JSONObject();
        //一天额定产量 = 台产*生产人数
        BigDecimal ratedDailyOutput = BigDecimal.ZERO;
        if (tcapacity > 0 && articleStatus.getProduceNumber() > 0) {
            ratedDailyOutput = new BigDecimal(tcapacity).multiply(new BigDecimal(articleStatus.getProduceNumber()));
        }

        //完成订单天数 = （订单件数-生产前7天产量）/一天额定产量+生产前7天的生产天数
        BigDecimal orderDays = BigDecimal.ZERO;
        if (new BigDecimal(numberTotal).subtract(new BigDecimal(savenDaySum)).compareTo(BigDecimal.ZERO) > 0 &&
                ratedDailyOutput.add(new BigDecimal(oneDayNumList.size())).compareTo(BigDecimal.ZERO) > 0) {
            orderDays = new BigDecimal(numberTotal).subtract(new BigDecimal(savenDaySum))
                    .divide(ratedDailyOutput.add(new BigDecimal(oneDayNumList.size())), 2, BigDecimal.ROUND_HALF_UP);

        }

        //完成订单件资 = 订单数*车缝工价/完成订单天数/生产人数
        BigDecimal completeOrderDocumentation = BigDecimal.ZERO;
        if (numberTotal.compareTo(0L) > 0 && dgWages.compareTo(BigDecimal.ZERO) > 0 && articleStatus.getProduceNumber().compareTo(0) > 0
                && orderDays.compareTo(BigDecimal.ZERO) > 0) {
            completeOrderDocumentation = new BigDecimal(numberTotal).multiply(dgWages).divide(orderDays, 2, BigDecimal.ROUND_HALF_UP)
                    .divide(new BigDecimal(articleStatus.getProduceNumber()), 2, BigDecimal.ROUND_HALF_UP);
        }

        detailJb.put("orderDays", orderDays);
        detailJb.put("ratedDailyOutput", ratedDailyOutput);
        detailJb.put("completeOrderDocumentation", completeOrderDocumentation);
        responseJb.put("productAnalysisTwo", detailJb);
        return responseJb;
    }

    private static Integer getInteger(ModelAnalysisArticleStatus articleStatus, List<Integer> oneDayNumList, JSONObject detailJb, BigDecimal dgWages) {
        Integer savenDaySum = 0;
        detailJb.put("dayDateReamrk", "生产前七天");
        detailJb.put("dayDate", oneDayNumList.size());
        if (CollUtil.isNotEmpty(oneDayNumList)) {
            savenDaySum = oneDayNumList.stream().reduce(0, Integer::sum);
            detailJb.put("yieldQuantity", savenDaySum);
            if (savenDaySum.compareTo(0) > 0 && dgWages.compareTo(BigDecimal.ZERO) > 0 && articleStatus.getProduceNumber().compareTo(0) > 0) {
                BigDecimal piece = new BigDecimal(savenDaySum).multiply(dgWages)
                        .divide(new BigDecimal(oneDayNumList.size()), 2, BigDecimal.ROUND_HALF_UP)
                        .divide(new BigDecimal(articleStatus.getProduceNumber()));
                detailJb.put("piece", piece);
            } else {
                detailJb.put("piece", 0);
            }
        } else {
            detailJb.put("yieldQuantity", 0);
            detailJb.put("piece", 0);
        }
        return savenDaySum;
    }

    private static JSONObject getDetailJb(ModelAnalysisArticleStatus articleStatus, List<Integer> oneDayNumList, BigDecimal dgWages) {
        JSONObject detailJb;
        detailJb = new JSONObject();
        detailJb.put("dayDateReamrk", "生产第一天");
        detailJb.put("dayDate", 1);
        if (CollUtil.isNotEmpty(oneDayNumList)) {
            Integer oneDaySum = oneDayNumList.get(0);
            detailJb.put("yieldQuantity", oneDaySum);
            // 件资 =（产量*车缝工价）/生产天数/生产人数
            if (oneDaySum.compareTo(0) > 0 && dgWages.compareTo(BigDecimal.ZERO) > 0 && articleStatus.getProduceNumber().compareTo(0) > 0) {
                BigDecimal piece = new BigDecimal(oneDaySum).multiply(dgWages)
                        .divide(new BigDecimal(1), 2, BigDecimal.ROUND_HALF_UP)
                        .divide(new BigDecimal(articleStatus.getProduceNumber()));
                detailJb.put("piece", piece);
            } else {
                detailJb.put("piece", 0);
            }

        } else {
            detailJb.put("yieldQuantity", 0);
            detailJb.put("piece", 0);
        }
        return detailJb;
    }

    private static int getDgSewingHours(Map<String, String> dataWorkshopViewDtoMap, List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos) {
        // 吊挂工段就是车缝工段
        String id = dataWorkshopViewDtoMap.get(WorkshopCodeEnum.DG.getCode());
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtoList = modelAnalysisProcessViewDtos.stream()
                .filter(i -> id.equals(i.getWorkshop())).collect(Collectors.toList());
        Integer abnormalTime = modelAnalysisProcessViewDtoList.stream().filter(s -> s.getAbnormalTime() != null)
                .map(ModelAnalysisProcessViewDto::getAbnormalTime).reduce(0, Integer::sum);
        Integer analysisTime = modelAnalysisProcessViewDtoList.stream().filter(s -> s.getAnalysisTime() != null)
                .map(ModelAnalysisProcessViewDto::getAnalysisTime).reduce(0, Integer::sum);
        int sewingHours = abnormalTime + analysisTime;
        return sewingHours;
    }

    private Long getOrderNumber(ModelAnalysisArticleStatus articleStatus, Model model) {
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqArticleNo(articleStatus.getArticleNo())
                .styleId(model.getId()).build());
        Long numberTotal = 0L;
        if (CollUtil.isNotEmpty(orderDetails)) {
            numberTotal = orderDetails.stream().filter(i -> i.getNumber() != null).map(OrderDetails::getNumber).reduce(0L, Long::sum);
        }
        return numberTotal;
    }

    private static List<Integer> getIntegerList(Map<LocalDate, List<YieldDayViewDto>> LocalDateListMap) {
        List<Integer> oneDayNumList = new ArrayList<>();
        if (CollUtil.isNotEmpty(LocalDateListMap)) {
            // 获取前七个键值对
            Map<LocalDate, List<YieldDayViewDto>> firstSevenDaysMap = LocalDateListMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .limit(7)
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

            firstSevenDaysMap.forEach((key, value) -> {
                Integer oneDayNum = value.stream().filter(j -> j.getDayNum() != null).map(YieldDayViewDto::getDayNum).reduce(0, Integer::sum);
                oneDayNumList.add(oneDayNum);
            });
        }
        return oneDayNumList;
    }

    private static int getTcapacity(int sewingHours, ModelAnalysisArticleStatus articleStatus, BigDecimal wagesAll, JSONObject responseJb) {
        JSONObject detailJb;
        detailJb = new JSONObject();
        detailJb.put("sewingHours", sewingHours);//车缝工时
        detailJb.put("produceNumber", articleStatus.getProduceNumber());//生产人数
        detailJb.put("laborCosts", articleStatus.getLaborCosts());//接单工费
        // 工费占比 = 合计工价/接单工费
        if (articleStatus.getLaborCosts() != null && articleStatus.getLaborCosts().compareTo(BigDecimal.ZERO) > 0 && wagesAll.compareTo(BigDecimal.ZERO) > 0) {
            detailJb.put("laborCostsProportion", articleStatus.getLaborCosts().divide(wagesAll, 2, BigDecimal.ROUND_HALF_UP)); //工费占比
        } else {
            detailJb.put("laborCostsProportion", BigDecimal.ZERO); //工费占比
        }
        // 台产 = 10/车缝工时
        int tcapacity = sewingHours > 0 ? 10 / sewingHours : 0;
        detailJb.put("tcapacity", tcapacity); //台产
        responseJb.put("productAnalysis", detailJb);
        return tcapacity;
    }

    private static JSONObject getJsonObject(List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos, JSONObject detailJb, ModelAnalysisArticleStatus articleStatus, Map<String, String> dataWorkshopViewDtoMap, List<BigDecimal> wagesAllList) {
        // 按照工段维度分组
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysProcessMap = modelAnalysisProcessViewDtos.stream()
                .filter(i -> i.getWorkshop() != null).collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getWorkshop, Collectors.toList()));

        JSONObject finalDetailJb = detailJb;
        finalDetailJb.put("dg", BigDecimal.ZERO);
        finalDetailJb.put("ptzxw", BigDecimal.ZERO);
        finalDetailJb.put("mb", BigDecimal.ZERO);
        finalDetailJb.put("cr", BigDecimal.ZERO);
        finalDetailJb.put("croppingWages", articleStatus.getCroppingWages());
        Map<String, String> finalDataWorkshopViewDtoMap = dataWorkshopViewDtoMap;
        modelAnalysProcessMap.forEach((workshop, workshopList) -> {
            if (StrUtil.isNotBlank(workshop)) {
                BigDecimal wagesTotal = workshopList.stream().filter(i -> i.getWages() != null)
                        .map(ModelAnalysisProcessViewDto::getWages).reduce(BigDecimal.ZERO, BigDecimal::add);
                wagesAllList.add(BigDecimal.ZERO);
                // 车缝工价按照吊挂工段的来算
                if (finalDataWorkshopViewDtoMap.get(WorkshopCodeEnum.DG.getValue()).equals(workshop)) {
                    finalDetailJb.put("dg", wagesTotal);
                    wagesAllList.add(wagesTotal);
                }
                if (finalDataWorkshopViewDtoMap.get(WorkshopCodeEnum.PTZXW.getValue()).equals(workshop)) {
                    finalDetailJb.put("ptzxw", wagesTotal);
                    wagesAllList.add(wagesTotal);
                }
                if (finalDataWorkshopViewDtoMap.get(WorkshopCodeEnum.MB.getValue()).equals(workshop)) {
                    finalDetailJb.put("mb", wagesTotal);
                    wagesAllList.add(wagesTotal);
                }
                if (finalDataWorkshopViewDtoMap.get(WorkshopCodeEnum.CR.getValue()).equals(workshop)) {
                    finalDetailJb.put("cr", wagesTotal);
                    wagesAllList.add(wagesTotal);
                }
                if (finalDataWorkshopViewDtoMap.get(WorkshopCodeEnum.CJ.getValue()).equals(workshop)) {
                    finalDetailJb.put("croppingWages", wagesTotal);
                    wagesAllList.add(wagesTotal);
                }
            }
        });
        return finalDetailJb;
    }


    /**
     * 检查参数
     *
     * @param modifyDto 修改数据
     * @author lifuhao
     * @date 2024/08/14 19:51:22
     */
    private void checkParam(ModelAnalysisModifyDto modifyDto) {
        if (Objects.isNull(modifyDto)) {
            throw new ServiceException("参数异常,参数为空");
        }
        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new ServiceException("参数异常,款式工序分析主键不能为空");
        }

        ModelAnalysis modelAnalysis = biz.queryById(modifyDto.getId());
        if (Objects.isNull(modelAnalysis)) {
            throw new ServiceException("参数异常,款式工序分析记录不存在");
        }
    }

    /**
     * 同步工价创建
     *
     * @param currentModelAnalysis 电流模型分析
     * @param currentProcessList   当前进程列表
     */
    private void syncProcess(ModelAnalysis currentModelAnalysis, List<ModelAnalysisProcess> currentProcessList, Integer stage) {

        //查询目标款式工序分析阶段的主表数据
        ModelAnalysis beforeAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(currentModelAnalysis.getModelId()).stage(stage).build());
        if (beforeAnalysis == null) {
            return;
        }
        //查询目标阶段的工序
        List<ModelAnalysisProcess> beforeProcess = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(beforeAnalysis.getId()).build());
        //先将新增修改标志重置
        List<ModelAnalysisProcess> beforeModifyProcess = beforeProcess.stream().filter(i -> i.getSyncType() != null).toList();
        if (CollUtil.isNotEmpty(beforeModifyProcess)) {
            processBiz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>().set(ModelAnalysisProcess::getSyncType, null)
                    .in(ModelAnalysisProcess::getId, beforeModifyProcess.stream().map(ModelAnalysisProcess::getId).toList()));
        }
        //比对新增的
        List<ModelAnalysisProcess> insertProcess = new ArrayList<>();
        List<ModelAnalysisProcess> updateProcess = new ArrayList<>();
        Map<String, ModelAnalysisProcess> currentProcessMap = null;
        if (CollUtil.isNotEmpty(currentProcessList)) {
            currentProcessMap = currentProcessList.stream().collect(Collectors.toMap(i -> i.getArticleNo() + "-" + i.getProcessCode(), Function.identity()));
            //根据货号维度去筛选
            currentProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo)).forEach((articleNo, articleNoCurrentList) -> {
                List<ModelAnalysisProcess> articleNoBeforeList = new ArrayList<>();
                List<String> tmpBeforeProcessCodeList = new ArrayList<>();
                if (CollUtil.isNotEmpty(beforeProcess)) {
                    //根据货号筛选出之前的工序
                    articleNoBeforeList = beforeProcess.stream().filter(i -> i.getArticleNo().equals(articleNo)).toList();
                    //筛选出之前的工序代码
                    tmpBeforeProcessCodeList = articleNoBeforeList.stream().map(ModelAnalysisProcess::getProcessCode).toList();
                }
                //筛选出新增的
                List<String> finalTmpBeforeProcessCodeList = tmpBeforeProcessCodeList;
                List<ModelAnalysisProcess> articleNoInsertList = articleNoCurrentList.stream().filter(i -> !finalTmpBeforeProcessCodeList.contains(i.getProcessCode())).toList();
                insertProcess.addAll(articleNoInsertList);
                //筛选出更新的
                List<ModelAnalysisProcess> articleNoUpdateList = articleNoBeforeList.stream().filter(i -> articleNoCurrentList.stream().anyMatch(j -> i.getProcessCode().equals(j.getProcessCode())
                        && (!i.getDisableFlag().equals(j.getDisableFlag()) ||
                        !i.getProcessName().equals(j.getProcessName()) ||
                        !i.getComponentName().equals(j.getComponentName()) ||
                        !i.getWorkshopName().equals(j.getWorkshopName())))).toList();
                updateProcess.addAll(articleNoUpdateList);
            });
        }
        LocalDateTime syncTime = LocalDateTime.now();
        if (CollUtil.isNotEmpty(insertProcess)) {
            for (ModelAnalysisProcess process : insertProcess) {
                process.setAnalysisId(beforeAnalysis.getId());
                process.setId(null);
                process.setSyncType(AnalysisSyncType.INSERT.getCode());
                process.setSyncTime(syncTime);
            }
            processBiz.saveBatch(insertProcess);
        }
        if (CollUtil.isNotEmpty(updateProcess) && CollUtil.isNotEmpty(currentProcessMap)) {
            for (ModelAnalysisProcess process : updateProcess) {
                ModelAnalysisProcess tmpCurrentProcess = currentProcessMap.get(process.getArticleNo() + "-" + process.getProcessCode());
                if (tmpCurrentProcess != null) {
                    process.setProcessName(tmpCurrentProcess.getProcessName());
                    process.setDisableFlag(tmpCurrentProcess.getDisableFlag());
                    process.setWorkshop(tmpCurrentProcess.getWorkshop());
                    process.setWorkshopNo(tmpCurrentProcess.getWorkshopNo());
                    process.setWorkshopName(tmpCurrentProcess.getWorkshopName());
                    process.setComponent(tmpCurrentProcess.getComponent());
                    process.setComponentName(tmpCurrentProcess.getComponentName());
                    process.setSyncType(AnalysisSyncType.MODIFY.getCode());
                    process.setSyncTime(syncTime);
                }
            }
            processBiz.updateBatchById(updateProcess);
        }
    }


    /**
     * 检查导出所需参数
     *
     * @param queryDto 查询dto
     */
    private static void checkExportData(ModelAnalysisQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(queryDto.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
    }


    /**
     * 初始化导出vo
     * 初始化导出对象
     *
     * @param processList 进程列表
     * @param analysisId  分析id
     * @param articleNo   文章编号
     * @return {@link List}<{@link ModelAnalysisProcessExportVo}>
     */
    private List<ModelAnalysisProcessExportVo> initExportVo(List<ModelAnalysisProcess> processList, String analysisId, String articleNo) {
        List<ModelAnalysisProcessExportVo> returnList = new LinkedList<>();
        if (CollUtil.isNotEmpty(processList)) {
            //工序维度数据先插入
            returnList = ModelAnalysisProcessMapper.INSTANCE.entityList2ExportList(processList);
        }
        return returnList;
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(ModelAnalysisViewDto viewDto, Integer functionType, String suit) {
        if (viewDto != null) {
            //款式信息
            Model model = getModel(viewDto);

            //色组信息
            initArticleNoList(viewDto, functionType, model,  suit);

        }
    }

    /**
     * 获取款式信息
     *
     * @param viewDto 款式信息
     * @return {@link Model }
     */
    private Model getModel(ModelAnalysisViewDto viewDto) {
        Model model = modelBiz.queryById(viewDto.getModelId());
        if (model != null) {
            viewDto.setBrandName(model.getBrandName());
            viewDto.setModelCode(model.getModelCode());
            viewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
            viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            viewDto.setSexDictionaryDetailName(model.getSexDictionaryDetailName());
            viewDto.setUdClothingDictionaryDetailName(model.getUdClothingDictionaryDetailName());
            viewDto.setKnitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName());
            viewDto.setKnitWovenDictionaryDetailCode(model.getKnitWovenDictionaryDetailCode());
            viewDto.setBusinessPieceName(model.getBusinessPieceName());
            viewDto.setSeriesName(model.getSeriesName());
            viewDto.setTopicName(model.getTopicName());
            viewDto.setStoryPack(model.getStoryPack());
            viewDto.setListTime(model.getListTime());
            viewDto.setFabricTypeDictionaryDetailName(model.getFabricTypeDictionaryDetailName());
            viewDto.setTimeAllowance(model.getTimeAllowance());
            viewDto.setOrderCoefficient(model.getOrderCoefficient());
            viewDto.setSecondStandPrice(model.getSecondStandPrice());
            viewDto.setStyleClassifyName(model.getStyleClassifyName());
            viewDto.setStyleClassify(model.getStyleClassifyId());
        }
        //图片信息
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().eqLinkId(viewDto.getModelId()).eqFileNode(WorkFileNode.MODEL.getCode()).eqFileType(WorkFileType.IMAGE.getCode()).build());
        if (CollUtil.isNotEmpty(workFiles)) {
            viewDto.setImage(workFiles.stream().map(WorkFile::getUrl).toList());
        }
        return model;
    }


    /**
     * 初始化色组信息
     *
     * @param viewDto      查看dto
     * @param functionType 功能类型
     * @param model        模型
     */
    private void initArticleNoList(ModelAnalysisViewDto viewDto, Integer functionType, Model model, String suit) {
        List<ModelColourGroup> modelColourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(viewDto.getModelId()).suit(suit).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            List<ModelColourGroupViewDto> colorList = ModelColourGroupMapper.INSTANCE.entityList2ViewDtoList(modelColourGroups);
            //获取人机所有记录的键值对
            Map<String, List<RankViewDto>> rankMap = getRankMap(model, colorList);
            //获取款式工序分析审核表的记录
            Map<String, ModelAnalysisOperateAudit> operateAuditMap = getOperateAuditMap(viewDto);
            for (ModelColourGroupViewDto modelColourGroupViewDto : colorList) {
                setProductRankFlag(modelColourGroupViewDto, rankMap);
                setDisabled(viewDto, functionType, modelColourGroupViewDto, operateAuditMap);
            }
            //因为禁用和非禁用的要进行排序，因此这里颜色列表
            List<ModelColourGroupViewDto> viewDtoList = colorList.stream()
                    .sorted(Comparator.comparing(ModelColourGroupViewDto::getDisabled, Comparator.nullsLast(Comparator.naturalOrder()))
                            .thenComparing(ModelColourGroupViewDto::getColourDictionaryDetailCode, Comparator.nullsLast(Comparator.naturalOrder()))
                            .thenComparing(ModelColourGroupViewDto::getSuit, Comparator.nullsLast(Comparator.naturalOrder())))
                    .toList();
            viewDto.setColorList(viewDtoList);
        }
        // 查询生产计划
        ProductionOrder productionOrder = getProductionOrderList(model);
        if (productionOrder != null) {
            viewDto.setOrderQuantity(productionOrder.getOrderQuantity());
        }
    }

    private static void setDisabled(ModelAnalysisViewDto viewDto, Integer functionType, ModelColourGroupViewDto modelColourGroupViewDto, Map<String, ModelAnalysisOperateAudit> operateAuditMap) {
        modelColourGroupViewDto.setDisabled(false);
        if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(viewDto.getStage())) {
            if (CollUtil.isNotEmpty(operateAuditMap) && operateAuditMap.containsKey(modelColourGroupViewDto.getColourArticleNo())) {
                ModelAnalysisOperateAudit operateAudit = operateAuditMap.get(modelColourGroupViewDto.getColourArticleNo());
                if (AnalysisOperateAuditStatus.YES.getCode().equals(operateAudit.getAuditStatus()) &&
                        FunctionType.EDIT.getCode().equals(functionType)) {
                    modelColourGroupViewDto.setDisabled(true);
                }
                if (AnalysisOperateAuditStatus.NO.getCode().equals(operateAudit.getAuditStatus()) &&
                        FunctionType.VIEW.getCode().equals(functionType)) {
                    modelColourGroupViewDto.setDisabled(true);
                }
            }
        }
        if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(viewDto.getStage())) {
            if (CollUtil.isNotEmpty(operateAuditMap) && !operateAuditMap.containsKey(modelColourGroupViewDto.getColourArticleNo())) {
                modelColourGroupViewDto.setDisabled(true);
            }
        }
    }

    private static void setProductRankFlag(ModelColourGroupViewDto modelColourGroupViewDto, Map<String, List<RankViewDto>> rankMap) {
        modelColourGroupViewDto.setProductRankFlag(0);
        if (CollUtil.isNotEmpty(rankMap) && rankMap.containsKey(modelColourGroupViewDto.getModelId() + modelColourGroupViewDto.getColourArticleNo())) {
            List<RankViewDto> tmpRankList = rankMap.get(modelColourGroupViewDto.getModelId() + modelColourGroupViewDto.getColourArticleNo());
            List<RankViewDto> checkList = tmpRankList.stream().filter(i -> !RankStatus.WAIT_ALLOCATION.getCode().equals(i.getStatus())).toList();
            if (CollUtil.isNotEmpty(checkList)) {
                modelColourGroupViewDto.setProductRankFlag(1);
            }
        }
    }

    private Map<String, ModelAnalysisOperateAudit> getOperateAuditMap(ModelAnalysisViewDto viewDto) {
        List<ModelAnalysisOperateAudit> operateAuditList = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder().analysisId(viewDto.getId()).build());
        Map<String, ModelAnalysisOperateAudit> operateAuditMap = null;
        if (CollUtil.isNotEmpty(operateAuditList)) {
            operateAuditMap = operateAuditList.stream().filter(audit -> StrUtil.isNotBlank(audit.getArticleNo())).collect(Collectors.toMap(ModelAnalysisOperateAudit::getArticleNo, Function.identity()));
        }
        return operateAuditMap;
    }

    private Map<String, List<RankViewDto>> getRankMap(Model model, List<ModelColourGroupViewDto> colorList) {
        List<String> articleNoList = colorList.stream().map(ModelColourGroupViewDto::getColourArticleNo).toList();
        List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().articleNoList(articleNoList).eqModelId(model.getId()).build());
        Map<String, List<RankViewDto>> rankMap = null;
        if (CollUtil.isNotEmpty(rankList)) {
            rankMap = rankList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + i.getArticleNo()));
        }
        return rankMap;
    }

    /**
     * 获取生产计划
     *
     * @param model 模型
     * @return {@link List }<{@link ProductionOrder }>
     */
    private ProductionOrder getProductionOrderList(Model model) {
        ProductionOrderQueryDto orderQueryDto = ProductionOrderQueryDto.builder().modelCode(model.getModelCode())
                .quarterCode(model.getQuarterDictionaryDetailCode()).build();
        List<String> stageList = CollUtil.toList("首样", "头版", "一选", "二选", "销样", "封样", "大货", "其他");
        orderQueryDto.setReplicationStatus(0);
        if (!CollUtil.contains(stageList, model.getStageDictionaryDetailName())) {
            orderQueryDto.setReplicationStatus(1);
        }
        return productionOrderBiz.queryByModel(orderQueryDto);
    }

    /**
     * 初始化列表查询方法
     *
     * @param list 列表
     */
    private void initListResult(List<ModelAnalysisViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {
            List<String> modelIdList = list.stream().map(ModelAnalysisViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, Model> modelMap = commonLogic.getModelMap(modelIdList);
            Map<String, List<WorkFile>> workFileMap = commonLogic.getWorkFileMap(modelIdList, null);
            List<String> analysisIdList = list.stream().map(ModelAnalysisViewDto::getId).toList();

            // 查询工序分析已经配套同步的配套工段数据键值对
            Map<String, Set<String>> modelAnalysisDispatchWorkshopMap = getModelAnalysisDispatchWorkshopMap(analysisIdList);
            // 查询工序分析对应的配套工段信息键值对
            Map<String, Set<String>> modelAnalysisProcessWorkshopMap = getModelAnalysisProcessWorkshopMap(analysisIdList);

            Map<String, ModelAnalysis> analysisMap = null;
            List<ModelAnalysis> modelAnalyses = biz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
            if (CollUtil.isNotEmpty(modelAnalyses)) {
                analysisMap = modelAnalyses.stream().collect(Collectors.toMap(ModelAnalysis::getModelId, Function.identity(), (k1, k2) -> k2));
            }

            for (ModelAnalysisViewDto viewDto : list) {
                //阶段，状态写入名称
                viewDto.setStageName(AnalysisStage.getNameByCode(viewDto.getStage()));
                viewDto.setStatusName(AnalysisStatus.getNameByCode(viewDto.getStatus()));
                viewDto.setExistRankFlagName(SyncStatus.getNameByCode(viewDto.getExistRankFlag()));
                viewDto.setExistDispatchFlagName(SyncStatus.getNameByCode(viewDto.getExistDispatchFlag()));
                viewDto.setFreezeStatusName(viewDto.getFreezeStatus() ? "冻结" : "未冻结");

                if (!modelAnalysisDispatchWorkshopMap.containsKey(viewDto.getId())) {
                    viewDto.setMatchingDispatchStatusName("未同步");
                } else {
                    Set<String> dispatchWorkShopList = modelAnalysisDispatchWorkshopMap.getOrDefault(viewDto.getId(), new HashSet<>());
                    Set<String> processWorkShopList = modelAnalysisProcessWorkshopMap.getOrDefault(viewDto.getId(), new HashSet<>());
                    if (dispatchWorkShopList.containsAll(processWorkShopList)) {
                        viewDto.setMatchingDispatchStatusName("已同步");
                    } else {
                        viewDto.setMatchingDispatchStatusName("部分同步");
                    }
                }

                if (AnalysisStatus.PART_APPROVED.getCode().equals(viewDto.getStatus())) {
                    viewDto.setRowColorType(RowColorType.RED.getCode());
                }
                viewDto.setBtnsStatus(getBtnsStatus(viewDto, analysisMap));
                if (CollUtil.isNotEmpty(modelMap)) {
                    Model model = modelMap.get(viewDto.getModelId());
                    if (model != null) {
                        viewDto.setModelCode(StrUtil.isNotBlank(viewDto.getSuit()) ? model.getModelCode() + "/" + viewDto.getSuit() : model.getModelCode());
                        viewDto.setStyleClassifyName(model.getStyleClassifyName());
                        viewDto.setUdClothingDictionaryDetailName(model.getUdClothingDictionaryDetailName());
                        viewDto.setBrandName(model.getBrandName());
                        viewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                        viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                        viewDto.setStageName(model.getStageDictionaryDetailName());
                        viewDto.setFabricTypeDictionaryDetailName(model.getFabricTypeDictionaryDetailName());
                    }
                }
                //款式图片
                if (CollUtil.isNotEmpty(workFileMap)) {
                    List<WorkFile> workFiles = workFileMap.get(viewDto.getModelId());
                    if (CollUtil.isNotEmpty(workFiles)) {
                        viewDto.setImage(workFiles.stream().map(WorkFile::getUrl).toList());
                    }
                }


            }
        }

    }

    /**
     * 查询工序分析已经配套同步的配套工段数据键值对
     * @param analysisIdList 工序分析id列表
     * @return
     */
    private Map<String, Set<String>> getModelAnalysisDispatchWorkshopMap(List<String> analysisIdList) {
        List<ModelAnalysisDispatch> modelAnalysisDispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder()
                .analysisIdList(analysisIdList)
                .dispatchType(Boolean.FALSE)
                .build());
        Map<String, Set<String>> modelAnalysisDispatchWorkshopMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelAnalysisDispatches)){
            modelAnalysisDispatchWorkshopMap = modelAnalysisDispatches.stream().collect(Collectors.groupingBy(ModelAnalysisDispatch::getAnalysisId,
                    Collectors.mapping(ModelAnalysisDispatch::getWorkshopName,Collectors.toSet())));
        }
        return modelAnalysisDispatchWorkshopMap;
    }

    /**
     * 查询工序分析对应的配套工段信息键值对
     * @param analysisIdList
     * @return
     */
    private Map<String, Set<String>> getModelAnalysisProcessWorkshopMap(List<String> analysisIdList) {
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder()
                .workshopPhase(WorkshopPhaseEnum.CUSTOM.getCode()).build());
        Map<String, Set<String>> modelAnalysisProcessWorkshopMap = new HashMap<>();
        if (CollUtil.isNotEmpty(workshopViewDtos)) {
            List<ModelAnalysisProcess> modelAnalysisProcesses = processBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                    .analysisIdList(analysisIdList)
                    .workshopNameList(workshopViewDtos.stream().map(DataWorkshopViewDto::getName).toList()).build());
            if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
                modelAnalysisProcessWorkshopMap = modelAnalysisProcesses.stream()
                        .collect(Collectors.groupingBy(ModelAnalysisProcess::getAnalysisId,
                                Collectors.mapping(ModelAnalysisProcess::getWorkshopName, Collectors.toSet())));
            }
        }
        return modelAnalysisProcessWorkshopMap;
    }

    private static int getBtnsStatus(ModelAnalysisViewDto viewDto, Map<String, ModelAnalysis> analysisMap) {
        int btnsStatus = 0;
        //判断状态
        if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(viewDto.getStage()) ||
                AnalysisStage.PROCESS_ARRANGE.getCode().equals(viewDto.getStage())) {

            if (AnalysisStatus.MAINTENANCE.getCode().equals(viewDto.getStatus()) ||
                    AnalysisStatus.CREATED.getCode().equals(viewDto.getStatus())) {
                btnsStatus = 1;
            }
            if (AnalysisStatus.APPROVED.getCode().equals(viewDto.getStatus())) {
                btnsStatus = 0;
                if (CollUtil.isNotEmpty(analysisMap) && analysisMap.containsKey(viewDto.getModelId())) {
                    if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(viewDto.getStage()) &&
                            Objects.equals(analysisMap.get(viewDto.getModelId()).getExistRankFlag(), BooleanEnum.NO.getCode().intValue())) {
                        btnsStatus = 2;
                    }
                }
            }
            if (AnalysisStatus.PART_APPROVED.getCode().equals(viewDto.getStatus())) {
                if (AnalysisStage.PROCESS_ANALYSIS.getCode().equals(viewDto.getStage())) {
                    btnsStatus = 3;
                }
                if (AnalysisStage.PROCESS_ARRANGE.getCode().equals(viewDto.getStage())) {
                    btnsStatus = 4;
                }
            }

            // 加一个解冻的状态
            btnsStatus = getBtnStatus(viewDto, btnsStatus);
        }
        return btnsStatus;
    }

    private static int getBtnStatus(ModelAnalysisViewDto viewDto, int btnsStatus) {
        if (viewDto.getFreezeStatus() && AnalysisStage.PROCESS_ARRANGE.getCode().equals(viewDto.getStage())) {
            if (AnalysisStatus.MAINTENANCE.getCode().equals(viewDto.getStatus()) ||
                    AnalysisStatus.CREATED.getCode().equals(viewDto.getStatus())) {
                btnsStatus = 5;
            }

            if (AnalysisStatus.APPROVED.getCode().equals(viewDto.getStatus())) {
                btnsStatus = 6;
            }

            if (AnalysisStatus.PART_APPROVED.getCode().equals(viewDto.getStatus())) {
                btnsStatus = 7;
            }
        }
        return btnsStatus;
    }


    /**
     * @Description: 查询相同部件下会不会存在相同工序
     * @Author: sxm
     * @Date: 2024/3/22 11:18
     */
    private void checkRepetitiveProcess(String id) {
        List<ModelAnalysisProcess> modelAnalysisProcessList = processBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisId(id).build());
        List<String> articleRepeatCodeAndName = new ArrayList<>();
        List<String> articleRepeatCode = new ArrayList<>();
        List<String> articleRepeatName = new ArrayList<>();
        modelAnalysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo))
                .forEach((articleNo, tmpList) ->
                        checkData(articleNo, tmpList, articleRepeatCodeAndName, articleRepeatCode, articleRepeatName));
        List<String> errorMsg = new ArrayList<>();
        if (CollUtil.isNotEmpty(articleRepeatCodeAndName)) {
            errorMsg.add(String.join("\n", articleRepeatCodeAndName));
        }
        if (CollUtil.isNotEmpty(articleRepeatCode)) {
            errorMsg.add(String.join("\n", articleRepeatCode));
        }
        if (CollUtil.isNotEmpty(articleRepeatName)) {
            errorMsg.add(String.join("\n", articleRepeatName));
        }
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException(String.join("\n", errorMsg));
        }
    }

    private static void checkData(String articleNo, List<ModelAnalysisProcess> tmpList, List<String> articleRepeatCodeAndName, List<String> articleRepeatCode, List<String> articleRepeatName) {
        //校验重名且重代码的工序
        List<String> repeatCodeAndName = new ArrayList<>();
        List<String> repeatCode = new ArrayList<>();
        List<String> repeatName = new ArrayList<>();
        List<String> containsCode = new ArrayList<>();
        List<String> containsName = new ArrayList<>();
        tmpList.stream().collect(Collectors.groupingBy(i -> i.getProcessCode() + "-" + i.getProcessName())).forEach((codeAndName, tmpCodeAndNameList) -> {
            if (CollUtil.isNotEmpty(tmpCodeAndNameList) && tmpCodeAndNameList.size() > 1) {
                String[] split = codeAndName.split("-");
                containsCode.add(split[0]);
                containsName.add(split[1]);
                repeatCodeAndName.add(split[1] + "(" + split[0] + ")");
            }
        });
        //校验重名
        tmpList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getProcessCode)).forEach((code, tmpCodeList) -> {
            if (CollUtil.isNotEmpty(tmpCodeList) && tmpCodeList.size() > 1 && !containsCode.contains(code)) {
                repeatCode.add(code);
            }
        });
        //校验重复代码
        tmpList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getProcessName)).forEach((name, tmpNameList) -> {
            if (CollUtil.isNotEmpty(tmpNameList) && tmpNameList.size() > 1 && !containsName.contains(name)) {
                repeatName.add(name);
            }
        });
        if (CollUtil.isNotEmpty(repeatCodeAndName)) {
            articleRepeatCodeAndName.add("货号：" + articleNo + "，同名同代码的工序：" + repeatCodeAndName.stream().distinct().collect(Collectors.joining(",")));
        }
        if (CollUtil.isNotEmpty(repeatCode)) {
            articleRepeatCode.add("货号：" + articleNo + "，重复工序代码：" + repeatCode.stream().distinct().collect(Collectors.joining(",")));
        }
        if (CollUtil.isNotEmpty(repeatName)) {
            articleRepeatName.add("货号：" + articleNo + "，重复工序名称：" + repeatName.stream().distinct().collect(Collectors.joining(",")));
        }
    }

}
