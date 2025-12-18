package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.*;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.*;
import com.cnatii.mom.common.enums.pdm.PdmModelDetailSizeType;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.enums.product.ModelSyncType;
import com.cnatii.mom.common.enums.product.ProductFileNode;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.pdm.client.*;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.product.dto.view.other.ModelTemplateDto;
import com.cnatii.mom.common.resource.client.ResourceOssClient;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.client.ThirdZZMesClient;
import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.common.third.dto.zzmes.*;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dao.ModelSyncLogDao;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModel;
import com.cnatii.mom.product.vo.input.poi.EasyPoiRelationModelVo;
import com.cnatii.mom.product.vo.output.ColorMeasure;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.RelationModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 * <p>
 * 款式基础信息 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
@Slf4j
public class ModelServiceImpl implements ModelService {

    private final ModelBiz modelBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;

    private final ModelColourGroupService modelColourGroupService;

    private final WorkFileBiz workFileBiz;
    private final ModelSizeBiz modelSizeBiz;
    private final ModelBomBiz modelBomBiz;
    private final ModelBomItemBiz modelBomItemBiz;
    private final ModelProcessLibService modelProcessLibService;
    private final ModelComponentService modelComponentService;

    private final ModelAnalysisService modelAnalysisService;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;
    @Resource
    private DataBrandClient dataBrandClient;
    @Resource
    private DataTopicClient dataTopicClient;
    @Resource
    private DataSeriesClient dataSeriesClient;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private DataBusinessPieceClient dataBusinessPieceClient;

    @Resource
    private DataMaterialClient dataMaterialClient;
    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private ThirdEScmClient thirdEScmClient;
    @Resource
    private ThirdZZMesClient thirdZZMesClient;

    @Resource
    private ResourceOssClient resourceOssClient;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private PdmModelSamplingTaskClient pdmModelSamplingTaskClient;

    @Resource
    private ModelSyncLogDao modelSyncLogDao;

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private MessageClient messageClient;

    @Resource
    private ModelPackageInfoBiz modelPackageInfoBiz;

    @Resource
    private PdmModelSizeGroupClient pdmModelSizeGroupClient;

    @Resource
    private PdmModelSizeGroupDetailClient pdmModelSizeGroupDetailClient;

    @Resource
    private DataUnitClient dataUnitClient;
    @Resource
    private PdmModelDetailSizeClient pdmModelDetailSizeClient;
    @Resource
    private PdmModelPrintEmbroideryClient pdmModelPrintEmbroideryClient;

    @Resource
    private PurchaseUnitClient purchaseUnitClient;

    @Resource
    private ProcessRouteBiz processRouteBiz;

    private final static String IGNORE_PRINT_EMBROIDERY_NO = "PT000";


    @Autowired
    public ModelServiceImpl(ModelBiz modelBiz,
                            ModelColourGroupBiz modelColourGroupBiz,
                            ModelColourGroupService modelColourGroupService,
                            WorkFileBiz workFileBiz,
                            ModelSizeBiz modelSizeBiz,
                            ModelBomBiz modelBomBiz,
                            ModelBomItemBiz modelBomItemBiz, ModelProcessLibService modelProcessLibService, ModelComponentService modelComponentService, ModelAnalysisService modelAnalysisService) {
        this.modelBiz = modelBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelColourGroupService = modelColourGroupService;
        this.workFileBiz = workFileBiz;
        this.modelSizeBiz = modelSizeBiz;
        this.modelBomBiz = modelBomBiz;
        this.modelBomItemBiz = modelBomItemBiz;
        this.modelProcessLibService = modelProcessLibService;
        this.modelComponentService = modelComponentService;
        this.modelAnalysisService = modelAnalysisService;
    }

    /**
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertModel(ModelAddDto addDto) {

        //校验名称
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().eqQuarterDictionaryDetailCode(addDto.getQuarterDictionaryDetailCode()).eqStageDictionaryDetailCode(addDto.getStageDictionaryDetailCode()).eqModelCode(addDto.getModelCode()).build());
        if (ObjectUtil.isNotEmpty(model)) {
            throw new ServiceException("阶段、季度、款号校验重复");
        }

        //自动生成UUID
        String uuid = StrUtil.isBlank(addDto.getId()) ? IdUtil.getSnowflakeNextIdStr() : addDto.getId();


        addDto.setId(uuid);
        if (CollUtil.isNotEmpty(addDto.getModelColourList())) {
            addModelColourList(addDto, uuid);
        }

        if (CollUtil.isNotEmpty(addDto.getModelSizeList())) {
            addModelSizeList(addDto, uuid);
        }

        //处理
        handleAddDto(addDto);
        //添加款式
        modelBiz.add(addDto);
        //生成款式工序法分析任务
//        createAnalysisJob(uuid);
        return true;
    }


    /**
     * @param modifyDto 更新dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateModel(ModelModifyDto modifyDto) {

        //校验名称
        Model model = getModel(modifyDto);
//        Model model = modelBiz.queryByModel(ModelQueryDto.builder().eqQuarterDictionaryDetailCode(modifyDto.getQuarterDictionaryDetailCode()).eqStageDictionaryDetailCode(modifyDto.getStageDictionaryDetailCode()).eqModelCode(modifyDto.getModelCode()).build());
        if (ObjectUtil.isNotEmpty(model) && !model.getId().equals(modifyDto.getId())) {
            throw new ServiceException("阶段、季度、款号校验重复");
        }


        if (CollUtil.isNotEmpty(modifyDto.getModelColourList())) {
            //防止前端乱给一会给这个一会给那个
            modifyDto.setModelColourGroupList(modifyDto.getModelColourList());
        }
        if (CollUtil.isNotEmpty(modifyDto.getModelColourGroupList())) {
            addOrUpdateModelColourList(modifyDto);
        }

        if (CollUtil.isNotEmpty(modifyDto.getModelSizeList())) {
            addOrUpdateModelSizeList(modifyDto);
        }

        handleUpdateDto(modifyDto);

        return modelBiz.update(modifyDto);
    }

    /**
     *  获取款式
     *
     * @param modifyDto 修改dto
     * @return {@link Model }
     */
    private Model getModel(ModelModifyDto modifyDto) {
        Integer reproduceTimes = modifyDto.getReproduceTimes();
        LambdaQueryWrapper<Model> queryWrapper = new LambdaQueryWrapper<>(Model.class)
                .eq(Model::getQuarterDictionaryDetailCode, modifyDto.getQuarterDictionaryDetailCode())
                .eq(Model::getStageDictionaryDetailCode, modifyDto.getStageDictionaryDetailCode())
                .eq(Model::getModelCode, modifyDto.getModelCode());
        if (reproduceTimes == null) {
            queryWrapper.isNull(Model::getReproduceTimes);
        } else {
            queryWrapper.eq(Model::getReproduceTimes, reproduceTimes);
        }

        return modelBiz.getOne(queryWrapper, false);
    }


    @Override
    public ModelViewDto queryById(String modelId) {

        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            return null;
        }
        ModelViewDto modelViewDto = ModelMapper.INSTANCE.entity2ViewDto(model);
        //款式id赋值防止用错
        modelViewDto.setModelId(model.getId());
        //处理查询详情数据
        handleViewDto(modelViewDto);

        //色组信息
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = modelColourGroupService.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            //使用oldArticleNo 字段分组，取第一条货号数据 （对货号去重，防止查询套装标识的货号重复）
            modelColourGroupViewDtoList = Optional.of(modelColourGroupViewDtoList)
                    .orElse(Collections.emptyList())
                    .stream()
                    .collect(Collectors.groupingBy(dto -> Optional.ofNullable(dto.getOldArticleNo()).orElse(""), Collectors.toList()))
                    .values()
                    .stream()
                    .map(modelColourGroupViewDtos -> {
                        //这里的作用是 bom列表查询，前端使用的是 colourArticleNo，这里需要赋值，否则前端无法查询到数据
                        ModelColourGroupViewDto modelColourGroupViewDto = modelColourGroupViewDtos.get(0);
                        modelColourGroupViewDto.setColourArticleNo(modelColourGroupViewDto.getOldArticleNo());
                        return modelColourGroupViewDto;
                    }).sorted(Comparator.comparing(ModelColourGroupViewDto::getColourArticleNo)).collect(Collectors.toList());

            modelViewDto.setModelColourGroupList(modelColourGroupViewDtoList);
        }

        //款式尺码信息
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(modelId).build());
        if (modelSizeList != null) {
            List<ModelSizeViewDto> modelSizeViewDtoList = ModelSizeMapper.INSTANCE.entityList2ViewDtoList(modelSizeList);
            modelViewDto.setModelSizeList(modelSizeViewDtoList.stream().sorted(Comparator.nullsLast(Comparator.comparing(ModelSizeViewDto::getSort))).toList());
        }

        mixTrendTable(modelViewDto);
        return modelViewDto;
    }


    /**
     * 查询款式模板(部件、工序)
     */
    @Override
    public ModelTemplateDto queryModelTemplate(ModelQueryDto queryDto) {

        ModelTemplateDto templatDto = new ModelTemplateDto();

        String modelId = queryDto.getId();
        String articleNo = queryDto.getArticleNo();

        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().modelId(modelId).colourArticleNo(articleNo).build());
        if (modelColourGroup != null) {
            List<ModelProcessLibViewDto> processLibViewDtos = modelProcessLibService.queryList(ModelProcessLibQueryDto.builder().eqModelId(modelId).eqModelColourGroupId(modelColourGroup.getId()).build());
            templatDto.setModelProcessLibList(processLibViewDtos);
        }

        List<ModelComponentViewDto> modelComponentViewDtos = modelComponentService.queryModelComponentVoList(ModelComponentQueryDto.builder().eqModelId(modelId).build());
        templatDto.setModelComponentList(modelComponentViewDtos);


        return templatDto;
    }

    /**
     * 款式删除
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(id).build());
        if (CollUtil.isNotEmpty(orders)) {
            throw new CheckedException("当前款式下存在订单，无法删除");
        }

        return modelBiz.update(new LambdaUpdateWrapper<Model>()
                .set(Model::getDelFlag, 1)
                .set(Model::getUpdateTime, LocalDateTime.now())
                .set(Model::getUpdateName, LoginHelper.getNickname())
                .set(Model::getUpdater, LoginHelper.getUserId())
                .eq(Model::getId, id));
    }

    /**
     * 导入款式
     */
    @Override
    public RestResult<String> importCsvOrExcel(MultipartFile file) {
        byte[] fileStream;

        try {
            fileStream = file.getBytes();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }


        return RestResult.success("导入成功");
    }

    /**
     * 分页模糊查询款号-仅供下拉使用
     */
    @Override
    public RestResult<List<JSONObject>> queryModelCodePage(ModelQueryDto queryModelDto) {
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        PageInfo<ModelViewDto> pageInfo = modelBiz.queryModelPage(queryModelDto.setNotStageDictionaryDetailCodeList(dictCodeList));
        if (pageInfo == null) {
            return RestResult.fail("查询结果为空");
        }
        List<JSONObject> objectNodeList = pageInfo.getList().stream().map(m -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("key", m.getId());
            jsonObject.put("id", m.getId());
            jsonObject.put("modelCode", m.getModelCode());
            jsonObject.put("modelCodeStage", m.getModelCode() + "(" + m.getStageDictionaryDetailName() + ")");
            return jsonObject;
        }).toList();
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(objectNodeList, page);
    }

    /**
     * 批量更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 09:22:27
     */
    @Override
    public Boolean batchUpdate(ModelModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getModelSamplingTaskIdList())) {
            List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtos = pdmModelSamplingTaskClient.queryList(ModelSamplingTaskQueryDto.builder().idList(modifyDto.getModelSamplingTaskIdList()).build());
            if (CollUtil.isNotEmpty(modelSamplingTaskViewDtos)) {
                List<String> modelIdList = modelSamplingTaskViewDtos.stream().map(ModelSamplingTaskViewDto::getModelId).distinct().toList();
                modifyDto.setIdList(modelIdList);
            }
        }
        if (CollUtil.isNotEmpty(modifyDto.getIdList())) {
            String patternMakerName = null;
            if (StrUtil.isNotBlank(modifyDto.getPatternMaker())) {
                AccountUserViewDto userViewDto = accountUserClient.getUserById(modifyDto.getPatternMaker());
                if (userViewDto != null) {
                    patternMakerName = userViewDto.getName();
                }
            }
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modifyDto.getIdList()).build());
            for (Model model : modelList) {
                model.setPatternMaker(modifyDto.getPatternMaker());
                model.setPatternMakerName(patternMakerName);
            }
            modelBiz.updateBatchById(modelList);
        }
        return Boolean.TRUE;
    }

    /**
     * 同步款式尺码信息
     *
     * @param queryDto 查询dto
     * @return {@link RestResult }
     * @author lifuhao
     * @date 2024/12/07 10:59:45
     */
    @Override
    public void syncModelSize(ModelQueryDto queryDto) {
        Model model = modelBiz.queryById(queryDto.getId());
        ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
        queryEscm.setStage(model.getStageDictionaryDetailName());
        queryEscm.setSeason(model.getQuarterDictionaryDetailName());
        queryEscm.setStyleNo(model.getModelCode());
        List<ThirdEScmBomDto> escmBomList = thirdEScmClient.getBomByStyleNo(queryEscm);
        this.syncModelSize(model, escmBomList);
    }

    /**
     * 同步尺码数据
     *
     * @param model       模型
     * @param escmBomList escm bom列表
     */
    @Override
    public void syncModelSize(Model model, List<ThirdEScmBomDto> escmBomList) {
        ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
        queryEscm.setStage(model.getStageDictionaryDetailName());
        queryEscm.setSeason(model.getQuarterDictionaryDetailName());
        queryEscm.setStyleNo(model.getModelCode());
        List<ThirdEScmSizeDto> escmBomSizeList;
        try {
            escmBomSizeList = thirdEScmClient.getSizeInfo(queryEscm);
        } catch (Exception e) {
            escmBomSizeList = new ArrayList<>();
        }
        if (escmBomList == null || escmBomList.isEmpty()) {
            throw new CheckedException("同步失败,bom数据查询为空");
        }
        ThirdEScmBomDto escmBom = escmBomList.get(0);

        // 有尺码数据则处理尺码数据 无则跳过
        List<ModelSizeAddDto> modelSizeList = syncHandleGetModelSizeAddDtos(model, escmBomSizeList, escmBom);
        ModelAddDto modelAddDto = new ModelAddDto();
        BeanUtil.copyProperties(model, modelAddDto);
        List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();
        modelSizeGroupAndDetailList(escmBomSizeList, modelAddDto, sizeGroupList, modelSizeGroupDetailList);
        //同步新增尺码
        syncSizeBatchAddSize(model, modelSizeList, sizeGroupList, modelSizeGroupDetailList);
    }


    /**
     * (同安)大货阶段获取审核状态")
     * @param queryDto
     */
    @Override
    public void taCraftReviewSync(ModelSyncVo queryDto) {

        //极端
        DataDictionaryDetailViewDto stage = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                        .dictCode(queryDto.getStageDictionaryDetailCode())
                        .build());
        if (ObjectUtil.isEmpty(stage)) {
            throw new CheckedException("阶段信息错误");
        }
        //季度
        DataDictionaryDetailViewDto quarter = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.QUARTER.getCode())
                        .dictCode(queryDto.getQuarterDictionaryDetailCode())
                        .build());
        if (ObjectUtil.isEmpty(quarter)) {
            throw new CheckedException("季度信息错误");
        }
        //品牌信息
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(queryDto.getBrandId());
        //查询条件设置
        ThirdEScmCraftReviewQueryDto queryEscm = new ThirdEScmCraftReviewQueryDto();
        queryEscm.setStage(stage.getDictName());
        queryEscm.setSeason(quarter.getDictName());
        queryEscm.setStyleNo(queryDto.getModelCode());
        queryEscm.setBrand(dataBrandViewDto.getBrandName());
        List<ThirdEScmCraftReviewDto> craftReviewList;
        try {
            craftReviewList = thirdEScmClient.getCraftReview(queryEscm);
        } catch (Exception e) {
            craftReviewList = new ArrayList<>();
        }
        if (craftReviewList == null || craftReviewList.isEmpty()) {
            throw new CheckedException("同步失败,大货审核状态数据查询为空");
        }
        //查询款式
        List<String> modelIdList = new ArrayList<>();
        for (ThirdEScmCraftReviewDto thirdEScmCraftReviewDto : craftReviewList) {
            //校验重复
            Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                    .eqBrandId(queryDto.getBrandId())
                    .eqModelCode(thirdEScmCraftReviewDto.getStyleNo())
                    .build());
            //更新工艺审核状态
            if (model != null && thirdEScmCraftReviewDto.getProcessOrderReviewStatus()){
                modelBiz.updateById( Model.builder().id(model.getId()).processOrderReviewStatus(Boolean.TRUE).build());
                modelIdList.add(model.getId());
            }
        }

    }



    private List<ModelSizeAddDto> syncHandleGetModelSizeAddDtos(Model model, List<ThirdEScmSizeDto> escmBomSizeList, ThirdEScmBomDto escmBom) {
        List<ModelSizeAddDto> modelSizeList = new ArrayList<>();
        if (CollUtil.isEmpty(escmBomSizeList)) {
            handleSize(model, modelSizeList);
        } else {
            //转换尺码
            ThirdEScmSizeDto eScmSizeDto = escmBomSizeList.stream().filter(e -> CollUtil.isNotEmpty(e.getSizeDlStyleNo())).findFirst().orElse(null);
            if (eScmSizeDto != null) {
                modelSizeList = handleSyncSize(eScmSizeDto, escmBom, model.getId());
            }

        }
        return modelSizeList;
    }

    private void syncSizeBatchAddSize(Model model, List<ModelSizeAddDto> modelSizeList, List<ModelSizeGroupAddDto> sizeGroupList, List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList) {
        // 先删除原有尺码数据
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(model.getId()).build());
        if (CollUtil.isNotEmpty(modelSizes)) {
            modelSizeBiz.batchDelete(modelSizes.stream().map(ModelSize::getId).toList());
        }
        List<ModelSizeGroupViewDto> modelSizeGroupViewDtos = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isNotEmpty(modelSizeGroupViewDtos)) {
            pdmModelSizeGroupClient.batchDelete(modelSizeGroupViewDtos.stream().map(ModelSizeGroupViewDto::getId).toList());
        }
        List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewDtos = pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isNotEmpty(modelSizeGroupDetailViewDtos)) {
            pdmModelSizeGroupDetailClient.batchDelete(modelSizeGroupDetailViewDtos.stream().map(ModelSizeGroupDetailViewDto::getId).toList());
        }

        //尺码入库
        if (!modelSizeList.isEmpty()) {
            modelSizeBiz.batchAdd(modelSizeList);
        }
        // 尺寸信息入库
        if (CollUtil.isNotEmpty(sizeGroupList)) {
            pdmModelSizeGroupClient.batchAdd(sizeGroupList);
        }
        // 尺寸详情数据入库
        if (CollUtil.isNotEmpty(modelSizeGroupDetailList)) {
            pdmModelSizeGroupDetailClient.batchAdd(modelSizeGroupDetailList);
        }
    }

    private void handleSize(Model model, List<ModelSizeAddDto> modelSizeList) {
        DataBrandViewDto brandViewDto = dataBrandClient.queryById(model.getBrandId());
        if (brandViewDto != null && StrUtil.isNotBlank(brandViewDto.getSizeTypeCode())) {
            List<DataSizeViewDto> sizeList = dataSizeClient.querySizeList(DataSizeQueryDto.builder().sizeType(brandViewDto.getSizeTypeCode()).build());
            if (CollUtil.isNotEmpty(sizeList)) {
                List<DataSizeViewDto> specialSizeList = sizeList.stream().filter(i -> BooleanEnum.YES.getIntCode().equals(i.getSpecialFlag())).toList();
                if (CollUtil.isNotEmpty(specialSizeList)) {
                    for (int i = 0; i < specialSizeList.size(); i++) {
                        ModelSizeAddDto tmpAdd = new ModelSizeAddDto();
                        tmpAdd.setModelId(model.getId());
                        tmpAdd.setSizeDictionaryDetailCode(brandViewDto.getSizeTypeCode());
                        tmpAdd.setSizeDictionaryDetailName(brandViewDto.getSizeTypeName());
                        tmpAdd.setDataSizeId(specialSizeList.get(i).getId());
                        tmpAdd.setDataSizeName(specialSizeList.get(i).getName());
                        tmpAdd.setSort(i + 1);
                        modelSizeList.add(tmpAdd);
                    }
                }
                if (CollUtil.isNotEmpty(modelSizeList)) {
                    //先删后插
                    modelSizeBiz.remove(new LambdaQueryWrapper<ModelSize>().eq(ModelSize::getModelId, model.getId()));
                    modelSizeBiz.batchAdd(modelSizeList);
                }
            }
        }
    }


    /**
     * 查询模型代码列表不同
     *
     * @param queryModelVo 查询模型vo
     * @return {@link List }<{@link ModelViewDto }>
     * @author lifuhao
     * @date 2025/01/15 09:55:30
     */
    @Override
    public List<ModelGetVo> queryModelCodeListDistinct(ModelQueryVo queryModelVo) {

        List<String> dictCodeList = getDictCodeList();
        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
        queryModelDto.setNotStageDictionaryDetailCodeList(dictCodeList);
        List<Model> models = modelBiz.queryList(queryModelDto);
        if (CollUtil.isEmpty(models)) {
            return null;
        }
        List<ModelGetVo> modelGetVoList = ModelMapper.INSTANCE.entityList2VoList(models);

        // 款号去重

        return modelGetVoList.stream()
                .collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ModelGetVo::getModelCode))), ArrayList::new));
    }

    private List<String> getDictCodeList() {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        return dictCodeList;
    }


    /**
     * 分页查询款式数据
     *
     * @param queryModelDto 查询dto
     * @return 分页集合
     */
    @Override
    public PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto) {

        if (CollUtil.isNotEmpty(queryModelDto.getSelectListTime()) && queryModelDto.getSelectListTime().size() == 2) {
            LocalDate startSelectListTime = queryModelDto.getSelectListTime().get(0);
            LocalDate endSelectListTime = queryModelDto.getSelectListTime().get(1);

            queryModelDto.setStartListTime(startSelectListTime);
            queryModelDto.setEndListTime(endSelectListTime);
        }

        PageInfo<ModelViewDto> pageInfo = modelBiz.queryModelPage(queryModelDto);
        if (pageInfo == null) {
            return null;
        }

        //处理款式色域数据
        initListResult(pageInfo.getList(), true, true, queryModelDto);

        return pageInfo;
    }

    /**
     * 按条件查询货号款式
     *
     * @param queryModelDto 查询dto
     * @return 货号对应款式列表
     */
    @Override
    public PageInfo<ModelViewDto> queryArticleNoPage(ModelQueryDto queryModelDto) {

        //1、分页查询色域货号
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().build();
        colourGroupQueryDto.setIndex(queryModelDto.getIndex());
        colourGroupQueryDto.setSize(queryModelDto.getSize());

        if (queryModelDto.getSelectType() != null && queryModelDto.getSelectType()) {
            //只查询当前的款式
            colourGroupQueryDto.setModelId(queryModelDto.getModelId());
            colourGroupQueryDto.setExcludeColourArticleNo(queryModelDto.getArticleNo());
        } else {
            colourGroupQueryDto.setExcludeModelId(queryModelDto.getModelId());
            //查询其他的款式
            queryModelDto.setModelId(null);
            //创建时间起+创建时间止
            if (CollUtil.isNotEmpty(queryModelDto.getSelectCreateTime()) && queryModelDto.getSelectCreateTime().size() == 2) {
                String timeStart = queryModelDto.getSelectCreateTime().get(0) + " 00:00:00";
                LocalDateTime startCreateTime = LocalDateTime.parse(timeStart, DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));

                queryModelDto.setStartCreateTime(startCreateTime);

                String timeStartEnd = queryModelDto.getSelectCreateTime().get(1) + " 23:59:59";
                LocalDateTime endCreateTime = LocalDateTime.parse(timeStartEnd, DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));
                queryModelDto.setEndCreateTime(endCreateTime);

            }
            List<Model> models = modelBiz.queryList(queryModelDto);
            if (CollUtil.isNotEmpty(models)) {
                List<String> modelIdList = models.stream().map(Model::getId).toList();
                colourGroupQueryDto.setModelIdList(modelIdList);
            }
        }


        PageInfo<ModelColourGroupViewDto> pageInfo = modelColourGroupBiz.queryModelColourGroupPage(colourGroupQueryDto);

        if (pageInfo == null) {
            return null;
        }
        List<ModelColourGroupViewDto> infoList = pageInfo.getList();
        List<String> modelIdList = infoList.stream().map(ModelColourGroupViewDto::getModelId).distinct().toList();

        //2、查询对应款式
        queryModelDto.setIdList(modelIdList);
        List<Model> modelList = modelBiz.queryList(queryModelDto);
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        List<ModelViewDto> modelViewDtoList = ModelMapper.INSTANCE.entityList2ViewDtoList(modelList);
        initListResult(modelViewDtoList, false, true, queryModelDto);

        //3、对应款式信息拆分开来
        Map<String, ModelViewDto> modelIdMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        List<ModelViewDto> modelViewDtoArrayList = new ArrayList<>();
        for (ModelColourGroupViewDto modelColourGroupViewDto : infoList) {
            ModelViewDto modelViewDto = modelIdMap.get(modelColourGroupViewDto.getModelId());
            if (modelViewDto != null) {
                ModelViewDto viewDto = ModelViewDto.builder().build();
                BeanUtil.copyProperties(modelViewDto, viewDto);

                viewDto.setArticleNo(modelColourGroupViewDto.getColourArticleNo());
                viewDto.setColourDetails(modelColourGroupViewDto.getColourDetails());

                viewDto.setModelId(modelViewDto.getId());
                viewDto.setId(modelViewDto.getId());
                viewDto.setColourGroupId(modelColourGroupViewDto.getId());

                modelViewDtoArrayList.add(viewDto);
            }
        }

        //4、返回数据
        PageInfo<ModelViewDto> viewDtoPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(pageInfo, viewDtoPageInfo);
        viewDtoPageInfo.setList(modelViewDtoArrayList);
        return viewDtoPageInfo;
    }

    /**
     * 列表查询款式    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @Override
    public List<ModelViewDto> queryModelList(ModelQueryDto queryDto) {
        List<ModelViewDto> modelViewDtoList = this.queryModelSimpleList(queryDto);
        initListResult(modelViewDtoList, true, true, queryDto);
        return modelViewDtoList;
    }

    /**
     * 查询款式列表(无组合数据)
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @Override
    public List<ModelViewDto> queryModelSimpleList(ModelQueryDto queryDto) {
        List<Model> models = modelBiz.queryList(queryDto);
        if (CollUtil.isEmpty(models)) {
            return null;
        }
        List<ModelViewDto> modelViewDtos = ModelMapper.INSTANCE.entityList2ViewDtoList(models);
        for (ModelViewDto modelViewDto : modelViewDtos) {
            // 阶段如果包含换行符 则去掉
            String stage = "";
            if (StrUtil.isNotBlank(modelViewDto.getStageDictionaryDetailName())) {
                stage = modelViewDto.getStageDictionaryDetailName().replaceAll("\n", "");
            }
            modelViewDto.setModelCodeStage(modelViewDto.getModelCode() + "(" + stage + ")");
        }
        return modelViewDtos;
    }


    /**
     * 批量导入款式
     *
     * @param file 文件
     */
    @Override
    public RestResult<String> importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiModel> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiModel.class, params);
        } catch (Exception e) {
            log.error("款式导入失败：" + e.getMessage());
            return RestResult.fail("导入Excel出错");
        }
        importList.remove(0);
