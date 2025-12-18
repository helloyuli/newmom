package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.QualityTestProjectClient;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.crop.QualityTypeCode;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.PreSampleMaterialManagementClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmAntaModelFabricProgressDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelAccessoriesProgressDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelFabricProgressDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryDetailSizeDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskBomMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskBomGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskBomQueryVo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 开发订单打样物料数据 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Service
public class ModelSamplingTaskBomServiceImpl implements ModelSamplingTaskBomService {


    private final ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelPrintEmbroideryBiz modelPrintEmbroideryBiz;
    private final ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;
    private final ModelSamplingTaskQualityBiz modelSamplingTaskQualityBiz;
    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private ThirdEScmClient thirdEScmClient;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private MaterialBiz materialBiz;

    @Resource
    private QualityTestProjectClient qualityTestProjectClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ModelDevelopOrderGroupBiz groupBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private PreSampleMaterialManagementClient preSampleMaterialManagementClient;

    @Autowired
    public ModelSamplingTaskBomServiceImpl(ModelSamplingTaskBomBiz modelSamplingTaskBomBiz, ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz, ModelSamplingTaskBiz modelSamplingTaskBiz, ModelPrintEmbroideryBiz modelPrintEmbroideryBiz, ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz, ModelSamplingTaskQualityBiz modelSamplingTaskQualityBiz) {
        this.modelSamplingTaskBomBiz = modelSamplingTaskBomBiz;
        this.modelSamplingTaskProocessBiz = modelSamplingTaskProocessBiz;
        this.modelSamplingTaskBiz = modelSamplingTaskBiz;
        this.modelPrintEmbroideryBiz = modelPrintEmbroideryBiz;
        this.modelSamplingTaskEmbroideryBiz = modelSamplingTaskEmbroideryBiz;
        this.modelSamplingTaskQualityBiz = modelSamplingTaskQualityBiz;
    }

    /**
     * 修改开发订单打样物料数据
     *
     * @param modifyDto 修改开发订单打样物料数据参数
     * @return 修改结果
     */
    @Override
    public Boolean update(ModelSamplingTaskBomModifyDto modifyDto) {
        //修改开发订单打样物料数据
        Boolean updateFlag = modelSamplingTaskBomBiz.update(modifyDto);

        //判断配套是否已已配套
        if (modifyDto.getDeliveryDate() != null) {
            ModelSamplingTaskBom samplingTaskBom = modelSamplingTaskBomBiz.queryById(modifyDto.getId());
            String sampleingTaskId = samplingTaskBom.getSampleingTaskId();
            //处理配套完成状态进度处理
            handleCompleteTaskFlag(sampleingTaskId);

            //每次修改需要计算当前物料所以的库存
            if (samplingTaskBom.getDeliveryQty() != null) {
                List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().combinationSummary(samplingTaskBom.getCombinationSummary()).build());
                if (CollUtil.isNotEmpty(modelSamplingTaskBoms)) {
                    BigDecimal deliveryQtySum = modelSamplingTaskBoms.stream().filter(f -> f.getDeliveryQty() != null).map(ModelSamplingTaskBom::getDeliveryQty).reduce(BigDecimal.ZERO, BigDecimal::add);
                    Material material = materialBiz.queryByModel(MaterialQueryDto.builder().combinationSummary(samplingTaskBom.getCombinationSummary()).build());
                    if (material != null) {
                        //更新物料库存
                        material.setInventoryNumber(deliveryQtySum.intValue());
                        materialBiz.updateById(material);
                    }
                }
            }

        }

