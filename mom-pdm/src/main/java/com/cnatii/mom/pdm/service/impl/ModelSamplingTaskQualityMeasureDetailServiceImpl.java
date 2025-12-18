package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.product.PrePlanInspectType;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.cnatii.mom.common.product.client.PrePlanInspectClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureDetailMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityMeasureDetailService;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasureDetailPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureDetailGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 任务质检款式尺寸详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
@AllArgsConstructor
public class ModelSamplingTaskQualityMeasureDetailServiceImpl implements ModelSamplingTaskQualityMeasureDetailService {

    private final ModelSamplingTaskQualityMeasureDetailBiz biz;
    private final ModelSamplingTaskQualityMeasureBiz qualityMeasureBiz;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelSizeGroupBiz modelSizeGroupBiz;
    private final ModelSizeGroupDetailBiz modelSizeGroupDetailBiz;
    private final ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    private final ModelSamplingTaskAllocationBiz modelSamplingTaskAllocationBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private SampleProductionReportService sampleProductionReportService;

    @Resource
    private PrePlanInspectClient prePlanInspectClient;

    /**
     * 提交保存尺寸详情数据
     *
     * @param putVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean submitSave(ModelSamplingTaskQualityMeasurePutVo putVo) {

        if (CollUtil.isEmpty(putVo.getQualityMeasureDetailList())){
            throw new ServiceException("没有规格尺寸数据不可保存");
        }
        //校验样衣报工人数据
        if (StrUtil.isBlank(putVo.getSeamingReportPersonId())){
            throw new ServiceException("样衣报工人必填:seamingReportPersonId");
        }

        //样衣报工用户设置
        AccountUserViewDto userViewDto = accountUserClient.getUserById(putVo.getSeamingReportPersonId());
        if (userViewDto == null){
            throw new ServiceException("查询不到用户数据");
        }
        putVo.setSeamingReportPersonId(userViewDto.getId());
        putVo.setSeamingReportPersonName(userViewDto.getName());

        if (putVo.getId() == null){

            //校验该样衣是否已保存过
            List<ModelSamplingTaskQualityMeasure> qualityMeasures = qualityMeasureBiz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskId(putVo.getSampleingTaskId()).measure(putVo.getMeasure()).sampleNo(putVo.getSampleNo()).build());
            if (CollUtil.isNotEmpty(qualityMeasures)){
                throw new ServiceException("该样衣已报工过,请刷新重试");
            }

            //新增
            ModelSamplingTaskQualityMeasureAddDto addDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.putVo2AddDto(putVo);
            addDto.setId(IdUtil.getSnowflakeNextIdStr());
            addDto.setQualityReportPersonId(LoginHelper.getUserId());
            addDto.setQualityReportPersonName(LoginHelper.getNickname());
            addDto.setQualityReportDate(LocalDate.now());


            //查询款式
            ModelViewDto modelViewDto = productModelClient.queryById(putVo.getModelId());
            addDto.setBrandId(modelViewDto.getBrandId());
            addDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
            addDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
            addDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            addDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
            addDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());

            qualityMeasureBiz.add(addDto);
            //id赋值，下面要进行保存数据处理
            putVo.setId(addDto.getId());
        }else {
            //修改
            ModelSamplingTaskQualityMeasureModifyDto measureModifyDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.putVo2Dto(putVo);
            qualityMeasureBiz.update(measureModifyDto);
        }

        List<ModelSamplingTaskQualityMeasureDetailPutVo> measureDetailList = putVo.getQualityMeasureDetailList();
        //过滤有id的
        List<ModelSamplingTaskQualityMeasureDetailPutVo> updateDetailPutVos = measureDetailList.stream().filter(f -> StrUtil.isNotBlank(f.getId())).toList();
        if (CollUtil.isNotEmpty(updateDetailPutVos)){
            //修改数据
            List<ModelSamplingTaskQualityMeasureDetail> qualityMeasureDetails = BeanUtil.copyToList(updateDetailPutVos, ModelSamplingTaskQualityMeasureDetail.class);
            biz.updateBatchById(qualityMeasureDetails);
        }
        //过滤没id的
        List<ModelSamplingTaskQualityMeasureDetailPutVo> addDetailPutVos = measureDetailList.stream().filter(f -> StrUtil.isBlank(f.getId())).toList();
        if (CollUtil.isNotEmpty(addDetailPutVos)){
            List<ModelSamplingTaskQualityMeasureDetailAddDto> addList =  ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.putVoList2AddDtoList(addDetailPutVos);
            addList.forEach(f -> {
                f.setQualityMeasureId(putVo.getId());
            });
            biz.batchAdd(addList);
        }

        //查询细码数据
        int measuresQuantitySum = 0;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(putVo.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            measuresQuantitySum = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
        }

        //校验样衣报工数据
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = qualityMeasureBiz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskId(putVo.getSampleingTaskId()).articleNo(putVo.getArticleNo()).build());
        if (CollUtil.isNotEmpty(qualityMeasures) && qualityMeasures.size() > measuresQuantitySum){
            throw new ServiceException("报工总数:"+qualityMeasures.size() + ",超出该颜色尺码总数:"+ measuresQuantitySum);
        }

        if ( putVo.getId() != null){
            ModelSamplingTaskQualityMeasure qualityMeasure = qualityMeasureBiz.queryById(putVo.getId());
                sampleProductionReportService.updateReport(SampleProductionReportModifyDto.builder()
                    .modelCode(qualityMeasure.getModelCode())
                    .styleClassifyName(qualityMeasure.getStyleClassifyName())
                    .modelId(qualityMeasure.getModelId())
                    .build());
        }

        return true;
    }

    /**
     * 根据条件查询任务质检款式尺寸详情表列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureDetailViewDto> queryMeasureDetailList(ModelSamplingTaskQualityMeasureDetailQueryDto queryDto) {

        //校验任务主键和质检尺码主键不能为空
        if (StrUtil.isBlank(queryDto.getSampleingTaskId()) || StrUtil.isBlank(queryDto.getQualityMeasureId())){
            throw new ServiceException("任务主键和质检尺码主键不能为空");
        }


        //查询任务信息
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(queryDto.getSampleingTaskId());
        //查询尺码数据
        ModelSamplingTaskQualityMeasure qualityMeasure = qualityMeasureBiz.queryById(queryDto.getQualityMeasureId());
        //查询款式尺寸表
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
        if (CollUtil.isEmpty(modelSizeGroups)){
            //没有尺寸直接返回
            return null;
        }

        //查询款式尺寸明细数据
        Map<String, ModelSizeGroupDetail> sizeGroupDetailMap = getModelSizeGroupDetailMap(qualityMeasure.getMeasure(), modelSamplingTask.getModelId());

        //查询已经保存的数据
        ModelSamplingTaskQualityMeasureDetailQueryDto detailQueryDto = ModelSamplingTaskQualityMeasureDetailQueryDto
                .builder()
                .sampleingTaskId(queryDto.getSampleingTaskId())
                .qualityMeasureId(queryDto.getQualityMeasureId())
                .build();
        List<ModelSamplingTaskQualityMeasureDetail> measureDetails = biz.queryList(detailQueryDto);
        Map<String, ModelSamplingTaskQualityMeasureDetail> measureDetailMap;
        if (CollUtil.isNotEmpty(measureDetails)){
            measureDetailMap = measureDetails.stream().collect(Collectors.toMap(ModelSamplingTaskQualityMeasureDetail::getModelSizeGroupId, Function.identity(), (k1, k2) -> k1));
        }else {
            measureDetailMap = new HashMap<>();
        }

        //遍历处理款式尺寸数据
        List<ModelSamplingTaskQualityMeasureDetailViewDto> resultList = new ArrayList<>();
        modelSizeGroups.forEach(f -> {
            ModelSamplingTaskQualityMeasureDetailViewDto detailViewDto = ModelSamplingTaskQualityMeasureDetailViewDto.builder().build();
            resultList.add(detailViewDto);
            //查询已保存的数据
            ModelSamplingTaskQualityMeasureDetail measureDetail = measureDetailMap.get(f.getId());
            if (measureDetail != null){
                //已经有保存过数据
                BeanUtil.copyProperties(measureDetail, detailViewDto);
                detailViewDto.setKey(measureDetail.getId());
            }else {
                //虚拟key
                detailViewDto.setKey(IdUtil.getSnowflakeNextIdStr());
                detailViewDto.setSampleingTaskId(modelSamplingTask.getId());
                detailViewDto.setModelId(modelSamplingTask.getModelId());
                detailViewDto.setModelCode(modelSamplingTask.getModelCode());
                detailViewDto.setQualityMeasureId(qualityMeasure.getId());
                detailViewDto.setModelSizeGroupId(f.getId());
//                detailViewDto.setPartCode(f.getPartCode());
                detailViewDto.setPartName(f.getPartName());
                detailViewDto.setMeasure(qualityMeasure.getMeasure());
                //标准尺码数据
                ModelSizeGroupDetail sizeGroupDetail = sizeGroupDetailMap.get(f.getId());
                if (sizeGroupDetail != null){
                    String StandardSizeData = sizeGroupDetail.getSizeData() + f.getSpecificationUnit() + " " + f.getTolerance();
                    detailViewDto.setStandardSizeData(StandardSizeData);
                }
                //测量数据
                detailViewDto.setActualSizeData("");
            }
        });

        return resultList;
    }

    /**
     * 查询tab页尺码详情数据
     * @param queryDto
     * @return
     */
    @Override
    public ModelSamplingTaskQualityMeasureGetVo queryTabMeasureDetail(ModelSamplingTaskQualityMeasureQueryDto queryDto) {

        //校验参数
        if (StrUtil.isBlank(queryDto.getSampleNo()) || StrUtil.isBlank(queryDto.getSampleingTaskId())){
            throw new ServiceException("字段缺失.样衣编码字段:sampleNo,任务id:sampleingTaskId");
        }
        //查询样衣数据
        ModelDetailBarcode modelDetailBarcode = modelDetailBarcodeBiz.queryByModel(ModelDetailBarcodeQueryDto.builder()
                .sampleNo(queryDto.getSampleNo())
                .sampleingTaskId(queryDto.getSampleingTaskId()).build());
        if (Objects.isNull(modelDetailBarcode)){
            throw new ServiceException("查询不到样衣数据");
        }

        //查询款式尺寸表
        ModelSizeGroupQueryDto groupQueryDto = ModelSizeGroupQueryDto.builder().modelId(modelDetailBarcode.getModelId()).build();
        groupQueryDto.setSortColumn("+detailNo,+partName");
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(groupQueryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            //没有尺寸直接返回
            return null;
        }

        //查询规格数据
        ModelSamplingTaskQualityMeasure qualityMeasure = qualityMeasureBiz.queryByModel(ModelSamplingTaskQualityMeasureQueryDto.builder()
                .sampleingTaskId(modelDetailBarcode.getSampleingTaskId())
                .sampleNo(modelDetailBarcode.getSampleNo())
                .build());

        //获取已经保存过的规格尺码数据
        Map<String, ModelSamplingTaskQualityMeasureDetail> measureDetailMap = getTaskQualityMeasureDetailMap(queryDto, qualityMeasure);

        //查询款式尺寸明细数据
        Map<String, ModelSizeGroupDetail> sizeGroupDetailMap = getModelSizeGroupDetailMap(modelDetailBarcode.getMeasure(), modelDetailBarcode.getModelId());

        //遍历处理款式尺寸数据
        List<ModelSamplingTaskQualityMeasureDetailGetVo> resultList = new ArrayList<>();
        modelSizeGroups.forEach(f -> {
            ModelSamplingTaskQualityMeasureDetailGetVo detailViewDto = ModelSamplingTaskQualityMeasureDetailGetVo.builder().build();
            resultList.add(detailViewDto);
            //查询已保存的数据
            ModelSamplingTaskQualityMeasureDetail measureDetail = measureDetailMap.get(f.getId());
            if (measureDetail != null){
                //已经有保存过数据
                BeanUtil.copyProperties(measureDetail, detailViewDto);
                detailViewDto.setKey(measureDetail.getId());
            }else {
                //虚拟key
                detailViewDto.setKey(IdUtil.getSnowflakeNextIdStr());
                detailViewDto.setSampleingTaskId(modelDetailBarcode.getSampleingTaskId());
                detailViewDto.setModelId(modelDetailBarcode.getModelId());
                detailViewDto.setModelCode(modelDetailBarcode.getModelCode());
                detailViewDto.setModelSizeGroupId(f.getId());
//                detailViewDto.setPartCode(f.getPartCode());
                detailViewDto.setPartCode(f.getPartName());
                detailViewDto.setPartName(f.getPartName());
                detailViewDto.setMeasurementMethhod(f.getMeasurementMethhod());
                detailViewDto.setSpecificationUnit(f.getSpecificationUnit());
                detailViewDto.setTolerance(f.getTolerance());
                detailViewDto.setMeasure(modelDetailBarcode.getMeasure());
                //id设置
                if (qualityMeasure != null) {
                    detailViewDto.setQualityMeasureId(qualityMeasure.getId());
                }
                //标准尺码数据
                ModelSizeGroupDetail sizeGroupDetail = sizeGroupDetailMap.get(f.getId());
                if (sizeGroupDetail != null){
                    String StandardSizeData = sizeGroupDetail.getSizeData();
                    detailViewDto.setStandardSizeData(StandardSizeData);
                }
                //测量数据
                detailViewDto.setActualSizeData("");
            }
        });


        ModelSamplingTaskQualityMeasureGetVo qualityMeasureGetVo = ModelSamplingTaskQualityMeasureGetVo.builder().build();
        qualityMeasureGetVo.setModelId(modelDetailBarcode.getModelId());
        qualityMeasureGetVo.setModelCode(modelDetailBarcode.getModelCode());
        qualityMeasureGetVo.setSampleingTaskId(modelDetailBarcode.getSampleingTaskId());
        qualityMeasureGetVo.setMeasure(modelDetailBarcode.getMeasure());
        qualityMeasureGetVo.setArticleNo(modelDetailBarcode.getArticleNo());
        qualityMeasureGetVo.setColorName(modelDetailBarcode.getColorName());
        qualityMeasureGetVo.setSampleNo(modelDetailBarcode.getSampleNo());
        //查询已报工数据
        if (qualityMeasure != null){
            qualityMeasureGetVo.setId(qualityMeasure.getId());
            qualityMeasureGetVo.setQualityMeasureId(qualityMeasure.getId());
            qualityMeasureGetVo.setSeamingReportPersonId(qualityMeasure.getSeamingReportPersonId());
            qualityMeasureGetVo.setSeamingReportPersonName(qualityMeasure.getSeamingReportPersonName());
            qualityMeasureGetVo.setQualityReportPersonId(qualityMeasure.getQualityReportPersonId());
            qualityMeasureGetVo.setQualityReportPersonName(qualityMeasure.getQualityReportPersonName());
            qualityMeasureGetVo.setQualityReportDate(qualityMeasure.getQualityReportDate());
        }else {
            //默认报工人
            List<ModelSamplingTaskAllocation> samplingTaskAllocations = modelSamplingTaskAllocationBiz.queryList(ModelSamplingTaskAllocationQueryDto.builder().processCode(DataProcessConfigType.SEWING.getCode()).sampleingTaskId(modelDetailBarcode.getSampleingTaskId()).build());
            if (CollUtil.isNotEmpty(samplingTaskAllocations)){
                ModelSamplingTaskAllocation taskAllocation = samplingTaskAllocations.get(0);
                qualityMeasureGetVo.setSeamingReportPersonId(taskAllocation.getPersonId());
                qualityMeasureGetVo.setSeamingReportPersonName(taskAllocation.getPersonName());
            }
        }
        qualityMeasureGetVo.setQualityMeasureDetailList(resultList);

        return qualityMeasureGetVo;
    }