//        saveImportData(importList);
        return RestResult.success("导入成功");
    }


    /**
     * 获取数据字典值
     *
     * @param dictionaryCode 数据字典code
     * @param dictCode       数据字典明细code
     * @return {@link DataDictionaryDetailViewDto }
     */
    private DataDictionaryDetailViewDto getDictionaryDetail(String dictionaryCode, String dictCode) {
        return dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto
                .builder()
                .dictionaryCode(dictionaryCode)
                .dictCode(dictCode)
                .build());
    }

    /**
     * 获取业务板块
     *
     * @param businessPieceId 身份
     * @return {@link DataBusinessPieceViewDto }
     */
    private DataBusinessPieceViewDto getBusinessPiece(String businessPieceId) {
        return dataBusinessPieceClient.queryById(businessPieceId);
    }


    /**
     * 同步款式
     *
     * @param queryDto
     * @param generalType (新增款式类型  true:大货款式 | false:样衣款式)
     * @return
     */
    @Override
//    @Transactional(rollbackFor = Exception.class)
    public RestResult<String> sync(ModelSyncVo queryDto, Boolean generalType) {
        if (StrUtil.isNotBlank(queryDto.getLikeModelCode())) {
            queryDto.setModelCode(queryDto.getLikeModelCode());
        }
        //品牌信息(等三方接口支持)

        //批量同步
        if (StringUtils.isBlank(queryDto.getModelCode())) {
            return batchSync(queryDto, generalType);
        }


        DataDictionaryDetailViewDto stage = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                        .dictCode(queryDto.getStageDictionaryDetailCode())
                        .build());
        if (ObjectUtil.isEmpty(stage)) {
            throw new CheckedException("阶段信息错误");
        }

        DataDictionaryDetailViewDto quarter = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.QUARTER.getCode())
                        .dictCode(queryDto.getQuarterDictionaryDetailCode())
                        .build());
        if (ObjectUtil.isEmpty(quarter)) {
            throw new CheckedException("季度信息错误");
        }

        //获取escm款式bom列表
        ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
        List<ThirdEScmBomDto> escmBomList = getThirdEScmBomDtos(queryDto, generalType, queryEscm, stage, quarter);


        ThirdEScmBomDto escmBom = escmBomList.get(0);

        //校验重复
        Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                .eqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                .eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                .eqModelCode(queryDto.getModelCode())
                .build());
        //同步款式信息(老逻辑处理)
        if (ObjectUtil.isNotEmpty(model)) {

            List<InstructForm> instructForms = instructFormBiz.queryList(InstructFormQueryDto.builder().styleId(model.getId()).build());
            if (CollUtil.isNotEmpty(instructForms) || Boolean.TRUE.equals(model.getLockeFlag())) {
                log.info("同步款式信息,款式已存在工作指令单或锁定标志为true，跳过不更新 款号：{}", escmBom.getStyleNo());
                return RestResult.success("当前款式:" + model.getModelCode() + "已存在工作指令单或锁定标志为true，跳过不更新");
            }
            // 同步Bom数据
            deleteAndAddBom(model, escmBom, generalType);
            //同步尺码数据
            syncModelSizeForUpdate(model, queryEscm, escmBom);
            // 更新对应的更新时间更新人
            modelBiz.update(ModelModifyDto.builder().id(model.getId()).build());
            //更新研发管理的数据
            if (generalType != null && !generalType) {
                //更新开发订单的货号(bom)
                ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskModifyDto.builder()
                        .modelIdList(List.of(model.getId()))
                        .build();
                pdmModelSamplingTaskClient.modelUpdateSyncTaskBatch(taskModifyDto);
            }

            return RestResult.success("当前款式:" + model.getModelCode() + "Bom更新成功");
        }


        //转换model
        ModelAddDto modelAddDto = handleSyncModelAddDtoByEscm(escmBom, quarter, stage, generalType);

        //escm同步处理款新增逻辑
        escmSyncModelAddHandLogic(queryEscm, escmBom, modelAddDto);


        //兼容开发订单优化
        if (generalType != null && generalType && TenantEnum.TONGAN.getCode().equals(LoginHelper.getTenantId())) {
            // 产品数据的款式信息不得展现销样、二选、一选、头版、首样阶段的数据。工序分析也不能同时生成对应的记录。
            createAnalysisJob(modelAddDto);
        } else if (generalType != null && TenantEnum.TONGAN.getCode().equals(LoginHelper.getTenantId())) {
            //多判断一下，防止后面有其他逻辑
            //新增打样任务

            //新增开发订单
            ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder()
                    .modelId(modelAddDto.getId())
                    .syncStatus(Boolean.TRUE)
                    .build();
            pdmModelSamplingTaskClient.modelAddSyncTaskBatchAdd(taskAddDto);
        }

        // 产品数据的款式信息不得展现销样、二选、一选、头版、首样阶段的数据。工序分析也不能同时生成对应的记录。
//        createAnalysisJob(modelAddDto);

        return RestResult.success("同步成功");
    }

    /**
     * escm同步处理款新增逻辑
     * @param queryEscm
     * @param escmBom
     * @param modelAddDto
     */
    private void escmSyncModelAddHandLogic(ThirdEScmQueryStyleDto queryEscm, ThirdEScmBomDto escmBom, ModelAddDto modelAddDto) {
        //获取款式BomSize信息
        List<ThirdEScmSizeDto> escmBomSizeList = getThirdEScmSizeDtos(queryEscm, "获取BomSize信息：{}");
        // 有尺码数据则处理尺码数据 无则跳过
        List<ModelSizeAddDto> modelSizeList = new ArrayList<>();
        List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();
        if (escmBomSizeList != null && !escmBomSizeList.isEmpty()) {
            ThirdEScmSizeDto eScmSizeDto = escmBomSizeList.stream().filter(e -> CollUtil.isNotEmpty(e.getSizeDlStyleNo())).findFirst().orElse(null);
            if (eScmSizeDto != null) {
                //转换尺码
                modelSizeList = handleSyncSize(eScmSizeDto, escmBom, modelAddDto.getId());
            }

            // 转换尺寸数据和详情数据
            modelSizeGroupAndDetailList(escmBomSizeList, modelAddDto, sizeGroupList, modelSizeGroupDetailList);
        }

        //颜色
        List<ModelColourGroupAddDto> modelColourGroupList = new ArrayList<>();
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.COLOUR_GROUP.getCode()).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        for (ThirdEScmBomColorDto colorArray : escmBom.getColorArrays()) {
            ModelColourGroupAddDto build = getModelColourGroupAddDto(dataDictionaryDetailViewDtoList, colorArray, escmBom, modelAddDto.getId());
            modelColourGroupList.add(build);
        }
        modelAddDto.setModelColourList(modelColourGroupList);
        //bom材料
        List<ModelBomAddDto> modelBomList = new ArrayList<>();
        List<ModelBomItemAddDto> modelBomItemList = new ArrayList<>();
        String errMessage = handleSyncBomAddDtoByEscm(escmBom, modelAddDto, modelBomList, modelBomItemList);
        if (StringUtils.isNotBlank(errMessage)) {
            throw new CheckedException(errMessage);
        }

        //印绣花数据
        List<ModelPrintEmbroideryAddDto> embroideryAddDtoList = getPrintEmbroideryAddDtos(escmBom, modelAddDto);