        return updateFlag;
    }

    private void handleCompleteTaskFlag(String sampleingTaskId) {
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().processCode(DataProcessConfigType.MATING.getCode()).sampleingTaskId(sampleingTaskId).build());
        //已完成不错更新配套流程完成状态处理
        if (!samplingTaskProocess.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {

            List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskId(sampleingTaskId).build());
            //查询全部物料,判断是否已经配套
            boolean allMatch = modelSamplingTaskBoms.stream().allMatch(f -> {
                if (f.getDeliveryDate() != null) {
                    return true;
                }
                return false;
            });

            if (allMatch) {
                //更新配套流程配套状态
                samplingTaskProocess.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                samplingTaskProocess.setConfirmUserId(LoginHelper.getUserId());
                samplingTaskProocess.setConfirmUserName(LoginHelper.getNickname());
                samplingTaskProocess.setActualFinishTime(LocalDateTime.now());
                samplingTaskProocess.setUpdateTime(LocalDateTime.now());
                modelSamplingTaskProocessBiz.updateById(samplingTaskProocess);
            }
        } else if (samplingTaskProocess.getActualStartTime() == null) {
            samplingTaskProocess.setActualStartTime(LocalDateTime.now());
            samplingTaskProocess.setUpdateTime(LocalDateTime.now());
            modelSamplingTaskProocessBiz.updateById(samplingTaskProocess);
        }
    }

    /**
     * 修改更新库存 (内部调用三放接口)
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateInventory(ModelSamplingTaskBomModifyDto modifyDto) {

        if (StrUtil.isBlank(modifyDto.getSampleingTaskId())) {
            throw new ServiceException("任务id和物料类型必填");
        }

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(modifyDto.getSampleingTaskId());
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelSamplingTask.getModelId());
        //查询对应物料类型数据
        ModelSamplingTaskBomQueryDto bomQueryDto = ModelSamplingTaskBomQueryDto.builder().sampleingTaskId(modifyDto.getSampleingTaskId()).bigCategoryCode(modifyDto.getBigCategoryCode()).build();
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(bomQueryDto);

        //查询bom信息
        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelViewDto.getId()).build());
        //可能因为异常没同步到数据，这里查询bom同步
        List<ModelSamplingTaskBom> samplingTaskBomList = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskId(modifyDto.getSampleingTaskId()).build());


        //查询需要同步印绣花任务的货号数据
        List<String> filterArticleNoList = new ArrayList<>();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            filterArticleNoList.addAll(modelDetailSizes.stream().map(ModelDetailSize::getArticleNo).distinct().toList());
        }

        if (CollUtil.isEmpty(samplingTaskBomList) && CollUtil.isNotEmpty(bomViewDtoList)) {
            //查询开发款式印绣花数据
            List<ModelPrintEmbroidery> modelPrintEmbroideries = modelPrintEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(modifyDto.getModelId()).build());
            //新增打样任务bom
            List<ModelSamplingTaskBomAddDto> taskBomAddDtos = new ArrayList<>();
            //印绣花数据
            List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList = new ArrayList<>();
            this.handleBomAddAndEmbroideryAdd(modelSamplingTask, modelPrintEmbroideries, bomViewDtoList, new HashSet<>(), taskBomAddDtos, modelViewDto, printEmbroideryList,null,filterArticleNoList);
            //bom数据
            //封样任务不需要设置物料
            if (CollUtil.isNotEmpty(taskBomAddDtos) && StrUtil.isBlank(modelSamplingTask.getPreJobId())) {
                modelSamplingTaskBomBiz.batchAdd(taskBomAddDtos);
            }
            //印绣花数据
            if (CollUtil.isNotEmpty(printEmbroideryList)) {
                modelSamplingTaskEmbroideryBiz.batchAdd(printEmbroideryList);
            }

            modelSamplingTaskBomBiz.queryList(bomQueryDto);
        }


        if (CollUtil.isEmpty(modelSamplingTaskBoms)) {
            throw new ServiceException("查询不到开发订单bom不需要更新");
        }

        //需要更新的任务bom数据
        List<ModelSamplingTaskBom> samplingTaskBoms = new ArrayList<>();
        List<MaterialModifyDto> updateMaterialList = new ArrayList<>();
        handleBomUpdateImventory(modifyDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);

        //更新物料进度库存数
        updateSyncMaterailStockQty(updateMaterialList);


        if (CollUtil.isNotEmpty(samplingTaskBoms)) {
            //修改配套数据最新进度数据
            modelSamplingTaskBomBiz.updateBatchById(samplingTaskBoms);

            //处理配套完成状态进度处理
            handleCompleteTaskFlag(modelSamplingTask.getId());
        }


        return true;
    }

    @Override
    public Boolean batchUpdateInventory(ModelSamplingTaskBomModifyDto modifyDto) {
        // 兼容参数
        initParameter(modifyDto);

        //查询任务
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(modifyDto.getSampleingTaskIdList()).build());
        if (CollUtil.isEmpty(modelSamplingTasks)){
            throw new ServiceException("查询不到任务");
        }
        Map<String, String> taskIdAndModelMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, ModelSamplingTask::getModelId));

        //查询款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelSamplingTasks.stream().map(ModelSamplingTask::getModelId).collect(Collectors.toList())).build());
        if (CollUtil.isEmpty(modelViewDtos)){
            throw new ServiceException("查询不到款式");
        }
        Map<String, ModelViewDto> modelIdAndModelMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, modelViewDto -> modelViewDto));

        //查询对应物料类型数据
        ModelSamplingTaskBomQueryDto bomQueryDto = ModelSamplingTaskBomQueryDto.builder().sampleingTaskIdList(modifyDto.getSampleingTaskIdList()).build();
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(bomQueryDto);
        if (CollUtil.isEmpty(modelSamplingTaskBoms)){
            throw new ServiceException("查询不到任务bom");
        }
        Map<String, List<ModelSamplingTaskBom>> taskBomGroup = modelSamplingTaskBoms.stream().collect(Collectors.groupingBy(ModelSamplingTaskBom::getSampleingTaskId));


        taskBomGroup.forEach((sampleingTaskId, taskBomList) -> {
            //查询款式
            String modelId = taskIdAndModelMap.get(sampleingTaskId);
            if (modelId == null){
                return;
            }
            //查询款式
            ModelViewDto modelViewDto = modelIdAndModelMap.get(modelId);
            if (modelViewDto == null){
                return;
            }
            //查询BOM物料名称列表
            List<ModelSamplingTaskBom> samplingTaskBomList = taskBomGroup.get(sampleingTaskId);
            if (samplingTaskBomList == null){
                return;
            }
            //需要更新的任务bom数据
            List<ModelSamplingTaskBom> samplingTaskBoms = new ArrayList<>();
            List<MaterialModifyDto> updateMaterialList = new ArrayList<>();
            handleBomUpdateImventory(modifyDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);

            //更新物料进度库存数
            updateSyncMaterailStockQty(updateMaterialList);

            //更新配套完成进度
            if (CollUtil.isNotEmpty(samplingTaskBoms)) {
                //修改配套数据最新进度数据
                modelSamplingTaskBomBiz.updateBatchById(samplingTaskBoms);
                //处理配套完成状态进度处理
                handleCompleteTaskFlag(sampleingTaskId);
            }
        });

        return true;
    }

    /**
     *  兼容参数
     *
     * @param modifyDto 修改参数
     */
    private void initParameter(ModelSamplingTaskBomModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getSampleingTaskIdList()) && CollUtil.isEmpty(modifyDto.getDevelopOrderGroupIdList())) {
            throw new ServiceException("任务id主键异常未传");
        }
        if (CollUtil.isNotEmpty(modifyDto.getDevelopOrderGroupIdList()) && CollUtil.isEmpty(modifyDto.getSampleingTaskIdList())) {
            List<ModelDevelopOrderGroup> developOrderGroupList = groupBiz.queryList(ModelDevelopOrderGroupQueryDto
                    .builder().idList(modifyDto.getDevelopOrderGroupIdList()).build());
            if (CollUtil.isEmpty(developOrderGroupList)) {
                throw new ServiceException("未查询到对应的开发订单组信息");
            }
            modifyDto.setSampleingTaskIdList(developOrderGroupList.stream().map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList());
        }
    }

    private void updateSyncMaterailStockQty(List<MaterialModifyDto> updateMaterialList) {
        if (CollUtil.isNotEmpty(updateMaterialList)){
            Map<String, List<MaterialModifyDto>> combinationSummaryGroup = updateMaterialList.stream().filter(f -> StrUtil.isNotBlank(f.getCombinationSummary())).collect(Collectors.groupingBy(MaterialModifyDto::getCombinationSummary, Collectors.toList()));
            if (CollUtil.isNotEmpty(combinationSummaryGroup)){

                List<Material> materials = materialBiz.queryList(MaterialQueryDto.builder().combinationSummaryList(combinationSummaryGroup.keySet().stream().toList()).build());
                if (CollUtil.isNotEmpty( materials)){
                    materials.forEach(material -> {
                        List<MaterialModifyDto> modifyDtos = combinationSummaryGroup.get(material.getCombinationSummary());
                        BigDecimal reduce = modifyDtos.stream().map(MaterialModifyDto::getDeliveryQty).reduce(BigDecimal.ZERO, BigDecimal::add);

                        if (material.getInventoryNumber() != null){
//                            BigDecimal bigDecimal = new BigDecimal(StrUtil.isBlank(material.getStockQty()) ? "0" : material.getStockQty());
//                            BigDecimal bigDecimal = new BigDecimal(material.getStockQty());
                            material.setInventoryNumber(reduce.intValue() +  material.getInventoryNumber());
                            material.setStockQty(material.getInventoryNumber()+"");
                        }else {
                            material.setInventoryNumber(reduce.intValue());
                            material.setStockQty(reduce.toString());
                        }
                    });
                    materialBiz.updateBatchById(materials);
                }
            }
        }
    }

    /**
     * 处理进度信息
     * @param modifyDto
     * @param modelViewDto
     * @param modelSamplingTaskBoms
     * @param samplingTaskBoms
     */
    private void handleBomUpdateImventory(ModelSamplingTaskBomModifyDto modifyDto,
                                          ModelViewDto modelViewDto,
                                          List<ModelSamplingTaskBom> modelSamplingTaskBoms,
                                          List<ModelSamplingTaskBom> samplingTaskBoms,
                                          List<MaterialModifyDto> updateMaterialList) {
        ThirdEScmQueryDetailSizeDto queryDetailSizeDto = ThirdEScmQueryDetailSizeDto.builder().Brand(modelViewDto.getBrandName()).Stage(modelViewDto.getStageDictionaryDetailName()).Season(modelViewDto.getQuarterDictionaryDetailName()).StyleNo(modelViewDto.getModelCode()).build();
        if (MaterialType.ZF01.getCode().equals(modifyDto.getBigCategoryCode())) {
            //查询对应面料进度
            getModelFabricProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);
        } else if (MaterialType.ZF02.getCode().equals(modifyDto.getBigCategoryCode())) {
            //查询ESCM辅料进度
            getModelAccessoriesProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);
        } else {
            //查询对应面料进度
            getModelFabricProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);
            //查询ESCM辅料进度
            getModelAccessoriesProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms,updateMaterialList);
        }
    }


    /**
     * 查询BOM物料名称列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<JSONObject> queryBomPartNameList(ModelSamplingTaskBomQueryDto queryDto) {
        //校验任务id
        if (StrUtil.isBlank(queryDto.getSampleingTaskId())) {
            throw new ServiceException("任务id必填");
        }
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskId(queryDto.getSampleingTaskId()).build());
        if (CollUtil.isEmpty(modelSamplingTaskBoms)) {
            return null;
        }

        //查询样衣bom 去重
        Map<String, ModelSamplingTaskBom> samplingTaskBomMap = modelSamplingTaskBoms
                .stream()
                .filter(f -> StrUtil.isBlank(f.getPartCode()))
                .collect(Collectors.toMap(m -> m.getPartCode() + m.getUsedPart(), Function.identity(), (k1, k2) -> k2));
        if (CollUtil.isEmpty(samplingTaskBomMap)) {
            return null;
        }

        //过滤解析
        List<JSONObject> returnList = samplingTaskBomMap.values().stream()
                .sorted(Comparator.comparing(ModelSamplingTaskBom::getPartCode))
                .map(m -> {
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("partCode", m.getPartCode());
                    jsonObject.put("partName", m.getUsedPart());
                    return jsonObject;
                }).toList();
        return returnList;
    }


    /**
     * 查询任务下面的物料
     *
     * @param queryVo 查询条件
     * @return
     */
    @Override
    public List<ModelSamplingTaskBomGetVo> queryTaskMaterialList(ModelSamplingTaskBomQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getSampleingTaskId())) {
            throw new ServiceException("任务主键必填:sampleingTaskId");
        }

        ModelSamplingTaskBomQueryDto bomQueryDto = ModelSamplingTaskBomQueryDto.builder().build();
        //防止前端乱传整行数据导致查询异常
        bomQueryDto.setSampleingTaskId(queryVo.getSampleingTaskId());
        bomQueryDto.setModelId(queryVo.getModelId());
        bomQueryDto.setArticleNo(queryVo.getArticleNo());
        //查询物料类型
        if (StrUtil.isNotBlank(queryVo.getMaterialType())) {
            bomQueryDto.setBigCategoryCode(queryVo.getMaterialType());
        }

        List<ModelSamplingTaskBom> taskBoms = modelSamplingTaskBomBiz.queryList(bomQueryDto);
        if (CollUtil.isEmpty(taskBoms)) {
            return null;
        }
        List<ModelSamplingTaskBomGetVo> getVoList = ModelSamplingTaskBomMapper.INSTANCE.entityList2VoList(taskBoms);
        getVoList.forEach(f -> f.setKey(f.getId()));

        return getVoList;
    }




    @Override
    public List<ModelSamplingTaskBomGetVo> queryTaskAndPreBomList(ModelSamplingTaskBomQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getSampleingTaskId())) {
            throw new ServiceException("任务主键必填:sampleingTaskId");
        }

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(queryVo.getSampleingTaskId());
        if (StrUtil.isBlank(modelSamplingTask.getPreJobId())){
            return queryTaskMaterialList(queryVo);
        }else {


            PreSampleMaterialManagementQueryDto managementQueryDto = PreSampleMaterialManagementQueryDto.builder().materialType(queryVo.getMaterialType()).preJobId(modelSamplingTask.getPreJobId()).build();
            List<PreSampleMaterialManagementViewDto> managementViewDtos = preSampleMaterialManagementClient.queryList(managementQueryDto);
            if (CollUtil.isEmpty(managementViewDtos)){
                return List.of();
            }

            List<ModelSamplingTaskBomGetVo> taskBomGetVos = new ArrayList<>();
            managementViewDtos.forEach(f -> {

                taskBomGetVos.add(ModelSamplingTaskBomGetVo.builder()
                        .id(f.getId())
                        .key(f.getId())
                        .sampleingTaskId(queryVo.getSampleingTaskId())
                        .modelId(f.getModelId())
                        .articleNo(f.getArticleNo())
                        .partCode(f.getPartCode())
                        .usedPart(f.getUsedPart())
                        .bigCategoryCode(f.getMaterialType())
                        .bigCategoryName(MaterialType.getNameByCode(f.getMaterialType()))
                        .materialName(f.getMaterialName())
                        .itemColor(f.getMaterialColor())
                        .colorName(f.getColor())
                        .unit(f.getUnit())
                        .build());
            });
            return taskBomGetVos;

        }
    }


    @Override
    public Boolean batchAdd(List<ModelSamplingTaskBomAddDto> bomAddDtoList) {
        //pdm物料档案处理物料数据
        Map<String, List<ModelSamplingTaskBomAddDto>> materialGroup = bomAddDtoList.stream().collect(Collectors.groupingBy(ModelSamplingTaskBomAddDto::getCombinationSummary));
        List<MaterialAddDto> addDtoArrayList = new ArrayList<>();

        List<Material> materials = materialBiz.queryList(MaterialQueryDto.builder().combinationSummaryList(materialGroup.keySet().stream().toList()).build());
        Set<String> combinationSummarySet;
        if (CollUtil.isNotEmpty( materials)){
            combinationSummarySet = materials.stream().map(Material::getCombinationSummary).collect(Collectors.toSet());
        }else {
            combinationSummarySet = new HashSet<>();
        }

        //遍历物料数据
        materialGroup.forEach((key, value) -> {
            //没有这个物料需要新增对应的物料数据
            if (! combinationSummarySet.contains( key)) {
                MaterialAddDto materialAddDto = MaterialAddDto.builder().build();
                ModelSamplingTaskBomAddDto taskBomAddDto = value.get(0);
                materialAddDto.setDataMaterialId(taskBomAddDto.getMaterialId());
                materialAddDto.setMaterialCode(taskBomAddDto.getMaterialCode());
                materialAddDto.setMaterialName(taskBomAddDto.getMaterialName());
                materialAddDto.setCustomerId(taskBomAddDto.getCustomerId());
                materialAddDto.setCustomerName(taskBomAddDto.getCustomerName());
                materialAddDto.setColor(taskBomAddDto.getItemColor());
                materialAddDto.setInventoryNumber(0);
                materialAddDto.setUnit(taskBomAddDto.getUnit());
                materialAddDto.setUnitName(taskBomAddDto.getUnit());
                materialAddDto.setSourceType(5);
                materialAddDto.setPurchaseUnit(taskBomAddDto.getPurchaseUnit());
                materialAddDto.setBigCategoryName(taskBomAddDto.getBigCategoryName());
                materialAddDto.setFunctionality(taskBomAddDto.getFabricFunctionality());
                materialAddDto.setFabricFinish(taskBomAddDto.getFabricFinish());
//                materialAddDto.setStageDetailCode(taskBomAddDto.getStageDetailCode());
                materialAddDto.setCombinationSummary(taskBomAddDto.getCombinationSummary());
                addDtoArrayList.add(materialAddDto);
            }
        });

        //新增pdm物料数据
        if (CollUtil.isNotEmpty(addDtoArrayList)) {
            materialBiz.batchAdd(addDtoArrayList);
        }

        return modelSamplingTaskBomBiz.batchAdd(bomAddDtoList);
    }


    /**
     * 新增打样任务bom 和印绣花数据
     *
     * @param modelSamplingTask
     * @param modelPrintEmbroideries
     * @param bomViewDtoList
     * @param filterKey
     * @param taskBomAddDtos
     * @param modelViewDto
     * @param printEmbroideryList
     */
    @Override
    public void handleBomAddAndEmbroideryAdd(ModelSamplingTask modelSamplingTask,
                                             List<ModelPrintEmbroidery> modelPrintEmbroideries,
                                             List<ModelBomViewDto> bomViewDtoList,
                                             Set<String> filterKey,
                                             List<ModelSamplingTaskBomAddDto> taskBomAddDtos,
                                             ModelViewDto modelViewDto,
                                             List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList,
                                             HashMap<String, MaterialAddDto> addDtoHashMap,
                                             List<String> filterArticleNoList) {

        //款式印绣花数据
        Map<String, List<ModelPrintEmbroidery>> partCodeAndColorEmbroideryGroup = getPartCodeAndColorEmbroideryGroup(modelPrintEmbroideries);

        //查询任务下已有的印绣花数据
        Set<String> taskEmbroideryKeySet = getTaskEmbroideryKeySet(modelSamplingTask);

        //查询bom（处理打样任务bom、印绣花数据）
        if (CollUtil.isNotEmpty(bomViewDtoList)) {
            bomViewDtoList.forEach(f -> {

                List<ModelBomItemViewDto> modelBomItemList = f.getModelBomItemList();
                if (CollUtil.isEmpty(modelBomItemList)) {
                    return;
                }
                for (ModelBomItemViewDto itemViewDto : modelBomItemList) {

                    if (filterArticleNoList == null || !filterArticleNoList.contains(f.getArticleNo())){
                        continue;
                    }

                    //处理bom新增物料信息
                    handleMaterialAddMap(modelViewDto, addDtoHashMap, f, itemViewDto);


                    String key = modelSamplingTask.getId() + "_" + itemViewDto.getColourArticleNo() + "_" + f.getMaterialCode() + "_" + f.getPartCode() + "_" + f.getUsedPart();
                    //已经有的数据不做处理
                    if (filterKey.contains(key)) {

                        //生成印绣花数据（有需要印绣花的数据）
                        if (partCodeAndColorEmbroideryGroup.containsKey(f.getPartCode())
                                && StrUtil.isNotBlank(f.getPartCode())) {
                            //获取处理印绣花数据
                            ModelSamplingTaskBomAddDto taskBomAddDto = BeanUtil.copyProperties(f, ModelSamplingTaskBomAddDto.class);
                            taskBomAddDto.setColorGroupId(itemViewDto.getModelColourGroupId());
                            taskBomAddDto.setArticleNo(itemViewDto.getColourArticleNo());
                            taskBomAddDto.setColorName(itemViewDto.getColourDetails());
                            taskBomAddDto.setItemColor(itemViewDto.getItemColour());
                            getModelSamplingTaskEmbroideryAddDto(printEmbroideryList, modelSamplingTask, partCodeAndColorEmbroideryGroup, taskBomAddDto, modelViewDto, taskEmbroideryKeySet);
                        }

                        return;
                    }
                    //打样任务bom新增
                    ModelSamplingTaskBomAddDto taskBomAddDto = ModelSamplingTaskBomAddDto.builder().build();
                    //封样任务不需要设置物料
                    if (StrUtil.isBlank(modelSamplingTask.getPreJobId())){
                        taskBomAddDtos.add(taskBomAddDto);
                    }
//                    taskBomAddDtos.add(taskBomAddDto);
                    BeanUtil.copyProperties(f, taskBomAddDto);
                    taskBomAddDto.setCreator(null);
                    taskBomAddDto.setCreateName(null);
                    taskBomAddDto.setUpdater(null);
                    taskBomAddDto.setUpdateName(null);
                    taskBomAddDto.setUpdateTime(null);
                    taskBomAddDto.setSampleingTaskId(modelSamplingTask.getId());
                    taskBomAddDto.setModelId(modelSamplingTask.getModelId());
                    taskBomAddDto.setModelCode(modelSamplingTask.getModelCode());
                    taskBomAddDto.setColorGroupId(itemViewDto.getModelColourGroupId());
                    taskBomAddDto.setArticleNo(itemViewDto.getColourArticleNo());
                    taskBomAddDto.setColorName(itemViewDto.getColourDetails());
                    taskBomAddDto.setItemColor(itemViewDto.getItemColour());
                    taskBomAddDto.setStageDetailCode(modelViewDto.getStageDictionaryDetailCode());
                    taskBomAddDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                    taskBomAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                    taskBomAddDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                    taskBomAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
                    taskBomAddDto.setBrandId(modelViewDto.getBrandId());
                    taskBomAddDto.setBrandName(modelViewDto.getBrandName());
                    taskBomAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                    taskBomAddDto.setKnitWovenName(modelViewDto.getKnitWovenDictionaryDetailName());
                    taskBomAddDto.setFabricFinish(f.getFabricFinish());
                    taskBomAddDto.setFabricFunctionality(f.getFabricFunctionality());

                    //汇总查询
                    String combinationSummary = taskBomAddDto.getMaterialCode() +
                            "_" + taskBomAddDto.getMaterialName() +
                            "_" + taskBomAddDto.getItemColor() +
                            "_" + taskBomAddDto.getFabricFunctionality()
                            + "_" + taskBomAddDto.getFabricFinish() +
                            "_" + modelViewDto.getStageDictionaryDetailCode() +
                            "-" + modelViewDto.getQuarterDictionaryDetailCode() +
                            "-" + f.getCustomerId();
                    taskBomAddDto.setCombinationSummary(combinationSummary);



                    //生成印绣花数据（有需要印绣花的数据）
                    if (!modelSamplingTask.getRepeatType() && partCodeAndColorEmbroideryGroup.containsKey(taskBomAddDto.getPartCode())
                            && StrUtil.isNotBlank(taskBomAddDto.getPartCode())) {
                        //获取处理印绣花数据
                        getModelSamplingTaskEmbroideryAddDto(printEmbroideryList, modelSamplingTask, partCodeAndColorEmbroideryGroup, taskBomAddDto, modelViewDto, taskEmbroideryKeySet);
                    }
                }
            });
        }
    }

    private static Map<String, List<ModelPrintEmbroidery>> getPartCodeAndColorEmbroideryGroup(List<ModelPrintEmbroidery> modelPrintEmbroideries) {
        Map<String, List<ModelPrintEmbroidery>> partCodeAndColorEmbroideryGroup;
        if (CollUtil.isNotEmpty(modelPrintEmbroideries)) {
            partCodeAndColorEmbroideryGroup = modelPrintEmbroideries.stream().filter(f -> StrUtil.isNotBlank(f.getPartCode())).collect(Collectors.groupingBy(ModelPrintEmbroidery::getPartCode));
        } else {
            partCodeAndColorEmbroideryGroup = new HashMap<>();
        }
        return partCodeAndColorEmbroideryGroup;
    }

    private Set<String> getTaskEmbroideryKeySet(ModelSamplingTask modelSamplingTask) {
        Set<String> taskEmbroideryKeySet;
        List<ModelSamplingTaskEmbroidery> taskEmbroideries = modelSamplingTaskEmbroideryBiz.queryList(ModelSamplingTaskEmbroideryQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
        if (CollUtil.isNotEmpty(taskEmbroideries)) {
            taskEmbroideryKeySet = taskEmbroideries.stream().map(m -> m.getArticleNo() + "-" + m.getPartCode() + "-" + m.getPrintEmbroideryNo()).distinct().collect(Collectors.toSet());
        } else {
            taskEmbroideryKeySet = new HashSet<>();
        }
        return taskEmbroideryKeySet;
    }

    private static void handleMaterialAddMap(ModelViewDto modelViewDto, HashMap<String, MaterialAddDto> addDtoHashMap, ModelBomViewDto f, ModelBomItemViewDto itemViewDto) {
        //这一段代码会很慢，但是后面要删掉的，等数据修复好之后
        if (addDtoHashMap != null){

            //汇总查询
            String combinationSummary = f.getMaterialCode() +
                    "_" + f.getMaterialName() +
                    "_" + itemViewDto.getItemColour() +
                    "_" + f.getFabricFunctionality()
                    + "_" + f.getFabricFinish() +
                    "_" + modelViewDto.getStageDictionaryDetailCode() +
                    "-" + modelViewDto.getQuarterDictionaryDetailCode() +
                    "-" + f.getCustomerId();

            MaterialAddDto materialAddDto = MaterialAddDto.builder().build();
            materialAddDto.setDataMaterialId(f.getMaterialId());
            materialAddDto.setMaterialCode(f.getMaterialCode());
            materialAddDto.setMaterialName(f.getMaterialName());
            materialAddDto.setCustomerId(f.getCustomerId());
            materialAddDto.setCustomerName(f.getCustomerName());
            materialAddDto.setColor(itemViewDto.getItemColour());
            materialAddDto.setInventoryNumber(0);
            materialAddDto.setUnit(f.getUnit());
            materialAddDto.setUnitName(f.getUnit());
            materialAddDto.setSourceType(5);
            materialAddDto.setPurchaseUnit(f.getPurchaseUnit());
            materialAddDto.setBigCategoryName(f.getBigCategoryName());
            materialAddDto.setFunctionality(f.getFabricFunctionality());
            materialAddDto.setFabricFinish(f.getFabricFinish());
            materialAddDto.setCombinationSummary(combinationSummary);
            addDtoHashMap.put(combinationSummary, materialAddDto);
        }
    }

    /**
     * 同步打样任务bom
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean syncTaskBom(ModelSamplingTaskBomModifyDto modifyDto) {

        //同步bom到任务数据
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().modelId(modifyDto.getModelId()).build());
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            //没有任务不同步
            return true;
        }
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modifyDto.getModelId());
        //查询需要同步的bom
        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().idList(modifyDto.getBomIdList()).modelId(modifyDto.getModelId()).build());
        //查询开发款式印绣花数据
        List<ModelPrintEmbroidery> modelPrintEmbroideries = modelPrintEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(modifyDto.getModelId()).build());

        //查询需要同步印绣花任务的货号数据
        Map<String, List<String>> taskIdAndArticleGroup = new HashMap<>();
        List<String> taskIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            Map<String, List<String>> group = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.mapping(ModelDetailSize::getArticleNo, Collectors.toList())));
            taskIdAndArticleGroup.putAll( group);
        }

        //查询已经存在的任务bom(需要过滤)
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).distinct().toList()).build());
        Set<String> filterKey = getSmodelSamplingTaskBomFilterKey(modelSamplingTaskBoms);

        //新增打样任务bom
        List<ModelSamplingTaskBomAddDto> taskBomAddDtos = new ArrayList<>();
        //印绣花数据
        List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList = new ArrayList<>();

//        List<MaterialAddDto> addDtoArrayList = new ArrayList<>();
        HashMap<String, MaterialAddDto> addDtoHashMap = new HashMap<>();
        //同步任务bom
        for (ModelSamplingTask modelSamplingTask : modelSamplingTasks) {

            //需要过滤的没有订单细码的数据
            List<String> fileterArticleNoList = taskIdAndArticleGroup.get(modelSamplingTask.getId());

            handleBomAddAndEmbroideryAdd(modelSamplingTask, modelPrintEmbroideries, bomViewDtoList, filterKey, taskBomAddDtos, modelViewDto, printEmbroideryList,addDtoHashMap,fileterArticleNoList);
        }

        //bom数据
        Boolean syncBom = true;
        if (CollUtil.isNotEmpty(taskBomAddDtos)) {
//            syncBom = this.batchAdd(taskBomAddDtos);
            syncBom = modelSamplingTaskBomBiz.batchAdd(taskBomAddDtos);
        }

        if (CollUtil.isNotEmpty(addDtoHashMap)){
            //新增物料信息
            handAddMaterial(addDtoHashMap);
        }
        //印绣花数据
        if (CollUtil.isNotEmpty(printEmbroideryList)) {
            modelSamplingTaskEmbroideryBiz.batchAdd(printEmbroideryList);
        }

        return syncBom;
    }

    private void handAddMaterial(HashMap<String, MaterialAddDto> addDtoHashMap) {
        List<Material> materials = materialBiz.queryList(MaterialQueryDto.builder().combinationSummaryList(addDtoHashMap.keySet().stream().toList()).build());
        if (CollUtil.isEmpty( materials)){
            materialBiz.batchAdd(addDtoHashMap.values().stream().toList());
        }else {
            List<String> filterCombinationSummaryList = materials.stream().map(Material::getCombinationSummary).distinct().toList();
            addDtoHashMap.forEach((combinationSummary, materialAddDto) -> {
                if (!filterCombinationSummaryList.contains(combinationSummary)){
                    materialBiz.add(materialAddDto);
                }
            });
        }
    }

    private static Set<String> getSmodelSamplingTaskBomFilterKey(List<ModelSamplingTaskBom> modelSamplingTaskBoms) {
        Set<String> filterKey;
        if (CollUtil.isNotEmpty(modelSamplingTaskBoms)) {
            filterKey = modelSamplingTaskBoms.stream().map(m -> m.getSampleingTaskId() + "_"
                    + m.getArticleNo() + "_"
                    + m.getMaterialCode() + "_"
                    + m.getPartCode() + "_"
                    + m.getUsedPart()).collect(Collectors.toSet());
        } else {
            filterKey = new HashSet<>();
        }
        return filterKey;
    }

    /**
     * 获取印绣花数据
     *
     * @param printEmbroideryList
     * @param m
     * @param modelPrintEmbroideryGroup
     * @param taskBomAddDto
     */
    private void getModelSamplingTaskEmbroideryAddDto(List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList,
                                                      ModelSamplingTask m, Map<String, List<ModelPrintEmbroidery>> modelPrintEmbroideryGroup,
                                                      ModelSamplingTaskBomAddDto taskBomAddDto, ModelViewDto modelViewDto, Set<String> taskEmbroideryKeySet) {
        List<ModelPrintEmbroidery> embroideries = modelPrintEmbroideryGroup.get(taskBomAddDto.getPartCode());
        //印绣花数据
        for (ModelPrintEmbroidery printEmbroidery : embroideries) {
            //已存在印绣花的不进行插入
            if (taskEmbroideryKeySet.contains(taskBomAddDto.getArticleNo() + "-" + taskBomAddDto.getPartCode() + "-" + printEmbroidery.getPrintEmbroideryNo())) {
                continue;
            }

            ModelSamplingTaskEmbroideryAddDto embroideryAddDto = ModelSamplingTaskEmbroideryAddDto
                    .builder()
                    .sampleingTaskId(m.getId())
                    .modelId(m.getModelId())
                    .modelCode(m.getModelCode())
                    .colorGroupId(taskBomAddDto.getColorGroupId())
                    .articleNo(taskBomAddDto.getArticleNo())
                    .colorName(taskBomAddDto.getColorName())
                    .materialId(taskBomAddDto.getMaterialId())
                    .materialCode(taskBomAddDto.getMaterialCode())
                    .materialName(taskBomAddDto.getMaterialName())
                    .itemColor(taskBomAddDto.getItemColor())
                    .bigCategoryCode(taskBomAddDto.getBigCategoryCode())
                    .bigCategoryName(taskBomAddDto.getBigCategoryName())
                    .printEmbroideryType(printEmbroidery.getPrintEmbroideryType())
                    .printEmbroideryNo(printEmbroidery.getPrintEmbroideryNo())
                    .printEmbroiderySpecification(printEmbroidery.getPrintEmbroiderySpecification())
                    .printEmbroiderySize(printEmbroidery.getPrintEmbroiderySize())
                    .usePart(printEmbroidery.getUsePart())
                    .partCode(printEmbroidery.getPartCode())
                    .unit(printEmbroidery.getUnit())
                    .number(printEmbroidery.getNumber())
                    .customerName(printEmbroidery.getCustomerName())
                    .temperature(printEmbroidery.getTemperature())
                    .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                    .brandId(modelViewDto.getBrandId())
                    .brandName(modelViewDto.getBrandName())
                    .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                    .knitWovenName(modelViewDto.getKnitWovenDictionaryDetailName())
                    .seriesId(modelViewDto.getSeriesId())
                    .seriesName(modelViewDto.getSeriesName())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .businessPieceName(modelViewDto.getBusinessPieceName())
                    .productLine(modelViewDto.getProductLine())
                    .repeatType(m.getRepeatType())
                    .build();
            printEmbroideryList.add(embroideryAddDto);
        }
    }


    private void getModelAccessoriesProgress(ThirdEScmQueryDetailSizeDto queryDetailSizeDto, ModelViewDto modelViewDto, List<ModelSamplingTaskBom> modelSamplingTaskBoms, List<ModelSamplingTaskBom> samplingTaskBoms,List<MaterialModifyDto> updateMaterialList) {

        modelSamplingTaskBoms = modelSamplingTaskBoms.stream().filter(f -> MaterialType.ZF02.getName().equals(f.getBigCategoryName())).toList();
        if (CollUtil.isEmpty(modelSamplingTaskBoms)) {
            return;
        }

        List<ThirdEScmModelAccessoriesProgressDto> modelAccessoriesProgress = thirdEScmClient.getModelAccessoriesProgress(queryDetailSizeDto);
        if (CollUtil.isNotEmpty(modelAccessoriesProgress)) {
            //过滤出当前的款式出来
            List<ThirdEScmModelAccessoriesProgressDto> progressDtos = modelAccessoriesProgress.stream().filter(f -> f.getStyle_no().equals(modelViewDto.getModelCode())).toList();
            if (CollUtil.isNotEmpty(progressDtos)) {
                Map<String, ThirdEScmModelAccessoriesProgressDto> progressDtoMap = progressDtos.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getAccNO(), Function.identity(), (k1, k2) -> k2));

                Map<String, DataMaterialViewDto> materialViewDtoMap;
                List<DataMaterialViewDto> materialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().idList(modelSamplingTaskBoms.stream().map(ModelSamplingTaskBom::getMaterialId).toList()).build());
                if (CollUtil.isNotEmpty(materialViewDtos)) {
                    materialViewDtoMap = materialViewDtos.stream().collect(Collectors.toMap(DataMaterialViewDto::getId, Function.identity(), (k1, k2) -> k2));
                } else {
                    materialViewDtoMap = new HashMap<>();
                }

                //遍历处理最新数据
                modelSamplingTaskBoms.forEach(f -> {

                    //获取基础物料信息的code数据
                    String materialCode = f.getMaterialCode();
                    DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(f.getMaterialId());
                    if (dataMaterialViewDto != null && StrUtil.isNotBlank(dataMaterialViewDto.getEscmCode())) {
                        materialCode = dataMaterialViewDto.getEscmCode();
                    }

                    ThirdEScmModelAccessoriesProgressDto progressDto;
                    if (modelViewDto.getBrandName().contains("斐乐")){
                        //斐乐编号需要特殊处理(传过来的是 A11W441702F-ZA  mes保存的货号是A11W441702FZA,但是escm那边穿的有些有 - 有些没有)
                        String newArticleNo = f.getArticleNo().replaceAll(f.getModelCode(), f.getModelCode() + "-");
                        progressDto = progressDtoMap.get(newArticleNo+ "_" + materialCode);
                        if (progressDto == null){
                            //没有转换的
                            progressDto = progressDtoMap.get(f.getArticleNo() + "_" + materialCode);
                        }
                    }else {
                        //安踏查询物料数据
                        progressDto = progressDtoMap.get(f.getArticleNo() + "_" + materialCode);
                    }
                    if (progressDto != null) {
                        handleUpdateMaterialAndBomAdd(updateMaterialList, f, progressDto);
                        samplingTaskBoms.add(f);
                    }
                });
            }
        }
    }

    private static void handleUpdateMaterialAndBomAdd(List<MaterialModifyDto> updateMaterialList, ModelSamplingTaskBom f, ThirdEScmModelAccessoriesProgressDto progressDto) {
        //收获日期
        if (StrUtil.isNotBlank(progressDto.getFactoryGetDate())) {
            f.setDeliveryDate(handleLocalDateConvert(progressDto.getFactoryGetDate()));
        }

        //下单数量
        f.setExpectedQty(progressDto.getTotalNum());
        //原始复期
        if (StrUtil.isNotBlank(progressDto.getOriComDate())) {
            f.setOriginalDate(handleLocalDateConvert(progressDto.getOriComDate()));
        }
        //最新复期
        if (StrUtil.isNotBlank(progressDto.getNewComdate())) {
            f.setLastQty(handleLocalDateConvert(progressDto.getNewComdate()));
        }

        if (progressDto.getFactoryGetNum() != null && f.getDeliveryQty() == null){
            updateMaterialList.add(MaterialModifyDto
                    .builder()
                    .combinationSummary(f.getCombinationSummary())
                    .deliveryQty(progressDto.getFactoryGetNum())
                    .build());
        }else if (progressDto.getFactoryGetNum() != null){
            updateMaterialList.add(MaterialModifyDto
                    .builder()
                    .combinationSummary(f.getCombinationSummary())
                    .deliveryQty(progressDto.getFactoryGetNum().subtract(f.getDeliveryQty()))
                    .build());
        }
        //收获数量
        f.setDeliveryQty(progressDto.getFactoryGetNum());
    }

    private void getModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDetailSizeDto, ModelViewDto modelViewDto, List<ModelSamplingTaskBom> modelSamplingTaskBoms, List<ModelSamplingTaskBom> samplingTaskBoms,List<MaterialModifyDto> updateMaterialList) {

        modelSamplingTaskBoms = modelSamplingTaskBoms.stream().filter(f -> MaterialType.ZF01.getName().equals(f.getBigCategoryName())).toList();
        if (CollUtil.isEmpty(modelSamplingTaskBoms)) {
            return;
        }

        Map<String, DataMaterialViewDto> materialViewDtoMap;
        List<DataMaterialViewDto> materialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().idList(modelSamplingTaskBoms.stream().map(ModelSamplingTaskBom::getMaterialId).toList()).build());
        if (CollUtil.isNotEmpty(materialViewDtos)) {
            materialViewDtoMap = materialViewDtos.stream().collect(Collectors.toMap(DataMaterialViewDto::getId, Function.identity(), (k1, k2) -> k2));
        } else {
            materialViewDtoMap = new HashMap<>();
        }

        if (modelViewDto.getBrandName().contains("斐乐")) {
            handleFlModelFabricProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms, updateMaterialList, materialViewDtoMap);
        } else {
            handleAntaModelFabricProgress(queryDetailSizeDto, modelViewDto, modelSamplingTaskBoms, samplingTaskBoms, updateMaterialList, materialViewDtoMap);
        }


    }

    private void handleFlModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDetailSizeDto, ModelViewDto modelViewDto, List<ModelSamplingTaskBom> modelSamplingTaskBoms, List<ModelSamplingTaskBom> samplingTaskBoms, List<MaterialModifyDto> updateMaterialList, Map<String, DataMaterialViewDto> materialViewDtoMap) {
        //查询斐乐 ESCM面料进度
        List<ThirdEScmModelFabricProgressDto> fabricProgress = thirdEScmClient.getFlModelFabricProgress(queryDetailSizeDto);

        if (CollUtil.isNotEmpty(fabricProgress)) {
            //过滤出当前的款式出来
            List<ThirdEScmModelFabricProgressDto> progressDtos = fabricProgress.stream().filter(f -> f.getStyle_no().equals(modelViewDto.getModelCode())).toList();
            if (CollUtil.isNotEmpty(progressDtos)) {
                Map<String, ThirdEScmModelFabricProgressDto> progressDtoMap = progressDtos.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getMaterialsNo(), Function.identity(), (k1, k2) -> k2));
                //遍历处理最新数据
                modelSamplingTaskBoms.forEach(f -> {

                    //获取基础物料信息的code数据
                    String materialCode = f.getMaterialCode();
                    DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(f.getMaterialId());
                    if (dataMaterialViewDto != null && StrUtil.isNotBlank(dataMaterialViewDto.getEscmCode())) {
                        materialCode = dataMaterialViewDto.getEscmCode();
                    }

                    //斐乐编号需要特殊处理(传过来的是 A11W441702F-ZA  mes保存的货号是A11W441702FZA,但是escm那边穿的有些有 - 有些没有)
                    String newArticleNo = f.getArticleNo().replaceAll(f.getModelCode(), f.getModelCode() + "-");
                    ThirdEScmModelFabricProgressDto progressDto = progressDtoMap.get(newArticleNo + "_" + materialCode);
                    if (progressDto == null) {
                        //没有转换的
                        progressDto = progressDtoMap.get(f.getArticleNo() + "_" + materialCode);
                    }


                    if (progressDto != null) {
                        //收获日期
                        if (StrUtil.isNotBlank(progressDto.getFactoryGetDate())) {
                            f.setDeliveryDate(handleLocalDateConvert(progressDto.getFactoryGetDate()));
                        }

                        if (progressDto.getFactoryGetNum() != null && f.getDeliveryQty() == null){
                            updateMaterialList.add(MaterialModifyDto
                                    .builder()
                                    .combinationSummary(f.getCombinationSummary())
                                    .deliveryQty(progressDto.getFactoryGetNum())
                                    .build());
                        }else if (progressDto.getFactoryGetNum() != null){
                            updateMaterialList.add(MaterialModifyDto
                                    .builder()
                                    .combinationSummary(f.getCombinationSummary())
                                    .deliveryQty(progressDto.getFactoryGetNum().subtract(f.getDeliveryQty()))
                                    .build());
                        }

                        //收获数量
                        f.setDeliveryQty(progressDto.getFactoryGetNum());
                        //下单数量
                        f.setExpectedQty(progressDto.getTotalNum());
                        //原始复期
                        if (StrUtil.isNotBlank(progressDto.getOriComDate())) {
                            f.setOriginalDate(handleLocalDateConvert(progressDto.getOriComDate()));
                        }
                        //最新复期
                        if (StrUtil.isNotBlank(progressDto.getNewComdate())) {
                            f.setLastQty(handleLocalDateConvert(progressDto.getNewComdate()));
                        }
                        samplingTaskBoms.add(f);
                    }
                });

            }
        }
    }

    private void handleAntaModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDetailSizeDto, ModelViewDto modelViewDto, List<ModelSamplingTaskBom> modelSamplingTaskBoms, List<ModelSamplingTaskBom> samplingTaskBoms, List<MaterialModifyDto> updateMaterialList, Map<String, DataMaterialViewDto> materialViewDtoMap) {
        //查询安踏 ESCM面料进度
        List<ThirdEScmAntaModelFabricProgressDto> fabricProgress = thirdEScmClient.getAntaModelFabricProgress(queryDetailSizeDto);
        if (CollUtil.isNotEmpty(fabricProgress)) {
            //过滤出当前的款式出来
            List<ThirdEScmAntaModelFabricProgressDto> progressDtos = fabricProgress.stream().filter(f -> f.getStyle_no().equals(modelViewDto.getModelCode())).toList();
            if (CollUtil.isNotEmpty(progressDtos)) {
                Map<String, ThirdEScmAntaModelFabricProgressDto> progressDtoMap = progressDtos.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getMaterialsNo(), Function.identity(), (k1, k2) -> k2));
                //遍历处理最新数据
                modelSamplingTaskBoms.forEach(f -> {

                    //获取基础物料信息的code数据
                    String materialCode = f.getMaterialCode();
                    DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(f.getMaterialId());
                    if (dataMaterialViewDto != null && StrUtil.isNotBlank(dataMaterialViewDto.getEscmCode())) {
                        materialCode = dataMaterialViewDto.getEscmCode();
                    }

                    ThirdEScmAntaModelFabricProgressDto progressDto = progressDtoMap.get(f.getArticleNo() + "_" + materialCode);
                    if (progressDto != null) {
                        //收获日期
                        if (StrUtil.isNotBlank(progressDto.getFactoryGetDate())) {
                            f.setDeliveryDate(handleLocalDateConvert(progressDto.getFactoryGetDate()));
                        }


                        if (progressDto.getFactoryGetNum() != null && f.getDeliveryQty() == null){
                            updateMaterialList.add(MaterialModifyDto
                                    .builder()
                                    .combinationSummary(f.getCombinationSummary())
                                    .deliveryQty(progressDto.getFactoryGetNum())
                                    .build());
                        }else if (progressDto.getFactoryGetNum() != null){
                            updateMaterialList.add(MaterialModifyDto
                                    .builder()
                                    .combinationSummary(f.getCombinationSummary())
                                    .deliveryQty(progressDto.getFactoryGetNum().subtract(f.getDeliveryQty()))
                                    .build());
                        }
                        //收获数量
                        f.setDeliveryQty(progressDto.getFactoryGetNum());
                        //下单数量
                        f.setExpectedQty(progressDto.getPurchaseAmount());
                        //原始复期
                        if (StrUtil.isNotBlank(progressDto.getOriComDate())) {
                            f.setOriginalDate(handleLocalDateConvert(progressDto.getOriComDate()));
                        }
                        //最新复期
                        if (StrUtil.isNotBlank(progressDto.getNewComdate())) {
                            f.setLastQty(handleLocalDateConvert(progressDto.getNewComdate()));
                        }
                        samplingTaskBoms.add(f);
                    }
                });

            }
        }
    }


    /**
     * 处理转换时间
     * 因为部分字段不确定最终格式，没有明确的示例，用 try catch 转换一下
     * 可能传的是 yyyy-MM-dd HH:mm:ss 也可能是 yyyy-MM-dd 也可能是 yyyy/M/d H:mm:ss
     */
    public static LocalDate handleLocalDateConvert(String localDateStr) {

        if (StrUtil.isBlank(localDateStr)){
            return null;
        }

        localDateStr = localDateStr.replace("/", "-");

        String[] split = localDateStr.split(" ");
        String dateStr = split[0];
        String[] split1 = dateStr.split("-");
        List<String> arrayList = new ArrayList<>();
        for (String string : split1) {
            if (string.length() < 2) {
                arrayList.add("0" + string);
            } else {
                arrayList.add(string);
            }
        }

        localDateStr = String.join("-", arrayList);
        LocalDate localDate;
        try {
            LocalDateTime parse = LocalDateTime.parse(localDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            localDate = parse.toLocalDate();
        } catch (Exception e) {
            localDate = LocalDate.parse(localDateStr);
        }
        return localDate;
    }

    @Override
    public List<JSONObject> queryQualityRecord(ModelSamplingTaskBomQueryDto queryDto) {
        // 校验任务id
        if (StrUtil.isBlank(queryDto.getSampleingTaskId())) {
            throw new ServiceException("任务id必填");
        }

        List<QualityTestProjectViewDto> qualityTestProjectViewDtos = qualityTestProjectClient.queryListByCode(QualityTestProjectQueryDto.builder().typeCode(QualityTypeCode.CLOTHING_CHECK.getCode()).build());
        if (CollUtil.isEmpty(qualityTestProjectViewDtos)) {
            return null;
        }

        // 获取部位信息 优先获取数据字典数据
        PartContent partContent = getPartNameToCodeMapAndPartNameInfoMap(queryDto.getSampleingTaskId(), queryDto.getArticleNo());

        // 部位信息集合（以 partName 为键，存储 partCode 和 partName）
        Map<String, String> partNameToCodeMap = partContent.partNameToCodeMap;
        Map<String, String> partNameInfoMap = partContent.partNameInfoMap;

        // 创建缺陷名称到ID的映射
        Map<String, String> defectNameToIdMap = new HashMap<>();
        qualityTestProjectViewDtos.forEach(dto -> {
            defectNameToIdMap.put(dto.getName(), dto.getId());
        });

        // 2. 查询 ModelSamplingTaskQuality 获取疵点信息
        List<ModelSamplingTaskQuality> samplingTaskQualities = modelSamplingTaskQualityBiz.queryList(ModelSamplingTaskQualityQueryDto.builder()
                .sampleingTaskId(queryDto.getSampleingTaskId()).articleNo(queryDto.getArticleNo()).suit(queryDto.getSuit()).build());

        // 3. 构建部位与疵点的关联关系
        Map<String, List<JSONObject>> partDefectMap = new LinkedHashMap<>();

        // 初始化所有部位，即使没有疵点数据也要显示
        partNameInfoMap.keySet().forEach(partName -> partDefectMap.putIfAbsent(partName, new ArrayList<>()));


        if (CollUtil.isNotEmpty(samplingTaskQualities)) {
            for (ModelSamplingTaskQuality quality : samplingTaskQualities) {
                String partName = quality.getPartName(); // 获取 partName 字段值

                if (StrUtil.isNotBlank(partName)) {
                    partName = partName.trim(); // 去除前后空格

                    // 从 partNameInfoMap 中获取部位名称
                    String usedPart = partNameInfoMap.get(partName);

                    if (usedPart != null) {
                        // 创建缺陷信息
                        JSONObject defectInfo = new JSONObject();
                        defectInfo.put("id", quality.getId());
                        defectInfo.put("defectCode", quality.getDefectCode());
                        defectInfo.put("defectName", quality.getDefectName());
                        // 添加缺陷对应的qualityTestProject ID
                        defectInfo.put("defectId", defectNameToIdMap.get(quality.getDefectName()));

                        // 按部位分组存储缺陷信息
                        partDefectMap.computeIfAbsent(usedPart, k -> new ArrayList<>()).add(defectInfo);
                    }
                }
            }
        }

        // 4. 构建最终返回结果
        List<JSONObject> result = new ArrayList<>();
        for (Map.Entry<String, List<JSONObject>> entry : partDefectMap.entrySet()) {
            String partName = entry.getKey();
            List<JSONObject> defectList = entry.getValue();

            JSONObject partObject = new JSONObject();
            partObject.put("partName", partName);
            // 从 partNameToCodeMap 获取真实的 partCode
            String partCode = partNameToCodeMap.getOrDefault(partName, "");
            partObject.put("partCode", partCode);
            partObject.put("sampleingTaskId", queryDto.getSampleingTaskId());
            partObject.put("partDefectRelations", defectList);

            result.add(partObject);
        }

        return result;
    }




    private PartContent getPartNameToCodeMapAndPartNameInfoMap(String sampleingTaskId, String articleNo) {
        Map<String, String> partNameToCodeMap = new HashMap<>();
        Map<String, String> partNameInfoMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> dictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.QUALITY_INSPECTION.getCode())
                .build());
        if (CollUtil.isNotEmpty(dictionaryDetailViewDtos)) {
            for (DataDictionaryDetailViewDto dictionaryDetailViewDto : dictionaryDetailViewDtos) {
                partNameToCodeMap.put(dictionaryDetailViewDto.getDictName(), dictionaryDetailViewDto.getDictCode());
                partNameInfoMap.put(dictionaryDetailViewDto.getDictName(), dictionaryDetailViewDto.getDictName());
            }
        } else {
            // 1. 查询 ModelSamplingTaskBom 获取部位相关信息
            List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder()
                    .sampleingTaskId(sampleingTaskId)
                    .articleNo(articleNo)
                    .build());
            Optional.ofNullable(modelSamplingTaskBoms).orElseGet(List::of).forEach(m -> {
                if (StrUtil.isNotBlank(m.getUsedPart())) {
                    // 以部位名称为键，存储部件代码和名称
                    partNameToCodeMap.put(m.getUsedPart(), m.getPartCode());
                    partNameInfoMap.put(m.getUsedPart(), m.getUsedPart());
                }
            });
        }
        return new PartContent(partNameToCodeMap, partNameInfoMap);

    }

    private record PartContent(Map<String, String> partNameToCodeMap,
                               Map<String, String> partNameInfoMap
    ) {
    }
}