    private Map<String, ModelSizeGroupDetail> getModelSizeGroupDetailMap(String modelDetailBarcode, String modelDetailBarcode1) {
        Map<String, ModelSizeGroupDetail> sizeGroupDetailMap;
        List<ModelSizeGroupDetail> modelSizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder()
                .modelSize(modelDetailBarcode)
                .modelId(modelDetailBarcode1).build());
        if (CollUtil.isNotEmpty(modelSizeGroupDetails)) {
            sizeGroupDetailMap = modelSizeGroupDetails.stream().collect(Collectors.toMap(ModelSizeGroupDetail::getModelSizeGroupId, Function.identity(), (k1, k2) -> k1));
        } else {
            sizeGroupDetailMap = new HashMap<>();
        }
        return sizeGroupDetailMap;
    }

    private Map<String, ModelSamplingTaskQualityMeasureDetail> getTaskQualityMeasureDetailMap(ModelSamplingTaskQualityMeasureQueryDto queryDto, ModelSamplingTaskQualityMeasure qualityMeasure) {
        Map<String, ModelSamplingTaskQualityMeasureDetail> measureDetailMap;
        if (qualityMeasure != null){
            //查询已经保存的数据
            ModelSamplingTaskQualityMeasureDetailQueryDto detailQueryDto = ModelSamplingTaskQualityMeasureDetailQueryDto
                    .builder()
                    .sampleingTaskId(queryDto.getSampleingTaskId())
                    .qualityMeasureId(qualityMeasure.getId())
                    .build();
            List<ModelSamplingTaskQualityMeasureDetail> measureDetails = biz.queryList(detailQueryDto);
            if (CollUtil.isNotEmpty(measureDetails)){
                measureDetailMap = measureDetails.stream().collect(Collectors.toMap(ModelSamplingTaskQualityMeasureDetail::getModelSizeGroupId, Function.identity(), (k1, k2) -> k1));
            }else {
                measureDetailMap = new HashMap<>();
            }
        }else {
            measureDetailMap = new HashMap<>();
        }
        return measureDetailMap;
    }

    @Override
    public Boolean submitNewSave(ModelSamplingTaskQualityMeasurePutVo putVo) {
        // 定义操作结果布尔值
        boolean operationResult = false;

        // 样衣报工用户设置 - 支持多用户
        List<String> seamingReportPersonIds = putVo.getSeamingReportPersonIdList();
        List<String> seamingReportPersonNames = putVo.getSeamingReportPersonNameList();

        if (CollUtil.isEmpty(seamingReportPersonIds) || CollUtil.isEmpty(seamingReportPersonNames)) {
            throw new ServiceException("样衣报工人必填:seamingReportPersonIdList 和 seamingReportPersonNameList");
        }

        // 将列表转换为逗号分隔的字符串
        String seamingReportPersonIdStr = String.join(",", seamingReportPersonIds);
        String seamingReportPersonNameStr = String.join(",", seamingReportPersonNames);

        putVo.setSeamingReportPersonId(seamingReportPersonIdStr);
        putVo.setSeamingReportPersonName(seamingReportPersonNameStr);

        // 查询该任务，颜色，尺码的样衣数据
        ModelDetailBarcodeQueryDto barcodeQueryDto = ModelDetailBarcodeQueryDto.builder()
                .sampleingTaskId(putVo.getSampleingTaskId())
                .articleNo(putVo.getArticleNo())
                .measure(putVo.getMeasure())
                .colorName(putVo.getColorName())
                .build();
        // 排序
        barcodeQueryDto.setSortColumn("+measureSort");
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(barcodeQueryDto);
        if (CollUtil.isEmpty(modelDetailBarcodes)) {
            throw new ServiceException("该条件查询不到样衣码数据");
        }

        //查询校验当前款式为套装校验套装标识
        ModelViewDto viewDto = productModelClient.queryById(putVo.getModelId());
        if (viewDto.getSuitFlag() && CollUtil.isEmpty(putVo.getSuitList())){
            throw new ServiceException("该款式为套装，请选择正确的套装标识");
        }

        // 查询款式尺寸组数据
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(
                ModelSizeGroupQueryDto.builder()
                        .modelId(putVo.getModelId())
                        .build()
        );

        if (CollUtil.isEmpty(modelSizeGroups)) {
            throw new ServiceException("未找到款式尺寸数据");
        }

        // 查询已报工的样衣数据
        List<ModelSamplingTaskQualityMeasure> existingQualityMeasures = qualityMeasureBiz.queryList(
                ModelSamplingTaskQualityMeasureQueryDto.builder()
                        .sampleingTaskId(putVo.getSampleingTaskId())
                        .articleNo(putVo.getArticleNo())
                        .measure(putVo.getMeasure())
                        .colorName(putVo.getColorName())
                        .sampleNoList(putVo.getSuitList())
                        .build()
        );

        if (CollUtil.isNotEmpty(putVo.getSuitList())){
            for (String suit : putVo.getSuitList()) {
                handleSaveQualityMeasure(putVo, suit, existingQualityMeasures, modelDetailBarcodes, modelSizeGroups);
            }
        }else {
            handleSaveQualityMeasure(putVo, null, existingQualityMeasures, modelDetailBarcodes, modelSizeGroups);
        }

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(putVo.getSampleingTaskId());
        
        //平板质检报工，更新封样质检状态
        handleUpdatePrePlanInspectStatus(putVo, modelSamplingTask);


        if (putVo.getId() != null) {
            ModelSamplingTaskQualityMeasure qualityMeasure = qualityMeasureBiz.queryById(putVo.getId());
            sampleProductionReportService.updateReport(SampleProductionReportModifyDto.builder()
                    .modelCode(qualityMeasure.getModelCode())
                    .styleClassifyName(qualityMeasure.getStyleClassifyName())
                    .modelId(qualityMeasure.getModelId())
                    .build());
        }
       // 所有操作成功完成，设置操作结果为true
        operationResult = true;

        return operationResult;
    }

    /**
     * 平板质检报工，更新封样质检状态
     * @param putVo
     * @param modelSamplingTask
     */
    private void handleUpdatePrePlanInspectStatus(ModelSamplingTaskQualityMeasurePutVo putVo, ModelSamplingTask modelSamplingTask) {
        if (StrUtil.isNotBlank(modelSamplingTask.getPreJobId())){
            //查询任务样衣数量、查询任务样衣质检报工数量、校验是否是封样任务
            //查询样衣数量
            int detailSizeSum = 0;
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(putVo.getSampleingTaskId()).build());
            if (CollUtil.isNotEmpty(modelDetailSizes)){
                detailSizeSum = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
            }
            //查询质检报工数量
            List<ModelSamplingTaskQualityMeasure> qualityMeasures = qualityMeasureBiz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskId(putVo.getSampleingTaskId()).build());
            if (qualityMeasures.size() == detailSizeSum){

                String internalInspecPerson = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getQualityReportPersonId).distinct().collect(Collectors.joining(","));
                String internalInspecPersonName = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getQualityReportPersonName).distinct().collect(Collectors.joining(","));
                String memo = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getMemo).distinct().collect(Collectors.joining(","));

                PrePlanInspectModifyDto inspectModifyDto = PrePlanInspectModifyDto.builder()
                        .preJobId(modelSamplingTask.getPreJobId())
                        .internalInspecPerson(internalInspecPerson)
                        .internalInspecPersonName(internalInspecPersonName)
                        .internalInspecDate(LocalDateTime.now())
                        .internalInspecMemo(memo)
                        .internalInspecResult(PrePlanInspectType.QUALIFIED.getCode())
                        .build();
                prePlanInspectClient.updateInspecResult(inspectModifyDto);
            }
        }
    }

    public static void main(String[] args) {
        String s = null;
        String s1 = null;
//        System.out.println(s.equals(s1));
        System.out.println(s1.equals(s));
    }
    private void handleSaveQualityMeasure(ModelSamplingTaskQualityMeasurePutVo putVo, String suit, List<ModelSamplingTaskQualityMeasure> existingQualityMeasures, List<ModelDetailBarcode> modelDetailBarcodes, List<ModelSizeGroup> modelSizeGroups) {
        // 获取已报工的样衣编号集合
        Set<String> existingSampleNos;
        if (StrUtil.isBlank(suit)){
            existingSampleNos = existingQualityMeasures.stream()
                    .map(ModelSamplingTaskQualityMeasure::getSampleNo)
                    .collect(Collectors.toSet());
        }else {
            existingSampleNos = existingQualityMeasures.stream()
                    .filter(f -> f.getSuit().equals(suit))
                    .map(ModelSamplingTaskQualityMeasure::getSampleNo)
                    .collect(Collectors.toSet());
        }


        // 过滤出未报工的样衣
        List<ModelDetailBarcode> unreportedBarcodes = modelDetailBarcodes.stream()
                .filter(barcode -> !existingSampleNos.contains(barcode.getSampleNo()))
                .toList();

        // 获取报工数量，默认为1
        int reportNum = putVo.getReportNum() != null ? putVo.getReportNum() : 1;
        if (reportNum <= 0) {
            String messageSuit = suit == null ? "" : suit;
            throw new ServiceException(messageSuit + "报工数量必须大于0");
        }

        // 只取前reportNum个未报工的样衣
        List<ModelDetailBarcode> targetBarcodes = unreportedBarcodes.stream()
                .limit(reportNum)
                .toList();


        // 为每个选中的样衣编号创建记录
        for (ModelDetailBarcode modelDetailBarcode : targetBarcodes) {


            // 获取尺码明细映射
            Map<String, ModelSizeGroupDetail> sizeGroupDetailMap = getModelSizeGroupDetailMap(
                    modelDetailBarcode.getMeasure(),
                    modelDetailBarcode.getModelId()
            );

            // 创建新的PutVo实例，避免数据污染
            ModelSamplingTaskQualityMeasurePutVo newPutVo = new ModelSamplingTaskQualityMeasurePutVo();
            BeanUtil.copyProperties(putVo, newPutVo);
            newPutVo.setSampleNo(modelDetailBarcode.getSampleNo());
            newPutVo.setSuit(suit);

            // 校验该样衣是否已保存过（二次检查）
            List<ModelSamplingTaskQualityMeasure> qualityMeasures = qualityMeasureBiz.queryList(
                    ModelSamplingTaskQualityMeasureQueryDto.builder()
                            .sampleingTaskId(newPutVo.getSampleingTaskId())
                            .measure(newPutVo.getMeasure())
                            .sampleNo(newPutVo.getSampleNo())
                            .suit(suit)
                            .build()
            );

            if (CollUtil.isNotEmpty(qualityMeasures)) {
                // 如果已存在，则更新
                ModelSamplingTaskQualityMeasure existingMeasure = qualityMeasures.get(0);
                newPutVo.setId(existingMeasure.getId());
                ModelSamplingTaskQualityMeasureModifyDto measureModifyDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.putVo2Dto(newPutVo);
                qualityMeasureBiz.update(measureModifyDto);
            } else {
                // 新增
                ModelSamplingTaskQualityMeasureAddDto addDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.putVo2AddDto(newPutVo);
                addDto.setId(IdUtil.getSnowflakeNextIdStr());
                addDto.setQualityReportPersonId(LoginHelper.getUserId());
                addDto.setQualityReportPersonName(LoginHelper.getNickname());
                addDto.setQualityReportDate(LocalDate.now());

                // 查询款式
                ModelViewDto modelViewDto = productModelClient.queryById(newPutVo.getModelId());
                addDto.setBrandId(modelViewDto.getBrandId());
                addDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
                addDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                addDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                addDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                addDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                addDto.setSuit(suit);

                qualityMeasureBiz.add(addDto);
                // id赋值，下面要进行保存数据处理
                newPutVo.setId(addDto.getId());
            }

            // 构建尺码详情列表（替代前端传入的数据）
            List<ModelSamplingTaskQualityMeasureDetailPutVo> measureDetailList = new ArrayList<>();

            // 首先查询已存在的尺码详情数据
            Map<String, ModelSamplingTaskQualityMeasureDetail> existingDetailMap = new HashMap<>();
            if (newPutVo.getId() != null) {
                List<ModelSamplingTaskQualityMeasureDetail> existingDetails = biz.queryList(
                        ModelSamplingTaskQualityMeasureDetailQueryDto.builder()
                                .qualityMeasureId(newPutVo.getId())
                                .build()
                );
                if (CollUtil.isNotEmpty(existingDetails)) {
                    existingDetailMap = existingDetails.stream()
                            .collect(Collectors.toMap(
                                    ModelSamplingTaskQualityMeasureDetail::getModelSizeGroupId,
                                    Function.identity()
                            ));
                }
            }

            // 根据款式尺寸组构建尺码详情列表
            for (ModelSizeGroup sizeGroup : modelSizeGroups) {
                ModelSamplingTaskQualityMeasureDetailPutVo detailPutVo = new ModelSamplingTaskQualityMeasureDetailPutVo();

                // 检查是否已存在该尺码详情
                ModelSamplingTaskQualityMeasureDetail existingDetail = existingDetailMap.get(sizeGroup.getId());
                if (existingDetail != null) {
                    // 已存在则使用已有数据
                    BeanUtil.copyProperties(existingDetail, detailPutVo);
                } else {
                    // 不存在则构建新数据
                    detailPutVo.setId(null);
                    detailPutVo.setSampleingTaskId(newPutVo.getSampleingTaskId());
                    detailPutVo.setModelId(modelDetailBarcode.getModelId());
                    detailPutVo.setModelCode(modelDetailBarcode.getModelCode());
                    detailPutVo.setQualityMeasureId(newPutVo.getId());
                    detailPutVo.setModelSizeGroupId(sizeGroup.getId());
                    detailPutVo.setPartName(sizeGroup.getPartName());
                    detailPutVo.setPartCode(sizeGroup.getPartName());
                    detailPutVo.setMeasurementMethhod(sizeGroup.getMeasurementMethhod());
                    detailPutVo.setSpecificationUnit(sizeGroup.getSpecificationUnit());
                    detailPutVo.setTolerance(sizeGroup.getTolerance());
                    detailPutVo.setMeasure(modelDetailBarcode.getMeasure());

                    // 设置标准尺寸数据
                    ModelSizeGroupDetail sizeGroupDetail = sizeGroupDetailMap.get(sizeGroup.getId());
                    if (sizeGroupDetail != null) {
                        detailPutVo.setStandardSizeData(sizeGroupDetail.getSizeData());
                    }
                    detailPutVo.setActualSizeData(""); // 实际测量数据默认为空
                }
                measureDetailList.add(detailPutVo);
            }

            // 更新newPutVo中的尺码详情列表
            newPutVo.setQualityMeasureDetailList(measureDetailList);

            // 过滤有id的
            List<ModelSamplingTaskQualityMeasureDetailPutVo> updateDetailPutVos = measureDetailList.stream().filter(f -> StrUtil.isNotBlank(f.getId())).toList();
            if (CollUtil.isNotEmpty(updateDetailPutVos)) {
                // 修改数据
                List<ModelSamplingTaskQualityMeasureDetail> qualityMeasureDetails = BeanUtil.copyToList(updateDetailPutVos, ModelSamplingTaskQualityMeasureDetail.class);
                biz.updateBatchById(qualityMeasureDetails);
            }
            // 过滤没id的
            List<ModelSamplingTaskQualityMeasureDetailPutVo> addDetailPutVos = measureDetailList.stream().filter(f -> StrUtil.isBlank(f.getId())).toList();
            if (CollUtil.isNotEmpty(addDetailPutVos)) {
                List<ModelSamplingTaskQualityMeasureDetailAddDto> addList = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.putVoList2AddDtoList(addDetailPutVos);
                addList.forEach(f -> {
                    f.setQualityMeasureId(newPutVo.getId());
                });
                biz.batchAdd(addList);
            }
        }
    }
}