//        //尺码明细数据
//        List<ModelDetailSizeAddDto> detailSizeAddDtos = getModelDetailSizeAddDtos(generalType, modelAddDto, modelColourGroupList);

        //款式入库
        modelBiz.add(modelAddDto);
        //颜色入库
        if (CollUtil.isNotEmpty(modelColourGroupList)) {
            modelColourGroupBiz.batchAdd(modelColourGroupList);
        }
        //尺码入库
        if (CollUtil.isNotEmpty(modelSizeList)) {
            modelSizeBiz.batchAdd(modelSizeList);
        }
        // 尺寸信息入库
        if (CollUtil.isNotEmpty(sizeGroupList)) {
            pdmModelSizeGroupClient.batchAdd(sizeGroupList);
        }
        // 尺寸详情数据入库
        if (CollUtil.isNotEmpty(modelSizeGroupDetailList)) {
            pdmModelSizeGroupDetailClient.batchAdd(modelSizeGroupDetailList);
        }

        //印绣花数据
        if (CollUtil.isNotEmpty(embroideryAddDtoList)) {
            List<ModelPrintEmbroideryAddDto> finalEmbroideryAddDtoList = embroideryAddDtoList.stream()
                    .filter(e -> !IGNORE_PRINT_EMBROIDERY_NO.equals(e.getPrintEmbroideryNo()))
                    .toList();
            if (CollectionUtil.isNotEmpty(finalEmbroideryAddDtoList)) {
                pdmModelPrintEmbroideryClient.batchAdd(finalEmbroideryAddDtoList);
            }
        }

        //bom入库
        modelBomBiz.batchAdd(modelBomList);
        modelBomItemBiz.batchAdd(modelBomItemList);
    }

    /**
     * escm获取尺码
     * @param queryEscm
     * @param s
     * @return
     */
    private List<ThirdEScmSizeDto> getThirdEScmSizeDtos(ThirdEScmQueryStyleDto queryEscm, String s) {
        List<ThirdEScmSizeDto> escmBomSizeList = new ArrayList<>();
        try {
            escmBomSizeList = thirdEScmClient.getSizeInfo(queryEscm);
        } catch (Exception e) {
            escmBomSizeList = new ArrayList<>();
        }

        log.info(s, JSONUtil.toJsonStr(escmBomSizeList));
        return escmBomSizeList;
    }

    /**
     * 获取escm款式bom列表
     * @param queryDto
     * @param generalType
     * @param queryEscm
     * @param stage
     * @param quarter
     * @return
     */
    private List<ThirdEScmBomDto> getThirdEScmBomDtos(ModelSyncVo queryDto, Boolean generalType, ThirdEScmQueryStyleDto queryEscm, DataDictionaryDetailViewDto stage, DataDictionaryDetailViewDto quarter) {
        //查询条件设置
        queryEscm.setStage(stage.getDictName());
        queryEscm.setSeason(quarter.getDictName());
        queryEscm.setStyleNo(queryDto.getModelCode());
        queryEscm.setProductLine(queryDto.getProductLine());


        List<ThirdEScmBomDto> escmBomList = thirdEScmClient.getBomByStyleNo(queryEscm);
        if (escmBomList == null || escmBomList.isEmpty()) {
            throw new CheckedException("获取ESCM Bom信息为空，请检查同步条件是否正确");
        }

        log.info("获取Bom信息：{}", JSONUtil.toJsonStr(escmBomList));

        // 提前检查是否需要过滤
        boolean needFilter = StrUtil.isNotBlank(queryDto.getBusinessPieceId())
                || StrUtil.isNotBlank(queryDto.getKnitWovenDictionaryDetailCode())
                || StrUtil.isNotBlank(queryDto.getBrandId());

        // 如果需要过滤且满足特定条件才执行
        if (needFilter && generalType != null && !generalType && TenantEnum.TONGAN.getCode().equals(LoginHelper.getTenantId())) {
            escmBomList = getThirdEScmBomDtoList(queryDto, escmBomList);
            if (CollUtil.isEmpty(escmBomList)) {
                throw new CheckedException("获取ESCM信息为空，请检查同步条件是否正确");
            }
        }
        return escmBomList;
    }

    private List<ModelDetailSizeAddDto> getModelDetailSizeAddDtos(Boolean generalType, ModelAddDto modelAddDto, List<ModelColourGroupAddDto> modelColourGroupList) {
        List<ModelDetailSizeAddDto> detailSizeAddDtos = new ArrayList<>();
        if (generalType != null && !generalType) {
            //新增打样管理
            ThirdEScmQueryDetailSizeDto queryOrderDto = ThirdEScmQueryDetailSizeDto.builder()
                    .Brand(modelAddDto.getBrandName())
                    .Stage(modelAddDto.getStageDictionaryDetailName())
                    .Season(modelAddDto.getQuarterDictionaryDetailName())
                    .StyleNo(modelAddDto.getModelCode())
                    .build();
            List<ThirdEScmModelDetailSizeDto> modelDetailSizeList = thirdEScmClient.getModelDetailSize(queryOrderDto);
            if (CollUtil.isNotEmpty(modelDetailSizeList)) {

                Map<String, String> articleNoIdMap = modelColourGroupList.stream().collect(Collectors.toMap(ModelColourGroupAddDto::getColourArticleNo, ModelColourGroupAddDto::getId, (k1, k2) -> k2));
                //遍历请求的数据
                modelDetailSizeList.forEach(modelDetailSize -> {

                    ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto
                            .builder()
                            .modelId(modelAddDto.getId())
                            .modelCode(modelAddDto.getModelCode())
                            .colorGroupId(articleNoIdMap.get(modelDetailSize.getArticleNo()))
                            .articleNo(modelDetailSize.getArticleNo())
                            .colorName(modelDetailSize.getColorName())
                            .measure(modelDetailSize.getMeasure())
                            .build();
                    com.alibaba.fastjson2.JSONObject parseObject = JSON.parseObject(JSON.toJSONString(modelDetailSize));
                    //遍历对应字段
                    parseObject.forEach((key, value) -> {
                        String measureType = PdmModelDetailSizeType.getCodeByField(key);
                        //如果对应的key是 尺码类型的数据，校验数据插入尺码数据(不是空或者大于0)
                        if (measureType != null && value != null && StrUtil.isNotBlank(value.toString()) && Integer.parseInt(value.toString()) > 0) {
//                        if (PdmModelDetailSizeType.getNameByCode(key) != null) {
                            ModelDetailSizeAddDto sizeAddDto = BeanUtil.copyProperties(detailSizeAddDto, ModelDetailSizeAddDto.class);
                            sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                            sizeAddDto.setMeasureType(measureType);
                            sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                            detailSizeAddDtos.add(sizeAddDto);
                        }
                    });
                });
            }
        }
        return detailSizeAddDtos;
    }

    /**
     * 获取印绣花数据
     *
     * @param modelAddDto
     * @param escmBom
     */
    private static List<ModelPrintEmbroideryAddDto> getPrintEmbroideryAddDtos(ThirdEScmBomDto escmBom, ModelAddDto modelAddDto) {
        List<ModelPrintEmbroideryAddDto> embroideryAddDtoList = new ArrayList<>();
        List<ThirdEScmBomYxhDto> yxhInfoList = escmBom.getYxhInfo();
        if (CollUtil.isNotEmpty(yxhInfoList)) {
            yxhInfoList.forEach(yxhDto -> {
                ModelPrintEmbroideryAddDto tmpAdd = ModelPrintEmbroideryAddDto.builder().build();
                embroideryAddDtoList.add(tmpAdd);

                tmpAdd.setModelId(modelAddDto.getId());
                tmpAdd.setModelCode(modelAddDto.getModelCode());
                tmpAdd.setPrintEmbroideryType(yxhDto.getIndEmbType());
                tmpAdd.setPrintEmbroideryNo(yxhDto.getIndEmbNo());
                tmpAdd.setPrintEmbroiderySpecification(yxhDto.getTecRequirement());
                tmpAdd.setPrintEmbroiderySize(yxhDto.getSize());
                tmpAdd.setUsePart(yxhDto.getAppPart());
                tmpAdd.setEmbroideryProperties(yxhDto.getIndEmbPro());
                tmpAdd.setUnit(yxhDto.getIndEmbUnit());
                if (StrUtil.isNotBlank(yxhDto.getIndEmbNum())) {
                    tmpAdd.setNumber(Integer.valueOf(yxhDto.getIndEmbNum()));
                }
                tmpAdd.setCustomerName(yxhDto.getSupplierYH());
                if (StrUtil.isNotBlank(yxhDto.getHighestTemp())) {
                    tmpAdd.setTemperature(new BigDecimal(yxhDto.getHighestTemp()));
                }
                tmpAdd.setPartCode(yxhDto.getPartCode());
            });
        }
        return embroideryAddDtoList;
    }

    @Override
    public String syncByZZMes(ThirdZZMesQueryOrderParam queryDto) {
        if (StringUtils.isNotBlank(queryDto.getStageDictionaryDetailCode()) && StringUtils.isBlank(queryDto.getStageDictionaryDetailName())) {
            DataDictionaryDetailViewDto data = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto
                    .builder()
                    .dictCode(queryDto.getStageDictionaryDetailCode())
                    .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).build());
            if (ObjectUtil.isNull(data)) {
                throw new CheckedException("阶段数据字典信息错误");
            }
            queryDto.setStageDictionaryDetailName(data.getDictName());
        }
        List<ThirdZZMesDevBomDto> zzMesDevBomDtoList = thirdZZMesClient.getBom(queryDto);

        if (CollUtil.isEmpty(zzMesDevBomDtoList)) {
            return "没有获取到赞助数据";
        }
        String tenantId = TenantEnum.TONGAN.getCode();
        List<DataDictionaryDetailViewDto> dictDetailList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto
                .builder()
                .tenantId(tenantId)
                .dictionaryCodeList(CollUtil.toList(
                        SelectDataSource.DEVELOPMENT_PHASE.getCode(),
                        SelectDataSource.COLOUR_GROUP.getCode(),
                        SelectDataSource.GENDER.getCode(),
                        SelectDataSource.SIZE_TYPE.getCode(),
                        SelectDataSource.QUARTER.getCode())).build());
        // 获取裁剪指令单map
        Map<String, List<InstructForm>> instructFromMap = getInstructFromMap(zzMesDevBomDtoList.stream()
                .map(ThirdZZMesDevBomDto::getStyleNo));

        StringBuilder errMessage = new StringBuilder();
        errMessage.append("同步款式信息条数有：").append(zzMesDevBomDtoList.size()).append("条\n");
        int skipCount = 0;
        for (ThirdZZMesDevBomDto mesDevBomDto : zzMesDevBomDtoList) {
            try {
                Boolean isSuccess = handleZZMesData(tenantId, mesDevBomDto, dictDetailList, errMessage, instructFromMap);
                if (!isSuccess) {
                    skipCount++;
                }
            } catch (Exception e) {
                if (e instanceof CheckedException) {
                    errMessage.append("款式数据转换失败：").append(e.getMessage()).append("\n");
                } else {
                    log.error("款式数据转换异常:{}", e.getMessage());
                    errMessage.append("款式数据转换异常:").append(e.getMessage()).append("\n");
                }
                skipCount++;
            }
        }
        if (skipCount > 0) {
            errMessage.append("跳过款式同步：").append(skipCount).append("\n");
        }
        return errMessage.toString();
    }


    /**
     * @param mesDevBomDto
     * @param dictDetailList
     * @param errMessage
     * @param instructFromMap
     * @return 成功返回true, 失败返回false
     */
    private Boolean handleZZMesData(String tenantId, ThirdZZMesDevBomDto mesDevBomDto, List<DataDictionaryDetailViewDto> dictDetailList, StringBuilder errMessage, Map<String, List<InstructForm>> instructFromMap) {
        //季度
        DataDictionaryDetailViewDto quarter = DataDictionaryDetailClient.useDictMapByNameGetData(dictDetailList,
                SelectDataSource.QUARTER.getCode(), mesDevBomDto.getQuarter());
        if (ObjectUtil.isEmpty(quarter)) {
            errMessage.append(mesDevBomDto.getStyleNo()).append(":季度匹配失败:").append(mesDevBomDto.getQuarter()).append("\n");
            return false;
        }
        //阶段
        DataDictionaryDetailViewDto stage = DataDictionaryDetailClient.useDictMapByNameGetData(dictDetailList,
                SelectDataSource.DEVELOPMENT_PHASE.getCode(), mesDevBomDto.getStageNm());
        if (ObjectUtil.isEmpty(stage)) {
            errMessage.append(mesDevBomDto.getStyleNo()).append(":阶段匹配失败").append(mesDevBomDto.getStageNm()).append("\n");
            return false;
        }
        ModelAddDto modelAddDto;
        //校验重复
        Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                .tenantId(tenantId)
                .eqQuarterDictionaryDetailCode(quarter.getDictCode())
                .eqStageDictionaryDetailCode(stage.getDictCode())
                .eqModelCode(mesDevBomDto.getStyleNo())
                .build());
        // 更新Bom
        if (ObjectUtil.isNotEmpty(model)) {
            // 存在工作指令单，则不更新Bom数据。
            if (instructFromMap.containsKey(model.getId())) {
                return false;
            }
            //保留款式信息，删除bom信息
            // 删除bom
            QueryWrapper<ModelBom> bomQueryWrapper = new QueryWrapper<>();
            bomQueryWrapper.lambda().eq(ModelBom::getModelId, model.getId());
            modelBomBiz.deleteByQueryWrapper(bomQueryWrapper);
            // 删除bom明细
            QueryWrapper<ModelBomItem> bomItemQueryWrapper = new QueryWrapper<>();
            bomItemQueryWrapper.lambda().eq(ModelBomItem::getModelId, model.getId());
            modelBomItemBiz.deleteByQueryWrapper(bomItemQueryWrapper);
            QueryWrapper<ModelColourGroup> colourGroupQueryWrapper = new QueryWrapper<>();
            colourGroupQueryWrapper.lambda().eq(ModelColourGroup::getModelId, model.getId());
            modelColourGroupBiz.deleteByQueryWrapper(colourGroupQueryWrapper);
            // 删除bom尺码
            QueryWrapper<ModelSize> sizeQueryWrapper = new QueryWrapper<>();
            sizeQueryWrapper.lambda().eq(ModelSize::getModelId, model.getId());
            modelSizeBiz.remove(sizeQueryWrapper);

            pdmModelDetailSizeClient.deleteByModelId(model.getId());

            modelAddDto = ModelMapper.INSTANCE.entity2Dto(model);
            errMessage.append(handSyncZZMesBom(mesDevBomDto, modelAddDto, dictDetailList));

            //更新开发订单的货号(bom)
            ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskModifyDto.builder()
                    .modelIdList(List.of(model.getId()))
                    .build();
            pdmModelSamplingTaskClient.modelUpdateSyncTaskBatch(taskModifyDto);
        } else {
            //转换model
            modelAddDto = handleSyncModelAddDtoByZZMes(mesDevBomDto, quarter, stage, dictDetailList);
            errMessage.append(handSyncZZMesBom(mesDevBomDto, modelAddDto, dictDetailList));
            //款式入库
            modelBiz.add(modelAddDto);


            //新增开发订单
            ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder()
                    .modelId(modelAddDto.getId())
                    .syncStatus(Boolean.TRUE)
                    .build();
            pdmModelSamplingTaskClient.modelAddSyncTaskBatchAdd(taskAddDto);
        }
        return true;
    }

    private String handSyncZZMesBom(ThirdZZMesDevBomDto mesDevBomDto, ModelAddDto model, List<DataDictionaryDetailViewDto> dictDetailList) {
        List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();
        List<ModelSizeAddDto> modelSizeList = new ArrayList<>();
        if (mesDevBomDto.getSizeList() != null && !mesDevBomDto.getSizeList().isEmpty()) {
            //转换尺码
            handleSyncZZMesSize(model.getTenantId(), mesDevBomDto, model.getId(), modelSizeList, dictDetailList);
            //todo 涉及到部位尺码    转换尺寸数据和详情数据
            //modelSizeGroupAndDetailList(escmBomSizeList, modelAddDto, sizeGroupList, modelSizeGroupDetailList);
        }
        //颜色
        List<ModelColourGroupAddDto> modelColourGroupList = syncZZMesColorData(dictDetailList, mesDevBomDto, model.getId());
        model.setModelColourList(modelColourGroupList);
        //bom材料
        List<ModelBomAddDto> modelBomList = new ArrayList<>();
        List<ModelBomItemAddDto> modelBomItemList = new ArrayList<>();
        String message = handleSyncBomAddDtoByZZMes(mesDevBomDto, model, modelBomList, modelBomItemList, dictDetailList);
        if (StringUtils.isNotBlank(message)) {
            log.error("{}:同步失败：{}", mesDevBomDto.getStyleNo(), message);
            return mesDevBomDto.getStyleNo() + ":" + message + "\n";
        }
        //工序分析任务先不创建
        createAnalysisJob(model.getId(), model.getStageDictionaryDetailCode());
        //颜色入库
        if (CollUtil.isNotEmpty(modelColourGroupList)) {
            modelColourGroupBiz.batchAdd(modelColourGroupList);
        }
        //尺码入库
        if (!modelSizeList.isEmpty()) {
            modelSizeBiz.batchAdd(modelSizeList);
        }
        //bom入库
        modelBomBiz.batchAdd(modelBomList);
        modelBomItemBiz.batchAdd(modelBomItemList);


        // 尺寸信息入库
        if (CollUtil.isNotEmpty(sizeGroupList)) {
            pdmModelSizeGroupClient.batchAdd(sizeGroupList);
        }
        // 尺寸详情数据入库
        if (CollUtil.isNotEmpty(modelSizeGroupDetailList)) {
            pdmModelSizeGroupDetailClient.batchAdd(modelSizeGroupDetailList);
        }
        if (CollUtil.isNotEmpty(mesDevBomDto.getSampleList())) {
            List<ModelDetailSizeAddDto> modelDetailSizeList = new ArrayList<>();
            for (ThirdZZMesDevBomSampleDetailDto sampleDetailDto : mesDevBomDto.getSampleList()) {
                ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto
                        .builder()
                        .colourArticleNo(sampleDetailDto.getArticleNo())
                        .modelId(model.getId())
                        .build());
                if (ObjectUtil.isNotEmpty(modelColourGroup)) {
                    ModelDetailSizeAddDto modelDetailSize = ModelDetailSizeAddDto.builder()
                            .tenantId(model.getTenantId())
                            .modelId(model.getId())
                            .modelCode(model.getModelCode())
                            .articleNo(sampleDetailDto.getArticleNo())
                            .colorGroupId(modelColourGroup.getId())
                            .colorName(modelColourGroup.getColourDetails())
                            .measure(sampleDetailDto.getSize())
                            .quantity(sampleDetailDto.getQuantity())
                            .measureType(PdmModelDetailSizeType.ROUTINE.getCode())
                            .build();
                    modelDetailSizeList.add(modelDetailSize);
                }
            }
            //戏码表
            if (CollUtil.isNotEmpty(modelDetailSizeList)) {
                // 查询原本的细码表
                List<ModelDetailSizeViewDto> modelDetailSizeViewDtoList = pdmModelDetailSizeClient.queryList(ModelDetailSizeQueryDto
                        .builder().modelId(model.getId()).build());
                if (CollUtil.isNotEmpty(modelDetailSizeViewDtoList)) {
                    List<String> sizeIdList = modelDetailSizeViewDtoList.stream().map(ModelDetailSizeViewDto::getId).toList();
                    pdmModelDetailSizeClient.batchDelete(sizeIdList);
                }

                pdmModelDetailSizeClient.batchAdd(modelDetailSizeList);
            }
        }
        return model.getModelCode() + ":同步成功";
    }

    private List<ModelColourGroupAddDto> syncZZMesColorData(List<DataDictionaryDetailViewDto> dictDetailList, ThirdZZMesDevBomDto mesDevBomDto, String modelId) {
        List<ModelColourGroupAddDto> modelColourGroupList = new ArrayList<>();
        for (ThirdZZMesDevBomColorDto colorArray : mesDevBomDto.getColorList()) {
            String colorName = "色组" + colorArray.getColorSystemNo().replace("-", "");
            DataDictionaryDetailViewDto colourDictionary = DataDictionaryDetailClient.useDictMapByNameGetData(dictDetailList,
                    SelectDataSource.COLOUR_GROUP.getCode(), colorName);
            if (colourDictionary == null) {
                throw new CheckedException("字典获取不到色组信息：" + colorName);
            }

            ModelColourGroupAddDto build = ModelColourGroupAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .colourDictionaryDetailCode(colourDictionary.getDictCode())//色组号
                    .colourDictionaryDetailName(colourDictionary.getDictName())//色组名称
                    .colourDetails(colorArray.getColorNm())//色域信息
                    .colourArticleNo(colorArray.getArticleNo())//货号
                    .oldArticleNo(colorArray.getArticleNo())
                    .modelId(modelId)//款式ID
                    .sort(colourDictionary.getDictSort())
                    .build();
            modelColourGroupList.add(build);
        }
        return modelColourGroupList;
    }

    private void handleSyncZZMesSize(String tenantId, ThirdZZMesDevBomDto mesDevBomDto, String modelId, List<ModelSizeAddDto> modelSizeList, List<DataDictionaryDetailViewDto> dictDetailList) {
        String sizeType = "赞助";
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = DataDictionaryDetailClient.useDictMapByNameGetData(dictDetailList,
                SelectDataSource.SIZE_TYPE.getCode(), sizeType);
        if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
            throw new CheckedException("找不到尺码类型：" + sizeType);
        }
        //尺码
        List<DataSizeViewDto> dataSizeList = dataSizeClient.querySizeList(
                DataSizeQueryDto.builder()
                        .eqSizeType(dataDictionaryDetailViewDto.getDictCode()).build());

        for (int i = 0; i < mesDevBomDto.getSizeList().size(); i++) {
            ThirdZZMesDevBomSizeDto zzSize = mesDevBomDto.getSizeList().get(i);
            DataSizeViewDto size = dataSizeList
                    .stream().filter(s -> s.getName().equals(zzSize.getSize()))
                    .findFirst().orElse(null);
            if (size == null) {
                throw new CheckedException("找不到尺码：" + zzSize.getSize() + ",类型：" + dataDictionaryDetailViewDto.getDictName());
            }
            ModelSizeAddDto build = ModelSizeAddDto.builder()
                    .dataSizeId(size.getId())//尺码
                    .dataSizeName(StringUtils.isBlank(zzSize.getSizeSpec()) ? zzSize.getSize() : zzSize.getSizeSpec())//特体显示特体尺码
                    .sizeDictionaryDetailName(dataDictionaryDetailViewDto.getDictName())//尺码类型
                    .sizeDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode())//尺码类型
                    .sort(i)
                    .modelId(modelId)
                    .build();
            modelSizeList.add(build);
        }
    }

    private static void modelSizeGroupAndDetailList(List<ThirdEScmSizeDto> escmBomSizeList, ModelAddDto modelAddDto, List<ModelSizeGroupAddDto> sizeGroupList, List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList) {
        if (CollUtil.isNotEmpty(escmBomSizeList)) {
            ThirdEScmSizeDto escmBomSize = escmBomSizeList.stream().filter(e -> CollUtil.isNotEmpty(e.getSizeDlStyleNo())).findFirst().orElse(null);
            if (escmBomSize == null) {
                return;
            }
            // 过滤出款式尺寸详情数据
            for (ThirdEScmSizeDlDto thirdEScmSizeDlDto : escmBomSize.getSizeDlStyleNo()) {
                //新增款式尺寸库详情表
                ModelSizeGroupAddDto modelSizeGroup = ModelSizeGroupAddDto.builder().build();
                modelSizeGroup.setSizeGroupId(null);
                modelSizeGroup.setDetailNo(thirdEScmSizeDlDto.getPartSort());
                modelSizeGroup.setPartName(thirdEScmSizeDlDto.getPartCode());
                modelSizeGroup.setMeasurementMethhod(thirdEScmSizeDlDto.getPartName());
                modelSizeGroup.setSpecificationUnit(escmBomSizeList.get(0).getSizeUnit());
                modelSizeGroup.setTolerance(thirdEScmSizeDlDto.getDeviation());
                modelSizeGroup.setId(IdUtil.getSnowflakeNextIdStr());
                modelSizeGroup.setModelId(modelAddDto.getId());
                modelSizeGroup.setModelCode(modelAddDto.getModelCode());
                modelSizeGroup.setSortNum(Integer.valueOf(thirdEScmSizeDlDto.getPartSort()));
                modelSizeGroup.setCountry(thirdEScmSizeDlDto.getCountry());
                sizeGroupList.add(modelSizeGroup);

                if (CollUtil.isNotEmpty(thirdEScmSizeDlDto.getSizeDlValue())) {
                    for (ThirdEScmSizeDlValueDto thirdEScmSizeDlValueDto : thirdEScmSizeDlDto.getSizeDlValue()) {
                        //新增款式尺寸库尺寸详情数据表
                        ModelSizeGroupDetailAddDto modelSizeGroupDetail = ModelSizeGroupDetailAddDto.builder().build();
                        modelSizeGroupDetail.setModelSizeGroupId(modelSizeGroup.getId());
                        modelSizeGroupDetail.setModelId(modelAddDto.getId());
                        modelSizeGroupDetail.setModelCode(modelAddDto.getModelCode());
                        modelSizeGroupDetail.setModelSize(thirdEScmSizeDlValueDto.getSizeCaption());
                        modelSizeGroupDetail.setSizeData(thirdEScmSizeDlValueDto.getSizeValue());
                        modelSizeGroupDetailList.add(modelSizeGroupDetail);
                    }
                }
            }
        }

    }

    /**
     * 同步包信息
     *
     * @param escmBom escm良好
     * @param modelId 款式主键
     */
    private void syncPackageInfo(ThirdEScmBomDto escmBom, String modelId) {
        if (CollUtil.isNotEmpty(escmBom.getPackInfo())) {
            modelPackageInfoBiz.remove(new LambdaQueryWrapper<ModelPackageInfo>()
                    .eq(ModelPackageInfo::getModelId, modelId));
            List<ModelPackageInfoAddDto> batchAddList = new ArrayList<>();
            for (ThirdEScmBomPackDto packDto : escmBom.getPackInfo()) {
                ModelPackageInfoAddDto tmpAdd = new ModelPackageInfoAddDto();
                tmpAdd.setModelId(modelId);
                tmpAdd.setPackageDesign(packDto.getPackListNo());
                tmpAdd.setPackageType(packDto.getPackageType());
                tmpAdd.setPackageNo(packDto.getPackageNo());
                tmpAdd.setPackageName(packDto.getPackageName());
                tmpAdd.setPackageMemo(packDto.getMemoNumDl());
                if (StrUtil.isNotBlank(packDto.getConsumption())) {
                    tmpAdd.setUnitConsumption(new BigDecimal(packDto.getConsumption()));
                }
                tmpAdd.setCustomer(packDto.getSupplier());
                if (StrUtil.isNotBlank(packDto.getPreliminary_quote())) {
                    tmpAdd.setPreliminaryPrice(new BigDecimal(packDto.getPreliminary_quote()));
                }
                batchAddList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(batchAddList)) {
                modelPackageInfoBiz.batchAdd(batchAddList);
            }
        }
    }

    /**
     * 删除和添加bom
     * 先删除原有bom bom明细 色组信息
     *
     * @param model   模型
     * @param escmBom escm良好
     * @author lifuhao
     * @date 2024/12/09 09:36:43
     */
    private void deleteAndAddBom(Model model, ThirdEScmBomDto escmBom, Boolean generalType) {
        // 色组有可能也会删除 修改这些 直接使用删除原有数据 再新增的方式
        //转换model
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.entity2Dto(model);

        //颜色
        List<ModelColourGroupAddDto> modelColourGroupList = new ArrayList<>();
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.COLOUR_GROUP.getCode()).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        for (ThirdEScmBomColorDto colorArray : escmBom.getColorArrays()) {
            ModelColourGroupAddDto build = getModelColourGroupAddDto(dataDictionaryDetailViewDtoList, colorArray, escmBom, modelAddDto.getId());
            modelColourGroupList.add(build);
        }

        //查询历史的货号不删除进行替换(这里做一个处理，货号不要全量删除，全量删除研发管理使用就会出问题)
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());

        //需要删除的货号
        List<String> delGroupIdList = modelColourGroups.stream().map(ModelColourGroup::getId).collect(Collectors.toList());
        //需要新增的货号
        List<ModelColourGroupAddDto> modelColourGroupAddDtos = new ArrayList<>(modelColourGroupList.size());
        //货号id映射
        Map<String, String> articleNocolourGroupAddDtoMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getId));


        List<ModelColourGroupAddDto> colourGroupAddDtos = new ArrayList<>();

        modelColourGroupList.forEach(modelColourGroupAddDto -> {
            //更改货号主键
            if (articleNocolourGroupAddDtoMap.containsKey(modelColourGroupAddDto.getColourArticleNo())) {
                //不需要更新的
                modelColourGroupAddDto.setId(articleNocolourGroupAddDtoMap.get(modelColourGroupAddDto.getColourArticleNo()));
                delGroupIdList.remove(modelColourGroupAddDto.getId());
            } else {
                //新增的数据
                modelColourGroupAddDtos.add(modelColourGroupAddDto);
            }

            //下面bom、bomitem用
            colourGroupAddDtos.add(modelColourGroupAddDto);
        });


        //以最终货号为主
        modelAddDto.setModelColourList(colourGroupAddDtos);


        //bom材料
        List<ModelBomAddDto> modelBomList = new ArrayList<>();
        List<ModelBomItemAddDto> modelBomItemList = new ArrayList<>();
        String errMessage = handleSyncBomAddDtoByEscm(escmBom, modelAddDto, modelBomList, modelBomItemList);
        if (StringUtils.isNotBlank(errMessage)) {
            throw new CheckedException(errMessage);
        }

        // 大货款式数据处理
        dataProcessing(model, escmBom, generalType, modelAddDto);

        // 数据统一保存
        unifiedDataStorage(model, modelColourGroupAddDtos, delGroupIdList, modelBomList, modelBomItemList);

        // 邮件通知
        sendMail(model);
    }

    /**
     * 数据统一保存
     * @param model
     * @param modelColourGroupAddDtos
     * @param delGroupIdList
     * @param modelBomList
     * @param modelBomItemList
     */
    private void unifiedDataStorage(Model model, List<ModelColourGroupAddDto> modelColourGroupAddDtos,
                                    List<String> delGroupIdList, List<ModelBomAddDto> modelBomList,
                                    List<ModelBomItemAddDto> modelBomItemList) {
        //需新增的数据
        if (CollUtil.isNotEmpty(modelColourGroupAddDtos)) {
            modelColourGroupBiz.batchAdd(modelColourGroupAddDtos);
        }
        //需删除的数据
        if (CollUtil.isNotEmpty(delGroupIdList)) {
            modelColourGroupBiz.removeBatchByIds(delGroupIdList);
        }
        if (CollUtil.isNotEmpty(modelBomList)) {
            // 删除bom
            QueryWrapper<ModelBom> bomQueryWrapper = new QueryWrapper<>();
            bomQueryWrapper.lambda().eq(ModelBom::getModelId, model.getId());
            modelBomBiz.deleteByQueryWrapper(bomQueryWrapper);


            for (ModelBomAddDto modelBomAddDto : modelBomList) {
                modelBomAddDto.setRowColorType(2);
            }
            //bom入库
            modelBomBiz.batchAdd(modelBomList);
        }

        if (CollUtil.isNotEmpty(modelBomItemList)) {
            // 删除bom明细
            QueryWrapper<ModelBomItem> bomItemQueryWrapper = new QueryWrapper<>();
            bomItemQueryWrapper.lambda().eq(ModelBomItem::getModelId, model.getId());
            modelBomItemBiz.deleteByQueryWrapper(bomItemQueryWrapper);

            // bom明细入库
            modelBomItemBiz.batchAdd(modelBomItemList);
        }
    }

    /**
     * 大货款式数据处理
     * @param model
     * @param escmBom
     * @param generalType
     * @param modelAddDto
     */
    private void dataProcessing(Model model, ThirdEScmBomDto escmBom, Boolean generalType, ModelAddDto modelAddDto) {
        if (generalType != null && !generalType) {
            //印绣花数据
            List<ModelPrintEmbroideryAddDto> embroideryAddDtoList = getPrintEmbroideryAddDtos(escmBom, modelAddDto);
            if (CollUtil.isNotEmpty(embroideryAddDtoList)) {
                pdmModelPrintEmbroideryClient.batchAdd(embroideryAddDtoList);
            }


            List<ModelSizeGroupViewDto> modelSizeGroupViewDtos = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(model.getId()).build());
            if (CollUtil.isNotEmpty(modelSizeGroupViewDtos)) {
                pdmModelSizeGroupClient.batchDelete(modelSizeGroupViewDtos.stream().map(ModelSizeGroupViewDto::getId).toList());
            }
            List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewDtos = pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(model.getId()).build());
            if (CollUtil.isNotEmpty(modelSizeGroupDetailViewDtos)) {
                pdmModelSizeGroupDetailClient.batchDelete(modelSizeGroupDetailViewDtos.stream().map(ModelSizeGroupDetailViewDto::getId).toList());
            }
            //尺寸表数据
            List<ThirdEScmSizeDto> escmBomSizeList = getThirdEScmSizeDtos(model);
            // 有尺码数据则处理尺码数据 无则跳过
            List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
            List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();
            if (escmBomSizeList != null && !escmBomSizeList.isEmpty()) {
                // 转换尺寸数据和详情数据
                modelSizeGroupAndDetailList(escmBomSizeList, modelAddDto, sizeGroupList, modelSizeGroupDetailList);
            }
            // 尺寸信息入库
            if (CollUtil.isNotEmpty(sizeGroupList)) {
                pdmModelSizeGroupClient.batchAdd(sizeGroupList);
            }
            // 尺寸详情数据入库
            if (CollUtil.isNotEmpty(modelSizeGroupDetailList)) {
                pdmModelSizeGroupDetailClient.batchAdd(modelSizeGroupDetailList);
            }
        }
    }

    private List<ThirdEScmSizeDto> getThirdEScmSizeDtos(Model model) {
        List<ThirdEScmSizeDto> escmBomSizeList = new ArrayList<>();
        try {
            ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
            queryEscm.setStage(model.getStageDictionaryDetailName());
            queryEscm.setSeason(model.getQuarterDictionaryDetailName());
            queryEscm.setStyleNo(model.getModelCode());
            escmBomSizeList = thirdEScmClient.getSizeInfo(queryEscm);
        } catch (Exception e) {
            escmBomSizeList = new ArrayList<>();
        }
        return escmBomSizeList;
    }

    /**
     * 更新时同步尺码数据
     *
     * @param model     款式
     * @param queryEscm ESCM尺码列表
     * @param escmBom   ESCM BOM数据
     */
    private void syncModelSizeForUpdate(Model model, ThirdEScmQueryStyleDto queryEscm, ThirdEScmBomDto escmBom) {
        try {
            // 获取尺码数据（与新增分支使用相同逻辑）
            queryEscm.setStyleNo(escmBom.getStyleNo());
            List<ThirdEScmSizeDto> escmBomSizeList;
            try {
                escmBomSizeList = thirdEScmClient.getSizeInfo(queryEscm);
            } catch (Exception e) {
                escmBomSizeList = new ArrayList<>();
            }
            log.info("更新分支获取: escmBomSizeList={}", JSONUtil.toJsonStr(escmBomSizeList));
            if (CollectionUtil.isEmpty(escmBomSizeList)) {
                log.error("更新时获取不到ESCM数据，款号：{}", model.getModelCode());
                return;
            }

            // 使用与原始 syncModelSize 方法相同的逻辑
            // 有尺码数据则处理尺码数据 无则跳过
            List<ModelSizeAddDto> modelSizeList = syncHandleGetModelSizeAddDtos(model, escmBomSizeList, escmBom);
            ModelAddDto modelAddDto = new ModelAddDto();
            BeanUtil.copyProperties(model, modelAddDto);
            List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
            List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();
            modelSizeGroupAndDetailList(escmBomSizeList, modelAddDto, sizeGroupList, modelSizeGroupDetailList);
            // 同步新增尺码（使用与原始方法相同的批量删除和添加逻辑）
            syncSizeBatchAddSize(model, modelSizeList, sizeGroupList, modelSizeGroupDetailList);

            log.info("更新款式尺码数据完成，款号：{}", model.getModelCode());
        } catch (Exception e) {
            log.error("更新款式尺码数据失败，款号：{}，错误：{}", model.getModelCode(), e.getMessage(), e);
            throw new CheckedException("更新款式尺码数据失败：" + e.getMessage());
        }
    }

    public RestResult<String> batchSync(ModelSyncVo queryDto, Boolean generalType) {
        DataDictionaryDetailViewDto stage = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                        .dictCode(queryDto.getStageDictionaryDetailCode())
                        .build());
        DataDictionaryDetailViewDto quarter = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.QUARTER.getCode())
                        .dictCode(queryDto.getQuarterDictionaryDetailCode())
                        .build());

        ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
        //获取escm款式bom列表
        List<ThirdEScmBomDto> escmBomList = getThirdEScmBomDtos(queryDto, generalType, queryEscm, stage, quarter);


        // 获取裁剪指令单map
        Map<String, List<InstructForm>> instructFromMap = getInstructFromMap(escmBomList.stream().map(ThirdEScmBomDto::getStyleNo));
        //款式id
        List<String> addModelIdList = new ArrayList<>();
        List<String> updateModelIdList = new ArrayList<>();


        ModelSyncLog syncLog = ModelSyncLog.builder()
                .quarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                .quarterDictionaryDetailName(quarter.getDictName())
                .stageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                .stageDictionaryDetailName(stage.getDictName())
                .syncType(ModelSyncType.MODEL.getCode())
                .build();
        StringBuilder errMessage = new StringBuilder();
        errMessage.append("同步款式信息条数有：").append(escmBomList.size()).append("\n");
        int skipCount = 0;
        for (int i = 0; i < escmBomList.size(); i++) {
            log.info("开始处理：{}/{}", i + 1, escmBomList.size());
            ThirdEScmBomDto escmBom = escmBomList.get(i);


            //校验重复
            Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                    .eqModelCode(escmBom.getStyleNo())
                    .build());

            // 更新Bom
            if (ObjectUtil.isNotEmpty(model)) {
                skipCount++;
                // 存在采工作指令单 或 锁定标志为true 则不更新Bom数据。
                if (instructFromMap.containsKey(model.getId()) || Boolean.TRUE.equals(model.getLockeFlag())) {
                    log.info("同步款式信息,款式已存在工作指令单或锁定标志为true，跳过不更新 款号：{}", escmBom.getStyleNo());
                    continue;
                }

                // 同步Bom数据
                syncModelSizeForUpdate(model, queryEscm, escmBom);

                deleteAndAddBom(model, escmBom, generalType);
                //更新任务
                updateModelIdList.add(model.getId());

                // 更新对应的更新时间更新人
                modelBiz.update(ModelModifyDto.builder().id(model.getId()).build());

                log.info("同步款式信息,已存在跳过，款号：{}", escmBom.getStyleNo());
                continue;
            }

            queryEscm.setStyleNo(escmBom.getStyleNo());
            List<ThirdEScmSizeDto> escmBomSizeList = getThirdEScmSizeDtos(queryEscm, "获取: escmBomSizeList={}");


            //转换model
            ModelAddDto modelAddDto = handleSyncModelAddDtoByEscm(escmBom, quarter, stage, generalType);
            //escm同步处理款新增逻辑
            escmSyncModelAddHandLogic(queryEscm, escmBom, modelAddDto);

            //新增款式
            addModelIdList.add(modelAddDto.getId());

            //兼容开发订单优化
            if (generalType != null && generalType) {
                // 产品数据的款式信息不得展现销样、二选、一选、头版、首样阶段的数据。工序分析也不能同时生成对应的记录。
                createAnalysisJob(modelAddDto);
            }/* else if (generalType != null) {
                //多判断一下，防止后面有其他逻辑

            }*/

            log.info("同步成功，款号：{}", escmBom.getStyleNo());
        }


        if (skipCount > 0) {
            errMessage.append("跳过款式同步：").append(skipCount).append("\n");
        }
        if (generalType != null && !generalType) {
            //新增开发订单/更新开发订单
            ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder()
                    .modelIdList(addModelIdList)
                    .updateModelIdList(updateModelIdList)
                    .syncStatus(Boolean.TRUE)
                    .build();
            pdmModelSamplingTaskClient.modelAddSyncTaskBatchAdd(taskAddDto);
        }
        syncLog.setMessage(errMessage.toString());
        modelSyncLogDao.insert(syncLog);
        return RestResult.success("同步成功");
    }

    /**
     * 过滤根据条件过滤ESCM同步数据
     *
     * @param escmBomList EscmBom列表
     * @return {@link List }<{@link ThirdEScmBomDto }>
     */
    private List<ThirdEScmBomDto> getThirdEScmBomDtoList(ModelSyncVo queryDto, List<ThirdEScmBomDto> escmBomList) {
        DataBusinessPieceViewDto businessPiece;
        if (StrUtil.isNotBlank(queryDto.getBusinessPieceId())) {
            businessPiece = getBusinessPiece(queryDto.getBusinessPieceId());
        } else {
            businessPiece = null;
        }
        DataDictionaryDetailViewDto knitWovenDictionary;
        if (StrUtil.isNotBlank(queryDto.getKnitWovenDictionaryDetailCode())) {
            knitWovenDictionary = getDictionaryDetail(SelectDataSource.KNITTING.getCode(),
                    queryDto.getKnitWovenDictionaryDetailCode());
        } else {
            knitWovenDictionary = null;
        }

        DataBrandViewDto brandViewDto;
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            brandViewDto = dataBrandClient.queryById(queryDto.getBrandId());
        } else {
            brandViewDto = null;
        }

        boolean hasBusiness = Optional.ofNullable(businessPiece).isPresent();
        boolean hasKnitWoven = Optional.ofNullable(knitWovenDictionary).isPresent();
        boolean hasBrand = Optional.ofNullable(brandViewDto).isPresent();
        if (!hasBusiness && !hasKnitWoven && !hasBrand) {
            return null;
        }

        return escmBomList.stream()
                .filter(scm ->
                        (!hasBusiness || businessPiece.getName().equals(scm.getBusiness())) &&
                                (!hasKnitWoven || knitWovenDictionary.getDictName().equals(scm.getWoven()) &&
                                        (!hasBrand || brandViewDto.getBrandName().equals(scm.getBrand())))
                )
                .toList();
    }


    private Map<String, List<InstructForm>> getInstructFromMap(Stream<String> escmBomList) {
        Map<String, List<InstructForm>> instructFromMap = new HashMap<>();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(escmBomList.distinct().toList()).build());
        if (CollUtil.isNotEmpty(models)) {
            List<String> modelIdList = models.stream().map(Model::getId).distinct().toList();
            List<InstructForm> instructForms = instructFormBiz.queryList(InstructFormQueryDto.builder().styleIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(instructForms)) {
                instructFromMap = instructForms.stream().collect(Collectors.groupingBy(InstructForm::getStyleId));
            }
        }
        return instructFromMap;
    }

    private void createAnalysisJob(ModelAddDto modelAddDto) {
        createAnalysisJob(modelAddDto.getId(), modelAddDto.getModelCode(), modelAddDto.getStageDictionaryDetailCode());
    }

    private void createAnalysisJob(String modelId, String modelCode, String stageDictionaryDetailCode) {
        // 产品数据的款式信息不得展现销样、二选、一选、头版、首样阶段的数据。工序分析也不能同时生成对应的记录。
//        List<String> stageList = Arrays.asList("销样", "二选", "一选", "头版", "首样");
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        if (!dictCodeList.contains(stageDictionaryDetailCode)) {
            createAnalysisJob(modelId, modelCode);
        }
    }


    private ModelColourGroupAddDto getModelColourGroupAddDto(List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList, ThirdEScmBomColorDto colorArray, ThirdEScmBomDto escmBom, String model) {
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailViewDtoList.stream()
                .filter(s -> s.getDictName().equals(colorArray.getColorName())).findFirst().orElse(null);
        if (dataDictionaryDetailViewDto == null) {
            throw new CheckedException("字典获取不到色组信息：" + colorArray.getColorName());
        }
        ModelColourGroupAddDto build = ModelColourGroupAddDto.builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .colourDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode())//色组号
                .colourDictionaryDetailName(colorArray.getColorName())//色组名称
                .colourDetails(colorArray.getColorValue())//色域信息
                .colourArticleNo(getColourArticleNo(escmBom, colorArray))//货号
                .oldArticleNo(getColourArticleNo(escmBom, colorArray))
                .modelId(model)//款式ID
                .sort(dataDictionaryDetailViewDto.getDictSort())
                .build();
        return build;
    }

    /**
     * 发送邮件
     *
     * @param model 模型
     * @author lifuhao
     * @date 2024/10/12 14:59:49
     */
    private void sendMail(Model model) {
        // 获取订单信息
        List<String> emailList = new ArrayList<>();
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().styleId(model.getId()).build());
        if (CollUtil.isNotEmpty(orderList)) {
            // 过滤出存在关联待采购销售订单的
            List<String> procurementOrderIdList = orderList.stream().map(Order::getProcurementOrderId).distinct().toList();
            List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().procurementOrderIdList(procurementOrderIdList).build());
            if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
                List<String> userIdList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getUpdater).distinct().toList();
                if (CollUtil.isNotEmpty(userIdList)) {
                    List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
                    if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                        emailList = accountUserViewDtos.stream().filter(s -> StrUtil.isNotBlank(s.getEmail())).map(AccountUserViewDto::getEmail).distinct().toList();
                    }
                }
            }
        }
        // 邮件通知采购销售订单操作人 bom被更新
        if (CollUtil.isNotEmpty(emailList)) {
            EmailMessageParameter emailMessageParameter = new EmailMessageParameter();
            emailMessageParameter.setToEmailList(emailList);
            emailMessageParameter.setCcEmailList(emailList);
            emailMessageParameter.setSubject("Bom数据更新通知");
            emailMessageParameter.setMsg("采购销售订单存在Bom数据更新情况，请及时处理，款号为:" + model.getModelCode());
            messageClient.emailConfirm(emailMessageParameter);
        }
    }


    /**
     * 处理款式尺码数据
     */
    private List<ModelSizeAddDto> handleSyncSize(ThirdEScmSizeDto eScmSizeDto, ThirdEScmBomDto escmBom, String modelId) {
        List<ModelSizeAddDto> modelSizeList = new ArrayList<>();
        List<String> sizeList = eScmSizeDto.getSizeDlStyleNo()
                .stream()
                .map(ThirdEScmSizeDlDto::getSizeDlValue)
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .map(ThirdEScmSizeDlValueDto::getSizeCaption)
                .distinct()
                .toList();
        String sizeType = "大货";
        switch (escmBom.getBrand()) {
            case "安踏":
                sizeType = "大货";
                break;
            case "安踏童装":
            case "斐乐童装":
                sizeType = "童装";
                break;
            case "赞助":
                sizeType = "赞助";
                break;
            case "斐乐":
                sizeType = "斐乐";
                break;
            case "A+":
                sizeType = "A+";
                break;
            case "安踏快反":
                sizeType = "安踏快反";
                break;
            default:
                throw new CheckedException("找不到品牌尺码类型，品牌：" + escmBom.getBrand() + ";款号：" + escmBom.getStyleNo());

        }
        //尺码类型
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                        .dictName(sizeType)
                        .build());
        if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
            throw new CheckedException("找不到尺码类型：" + sizeType);
        }

        //尺码
        List<DataSizeViewDto> dataSizeList = dataSizeClient.querySizeList(DataSizeQueryDto.builder()
                .eqSizeType(dataDictionaryDetailViewDto.getDictCode())
                .build());
        if (CollUtil.isEmpty(dataSizeList)) {
            throw new CheckedException("找不到尺码类型：" + sizeType);
        }

        for (int i = 0; i < sizeList.size(); i++) {
            String name = sizeList.get(i);
            DataSizeViewDto size = dataSizeList.stream().filter(s -> s.getName().equals(name)).findFirst().orElse(null);
            if (ObjectUtil.isEmpty(size)) {
                throw new CheckedException("找不到尺码：" + name + ",类型：" + dataDictionaryDetailViewDto.getDictName());
            }
            ModelSizeAddDto build = ModelSizeAddDto.builder()
                    .dataSizeId(size.getId())//尺码
                    .dataSizeName(size.getName())//尺码
                    .sizeDictionaryDetailName(dataDictionaryDetailViewDto.getDictName())//尺码类型
                    .sizeDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode())//尺码类型
                    .sort(i)
                    .modelId(modelId)
                    .build();
            modelSizeList.add(build);
        }
        return modelSizeList;
    }

    /**
     * 拼接货号
     *
     * @param escmBom
     * @param escmColor
     * @return
     */
    private String getColourArticleNo(ThirdEScmBomDto escmBom, ThirdEScmBomMaterialColorDto escmColor) {
        return getColourArticleNo(escmBom, escmColor.getColorNo());
    }

    /**
     * 拼接货号
     *
     * @param escmBom
     * @param escmColor
     * @return
     */
    private String getColourArticleNo(ThirdEScmBomDto escmBom, ThirdEScmBomColorDto escmColor) {
        return getColourArticleNo(escmBom, escmColor.getColorNo());
    }

    private String getColourArticleNo(ThirdEScmBomDto escmBom, String colorNo) {
        //格式款号+colorNo
        //安踏colorNo=1，2
        //斐乐colorNo=LK,NV
        switch (escmBom.getBrand()) {
            case "安踏":
            case "安踏童装":
            case "安踏快反":
                return escmBom.getStyleNo() + "-" + colorNo;
            case "斐乐":
            case "斐乐童装":
                return escmBom.getStyleNo() + colorNo;
            default:
                throw new CheckedException("找不到货号拼接规则，品牌：" + escmBom.getBrand());
        }
    }

    private String handleSyncBomAddDtoByZZMes(ThirdZZMesDevBomDto zzMesDevBomDto, ModelAddDto model, List<ModelBomAddDto> modelBomList, List<ModelBomItemAddDto> modelBomItemList, List<DataDictionaryDetailViewDto> dictDetailList) {
        List<DataCustomerViewDto> supplierList = dataCustomerClient.queryList(DataCustomerQueryDto.builder()
                .tenantId(model.getTenantId())
                .customerType(CustomerType.SUPPLIER.getCode())
                .build());

        for (ThirdZZMesDevBomItemDto mesDevBomItemDto : zzMesDevBomDto.getItemList()) {

            //供应商
            DataCustomerViewDto dataCustomerViewDto = supplierList.stream()
                    .filter(s -> s.getCode().contains(mesDevBomItemDto.getSupplierNo()))
                    .findFirst().orElse(null);
            if (dataCustomerViewDto == null) {
                dataCustomerViewDto = DataCustomerViewDto.builder()
                        .name(mesDevBomItemDto.getSupplierNm())
                        .simpleName(mesDevBomItemDto.getSupplierNm())
                        .code(mesDevBomItemDto.getSupplierNo())
                        .customerType(CustomerType.SUPPLIER.getCode())
                        .tenantId(model.getTenantId())
                        .build();
            }
            DataMaterialQueryDto build = DataMaterialQueryDto.builder()
                    .tenantId(model.getTenantId())
                    .code(mesDevBomItemDto.getSapBasicNo()).build();
            List<DataMaterialViewDto> list = dataMaterialClient.queryList(build);
            if (list == null || list.isEmpty()) {
                // unit 存英文单位  unitName 存中文单位
                List<DataMaterialAddDto> addList = new ArrayList<>();
                addList.add(DataMaterialAddDto.builder()
                        .name(mesDevBomItemDto.getMaterialNm())
                        .code(mesDevBomItemDto.getSapBasicNo())
                        .escmCode(mesDevBomItemDto.getMaterialNo())
                        .materialCategoryCode("面料".equals(mesDevBomItemDto.getMainCategoryNm()) ? "ZF01" : "ZF02")
                        //大类
                        .bigCategory(mesDevBomItemDto.getMainCategoryNo())
                        .bigCategoryCode(mesDevBomItemDto.getMainCategoryNo())
                        .bigCategoryName(mesDevBomItemDto.getMainCategoryNm())
                        //中类
                        .midCategory(mesDevBomItemDto.getMediumCategoryNo())
                        .midCategoryCode(mesDevBomItemDto.getMediumCategoryNo())
                        .midCategoryName(mesDevBomItemDto.getMediumCategoryNm())
                        //小类
                        .smallCategory(mesDevBomItemDto.getCategoryNo())
                        .smallCategoryCode(mesDevBomItemDto.getCategoryNo())
                        .smallCategoryName(mesDevBomItemDto.getCategory())
                        .source(Source.ZZMES.getCode())
                        .unit(mesDevBomItemDto.getUnitNo())
                        .unitName(mesDevBomItemDto.getUnitNm())
                        .weight(mesDevBomItemDto.getWeight().toString())
                        .width(mesDevBomItemDto.getWidth().toString())
                        .component(mesDevBomItemDto.getIngredient())
                        .tenantId(model.getTenantId())
                        .build());
                dataMaterialClient.addOrUpdate(addList);
                list = dataMaterialClient.queryList(build);
                if (list == null || list.isEmpty()) {
                    return ("同步失败，找不到材料编码：" + mesDevBomItemDto.getSapBasicNo() + ";赞助MES编码：" + mesDevBomItemDto.getMaterialNo());
                }
            }

            // 过滤出物料类别为00或01的物料
            DataMaterialViewDto dataMaterialViewDto;
            List<DataMaterialViewDto> dataMaterialViewDtoList = list.stream().filter(s -> "00".equals(s.getAttyp()) || "01".equals(s.getAttyp())).toList();
            if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
                dataMaterialViewDto = dataMaterialViewDtoList.get(0);
            } else {
                dataMaterialViewDto = list.get(0);
            }

            if (CollUtil.isNotEmpty(mesDevBomItemDto.getItemColorList())) {
                for (int i = 0; i < mesDevBomItemDto.getItemColorList().size(); i++) {
                    modelBomItemList.add(getModelBomItemAddDtoByZZMes(modelBomList, mesDevBomItemDto,
                            dataCustomerViewDto, dataMaterialViewDto, model, i, dictDetailList, dictDetailList));
                }
            }
        }
        return null;
    }


    /**
     * 处理新增BOM数据
     */
    private String handleSyncBomAddDtoByEscm(ThirdEScmBomDto escmBom, ModelAddDto model, List<ModelBomAddDto> modelBomList, List<ModelBomItemAddDto> modelBomItemList) {
        String modelId = model.getId();
        List<DataCustomerViewDto> supplierList = dataCustomerClient.queryList(DataCustomerQueryDto.builder()
                .customerType(CustomerType.SUPPLIER.getCode())
                .build());

        // 获取单位信息基础数据
        Map<String, List<DataUnitViewDto>> dataUnitViewDtoMap = new HashMap<>();
        List<DataUnitViewDto> dataUnitViewDtos = dataUnitClient.queryUnitList(DataUnitQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataUnitViewDtos)) {
            dataUnitViewDtoMap = dataUnitViewDtos.stream().collect(Collectors.groupingBy(DataUnitViewDto::getName));
        }

        //同步导入套装标识优化
        List<DataDictionaryDetailViewDto> detailViewDtos = new ArrayList<>();
        if (model.getSuitFlag() != null && model.getSuitFlag()) {
            detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SUIT_USED.getCode()).build());
        }

        Map<String, PurchaseUnitViewDto> unitMap = getUnitMap(escmBom.getMaterialInfo());

        for (ThirdEScmBomMaterialDto eScmBomMaterialDto : escmBom.getMaterialInfo()) {

            DataCustomerViewDto dataCustomerViewDto = getDataCustomerViewDto(eScmBomMaterialDto, supplierList);
            if (StrUtil.isNotBlank(eScmBomMaterialDto.getMaterialNo())) {
                String materialNo = eScmBomMaterialDto.getMaterialNo();
                eScmBomMaterialDto.setMaterialNo(materialNo.split("\\(")[0]);
            }

            PurchaseUnitViewDto purchaseUnitViewDto = unitMap.get(eScmBomMaterialDto.getUnit());

            List<DataMaterialViewDto> list = dataMaterialClient.queryList(DataMaterialQueryDto.builder()
                    .escmCode(eScmBomMaterialDto.getMaterialNo()).build());

            if (list == null || list.isEmpty()) {

                // unit 存英文单位  unitName 存中文单位
                List<DataMaterialAddDto> addList = new ArrayList<>();

                handleDataMaterialAdd(eScmBomMaterialDto, dataUnitViewDtoMap, purchaseUnitViewDto, addList);

                dataMaterialClient.addOrUpdate(addList);
                list = dataMaterialClient.queryList(DataMaterialQueryDto.builder()
                        .escmCode(eScmBomMaterialDto.getMaterialNo()).build());
                if (list == null || list.isEmpty()) {
                    return ("同步失败，找不到材料编码：" + eScmBomMaterialDto.getMaterialSapCode() + ";Escm编码：" + eScmBomMaterialDto.getMaterialNo());
                }
            }
            // 过滤出物料类别为00或01的物料
            DataMaterialViewDto dataMaterialViewDto = getDataMaterialViewDto(list);
            //校验判断名称是否一致，如不一致则修改物料名称
            if (!dataMaterialViewDto.getName().equals(eScmBomMaterialDto.getMaterialName())){
                dataMaterialViewDto.setName(eScmBomMaterialDto.getMaterialName());
                dataMaterialClient.update(DataMaterialModifyDto.builder().id(dataMaterialViewDto.getId()).name(dataMaterialViewDto.getName()).build());
            }

            if (CollUtil.isEmpty(eScmBomMaterialDto.getColorItems())) {

                //部分辅料  ColorItems 没有传数据，直接同步查询全部货号即可
                for (int i = 0; i < model.getModelColourList().size(); i++) {
                    //自动生成UUID
                    String bomId = IdUtil.getSnowflakeNextIdStr();
                    ModelColourGroupAddDto modelColourGroupAddDto = model.getModelColourList().get(i);
                    ModelBomItemAddDto buildItem = ModelBomItemAddDto.builder()
                            .modelId(modelId)
                            .modelBomId(bomId)
                            .colourDictionaryDetailCode(modelColourGroupAddDto.getColourDictionaryDetailCode())
                            .colourDictionaryDetailName(modelColourGroupAddDto.getColourDictionaryDetailName())
                            .modelColourGroupId(modelColourGroupAddDto.getId())
                            .colourArticleNo(modelColourGroupAddDto.getColourArticleNo())
                            .oldArticleNo(modelColourGroupAddDto.getOldArticleNo())
                            .colourDetails(modelColourGroupAddDto.getColourDetails())
                            .sort(i)
                            .build();
                    modelBomItemList.add(buildItem);

                    //获取辅料bom
                    ModelBomAddDto modeData = getAccessoriesModelBomAddDto(model, modelBomItemList, eScmBomMaterialDto, bomId, dataMaterialViewDto, dataCustomerViewDto, modelId, buildItem, modelColourGroupAddDto, detailViewDtos);

                    modelBomList.add(modeData);

                }

            } else {
                for (int i = 0; i < eScmBomMaterialDto.getColorItems().size(); i++) {

                    ModelBomAddDto modeData = getModelBomAddDto(escmBom, model, modelBomItemList, eScmBomMaterialDto, i, modelId, dataMaterialViewDto, dataCustomerViewDto, detailViewDtos);

                    modelBomList.add(modeData);
                }
            }


        }
        return null;
    }

    private static void handleDataMaterialAdd(ThirdEScmBomMaterialDto eScmBomMaterialDto, Map<String, List<DataUnitViewDto>> dataUnitViewDtoMap, PurchaseUnitViewDto purchaseUnitViewDto, List<DataMaterialAddDto> addList) {
        DataMaterialAddDto addDto = DataMaterialAddDto.builder()
                .name(eScmBomMaterialDto.getMaterialName())

                .code(eScmBomMaterialDto.getMaterialSapCode())
                .escmCode(eScmBomMaterialDto.getMaterialNo())
//                        .sapCode(eScmBomMaterialDto.getMaterialSapCode())
//                        .code(eScmBomMaterialDto.getMaterialNo())
//                        .bigCategoryCode("面料".equals(eScmBomMaterialDto.getMaterialsType()) ? "ZF01" : "ZF02")
                .materialCategoryCode("面料".equals(eScmBomMaterialDto.getMaterialsType()) ? MaterialType.ZF01.getCode() : MaterialType.ZF02.getCode())
                .materialCategoryName("面料".equals(eScmBomMaterialDto.getMaterialsType()) ? MaterialType.ZF01.getName() : MaterialType.ZF02.getName())
                .source(Source.INSERT.getCode())
                //escm那边默认单位为中文,需要在基础物料转换维护一下
                .escmBomUnitName(eScmBomMaterialDto.getUnit())
                .unit(dataUnitViewDtoMap.containsKey(eScmBomMaterialDto.getUnit()) ?
                        dataUnitViewDtoMap.get(eScmBomMaterialDto.getUnit()).get(0).getCode() : "")
                .unitName(eScmBomMaterialDto.getUnit())
                .weight(eScmBomMaterialDto.getWeight())
                .width(eScmBomMaterialDto.getMarkWidth())
                .component(eScmBomMaterialDto.getYarnPeriod())
                .build();
        if (purchaseUnitViewDto != null) {
            addDto.setUnitName(purchaseUnitViewDto.getUnitName());
            addDto.setUnit(purchaseUnitViewDto.getUnitCode());
        }

        //这里同安查询的物料信息是escm编码，长汀的后面用顺畅了，都需要按照这样的来
        if (LoginHelper.getTenantId().equals(TenantEnum.TONGAN.getCode())) {
            addDto.setCode(eScmBomMaterialDto.getMaterialNo());
            addDto.setEscmCode(eScmBomMaterialDto.getMaterialNo());
            addDto.setSapCode(eScmBomMaterialDto.getMaterialSapCode());
        }
        //后期sapcode可能是为空的，要已escmcode为标准
        if (StrUtil.isBlank(eScmBomMaterialDto.getMaterialSapCode())) {
            addDto.setCode(eScmBomMaterialDto.getMaterialNo());
        }
        addList.add(addDto);
    }

    private static DataCustomerViewDto getDataCustomerViewDto(ThirdEScmBomMaterialDto eScmBomMaterialDto, List<DataCustomerViewDto> supplierList) {
        //供应商
        DataCustomerViewDto dataCustomerViewDto = supplierList.stream()
                .filter(s -> StrUtil.isNotBlank(eScmBomMaterialDto.getSupplierSapCode())
                        && s.getCode().contains(eScmBomMaterialDto.getSupplierSapCode()))
                .findFirst().orElse(null);
        if (dataCustomerViewDto == null) {
            dataCustomerViewDto = DataCustomerViewDto.builder()
                    .code(eScmBomMaterialDto.getSupplierSapCode())
                    .name(eScmBomMaterialDto.getSupplier())
                    .simpleName(eScmBomMaterialDto.getSupplier())
                    .build();
        }
        return dataCustomerViewDto;
    }

    private static DataMaterialViewDto getDataMaterialViewDto(List<DataMaterialViewDto> list) {
        DataMaterialViewDto dataMaterialViewDto = new DataMaterialViewDto();
        List<DataMaterialViewDto> dataMaterialViewDtoList = list.stream().filter(s -> "00".equals(s.getAttyp()) || "01".equals(s.getAttyp())).toList();
        if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
            dataMaterialViewDto = dataMaterialViewDtoList.get(0);
        } else {
            dataMaterialViewDto = list.get(0);
        }
        return dataMaterialViewDto;
    }


    /**
     * 获取辅料Bom
     *
     * @param materialInfo EscmBom
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, PurchaseUnitViewDto> getUnitMap(List<ThirdEScmBomMaterialDto> materialInfo) {
        List<String> unitList = materialInfo
                .stream()
                .map(ThirdEScmBomMaterialDto::getUnit)
                .filter(StrUtil::isNotBlank)
                .distinct().toList();
        if (CollUtil.isEmpty(unitList)) {
            return new HashMap<>();
        }
        List<PurchaseUnitViewDto> purchaseUnitViewDtoList = purchaseUnitClient.queryList(PurchaseUnitQueryDto
                .builder().purchaseUnitList(unitList).disableStatus(true).build());
        if (CollUtil.isEmpty(purchaseUnitViewDtoList)) {
            return new HashMap<>();
        }

        return purchaseUnitViewDtoList.stream()
                .collect(Collectors.toMap(PurchaseUnitViewDto::getPurchaseUnit, Function.identity(), (key, value) -> value));
    }

    @Override
    public ModelBomAddDto getAccessoriesModelBomAddDto(ModelAddDto model, List<ModelBomItemAddDto> modelBomItemList,
                                                       ThirdEScmBomMaterialDto eScmBomMaterialDto, String bomId,
                                                       DataMaterialViewDto dataMaterialViewDto, DataCustomerViewDto dataCustomerViewDto,
                                                       String modelId, ModelBomItemAddDto buildItem,
                                                       ModelColourGroupAddDto modelColourGroupAddDto,
                                                       List<DataDictionaryDetailViewDto> detailViewDtos) {
        ModelBomAddDto modeData = ModelBomAddDto.builder()
                .id(bomId)
                .oneAmountUsed(new BigDecimal(eScmBomMaterialDto.getMenge()))//单件用量
                .batchAmountUsed(new BigDecimal(eScmBomMaterialDto.getPurchaseAmount()))//开发采购用量
                .materialId(dataMaterialViewDto.getId())
                .materialCode(dataMaterialViewDto.getCode())//物料编号
                .materialName(dataMaterialViewDto.getName())//物料名称
                .materialTexture(eScmBomMaterialDto.getMaterialTexture())//材料纹理
                .unit(dataMaterialViewDto.getUnit())//单位
                .purchaseUnit(eScmBomMaterialDto.getUnit()) // 采购单位
                .specsType(dataMaterialViewDto.getSpecsType())//规格
                .bigCategoryCode(dataMaterialViewDto.getMaterialCategoryCode())//规格
                .bigCategoryName(dataMaterialViewDto.getMaterialCategoryName())//规格
                .width(eScmBomMaterialDto.getMarkWidth())//幅宽
                .weight(eScmBomMaterialDto.getWeight())//克重
                .customerId(dataCustomerViewDto.getId())//材料商ID
                .customerCode(dataCustomerViewDto.getCode())//材料商
                .customerName(dataCustomerViewDto.getSimpleName())//材料商
                .partCode(eScmBomMaterialDto.getPartCode())//部位代码
                .escmPartCode(eScmBomMaterialDto.getPartCode())//部位代码
                .usedPart(eScmBomMaterialDto.getAppPart())//使用部位
                .modelBomItemList(modelBomItemList)//颜色
                .modelId(modelId)//modeid
                .fabricFunctionality(eScmBomMaterialDto.getFabricFunctionality())//面料功能性
                .fabricFinish(eScmBomMaterialDto.getFabricFinish())//面料后整理
                .materialsDesc(eScmBomMaterialDto.getMaterialsDesc())//材料使用说明
                //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
                .itemColour(buildItem.getItemColour())
                .modelColourGroupId(modelColourGroupAddDto.getId())
                .colourArticleNo(modelColourGroupAddDto.getOldArticleNo())
                .build();


        handleSyncBomConvert(model, eScmBomMaterialDto, dataMaterialViewDto, detailViewDtos, modeData);
        return modeData;
    }

    private ModelBomItemAddDto getModelBomItemAddDtoByZZMes(List<ModelBomAddDto> modelBomList,
                                                            ThirdZZMesDevBomItemDto mesDevBomItemDto, DataCustomerViewDto dataCustomerViewDto,
                                                            DataMaterialViewDto dataMaterialViewDto, ModelAddDto model, int i,
                                                            List<DataDictionaryDetailViewDto> detailViewDtos, List<DataDictionaryDetailViewDto> dictDetailList) {
        ThirdZZMesDevBomItemColorDto eScmBomMaterialColorDto = mesDevBomItemDto.getItemColorList().get(i);
        String colorName = "色组" + eScmBomMaterialColorDto.getColorSystemNo().replace("-", "");
        DataDictionaryDetailViewDto colourDictionary = DataDictionaryDetailClient.useDictMapByNameGetData(detailViewDtos,
                SelectDataSource.COLOUR_GROUP.getCode(), colorName);
        if (colourDictionary == null) {
            throw new CheckedException("字典获取不到色组信息：" + colorName);
        }


        String bomId = IdUtil.getSnowflakeNextIdStr();
        ModelColourGroupAddDto modelColourGroupAddDto = model.getModelColourList().stream()
                .filter(s -> s.getColourDictionaryDetailCode().equals(colourDictionary.getDictCode()))
                .findFirst().orElse(null);
        ModelBomItemAddDto buildItem = ModelBomItemAddDto.builder()
                .modelId(model.getId())
                .modelBomId(bomId)
                .colourDictionaryDetailCode(colourDictionary.getDictCode())
                .colourDictionaryDetailName(colourDictionary.getDictName())
                .itemColour(eScmBomMaterialColorDto.getColorNm())//色域信息
                .colourArticleNo(model.getModelCode() + eScmBomMaterialColorDto.getColorSystemNo())//货号
                .oldArticleNo(model.getModelCode() + eScmBomMaterialColorDto.getColorSystemNo())
                .sort(i)
                .build();
        if (modelColourGroupAddDto != null) {
            buildItem.setColourDetails(modelColourGroupAddDto.getColourDetails());
            buildItem.setColourDictionaryDetailCode(modelColourGroupAddDto.getColourDictionaryDetailCode());
            buildItem.setColourDictionaryDetailName(modelColourGroupAddDto.getColourDictionaryDetailName());
            buildItem.setModelColourGroupId(modelColourGroupAddDto.getId());
            buildItem.setColourArticleNo(modelColourGroupAddDto.getColourArticleNo());
        } else {
            log.info("未找到色组信息，色组名称：{}，色组编号：{}", eScmBomMaterialColorDto.getColorNm(), eScmBomMaterialColorDto.getColorNo());
        }
        ModelBomAddDto modeData = ModelBomAddDto.builder()
                .id(bomId)
                //.oneAmountUsed(new BigDecimal(eScmBomMaterialDto.getMenge()))//单件用量
                //.batchAmountUsed(new BigDecimal(eScmBomMaterialDto.getPurchaseAmount()))//开发采购用量
                .materialId(dataMaterialViewDto.getId())
                .materialCode(dataMaterialViewDto.getCode())//物料编号
                .materialName(dataMaterialViewDto.getName())//物料名称
                .unit(dataMaterialViewDto.getUnit())//单位
                .specsType(dataMaterialViewDto.getSpecsType())//规格
                .width(mesDevBomItemDto.getWidth().toString())//幅宽
                .weight(mesDevBomItemDto.getWeight().toString())//克重
                .customerId(dataCustomerViewDto.getId())//材料商ID
                .customerCode(dataCustomerViewDto.getCode())//材料商Code
                .customerName(dataCustomerViewDto.getSimpleName())//材料商
                .partCode(mesDevBomItemDto.getBodyCode())//部位代码
                .escmPartCode(mesDevBomItemDto.getBodyCode())//部位代码
                .usedPart(mesDevBomItemDto.getPosition())//使用部位
                .modelId(model.getId())//modeid
                .fabricFunctionality(mesDevBomItemDto.getFabricFuncNm())//面料功能性
                .fabricFinish(mesDevBomItemDto.getPostFinishNm())//面料后整理
                //.materialsDesc(eScmBomMaterialDto.getMaterialsDesc())//材料使用说明
                //单耗
                .oneAmountUsed(mesDevBomItemDto.getDosage())
                //大类
                .bigCategoryCode(mesDevBomItemDto.getMainCategoryNo())
                .bigCategoryName(mesDevBomItemDto.getMainCategoryNm())
                //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
                .itemColour(buildItem.getItemColour())
                .modelColourGroupId(modelColourGroupAddDto.getId())
                .colourArticleNo(modelColourGroupAddDto.getOldArticleNo())
                .build();
        //主身面料 (使用部位包含 #主身,则表示为主身布种代码)
        if (PartCodeStatus.INDEX.getValue().equals(mesDevBomItemDto.getBodyCode())
                || (StrUtil.isNotBlank(modeData.getUsedPart()) && modeData.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode()))) {
            model.setMainFabricName(dataMaterialViewDto.getName());
            model.setMainFabricId(dataMaterialViewDto.getId());
        }
        //bom套装标识根据字典数据匹配
        if (model.getSuitFlag() != null && model.getSuitFlag() && CollUtil.isNotEmpty(dictDetailList) && StrUtil.isNotBlank(modeData.getUsedPart())) {
            String suitType = dictDetailList.stream().filter(d -> modeData.getUsedPart().contains(d.getDictName())).map(DataDictionaryDetailViewDto::getDictCode).distinct().collect(Collectors.joining(","));
            modeData.setSuitType(suitType);
            modeData.setSuitTypeName(suitType);
        }
        modelBomList.add(modeData);
        return buildItem;
    }

    @Override
    public ModelBomAddDto getModelBomAddDto(ThirdEScmBomDto escmBom, ModelAddDto model, List<ModelBomItemAddDto> modelBomItemList, ThirdEScmBomMaterialDto eScmBomMaterialDto, int i, String modelId, DataMaterialViewDto dataMaterialViewDto, DataCustomerViewDto dataCustomerViewDto, List<DataDictionaryDetailViewDto> detailViewDtos) {
        //自动生成UUID
        String bomId = IdUtil.getSnowflakeNextIdStr();

        ThirdEScmBomMaterialColorDto eScmBomMaterialColorDto = eScmBomMaterialDto.getColorItems().get(i);
        ModelColourGroupAddDto modelColourGroupAddDto = model.getModelColourList()
                .stream()
                .filter(s -> s.getColourDictionaryDetailName().equals(eScmBomMaterialColorDto.getColorName()))
                .findFirst()
                .orElse(null);
        ModelBomItemAddDto buildItem = ModelBomItemAddDto.builder()
                .modelId(modelId)
                .modelBomId(bomId)
                .colourDictionaryDetailCode(eScmBomMaterialColorDto.getColorNo())
                .colourDictionaryDetailName(eScmBomMaterialColorDto.getColorName())
                .itemColour(eScmBomMaterialColorDto.getColorValue())//色域信息
                .colourArticleNo(getColourArticleNo(escmBom, eScmBomMaterialColorDto))//货号
                .oldArticleNo(getColourArticleNo(escmBom, eScmBomMaterialColorDto))
                .sort(i)
                .build();
        if (modelColourGroupAddDto != null) {
            buildItem.setColourDetails(modelColourGroupAddDto.getColourDetails());
            buildItem.setColourDictionaryDetailCode(modelColourGroupAddDto.getColourDictionaryDetailCode());
            buildItem.setColourDictionaryDetailName(modelColourGroupAddDto.getColourDictionaryDetailName());
            buildItem.setModelColourGroupId(modelColourGroupAddDto.getId());
            buildItem.setColourArticleNo(modelColourGroupAddDto.getColourArticleNo());
        }
        modelBomItemList.add(buildItem);

        ModelBomAddDto modeData = ModelBomAddDto.builder()
                .id(bomId)
                .oneAmountUsed(new BigDecimal(eScmBomMaterialDto.getMenge()))//单件用量
                .batchAmountUsed(new BigDecimal(eScmBomMaterialDto.getPurchaseAmount()))//开发采购用量
                .materialId(dataMaterialViewDto.getId())
                .materialCode(dataMaterialViewDto.getCode())//物料编号
                .materialName(dataMaterialViewDto.getName())//物料名称
                .materialTexture(eScmBomMaterialDto.getMaterialTexture())//材料纹理
                .unit(dataMaterialViewDto.getUnit())//单位
                .purchaseUnit(eScmBomMaterialDto.getUnit()) // 采购单位
                .specsType(dataMaterialViewDto.getSpecsType())//规格
                .purchaseUnit(eScmBomMaterialDto.getUnit()) // 采购单位
                .bigCategoryCode(dataMaterialViewDto.getMaterialCategoryCode())//规格
                .bigCategoryName(dataMaterialViewDto.getMaterialCategoryName())//规格
                .width(eScmBomMaterialDto.getMarkWidth())//幅宽
                .weight(eScmBomMaterialDto.getWeight())//克重
                .customerId(dataCustomerViewDto.getId())//材料商ID
                .customerCode(dataCustomerViewDto.getCode())//材料商编码
                .customerName(dataCustomerViewDto.getSimpleName())//材料商
                .partCode(eScmBomMaterialDto.getPartCode())//部位代码
                .escmPartCode(eScmBomMaterialDto.getPartCode())//部位代码
                .usedPart(eScmBomMaterialDto.getAppPart())//使用部位
                .modelBomItemList(modelBomItemList)//颜色
                .modelId(modelId)//modeid
                .fabricFunctionality(eScmBomMaterialDto.getFabricFunctionality())//面料功能性
                .fabricFinish(eScmBomMaterialDto.getFabricFinish())//面料后整理
                .materialsDesc(eScmBomMaterialDto.getMaterialsDesc())//材料使用说明
                //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
                .itemColour(buildItem.getItemColour())
                .modelColourGroupId(buildItem.getModelColourGroupId())
                .colourArticleNo(buildItem.getOldArticleNo())
                .build();


        if (isZero(modeData.getWidth(), modeData.getUnit()) && StrUtil.isNotBlank(eScmBomMaterialColorDto.getWidth())) {
            modeData.setWidth(eScmBomMaterialColorDto.getWidth());
        }

        //处理bom同步数据
        handleSyncBomConvert(model, eScmBomMaterialDto, dataMaterialViewDto, detailViewDtos, modeData);


        return modeData;
    }

    /**
     * 处理bom同步数据
     */
    private static void handleSyncBomConvert(ModelAddDto model, ThirdEScmBomMaterialDto eScmBomMaterialDto, DataMaterialViewDto dataMaterialViewDto, List<DataDictionaryDetailViewDto> detailViewDtos, ModelBomAddDto modeData) {
        modeData.setWidth(getWidth(modeData));

        modeData.setWeight(getWeight(modeData));

        //主身面料 (使用部位包含 #主身,则表示为主身布种代码)
        if (PartCodeStatus.INDEX.getValue().equals(eScmBomMaterialDto.getPartCode()) || (StrUtil.isNotBlank(modeData.getUsedPart()) && modeData.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode()))) {
            model.setMainFabricName(dataMaterialViewDto.getName());
            model.setMainFabricId(dataMaterialViewDto.getId());
        }
        //修复部位代码，只取ESCM第一位
        if (StringUtils.isNotEmpty(modeData.getPartCode())) {
//            modeData.setPartCode(modeData.getPartCode().substring(0, 1));
            modeData.setPartCode(modeData.getPartCode().replaceAll("\\d", ""));
        }


        //bom套装标识根据字典数据匹配
        if (model.getSuitFlag() != null && model.getSuitFlag() && CollUtil.isNotEmpty(detailViewDtos) && StrUtil.isNotBlank(modeData.getUsedPart())) {
            String suitType = detailViewDtos.stream().filter(d -> modeData.getUsedPart().contains(d.getDictName())).map(DataDictionaryDetailViewDto::getDictCode).distinct().collect(Collectors.joining(","));
            modeData.setSuitType(suitType);
            modeData.setSuitTypeName(suitType);
        }
    }

    private static String getWeight(ModelBomAddDto modeData) {
        if (StrUtil.isNotBlank(modeData.getUnit())) {
            String unit = modeData.getUnit().toUpperCase();
            if ("KG".equals(unit)) {
                //escm 同步过来的bom,单位如果是kg,需要重新计算幅宽和克重
//            1、当面料单位为KG时，裁剪计划中的会存在单位转换。 裁剪计划用量=唛架长*幅宽（M单位）*克重（KG单位）
//            2、单位换算时幅宽统一以M为单位进行换算，克重以KG单位换算。
                //系统解决
//            1、ESCM给到的幅宽内置换算公式=(幅宽*2.54)/100
//            2、ESCM给到的克重内置换算公式=克重/1000
//                String newWidth = modeData.getWidth();
                String newWeight = modeData.getWeight();
                //幅宽
//                if (StrUtil.isNotBlank(newWidth)) {
//                    BigDecimal widthDecimal = new BigDecimal(newWidth);
//                    BigDecimal scaler1 = new BigDecimal("2.54");
//                    BigDecimal scaler2 = new BigDecimal(100);
//                    BigDecimal newWidthDecimal = widthDecimal.multiply(scaler1).divide(scaler2);
//                    modeData.setWidth(newWidthDecimal.toString());
//                }
                //克重
                if (StrUtil.isNotBlank(newWeight)) {
                    BigDecimal weightDecimal = new BigDecimal(newWeight);
                    BigDecimal scaler1 = new BigDecimal(1000);
                    BigDecimal newWeightDecimal = weightDecimal.divide(scaler1);
                    return newWeightDecimal.toString();
                }
            }
//            else {
            // 单位为非KG的，如果width> 2.5则判定为是英寸，进行转换为米，转换公式 width*0.0254
//                if (StrUtil.isNotBlank(modeData.getWidth())) {
//                    BigDecimal widthDecimal = new BigDecimal(modeData.getWidth());
//                    if (widthDecimal.compareTo(new BigDecimal("2.5")) > 0) {
//                        BigDecimal scaler = new BigDecimal("0.0254");
//                        BigDecimal newWidthDecimal = widthDecimal.multiply(scaler);
//                        modeData.setWidth(newWidthDecimal.toString());
//                    }
//                }
//            }
        }
        return null;
    }

    private static String getWidth(ModelBomAddDto modeData) {
        //            幅宽： （不管KG还是非KG）
//            width < 2.5 ：  值 = width
//            width > 2.5 且 width <= 85：  值 = （width*2.54)/100
//            width > 85 : 值 =  width /100
        String newWidth = modeData.getWidth();
        //幅宽
        if (StrUtil.isNotBlank(newWidth)) {
            BigDecimal widthDecimal = new BigDecimal(newWidth);
            if (widthDecimal.compareTo(new BigDecimal("2.5")) < 0) {
                //小于2.5，直接赋值
                return newWidth;
            } else if (widthDecimal.compareTo(new BigDecimal("2.5")) > 0 && widthDecimal.compareTo(new BigDecimal("85")) <= 0) {
                //大于2.5小于等于85，乘以2.54/100
                BigDecimal scaler1 = new BigDecimal("2.54");
                BigDecimal scaler2 = new BigDecimal(100);
                BigDecimal newWidthDecimal = widthDecimal.multiply(scaler1).divide(scaler2);
                return newWidthDecimal.toString();
            } else {
                //大于85，除以100
                BigDecimal scaler1 = new BigDecimal(100);
                BigDecimal newWidthDecimal = widthDecimal.divide(scaler1);
                return newWidthDecimal.toString();
            }
        }
        return null;
    }

    /**
     * 处理新增数据     *
     *
     * @param escmBom 新增dto
     */
    private ModelAddDto handleSyncModelAddDtoByEscm(ThirdEScmBomDto escmBom
            , DataDictionaryDetailViewDto quarter
            , DataDictionaryDetailViewDto stage
            , Boolean generalType) {

        //自动生成UUID
        String modelId = IdUtil.getSnowflakeNextIdStr();

        List<String> imgUrlList = new ArrayList<>();
        if (StringUtils.isNotBlank(escmBom.getStylePicture())) {
            //todo 款式图
            byte[] bytes = Base64.getDecoder().decode(escmBom.getStylePicture());
            String path = resourceOssClient.remoteUploadFile(modelId, "images/png", bytes);
            imgUrlList.add(path);
        }
        ModelAddDto addDto = ModelAddDto.builder()
                .brandName(escmBom.getBrand().trim())//品牌
                .modelCode(escmBom.getStyleNo())//款号
                .stageDictionaryDetailName(stage.getDictName())//阶段
                .stageDictionaryDetailCode(stage.getDictCode())
                .quarterDictionaryDetailName(quarter.getDictName())//季度
                .quarterDictionaryDetailCode(quarter.getDictCode())
                .styleClassifyName(escmBom.getProductName())//品类
                .seriesName(escmBom.getSeries())//系列
                .businessPieceName(escmBom.getBusiness())//业务
                .knitWovenDictionaryDetailName(escmBom.getWoven())//针梭织类型
                .sexDictionaryDetailName(escmBom.getSex())//性别
                .designer(escmBom.getDesigner())//设计师
                .udClothingDictionaryDetailName(escmBom.getUpsideDown())//上下装
                .topicName(escmBom.getStoryTopics())//主题
                .developDictionaryDetailName(escmBom.getDevFactory())//开发工厂
                .imgUrlList(imgUrlList)//款式图
                .specialProcess(escmBom.getSepProName())//特殊工艺
                .id(modelId)
                .sourceType(Source.ESCM.getCode())
                .productLine(escmBom.getProductType())
                .build();
        addDto.setTenantId(quarter.getTenantId());
        if (escmBom.getSeason() != null && (escmBom.getSeason().contains("SS") || escmBom.getSeason().contains("FW"))
                && StringUtils.isNotBlank(escmBom.getProductType()) && escmBom.getProductType().length() >= 4) {
            addDto.setProductLine(escmBom.getProductType().substring(0, 4));//产品线
        }
        //上传文件
        if (CollUtil.isNotEmpty(addDto.getImgUrlList())) {
            List<WorkFileAddDto> fileAddDtoList = new ArrayList<>(addDto.getImgUrlList().size());
            for (String imgUrl : addDto.getImgUrlList()) {
                WorkFileAddDto workFileAddDto = WorkFileAddDto.builder().build();
                workFileAddDto.setLinkId(addDto.getId());
                workFileAddDto.setUrl(imgUrl);
                fileAddDtoList.add(workFileAddDto);
            }
            workFileBiz.batchAdd(fileAddDtoList);
        }
        //上市日期格式化处理 注:后期想用字符串查询条件 不好做区间处理
        handleListTime(addDto);

        //性别
        handleSexDictionary(addDto);

        //上下装
        handleUdClothingDictionary(addDto);
        //针梭织
        handleNeedleDictionary(addDto);
        //开发工厂
        handleDevelopDictionary(addDto);

        //面料类型
        handleFabricTypeDictionary(addDto);

        // 技转意见
        technologyTransferMemo(escmBom, addDto, generalType);

        //品牌
        if (StringUtils.isNotBlank(addDto.getBrandName()) && StringUtils.isBlank(addDto.getBrandId())) {
            DataBrandQueryDto dataBrandQueryDto = new DataBrandQueryDto();
            dataBrandQueryDto.setEqEscmBrandName(addDto.getBrandName().trim());
            DataBrandViewDto dataBrandViewDto = dataBrandClient.queryByModel(dataBrandQueryDto);
            if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
                addDto.setBrandId(dataBrandViewDto.getId());
            } else {
                throw new CheckedException("同步失败，找不到escm品牌：" + addDto.getBrandName());
            }

        }
        //主题
        handleTopicData(addDto, Source.ESCM);
        //系列
        handleSeriesData(addDto, Source.ESCM);
        //业务
        handleBusinessData(addDto, Source.ESCM);
        //款式分类
        handleStyleClassify(addDto, Source.ESCM);
        //同步包装信息    包装信息采用先删后插的形式
        syncPackageInfo(escmBom, addDto.getId());
        return addDto;
    }

    /**
     * 根据款式类型 获取技转意见
     * @param escmBom escmBom
     * @param addDto 添加的款式
     * @param generalType (新增款式类型  true:大货款式 | false:样衣款式)
     */
    private void technologyTransferMemo(ThirdEScmBomDto escmBom, ModelAddDto addDto, Boolean generalType) {
        // 从BOM接口获取技转评审意见；如果是研发阶段的款，则获取PingShenInfo下对应阶段的View值到技转意见中；
        // 如果是大货阶段款，则获取FinView的值到技转意见；
        if (!generalType) {
            if (CollUtil.isNotEmpty(escmBom.getPingShenInfo())) {
                String views = escmBom.getPingShenInfo()
                        .stream()
                        .filter(dto -> StrUtil.isNotBlank(dto.getStage()) && dto.getStage().equals(addDto.getStageDictionaryDetailName()))
                        .map(ThirdEScmBomPingShenDto::getView)
                        .filter(StrUtil::isNotBlank)
                        .distinct()
                        .collect(Collectors.joining(","));
                addDto.setTechnologyTransferMemo(views);
            }
        } else {
            if (StrUtil.isNotBlank(escmBom.getFinView())) {
                addDto.setTechnologyTransferMemo(escmBom.getFinView());
            }
        }
    }

    /**
     * 处理新增数据     *
     *
     * @param zzMesDevBomDto 新增dto
     */
    private ModelAddDto handleSyncModelAddDtoByZZMes(ThirdZZMesDevBomDto zzMesDevBomDto
            , DataDictionaryDetailViewDto quarter
            , DataDictionaryDetailViewDto stage
            , List<DataDictionaryDetailViewDto> dictDetailList) {
        //季度
        DataDictionaryDetailViewDto sexData = DataDictionaryDetailClient.useDictMapByNameGetData(dictDetailList,
                SelectDataSource.GENDER.getCode(), zzMesDevBomDto.getSexName());
        if (ObjectUtil.isEmpty(sexData)) {
            throw new CheckedException("同步失败，找不到性别：" + zzMesDevBomDto.getSexName());
        }
        //自动生成UUID
        String modelId = IdUtil.getSnowflakeNextIdStr();
        ModelAddDto addDto = ModelAddDto.builder()
                .brandName("赞助")//品牌
                .modelCode(zzMesDevBomDto.getStyleNo())//款号
                .stageDictionaryDetailName(stage.getDictName())//阶段
                .stageDictionaryDetailCode(stage.getDictCode())
                .quarterDictionaryDetailName(quarter.getDictName())//季度
                .quarterDictionaryDetailCode(quarter.getDictCode())
                .styleClassifyName(zzMesDevBomDto.getStyleNm())//品类
                .seriesName(zzMesDevBomDto.getSeriesNm())//系列
                .sexDictionaryDetailCode(sexData.getDictionaryCode())
                .sexDictionaryDetailName(sexData.getDictName())//性别
//                .businessPieceName(escmBom.getBusiness())//业务
//                .knitWovenDictionaryDetailName(escmBom.getWoven())//针梭织类型
//                .sexDictionaryDetailName(escmBom.getSex())//性别
//                .designer(escmBom.getDesigner())//设计师
//                .udClothingDictionaryDetailName(escmBom.getUpsideDown())//上下装
//                .topicName(escmBom.getStoryTopics())//主题
//                .developDictionaryDetailName(escmBom.getDevFactory())//开发工厂
//                .imgUrlList(imgUrlList)//款式图
//                .specialProcess(escmBom.getSepProName())//特殊工艺
                .id(modelId)
                .sourceType(Source.ZZMES.getCode())
                .build();
        addDto.setTenantId(quarter.getTenantId());
        //系列
        handleSeriesData(addDto, Source.ZZMES);
        //款式分类
        handleStyleClassify(addDto, Source.ZZMES);
        //品牌
        if (StringUtils.isNotBlank(addDto.getBrandName()) && StringUtils.isBlank(addDto.getBrandId())) {
            DataBrandQueryDto dataBrandQueryDto = new DataBrandQueryDto();
            dataBrandQueryDto.setBrandName(addDto.getBrandName().trim());
            dataBrandQueryDto.setTenantId(quarter.getTenantId());
            DataBrandViewDto dataBrandViewDto = dataBrandClient.queryByModel(dataBrandQueryDto);
            if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
                addDto.setBrandId(dataBrandViewDto.getId());
            } else {
                throw new CheckedException("同步失败，找不到品牌：" + addDto.getBrandName());
            }

        }
        return addDto;
    }


    /**
     * 判断字符窜是否为0
     *
     * @param value 字符串
     * @return boolean
     */
    private boolean isZero(String value, String unit) {
        if (StrUtil.isBlank(value)) {
            return false;
        }
        if (!"KG".equals(unit) && !"公斤".equals(unit)) {
            return false;
        }
        try {
            return new BigDecimal(value).compareTo(BigDecimal.ZERO) == 0;
        } catch (Exception e) {
            return false;
        }
    }

    private void handleTopicData(ModelAddDto addDto, Source source) {
        if (StringUtils.isNotBlank(addDto.getTopicName()) && StringUtils.isBlank(addDto.getTopicId())) {
            DataTopicViewDto dataTopicViewDto = dataTopicClient.queryByModel(DataTopicQueryDto.builder()
                    .eqName(addDto.getTopicName()).build());
            if (ObjectUtil.isNotEmpty(dataTopicViewDto)) {
                addDto.setTopicId(dataTopicViewDto.getId());
            } else {
                addDto.setTopicId(dataTopicClient.add(DataTopicAddDto.builder()
                        .code(addDto.getTopicName())
                        .source(source.getCode())
                        .name(addDto.getTopicName())
                        .build()));
            }
        }
    }

    private void handleStyleClassify(ModelAddDto addDto, Source source) {
        if (StringUtils.isNotBlank(addDto.getStyleClassifyName()) && StringUtils.isBlank(addDto.getStyleClassifyId())) {
            DataStyleClassifyViewDto data = dataStyleClassifyClient.queryByModel(DataStyleClassifyQueryDto.builder()
                    .name(addDto.getStyleClassifyName()).build());
            if (ObjectUtil.isNotEmpty(data)) {
                addDto.setStyleClassifyId(data.getId());
            } else {
                addDto.setStyleClassifyId(dataStyleClassifyClient.add(DataStyleClassifyAddDto.builder()
                        .code(addDto.getStyleClassifyName())
                        .name(addDto.getStyleClassifyName())
                        .source(source.getCode())
                        .build()));
            }
        }
    }

    private void handleBusinessData(ModelAddDto addDto, Source source) {
        if (StringUtils.isNotBlank(addDto.getBusinessPieceName()) && StringUtils.isBlank(addDto.getBusinessPieceId())) {
            DataBusinessPieceViewDto data = dataBusinessPieceClient.queryByModel(DataBusinessPieceQueryDto.builder()
                    .eqName(addDto.getBusinessPieceName()).build());
            if (ObjectUtil.isNotEmpty(data)) {
                addDto.setBusinessPieceId(data.getId());
            } else {
                addDto.setBusinessPieceId(dataBusinessPieceClient.add(DataBusinessPieceAddDto.builder()
                        .code(addDto.getBusinessPieceName())
                        .name(addDto.getBusinessPieceName())
                        .source(source.getCode())
                        .build()));
            }
        }
    }

    private void handleSeriesData(ModelAddDto addDto, Source source) {
        if (StringUtils.isNotBlank(addDto.getSeriesName()) && StringUtils.isBlank(addDto.getSeriesId())) {
            DataSeriesViewDto data = dataSeriesClient.queryByModel(DataSeriesQueryDto.builder()
                    .name(addDto.getSeriesName()).build());
            if (ObjectUtil.isEmpty(data)) {
                List<DataSeriesAddDto> list = new ArrayList<>();
                DataSeriesAddDto build = DataSeriesAddDto.builder()
                        .code(addDto.getSeriesName())
                        .name(addDto.getSeriesName())
                        .source(source.getCode())
                        .build();
                build.setTenantId(addDto.getTenantId());
                list.add(build);
                dataSeriesClient.addOrUpdate(LoginHelper.getTenantId(), list);
                data = dataSeriesClient.queryByModel(DataSeriesQueryDto.builder()
                        .name(addDto.getSeriesName()).build());
            }

            addDto.setSeriesId(data.getId());
        }
    }


    private void handleFabricTypeDictionary(ModelAddDto addDto) {
        if (StringUtils.isNotBlank(addDto.getFabricTypeDictionaryDetailName()) && StringUtils.isBlank(addDto.getDevelopDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode())
                            .dictName(addDto.getFabricTypeDictionaryDetailName())
                            .build());
            if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
                dataDictionaryDetailViewDto = dataDictionaryDetailClient.add(DataDictionaryDetailAddDto.builder()
                        .dictCode(addDto.getFabricTypeDictionaryDetailName())
                        .dictName(addDto.getFabricTypeDictionaryDetailName())
                        .dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode())
                        .dictSort(0)
                        .build());

            }
            addDto.setFabricTypeDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode());
        }
    }

    private void handleDevelopDictionary(ModelAddDto addDto) {
        if (StringUtils.isNotBlank(addDto.getDevelopDictionaryDetailName()) && StringUtils.isBlank(addDto.getDevelopDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.DEVELOP_TYPE.getCode())
                            .dictName(addDto.getDevelopDictionaryDetailName())
                            .build());
            if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
                dataDictionaryDetailViewDto = dataDictionaryDetailClient.add(DataDictionaryDetailAddDto.builder()
                        .dictCode(addDto.getDevelopDictionaryDetailName())
                        .dictName(addDto.getDevelopDictionaryDetailName())
                        .dictionaryCode(SelectDataSource.DEVELOP_TYPE.getCode())
                        .dictSort(0)
                        .build());
            }
            addDto.setDevelopDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode());
        }
    }

    private void handleNeedleDictionary(ModelAddDto addDto) {
        if (StringUtils.isNotBlank(addDto.getKnitWovenDictionaryDetailName()) && StringUtils.isBlank(addDto.getKnitWovenDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.KNITTING.getCode())
                            .dictName(addDto.getKnitWovenDictionaryDetailName())
                            .build());
            if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
                dataDictionaryDetailViewDto = dataDictionaryDetailClient.add(DataDictionaryDetailAddDto.builder()
                        .dictCode(addDto.getKnitWovenDictionaryDetailName())
                        .dictName(addDto.getKnitWovenDictionaryDetailName())
                        .dictionaryCode(SelectDataSource.KNITTING.getCode())
                        .dictSort(0)
                        .build());
            }
            addDto.setKnitWovenDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode());
        }
    }

    private void handleUdClothingDictionary(ModelAddDto addDto) {
        if (StringUtils.isNotBlank(addDto.getUdClothingDictionaryDetailName())
                && StringUtils.isBlank(addDto.getUdClothingDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode())
                            .dictName(addDto.getUdClothingDictionaryDetailName())
                            .build());
            if (ObjectUtil.isEmpty(dataDictionaryDetailViewDto)) {
                dataDictionaryDetailViewDto = dataDictionaryDetailClient.add(DataDictionaryDetailAddDto.builder()
                        .dictCode(addDto.getUdClothingDictionaryDetailName())
                        .dictName(addDto.getUdClothingDictionaryDetailName())
                        .dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode())
                        .dictSort(0)
                        .build());
            }

            //BOM同步时，根据Upside_down字段内容为“套装”，自动标识“是否套装”字段为是。
            if (addDto.getUdClothingDictionaryDetailName().equals("套装")) {
                addDto.setSuitFlag(Boolean.TRUE);
            } else {
                addDto.setSuitFlag(Boolean.FALSE);
            }

            addDto.setUdClothingDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode());
        }
    }

    private void handleSexDictionary(ModelAddDto addDto) {
        if (StringUtils.isNotBlank(addDto.getSexDictionaryDetailName()) && StringUtils.isBlank(addDto.getSexDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.GENDER.getCode())
                            .dictName(addDto.getSexDictionaryDetailName())
                            .build());
            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                addDto.setSexDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode());
            } else {
                throw new CheckedException("同步失败，找不到" + SelectDataSource.GENDER.getName() + "：" + addDto.getSexDictionaryDetailName());
            }

        }
    }

    /**
     * @param modelViewDtoList 模型视图dto列表
     * @param colourGroupFlag  处理色域标识
     * @param imageFlag        处理颜色标识
     */
    private void initListResult(List<ModelViewDto> modelViewDtoList, boolean colourGroupFlag, boolean imageFlag, ModelQueryDto queryModelDto) {
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return;
        }

        //获取所有款式主键
        List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();

        //图片
        Map<String, List<WorkFile>> linkIdMap = new HashMap<>();
        if (imageFlag) {
            List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).linkIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(workFileList)) {
                linkIdMap = workFileList.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }
        }


        Map<String, List<ModelColourGroupViewDto>> modelIdListMap = new HashMap<>();
        if (colourGroupFlag) {
            List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
            List<ModelColourGroupViewDto> modelColourGroupViewDtoList = ModelColourGroupMapper.INSTANCE.entityList2ViewDtoList(modelColourGroupList);
            modelIdListMap = modelColourGroupViewDtoList.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));

        }

        //查询款式订单信息
        Map<String, List<OrderDetails>> styleIdOrderDetailsGroup = new HashMap<>();
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(orderDetails)) {
            styleIdOrderDetailsGroup = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getStyleId));
        }

        List<ModelWorkshopAllocation> allocationList = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().modelIdList(modelIdList)
                .dataWorkshopCode(DefaultWorkShop.WFYXH.getCode()).build());
        Map<String, List<ModelWorkshopAllocation>> allocationMap = null;
        if (CollUtil.isNotEmpty(allocationList)) {
            allocationMap = allocationList.stream().collect(Collectors.groupingBy(ModelWorkshopAllocation::getModelId));
        }

        // 查询工艺线路
        Map<String, List<ProcessRoute>> processRouteListMap = new HashMap<>();
        List<ProcessRoute> processRouteList = processRouteBiz.queryList(ProcessRouteQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(processRouteList)){
            processRouteListMap = processRouteList.stream().collect(Collectors.groupingBy(ProcessRoute::getModelId));
        }

        for (ModelViewDto modelViewDto : modelViewDtoList) {
            handleData(modelViewDto, modelIdListMap, linkIdMap, styleIdOrderDetailsGroup, allocationMap,processRouteListMap);
        }
    }

    private static void handleData(ModelViewDto modelViewDto, Map<String, List<ModelColourGroupViewDto>> modelIdListMap,
                                   Map<String, List<WorkFile>> linkIdMap, Map<String, List<OrderDetails>> styleIdOrderDetailsGroup,
                                   Map<String, List<ModelWorkshopAllocation>> allocationMap,Map<String, List<ProcessRoute>> processRouteListMap) {
        modelViewDto.setModelId(modelViewDto.getId());

        modelViewDto.setSourceTypeName(Source.getNameByCode(modelViewDto.getSourceType()));
        modelViewDto.setModelCodeStage(modelViewDto.getModelCode() + "(" + modelViewDto.getStageDictionaryDetailName() + ")");
        modelViewDto.setProcessRouteSyncStatusName(modelViewDto.getProcessRouteSyncStatus() ? "已同步" : "未同步");

        if (processRouteListMap.containsKey(modelViewDto.getId())){
            String processRouteSyncReturnMessage = processRouteListMap.get(modelViewDto.getId())
                    .stream()
                    .map(ProcessRoute::getSapSyncReturnMessage)
                    .filter(StrUtil::isNotBlank)
                    .distinct().collect(Collectors.joining("\n"));
            if (StrUtil.isNotBlank(processRouteSyncReturnMessage)){
                modelViewDto.setProcessRouteSyncReturnMessage(processRouteSyncReturnMessage);
            }
        }

        //色域
        List<ModelColourGroupViewDto> groupViewDtos = modelIdListMap.get(modelViewDto.getId());
        if (groupViewDtos != null) {
            modelViewDto.setModelColourGroupList(groupViewDtos);
        }
        //图片
        List<WorkFile> files = linkIdMap.get(modelViewDto.getId());
        if (CollUtil.isNotEmpty(files)) {
            List<String> urlList = files.stream().map(WorkFile::getUrl).toList();
            modelViewDto.setImgUrlList(urlList);
        }
        if (modelViewDto.getReproduceTimes() != null) {
            modelViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName() + "(复" + modelViewDto.getReproduceTimes() + ")");
        }


        //上市日期格式化处理 注:后期想用字符串查询条件 不好做区间处理
        if (modelViewDto.getListTime() != null) {
            LocalDateTime listTime = modelViewDto.getListTime();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            modelViewDto.setListDate(listTime.format(dateTimeFormatter));
        }


        //统计订单数量  -->  特殊功能来源
        if (CollUtil.isNotEmpty(styleIdOrderDetailsGroup)) {
            List<OrderDetails> orderDetails = styleIdOrderDetailsGroup.get(modelViewDto.getId());
            if (CollUtil.isNotEmpty(orderDetails)) {
                long sum = orderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum();
                modelViewDto.setOrderSumQuality(sum);
            }
        }
        if (CollUtil.isNotEmpty(allocationMap) && allocationMap.containsKey(modelViewDto.getId())) {
            List<ModelWorkshopAllocation> tmpAllocationList = allocationMap.get(modelViewDto.getId());
            ModelWorkshopAllocation modelWorkshopAllocation = tmpAllocationList.stream().max(Comparator.comparing(BaseEntity::getCreateTime)).orElse(null);
            if (modelWorkshopAllocation != null) {
                modelViewDto.setCraftsmanIdList(CollUtil.toList(modelWorkshopAllocation.getAccountUserId()));
                modelViewDto.setCraftsmanNameList(CollUtil.toList(modelWorkshopAllocation.getAccountUserName()));
            }
        }
    }


    /**
     * 处理转换对应的数据
     *
     * @param modelViewDto
     */
    private void handleViewDto(ModelViewDto modelViewDto) {

        //上市日期格式化处理 注:后期想用字符串查询条件 不好做区间处理
        if (modelViewDto.getListTime() != null) {
            LocalDateTime listTime = modelViewDto.getListTime();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            modelViewDto.setListDate(listTime.format(dateTimeFormatter));
        }

        //款式图片记录
        List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(workFileList)) {
            List<String> workFileUrlList = workFileList.stream().map(WorkFile::getUrl).toList();
            modelViewDto.setImgUrlList(workFileUrlList);
        }

        //算当前款式下所有订单数量的合计
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqStyleId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(orderDetails)) {
            modelViewDto.setOrderSumQuality(orderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum());
        }

    }

    /**
     * 处理新增数据
     *
     * @param addDto 新增dto
     */
    private void handleAddDto(ModelAddDto addDto) {

        //图片集
        if (CollUtil.isNotEmpty(addDto.getImgUrlList())) {
            List<WorkFileAddDto> fileAddDtoList = new ArrayList<>(addDto.getImgUrlList().size());
            for (String imgUrl : addDto.getImgUrlList()) {
                WorkFileAddDto workFileAddDto = WorkFileAddDto.builder().build();
                workFileAddDto.setLinkId(addDto.getId());
                workFileAddDto.setUrl(imgUrl);
                workFileAddDto.setFileNode(ProductFileNode.MODEL.getValue());
                workFileAddDto.setFileType(FileType.IMAGE.getCode());
                fileAddDtoList.add(workFileAddDto);
            }
            workFileBiz.batchAdd(fileAddDtoList);
        }


        //上市日期格式化处理 注:后期想用字符串查询条件 不好做区间处理
        handleListTime(addDto);
        //反查字典name
        //季度-字典表详情-name
        handleDictionaryName(addDto);


        //品牌
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(addDto.getBrandId());
        if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
            addDto.setBrandName(dataBrandViewDto.getBrandName());
        }
        //主题
        if (StrUtil.isNotBlank(addDto.getTopicId())) {
            DataTopicViewDto dataTopicViewDto = dataTopicClient.queryById(addDto.getTopicId());
            if (ObjectUtil.isNotEmpty(dataTopicViewDto)) {
                addDto.setTopicName(dataTopicViewDto.getName());
            }
        }

        //系列
        if (StrUtil.isNotBlank(addDto.getSeriesId())) {
            DataSeriesViewDto dataSeriesViewDto = dataSeriesClient.queryById(addDto.getSeriesId());
            if (ObjectUtil.isNotEmpty(dataSeriesViewDto)) {
                addDto.setSeriesName(dataSeriesViewDto.getName());
            }
        }

        //业务
        if (StrUtil.isNotBlank(addDto.getBusinessPieceId())) {
            DataBusinessPieceViewDto dataBusinessPieceViewDto = dataBusinessPieceClient.queryById(addDto.getBusinessPieceId());
            if (ObjectUtil.isNotEmpty(dataBusinessPieceViewDto)) {
                addDto.setBusinessPieceName(dataBusinessPieceViewDto.getName());
            }
        }

        //品名
        if (StrUtil.isNotBlank(addDto.getStyleClassifyId())) {
            DataStyleClassifyViewDto dataStyleClassifyViewDto = dataStyleClassifyClient.queryById(addDto.getStyleClassifyId());
            if (ObjectUtil.isNotEmpty(dataStyleClassifyViewDto)) {
                addDto.setStyleClassifyName(dataStyleClassifyViewDto.getName());
            }
        }

        //主身面料
        DataMaterialViewDto dataMaterialViewDto = null;
        if (addDto.getMainFabricId() != null) {
            dataMaterialViewDto = dataMaterialClient.queryById(addDto.getMainFabricId());
        }
        if (ObjectUtil.isNotEmpty(dataMaterialViewDto)) {
            addDto.setMainFabricName(dataMaterialViewDto.getName());
        }

    }

    private static void handleListTime(ModelAddDto addDto) {
        if (StrUtil.isNotBlank(addDto.getListDate())) {
            String listdate = addDto.getListDate();
            //时间拼接
            listdate = listdate + " 00:00:00";

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime localDateTime = LocalDateTime.parse(listdate, dateTimeFormatter);
            addDto.setListTime(localDateTime);
        }
    }

    private void handleDictionaryName(ModelAddDto addDto) {
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.QUARTER.getCode()).dictCode(addDto.getQuarterDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
            addDto.setQuarterDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
        }

        //阶段
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto1 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).dictCode(addDto.getStageDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto1)) {
            addDto.setStageDictionaryDetailName(dataDictionaryDetailViewDto1.getDictName());
        }
        //性别
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto2 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.GENDER.getCode()).dictCode(addDto.getSexDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto2)) {
            addDto.setSexDictionaryDetailName(dataDictionaryDetailViewDto2.getDictName());
        }

        //上下装
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto3 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode()).dictCode(addDto.getUdClothingDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto3)) {
            addDto.setUdClothingDictionaryDetailName(dataDictionaryDetailViewDto3.getDictName());
        }
        //针梭织
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto4 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).dictCode(addDto.getKnitWovenDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto4)) {
            addDto.setKnitWovenDictionaryDetailName(dataDictionaryDetailViewDto4.getDictName());
        }
        //开发工厂
        if (StrUtil.isNotBlank(addDto.getKnitWovenDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto5 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOP_TYPE.getCode()).dictCode(addDto.getKnitWovenDictionaryDetailCode()).build());
            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto5)) {
                addDto.setDevelopDictionaryDetailName(dataDictionaryDetailViewDto5.getDictName());
            }
        }

        //面料类型
        if (StrUtil.isNotBlank(addDto.getFabricTypeDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto6 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode()).dictCode(addDto.getFabricTypeDictionaryDetailCode()).build());
            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto6)) {
                addDto.setFabricTypeDictionaryDetailName(dataDictionaryDetailViewDto6.getDictName());
            }
        }
    }

    /**
     * 处理更新数据
     *
     * @param modifyDto 更新dto
     */
    private void handleUpdateDto(ModelModifyDto modifyDto) {

        //校验款号+阶段+季度 是否重复id

        //图片集合变更
        if (CollUtil.isNotEmpty(modifyDto.getImgUrlList())) {
            List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(modifyDto.getId()).build());
            if (CollUtil.isNotEmpty(workFileList)) {
                List<String> workFileIdList = workFileList.stream().map(WorkFile::getId).toList();
                workFileBiz.removeBatchByIds(workFileIdList);
            }

            List<WorkFileAddDto> fileAddDtoList = new ArrayList<>(modifyDto.getImgUrlList().size());
            for (String imgUrl : modifyDto.getImgUrlList()) {
                WorkFileAddDto workFileAddDto = WorkFileAddDto.builder().build();
                workFileAddDto.setLinkId(modifyDto.getId());
                workFileAddDto.setUrl(imgUrl);
                workFileAddDto.setFileNode(ProductFileNode.MODEL.getValue());
                workFileAddDto.setFileType(FileType.IMAGE.getCode());
                fileAddDtoList.add(workFileAddDto);
            }
            workFileBiz.batchAdd(fileAddDtoList);
        }


        //上市日期格式化处理 注:后期想用字符串查询条件 不好做区间处理
        if (StrUtil.isNotBlank(modifyDto.getListDate())) {
            String listdate = modifyDto.getListDate();
            //时间拼接
            listdate = listdate + " 00:00:00";

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime localDateTime = LocalDateTime.parse(listdate, dateTimeFormatter);
            modifyDto.setListTime(localDateTime);
        }

        //反查字典name
        handleDictionaryName(modifyDto);
        //品牌
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(modifyDto.getBrandId());
        if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
            modifyDto.setBrandName(dataBrandViewDto.getBrandName());
        }
        //品名
        DataStyleClassifyViewDto dataStyleClassifyViewDto = dataStyleClassifyClient.queryById(modifyDto.getStyleClassifyId());
        if (ObjectUtil.isNotEmpty(dataStyleClassifyViewDto)) {
            modifyDto.setStyleClassifyName(dataStyleClassifyViewDto.getName());
        }

        //主题
        if (StrUtil.isNotBlank(modifyDto.getTopicId())) {
            DataTopicViewDto dataTopicViewDto = dataTopicClient.queryById(modifyDto.getTopicId());
            if (ObjectUtil.isNotEmpty(dataTopicViewDto)) {
                modifyDto.setTopicName(dataTopicViewDto.getName());
            }
        }

        //系列
        if (StrUtil.isNotBlank(modifyDto.getSeriesId())) {
            DataSeriesViewDto dataSeriesViewDto = dataSeriesClient.queryById(modifyDto.getSeriesId());
            if (ObjectUtil.isNotEmpty(dataSeriesViewDto)) {
                modifyDto.setSeriesName(dataSeriesViewDto.getName());
            }
        }

        //业务
        DataBusinessPieceViewDto dataBusinessPieceViewDto = dataBusinessPieceClient.queryById(modifyDto.getBusinessPieceId());
        if (ObjectUtil.isNotEmpty(dataBusinessPieceViewDto)) {
            modifyDto.setBusinessPieceName(dataBusinessPieceViewDto.getName());
        }
        //主身面料
        DataMaterialViewDto dataMaterialViewDto = null;
        if (modifyDto.getMainFabricId() != null) {
            dataMaterialViewDto = dataMaterialClient.queryById(modifyDto.getMainFabricId());
        }
        if (ObjectUtil.isNotEmpty(dataMaterialViewDto)) {
            modifyDto.setMainFabricName(dataMaterialViewDto.getName());
        }
    }

    private void handleDictionaryName(ModelModifyDto modifyDto) {
        //季度-字典表详情-name
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.QUARTER.getCode()).dictCode(modifyDto.getQuarterDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
            modifyDto.setQuarterDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
        }
        //阶段
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto1 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).dictCode(modifyDto.getStageDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto1)) {
            modifyDto.setStageDictionaryDetailName(dataDictionaryDetailViewDto1.getDictName());
        }
        //性别
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto2 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.GENDER.getCode()).dictCode(modifyDto.getSexDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto2)) {
            modifyDto.setSexDictionaryDetailName(dataDictionaryDetailViewDto2.getDictName());
        }
        //上下装
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto3 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode()).dictCode(modifyDto.getUdClothingDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto3)) {
            modifyDto.setUdClothingDictionaryDetailName(dataDictionaryDetailViewDto3.getDictName());
        }
        //针梭织
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto4 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).dictCode(modifyDto.getKnitWovenDictionaryDetailCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto4)) {
            modifyDto.setKnitWovenDictionaryDetailName(dataDictionaryDetailViewDto4.getDictName());
        }
        //开发工厂
        if (StrUtil.isNotBlank(modifyDto.getKnitWovenDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto5 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOP_TYPE.getCode()).dictCode(modifyDto.getKnitWovenDictionaryDetailCode()).build());
            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto5)) {
                modifyDto.setDevelopDictionaryDetailName(dataDictionaryDetailViewDto5.getDictName());
            }
        }

        //面料类型
        if (StrUtil.isNotBlank(modifyDto.getFabricTypeDictionaryDetailCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto6 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode()).dictCode(modifyDto.getFabricTypeDictionaryDetailCode()).build());
            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto6)) {
                modifyDto.setFabricTypeDictionaryDetailName(dataDictionaryDetailViewDto6.getDictName());
            }
        }
    }


    /**
     * 处理款式色域
     *
     * @param addDto 款式
     * @param uuid   自动生成id
     */
    private void addModelColourList(ModelAddDto addDto, String uuid) {
        List<ModelColourGroupAddDto> modelColourList = addDto.getModelColourList();

        //feign调用字典数据映射
        List<String> dictionaryDetailCodeList = modelColourList.stream().map(ModelColourGroupAddDto::getColourDictionaryDetailCode).distinct().toList();
        //色域
        Map<String, DataDictionaryDetailViewDto> detailViewDtoMap = null;
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.COLOUR_GROUP.getCode())
                .dictCodeList(dictionaryDetailCodeList).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtoList)) {
            detailViewDtoMap = dataDictionaryDetailViewDtoList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, Function.identity()));
        }

        //校验色组是否重复了
        if (modelColourList.stream().map(ModelColourGroupAddDto::getColourDictionaryDetailCode).distinct().count() != modelColourList.size()) {
            throw new ServiceException("所选色组重复");
        }

        int sort = 1;
        for (ModelColourGroupAddDto modelColourGroupAddDto : modelColourList) {

            //反查色域名称
            if (detailViewDtoMap != null) {
                DataDictionaryDetailViewDto dataDictionaryDetailViewDto = detailViewDtoMap.get(modelColourGroupAddDto.getColourDictionaryDetailCode());
                if (dataDictionaryDetailViewDto != null) {
                    modelColourGroupAddDto.setColourDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                }
            }

            modelColourGroupAddDto.setModelId(uuid);
            modelColourGroupAddDto.setSort(sort);
            if (StrUtil.isNotBlank(modelColourGroupAddDto.getArticleNoAlias())) {
                modelColourGroupAddDto.setColourArticleNo(addDto.getModelCode() + modelColourGroupAddDto.getArticleNoAlias());
            } else {
                modelColourGroupAddDto.setColourArticleNo(addDto.getModelCode() + "-" + Integer.parseInt(modelColourGroupAddDto.getColourDictionaryDetailCode()));
            }

            modelColourGroupAddDto.setOldArticleNo(modelColourGroupAddDto.getColourArticleNo());
            modelColourGroupAddDto.setTenantId(addDto.getTenantId());
            modelColourGroupAddDto.setCreateName(addDto.getCreateName());
            modelColourGroupAddDto.setCreator(addDto.getCreator());
            modelColourGroupAddDto.setCreateTime(addDto.getCreateTime());
            modelColourGroupAddDto.setUpdateName(addDto.getUpdateName());
            modelColourGroupAddDto.setUpdater(addDto.getUpdater());
            modelColourGroupAddDto.setUpdateTime(addDto.getUpdateTime());
            modelColourGroupAddDto.setIndexPartCode(PartCodeStatus.INDEX.getValue());

            sort++;
        }
        modelColourGroupBiz.batchAdd(modelColourList);
    }

    /**
     * 处理新增款式尺码信息
     *
     * @param addDto 新增dto
     * @param uuid   uuid
     */
    private void addModelSizeList(ModelAddDto addDto, String uuid) {
        List<ModelSizeAddDto> modelSizeList = addDto.getModelSizeList();

        //校验是否是多个尺码类型


        //基础数据-尺码id
        List<String> dataSizeIdList = modelSizeList.stream().map(ModelSizeAddDto::getDataSizeId).distinct().toList();
        //尺码映射
        Map<String, DataSizeViewDto> dataSizeViewDtoMap = dataSizeClient.queryMapByIds(dataSizeIdList);
        if (dataSizeViewDtoMap == null) {
            return;
        }
        // 根据 dataSizeViewDtoMap 中的 sort 值对 modelSizeList 进行排序
        modelSizeList.sort((o1, o2) -> {
            DataSizeViewDto dto1 = dataSizeViewDtoMap.get(o1.getDataSizeId());
            DataSizeViewDto dto2 = dataSizeViewDtoMap.get(o2.getDataSizeId());
            if (dto1 == null && dto2 == null) {
                return 0;
            }
            if (dto1 == null) {
                return 1;
            }
            if (dto2 == null) {
                return -1;
            }
            // 假设 DataSizeViewDto 有 getSort() 方法，如没有请根据实际字段调整
            return Integer.compare(dto1.getSort(), dto2.getSort());
        });

        int sort = 1;
        HashSet<String> hashSet = new HashSet<>();
        for (ModelSizeAddDto modelSizeAddDto : modelSizeList) {
            DataSizeViewDto dataSizeViewDto = dataSizeViewDtoMap.get(modelSizeAddDto.getDataSizeId());
            if (dataSizeViewDto != null) {
                modelSizeAddDto.setModelId(uuid);
                modelSizeAddDto.setSizeDictionaryDetailCode(dataSizeViewDto.getSizeType());
                //新增尺码类型到set集合,最后校验多少种尺码类型，只能传一种类型
                hashSet.add(dataSizeViewDto.getSizeType());
                modelSizeAddDto.setSizeDictionaryDetailName(dataSizeViewDto.getSizeTypeName());
                modelSizeAddDto.setDataSizeName(dataSizeViewDto.getName());
                modelSizeAddDto.setSort(sort);
                sort++;
            }
        }
        if (hashSet.size() > 1) {
            throw new CheckedException("款式尺码类型只能选择一种");
        }
        modelSizeBiz.batchAdd(modelSizeList);
    }

    private void addOrUpdateModelSizeList(ModelModifyDto modifyDto) {
        //查询对应的款式色域信息
        List<String> delModelSizeIdList = new ArrayList<>();
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(modelSizes)) {
            delModelSizeIdList = modelSizes.stream().map(ModelSize::getId).collect(Collectors.toList());
        }


        List<ModelSizeModifyDto> modelSizeList = modifyDto.getModelSizeList();
        //基础数据-尺码id
        List<String> dataSizeIdList = modelSizeList.stream().map(ModelSizeModifyDto::getDataSizeId).distinct().toList();
        //尺码映射
        Map<String, DataSizeViewDto> dataSizeViewDtoMap = dataSizeClient.queryMapByIds(dataSizeIdList);
        if (dataSizeViewDtoMap == null) {
            return;
        }
        int sort = 1;
        HashSet<String> hashSet = new HashSet<>();
        List<ModelSizeModifyDto> modifySizeDtoLsit = new ArrayList<>();
        List<ModelSizeAddDto> addSizeDtoLsit = new ArrayList<>();
        for (ModelSizeModifyDto modelSizeModifyDto : modelSizeList) {
            DataSizeViewDto dataSizeViewDto = dataSizeViewDtoMap.get(modelSizeModifyDto.getDataSizeId());
            if (dataSizeViewDto != null) {
                modelSizeModifyDto.setSizeDictionaryDetailCode(dataSizeViewDto.getSizeType());
                //新增尺码类型到set集合,最后校验多少种尺码类型，只能传一种类型
                hashSet.add(dataSizeViewDto.getSizeType());
                modelSizeModifyDto.setSizeDictionaryDetailName(dataSizeViewDto.getSizeTypeName());
                modelSizeModifyDto.setDataSizeName(dataSizeViewDto.getName());
                modelSizeModifyDto.setSort(sort);
            }


            if (modelSizeModifyDto.getId() != null) {
                delModelSizeIdList.remove(modelSizeModifyDto.getId());
                modifySizeDtoLsit.add(modelSizeModifyDto);
            } else {
                ModelSizeAddDto modelSizeAddDto = ModelSizeMapper.INSTANCE.modifyDto2AddDto(modelSizeModifyDto);
                modelSizeAddDto.setModelId(modifyDto.getId());
                modelSizeAddDto.setSort(sort);
                addSizeDtoLsit.add(modelSizeAddDto);
            }
            sort++;
        }

        if (hashSet.size() > 1) {
            throw new CheckedException("款式尺码类型只能选择一种");
        }

        if (CollUtil.isNotEmpty(modifySizeDtoLsit)) {
            modelSizeBiz.batchUpdate(modifySizeDtoLsit);
        }

        if (CollUtil.isNotEmpty(addSizeDtoLsit)) {
            modelSizeBiz.batchAdd(addSizeDtoLsit);
        }
        //删除对应的尺码信息
        if (CollUtil.isNotEmpty(delModelSizeIdList)) {
            modelSizeBiz.removeBatchByIds(delModelSizeIdList);
        }
    }

    /**
     * 新增或者修改款式色域集合
     *
     * @param modifyDto
     */
    private void addOrUpdateModelColourList(ModelModifyDto modifyDto) {


        //查询对应的款式色域信息
        List<String> delModelColourIdList = new ArrayList<>();
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            delModelColourIdList = modelColourGroups.stream().map(ModelColourGroup::getId).collect(Collectors.toList());
        }


        List<ModelColourGroupModifyDto> modelColourList = modifyDto.getModelColourGroupList();
        //feign调用字典数据映射
        List<String> dictionaryDetailCodeList = modelColourList.stream().map(ModelColourGroupModifyDto::getColourDictionaryDetailCode).distinct().toList();
        //色域
        Map<String, DataDictionaryDetailViewDto> detailViewDtoMap = null;
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.COLOUR_GROUP.getCode())
                .dictCodeList(dictionaryDetailCodeList).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtoList)) {
            detailViewDtoMap = dataDictionaryDetailViewDtoList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, Function.identity()));
        }

        //校验色组是否重复
        if (modelColourList.stream().map(ModelColourGroupModifyDto::getColourDictionaryDetailCode).distinct().count() != modelColourList.size()) {
            throw new ServiceException("所选色组重复");
        }
        //注明：如果删除中间的，不会重新排序，只会延后递增
        int sort = delModelColourIdList.size() + 1;
        for (ModelColourGroupModifyDto modelColourGroupModifyDto : modelColourList) {

            //色域
            //反查色域名称
            if (detailViewDtoMap != null) {
                DataDictionaryDetailViewDto dataDictionaryDetailViewDto = detailViewDtoMap.get(modelColourGroupModifyDto.getColourDictionaryDetailCode());
                if (dataDictionaryDetailViewDto != null) {
                    modelColourGroupModifyDto.setColourDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                }
            }

            if (StrUtil.isNotBlank(modelColourGroupModifyDto.getId())) {
                delModelColourIdList.remove(modelColourGroupModifyDto.getId());

                modelColourGroupBiz.update(modelColourGroupModifyDto);
            } else {
                ModelColourGroupAddDto colourGroupAddDto = ModelColourGroupAddDto.builder().build();
                colourGroupAddDto.setModelId(modifyDto.getId());
                colourGroupAddDto.setColourDetails(modelColourGroupModifyDto.getColourDetails());
                colourGroupAddDto.setSort(sort);
                colourGroupAddDto.setColourArticleNo(modifyDto.getModelCode() + "-" + Integer.parseInt(modelColourGroupModifyDto.getColourDictionaryDetailCode()));
                colourGroupAddDto.setOldArticleNo(colourGroupAddDto.getColourArticleNo());
                colourGroupAddDto.setColourDictionaryDetailName(modelColourGroupModifyDto.getColourDictionaryDetailName());
                colourGroupAddDto.setColourDictionaryDetailCode(modelColourGroupModifyDto.getColourDictionaryDetailCode());
                modelColourGroupBiz.add(colourGroupAddDto);
            }
            sort++;
        }
        //删除对应的色域信息
        if (CollUtil.isNotEmpty(delModelColourIdList)) {
            modelColourGroupBiz.removeBatchByIds(delModelColourIdList);
        }
    }


    /**
     * 混合趋势表
     *
     * @param modelDto 模型dto
     */
    private void mixTrendTable(ModelViewDto modelDto) {
        //List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(modelDto.getId()).build());

        JSONObject returnObj = JSONUtil.createObj();
        //拼接表头
        JSONArray columnsArray = JSONUtil.createArray();
        //货号
        columnsArray.add(mixColumnObject("articleNo", "货号"));
        //颜色
        columnsArray.add(mixColumnObject("color", "颜色"));
        //金额
        HashMap<String, Object> fieldPropsMap = new HashMap<>();
        fieldPropsMap.put("needFloat", Boolean.TRUE);
        fieldPropsMap.put("min", 0);
        columnsArray.add(mixColumnPointObject("amount", "金额", "number", fieldPropsMap));
        //尺码
        int i = 1;
        List<String> sizeDataIndex = new ArrayList<>();
        for (ModelSizeViewDto viewDto : modelDto.getModelSizeList()) {
            fieldPropsMap = new HashMap<>();
            fieldPropsMap.put("complexBool", Boolean.TRUE);
            fieldPropsMap.put("min", 0);
            columnsArray.add(mixColumnPointObject("size" + i, viewDto.getDataSizeName(), "number", fieldPropsMap));
            sizeDataIndex.add("size" + i);
            i++;
        }

        returnObj.set("columns", columnsArray);
        //拼接数据
        JSONArray dataSourceArray = JSONUtil.createArray();
        if (CollUtil.isNotEmpty(modelDto.getModelColourGroupList())) {
            for (ModelColourGroupViewDto groupViewDto : modelDto.getModelColourGroupList()) {
                JSONObject tmpDataSource = JSONUtil.createObj();
                tmpDataSource.set("articleNo", groupViewDto.getColourArticleNo());
                tmpDataSource.set("color", groupViewDto.getColourDetails());
                for (String dataIndex : sizeDataIndex) {
                    tmpDataSource.set(dataIndex, 0);
                }
                dataSourceArray.add(tmpDataSource);
            }
        }
        returnObj.set("dataSource", dataSourceArray);

        modelDto.setTrendsTable(returnObj);
    }

    /**
     * 拼接表头对象
     *
     * @param dataIndex 数据索引
     * @param name      名称
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObject(String dataIndex, String name) {
        JSONObject obj = JSONUtil.createObj();
        obj.set("dataIndex", dataIndex);
        obj.set("title", name);
        return obj;
    }

    /**
     * 拼装需要输出等格式的动态表格拼装
     *
     * @param dataIndex  数据索引
     * @param name       名称
     * @param valueType  值类型
     * @param fieldProps 野外道具
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnPointObject(String dataIndex, String name, String valueType, Map<String, Object> fieldProps) {
        JSONObject obj = this.mixColumnObject(dataIndex, name);
        obj.set("valueType", valueType);
        JSONObject fieldProp = JSONUtil.createObj();
        if (CollUtil.isNotEmpty(fieldProps)) {
            fieldProp.putAll(fieldProps);
        }
        obj.set("fieldProps", fieldProp);
        return obj;
    }

    /**
     * 创建款式工序分析任务
     *
     * @param modelId 型号id
     */
    private void createAnalysisJob(String modelId, String modelCode) {
        ModelAnalysisAddDto analysisAddDto = new ModelAnalysisAddDto();
        analysisAddDto.setModelId(modelId);
        analysisAddDto.setModelCode(modelCode);
        modelAnalysisService.createSysModelAnalysis(analysisAddDto);
    }

    /**
     * 获取模型代码下拉框
     *
     * @param queryModelDto 查询模型dto
     * @return {@link RestResult }<{@link List }<{@link ColorMeasure }>>
     */
    @Override
    public RestResult<List<ColorMeasure>> optionsModelCode(ModelQueryDto queryModelDto) {
        queryModelDto.setSortColumn("-createTime");
        List<Model> modelList = modelBiz.queryList(queryModelDto);
        if (CollUtil.isEmpty(modelList)) {
            return RestResult.success(new ArrayList<>());
        }

        List<ColorMeasure> list = modelList.stream()
                .filter(distinctByKey(Model::getModelCode)).map(model -> ColorMeasure.builder()
                        .code(model.getId()).name(model.getModelCode()).build()).toList();

        return RestResult.success(list);
    }


    /**
     * 批量更新套装
     *
     * @param modelModifyDto 模型修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean taBatchUpdateSuit(ModelModifyDto modelModifyDto) {
        // 查询当前的款式模型
        List<Model> modelList = modelBiz.queryList(ModelQueryDto
                .builder().idList(modelModifyDto.getIdList()).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("查询款式失败");
        }

        List<Model> updateModelList = modelList.stream()
                .map(model -> Model.builder()
                        .id(model.getId())
                        .suitFlag(modelModifyDto.getSuitFlag())
                        .build())
                .toList();
        return modelBiz.updateBatchById(updateModelList);
    }

    /**
     * 集合去重
     *
     * @param keyExtractor 键提取器
     * @return {@link Predicate }<{@link T }>
     */
    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }


    /**
     *  查询关联模型
     *
     * @param queryModelDto 查询模型dto
     * @return {@link RestResult }<{@link List }<{@link RelationModelGetVo }>>
     */
    @Override
    public RestResult<List<RelationModelGetVo>> queryRelationModelPage(ModelQueryDto queryModelDto) {
        if (initModelQuery(queryModelDto)) {
            return RestResult.success(null);
        }

        PageInfo<ModelViewDto> modelViewDtoPageInfo = modelBiz.queryModelPage(queryModelDto);
        if (modelViewDtoPageInfo == null) {
            return RestResult.success(null);
        }

        List<ModelViewDto> infoList = modelViewDtoPageInfo.getList();
        List<RelationModelGetVo> relationModelGetVoList = new ArrayList<>();
        Map<String, Model> modelMap = getModelMap(infoList);
        for (ModelViewDto viewDto : infoList) {
            RelationModelGetVo modelGetVo = RelationModelGetVo.builder()
                    .id(viewDto.getId())
                    .modelCode(viewDto.getModelCode())
                    .modelStage(viewDto.getStageDictionaryDetailName())
                    .modelQuarter(viewDto.getQuarterDictionaryDetailName())
                    .build();
            Model model = modelMap.get(viewDto.getRelationModelId());
            if (model != null) {
                modelGetVo.setBulkModelCode(model.getModelCode())
                        .setRelationModelId(model.getId())
                        .setBulkModelStage(model.getStageDictionaryDetailName())
                        .setBulkModelQuarter(model.getQuarterDictionaryDetailName());
            }
            relationModelGetVoList.add(modelGetVo);
        }
        Page page = PageMapper.INSTANCE.mapping(modelViewDtoPageInfo);
        return RestResult.success(relationModelGetVoList, page);
    }

    /**
     * 外单关联大货款式
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean relationModel(ModelModifyDto modifyDto) {
        // 外单主键
        String modelId = modifyDto.getId();
        // 大货款式id
        String relationModelId = modifyDto.getRelationModelId();
        checkModel(modelId, relationModelId);
        ModelModifyDto modify = ModelModifyDto.builder()
                .id(modelId)
                .relationModelId(relationModelId)
                .relationModelFlag(true)
                .build();
        return modelBiz.update(modify);
    }

    private void checkModel(String modelId, String relationModelId) {
        if (StrUtil.isBlank(modelId) || StrUtil.isBlank(relationModelId)) {
            throw new ServiceException("参数错误：外单主键和大货主键必填");
        }
        if (Objects.equals(modelId, relationModelId)) {
            throw new ServiceException("参数错误：外单主键和大货主键不能相同");
        }
        // 获取大货款式
        Model bulkModel = modelBiz.queryById(relationModelId);
        if (bulkModel == null) {
            throw new ServiceException("查询大货款式失败");
        }

        // 获取外单
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("查询外单失败");
        }

        if (!Objects.equals(bulkModel.getUdClothingDictionaryDetailCode(), model.getUdClothingDictionaryDetailCode())) {
            throw new ServiceException("外单和大货款式的上下装类型不匹配：" + "外单款式：" + model.getUdClothingDictionaryDetailName() + "，大货款式：" +
                    bulkModel.getUdClothingDictionaryDetailName());
        }

        // 外单已经关联了大货款式的话就提示
        if (model.getRelationModelFlag()) {
            throw new ServiceException("外单已经关联了大货款式,请先删除在新增！");
        }
    }

    /**
     *  取消关联模型
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean unRelationModel(ModelModifyDto modifyDto) {
        // 外单主键
        String modelId = modifyDto.getId();
        // 查询款式信息
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("款式信息不存在");
        }
        if (!model.getRelationModelFlag()) {
            throw new ServiceException("款式未关联大货款式");
        }

        ModelModifyDto modify = ModelModifyDto.builder()
                .id(modelId)
                .relationModelId("")
                .relationModelFlag(false)
                .build();
        return modelBiz.update(modify);
    }

    /**
     *  导入关联模型
     *
     * @param file  文件
     * @return {@link RestResult }<{@link String }>
     */
    @Override
    public Boolean importRelation(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiRelationModelVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiRelationModelVo.class, params);
            if (CollUtil.isEmpty(importList)) {
                throw new ServiceException("导入Excel数据为空");
            }
        } catch (Exception e) {
            log.error("外单关联大货导入失败：{}", e.getMessage());
            throw new ServiceException("导入Excel出错");
        }
        List<Model> updateList = new ArrayList<>();
        updateRelationModel(importList, updateList);
        if (CollUtil.isEmpty(updateList)) {
            throw new ServiceException("没有需要修改的关联模型");
        }
        return modelBiz.updateBatchById(updateList);
    }

    /**
     *  根据款式查询套装标识
     *
     * @param queryModelDto 查询dto
     * @return {@link RestResult }<{@link ColorMeasure }>
     */
    @Override
    public RestResult<List<ColorMeasure>> querySuit(ModelQueryDto queryModelDto) {
        String modelId = queryModelDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            return RestResult.success(Collections.emptyList());
        }

        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            return RestResult.success(Collections.emptyList());
        }

        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(
                ModelColourGroupQueryDto.builder().modelId(modelId).build());

        if (CollUtil.isEmpty(colourGroupList)) {
            return RestResult.success(Collections.emptyList());
        }

        List<ColorMeasure> result = colourGroupList.stream()
                .map(ModelColourGroup::getSuit).filter(StrUtil::isNotBlank).distinct()
                .map(suit -> ColorMeasure.builder().code(suit).name(suit).build()).collect(Collectors.toList());

        return RestResult.success(result);
    }

    /**
     *  修改关联模型
     *
     * @param importList 导入列表
     * @param updateList 修改列表
     */
    private void updateRelationModel(List<EasyPoiRelationModelVo> importList, List<Model> updateList) {
        // 提取对应的款号信息
        List<Model> modelList = getModelList(importList);
        Map<String, List<Model>> modelGroup = new HashMap<>();
        Map<String, Model> bulkModelCache = new HashMap<>();
        modelList.forEach(model -> {
            modelGroup.computeIfAbsent(model.getModelCode(), k -> new ArrayList<>()).add(model);
            bulkModelCache.merge(model.getModelCode(), model, (old, newModel) ->
                            newModel.getCreateTime().isAfter(old.getCreateTime()) ? newModel : old);
        });

        int index = 1;
        List<String> errorList = new ArrayList<>();
        for (EasyPoiRelationModelVo modelVo : importList) {
            index++;
            String modelCode = StrUtil.trim(modelVo.getModelCode());
            if (StrUtil.isBlank(modelCode)) {
                break;
            }
            String bulkModelCode = StrUtil.trim(modelVo.getBulkModelCode());
            if (Objects.equals(modelCode, bulkModelCode)) {
                errorList.add("第" + index + "行，外单款号与大货款号不能一致");
                continue;
            }
            // 获取外单款式信息
            List<Model> models = modelGroup.get(modelCode);
            if (CollUtil.isEmpty(models)) {
                errorList.add("第" + index + "行，外单款号不存在");
                continue;
            }

            // 大货款式信息按照创建时间进行倒叙然后取第一个
            Model bulkModel = bulkModelCache.get(bulkModelCode);
            if (bulkModel == null) {
                errorList.add("第" + index + "行，大货款式款号不存在");
                continue;
            }

            String code = bulkModel.getUdClothingDictionaryDetailCode();
            for (Model model : models) {
                if (!Objects.equals(model.getUdClothingDictionaryDetailCode(), code)) {
                    errorList.add("第" + index + "行，外单与大货对应的上下装类型不一致");
                    continue;
                }
                updateList.add(Model.builder().id(model.getId())
                        .relationModelId(bulkModel.getId()).relationModelFlag(true).build());
            }
        }
        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(CollUtil.join(errorList, "\n"));
        }
    }

    /**
     *  获取款号列表信息
     *
     * @param importList 导入列表
     * @return {@link List }<{@link Model }>
     */
    private List<Model> getModelList(List<EasyPoiRelationModelVo> importList) {
        Set<String> modelCodeSet = getModelCodeSet(importList);
        if (CollUtil.isEmpty(modelCodeSet)) {
            throw new ServiceException("款号为空，请检查");
        }
        // 查询对应的阶段信息
        List<String> dictCodeList = getDictCodeList();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()
                .modelCodeList(new ArrayList<>(modelCodeSet)).notStageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("查询款号失败");
        }
        return modelList;
    }

    /**
     *  获取款号列表信息
     *
     * @param importList 导入列表
     * @return {@link Set }<{@link String }>
     */
    private Set<String> getModelCodeSet(List<EasyPoiRelationModelVo> importList) {
        Set<String> modelCodeSet = new HashSet<>();
        for (EasyPoiRelationModelVo modelVo : importList) {
            if (StrUtil.isBlank(modelVo.getModelCode())) {
                break;
            }
            // 去除前后空格
            modelCodeSet.add(StrUtil.trim(modelVo.getModelCode()));
            if (StrUtil.isNotBlank(modelVo.getBulkModelCode())) {
                modelCodeSet.add(StrUtil.trim(modelVo.getBulkModelCode()));
            }
        }
        return modelCodeSet;
    }

    /**
     * 初始化查询
     *
     * @param queryModelDto 查询dto
     * @return boolean
     */
    private boolean initModelQuery(ModelQueryDto queryModelDto) {
        if (StrUtil.isNotBlank(queryModelDto.getBulkModelCode())) {
            // 查询关联模型
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCode(queryModelDto.getBulkModelCode()).build());
            if (CollUtil.isEmpty(modelList)) {
                return true;
            }
            queryModelDto.setRelationModelIdList(modelList.stream().map(Model::getId).toList());
        }
        queryModelDto.setRelationModelFlag(true);
        return false;
    }

    /**
     *  获取模型映射
     *
     * @param infoList 模型视图列表
     * @return {@link Map }<{@link String }, {@link Model }>
     */
    private Map<String, Model> getModelMap(List<ModelViewDto> infoList) {
        List<String> modelIdList = infoList.stream().map(ModelViewDto::getRelationModelId).toList();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isEmpty(modelList)) {
            return new HashMap<>();
        }
        return modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
    }
}
