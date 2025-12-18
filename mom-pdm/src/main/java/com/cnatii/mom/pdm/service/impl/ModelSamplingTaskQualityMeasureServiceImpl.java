package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.pdm.SamplingClothingFillingType;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelDetailBarcodeService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityMeasureService;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.query.ModelDetailBarcodeQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 任务质检款式尺寸尺码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
@AllArgsConstructor
public class ModelSamplingTaskQualityMeasureServiceImpl implements ModelSamplingTaskQualityMeasureService {

    private final ModelSamplingTaskQualityMeasureBiz biz;
    private final ModelSamplingTaskQualityMeasureDetailBiz measureDetailBiz;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;
    private final ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;
    @Resource
    private ModelDetailBarcodeService modelDetailBarcodeService;

    @Resource
    private ProductModelClient modelClient;
    @Resource
    private ProductModelBomClient modelBomClient;

    @Override
    public Boolean add(ModelSamplingTaskQualityMeasureAddDto addDto) {

        //校验
        if (StrUtil.isBlank(addDto.getSampleingTaskId())){
            throw new ServiceException("打样任务ID不能为空");
        }

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());
        addDto.setModelId(modelSamplingTask.getModelId());
        addDto.setModelCode(modelSamplingTask.getModelCode());
        ModelViewDto modelViewDto = modelClient.queryById(modelSamplingTask.getModelId());
        addDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
        addDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());

        return biz.add(addDto);
    }

    /**
     * 查询任务质检款式尺寸尺码表列表
     *
     * @param queryDto 查询参数
     * @return 结果列表
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureViewDto> queryList(ModelSamplingTaskQualityMeasureQueryDto queryDto) {

        queryDto.setSortColumn("+id");
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = biz.queryList(queryDto);
        if (CollUtil.isEmpty(qualityMeasures)){
            return null;
        }
        List<ModelSamplingTaskQualityMeasureViewDto> viewDtoList = ModelSamplingTaskQualityMeasureMapper.INSTANCE.entityList2ViewDtoList(qualityMeasures);
        viewDtoList.forEach(f -> f.setQualityMeasureId(f.getId()));

        return viewDtoList;
    }

    /**
     * 查询质检报工尺码tab页签
     * @param qualityMeasureDto
     * @return
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureViewDto> measureTab(ModelSamplingTaskQualityMeasureQueryDto qualityMeasureDto) {

        //校验尺码、任务id、颜色
        if (StrUtil.isBlank(qualityMeasureDto.getSampleingTaskId())
                || StrUtil.isBlank(qualityMeasureDto.getMeasure())
                || StrUtil.isBlank(qualityMeasureDto.getArticleNo())){
            throw new ServiceException("必填字段任务id:sampleingTaskId,尺码:measure,颜色货号:articleNo,未传");
        }
        //查询该任务，颜色，尺码的样衣数据
        ModelDetailBarcodeQueryDto barcodeQueryDto = ModelDetailBarcodeQueryDto.builder()
                .sampleingTaskId(qualityMeasureDto.getSampleingTaskId())
                .articleNo(qualityMeasureDto.getArticleNo())
                .measure(qualityMeasureDto.getMeasure())
                .build();
        //排序
        barcodeQueryDto.setSortColumn("+measureSort");
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(barcodeQueryDto);
        if (CollUtil.isEmpty(modelDetailBarcodes)){
            throw new ServiceException("该条件查询不到样衣码数据");
        }

        //查询已报工的样衣数据
        Map<String, ModelSamplingTaskQualityMeasure> qualityMeasureMap;
        List<String> sampleNoList;
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder()
                .sampleingTaskId(qualityMeasureDto.getSampleingTaskId())
                .articleNo(qualityMeasureDto.getArticleNo())
                .measure(qualityMeasureDto.getMeasure())
                .build());
        if (CollUtil.isNotEmpty(qualityMeasures)){
            qualityMeasureMap = qualityMeasures.stream().collect(Collectors.toMap(ModelSamplingTaskQualityMeasure::getSampleNo, Function.identity(), (k1, k2) -> k2));
            sampleNoList = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getSampleNo).toList();
        }else {
            qualityMeasureMap = new HashMap<>();
            sampleNoList = new ArrayList<>();
        }

        //已经质检报工过的需要排后面
        List<ModelDetailBarcode> useDetailBarcodes = modelDetailBarcodes.stream().filter(f -> sampleNoList.contains(f.getSampleNo())).toList();
        //没有质检的样衣排前面
        List<ModelDetailBarcode> detailBarcodeList = modelDetailBarcodes.stream().filter(f -> !sampleNoList.contains(f.getSampleNo())).collect(Collectors.toList());

        //将报工过的数据排后面
        if (CollUtil.isNotEmpty(useDetailBarcodes)){
            detailBarcodeList.addAll(useDetailBarcodes);
        }

        //返回数据处理
        List<ModelSamplingTaskQualityMeasureViewDto> measureGetVos = new ArrayList<>();
        //排序过的数据处理
        detailBarcodeList.forEach(modelDetailBarcode -> {
            //返回数据
            ModelSamplingTaskQualityMeasureViewDto measureViewDto = ModelSamplingTaskQualityMeasureViewDto.builder().build();
            measureGetVos.add(measureViewDto);
            //数据处理
            measureViewDto.setSampleingTaskId(modelDetailBarcode.getSampleingTaskId());
            measureViewDto.setMeasure(modelDetailBarcode.getMeasure());
            measureViewDto.setMeasure(modelDetailBarcode.getMeasure());
            measureViewDto.setArticleNo(modelDetailBarcode.getArticleNo());
            measureViewDto.setColorName(modelDetailBarcode.getColorName());
            measureViewDto.setSampleNo(modelDetailBarcode.getSampleNo());
            measureViewDto.setMeasureSort(modelDetailBarcode.getMeasureSort());
            if (modelDetailBarcode.getMeasureSort() != null){
                measureViewDto.setMeasureAndSort(modelDetailBarcode.getMeasure() + "(" + modelDetailBarcode.getMeasureSort() + ")");
            }else {
                measureViewDto.setMeasureSort(1);
                measureViewDto.setMeasureAndSort(modelDetailBarcode.getMeasure() + "(1)");
            }
            //查询已报工数据
            ModelSamplingTaskQualityMeasure taskQualityMeasure = qualityMeasureMap.get(modelDetailBarcode.getSampleNo());
            if (taskQualityMeasure != null){
                measureViewDto.setId(taskQualityMeasure.getId());
                measureViewDto.setQualityMeasureId(taskQualityMeasure.getId());
                measureViewDto.setSeamingReportPersonId(taskQualityMeasure.getSeamingReportPersonId());
                measureViewDto.setSeamingReportPersonName(taskQualityMeasure.getSeamingReportPersonName());
                measureViewDto.setQualityReportPersonId(taskQualityMeasure.getQualityReportPersonId());
                measureViewDto.setQualityReportPersonName(taskQualityMeasure.getQualityReportPersonName());
                measureViewDto.setQualityReportDate(taskQualityMeasure.getQualityReportDate());
            }
        });

        return measureGetVos;
    }

    /**
     * 查询本地数据
     * @param qualityMeasureDto
     * @return
     */
    @Override
    public RestResult<List<ModelSamplingTaskQualityMeasureGetNewVo>> queryPage(ModelSamplingTaskQualityMeasureQueryDto qualityMeasureDto) {

        //模糊查询
        if (StrUtil.isNotBlank(qualityMeasureDto.getModelCode())){
            qualityMeasureDto.setLikeModelCode(qualityMeasureDto.getModelCode());
            qualityMeasureDto.setModelCode(null);
        }
        if (StrUtil.isNotBlank(qualityMeasureDto.getArticleNo())){
            qualityMeasureDto.setLikeArticleNo(qualityMeasureDto.getArticleNo());
            qualityMeasureDto.setArticleNo(null);
        }
        if (StrUtil.isNotBlank(qualityMeasureDto.getSampleNo())){
            qualityMeasureDto.setLikeSampleNo(qualityMeasureDto.getSampleNo());
            qualityMeasureDto.setSampleNo(null);
        }
        //获取查询日期区间
        if (CollUtil.isNotEmpty(qualityMeasureDto.getCreateTimeList())) {
            List<String> dayDates = qualityMeasureDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(0));
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(1));
            qualityMeasureDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            qualityMeasureDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }


        PageInfo<ModelSamplingTaskQualityMeasureViewDto> pageInfo = biz.queryModelSamplingTaskQualityMeasurePage(qualityMeasureDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        //遍历解析列表数据
        List<ModelSamplingTaskQualityMeasureGetNewVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2NewVo(pageInfo.getList());


        //查询任务数据
        Map<String, ModelSamplingTask> samplingTaskMap;
        List<String> taskIdList = getVoList.stream().map(ModelSamplingTaskQualityMeasureGetNewVo::getSampleingTaskId).distinct().toList();
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelSamplingTasks)){
            samplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        }else {
            samplingTaskMap = new HashMap<>();
        }

        //查询款式
        Map<String, ModelViewDto> modelViewDtoMap;
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskQualityMeasureGetNewVo::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getModelId, Function.identity()));
        }else {
            modelViewDtoMap = new HashMap<>();
        }


        List<ModelBomViewDto> modelBomViewList = modelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, String> modelBomIdAndMaterialTextureMap = Optional.ofNullable(modelBomViewList).orElse(new ArrayList<>())
                .stream().filter(f -> f.getModelId() != null && f.getMaterialTexture() != null)
                .collect(Collectors.toMap(ModelBomViewDto::getModelId, ModelBomViewDto::getMaterialTexture, (key1, key2) -> key1));

        //遍历查询
        getVoList.forEach(returnVo -> {

            //打印状态
            returnVo.setSamplePrintStatusName(returnVo.getSamplePrintStatus() == null || !returnVo.getSamplePrintStatus() ? "待打印":"已打印");
            //款式数据
            ModelViewDto modelViewDto = modelViewDtoMap.get(returnVo.getModelId());
            if (modelViewDto != null){
                returnVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                returnVo.setBrandName(modelViewDto.getBrandName());
                returnVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                returnVo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                returnVo.setBusinessPieceName(modelViewDto.getBusinessPieceName());
                returnVo.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                returnVo.setProductLine(modelViewDto.getProductLine());
            }
            //任务数据
            ModelSamplingTask modelSamplingTask = samplingTaskMap.get(returnVo.getSampleingTaskId());
            if (modelSamplingTask != null){
                returnVo.setStageDictionaryDetailName(returnVo.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
            }

            SamplingClothingFillingType samplingClothingFillingType = SamplingClothingFillingType.getByMaterialTexture(modelBomIdAndMaterialTextureMap.get(returnVo.getModelId()));
            returnVo.setBtnsStatus(!samplingClothingFillingType.equals(SamplingClothingFillingType.OTHER) ? "1" : "0");
        });

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询样衣码打印数据
     * @param queryVo2Dto
     * @return
     */
    @Override
    public List<ModelDetailBarcodeGetVo> queryDetailBarcodePrintList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto) {

        if (StrUtil.isBlank(queryVo2Dto.getId()) && CollUtil.isEmpty(queryVo2Dto.getIdList())){
            throw new ServiceException("打印样衣码行id列表必填:idList 或 id");
        }
        if (StrUtil.isNotBlank(queryVo2Dto.getId())){
            queryVo2Dto.setIdList(List.of(queryVo2Dto.getId()));
        }
        //查找质检报工样衣
        List<ModelSamplingTaskQualityMeasure> taskQualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder()
                .idList(queryVo2Dto.getIdList())
                .build());
        if (CollUtil.isEmpty(taskQualityMeasures)){
            throw new ServiceException("查询不到质检样衣数据");
        }
        List<String> sampleNoList = taskQualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getSampleNo).distinct().toList();

        List<ModelDetailBarcodeGetVo> modelDetailBarcodeGetVos = modelDetailBarcodeService.queryList(ModelDetailBarcodeQueryVo.builder()
                .sampleNoList(sampleNoList)
                .build());
        if (CollUtil.isEmpty(modelDetailBarcodeGetVos)){
            throw new ServiceException("查询不到样衣码数据");
        }

        //查询质检数据
        Map<String, ModelSamplingTaskQualityMeasure> qualityMeasureMap;
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder()
                .sampleNoList(sampleNoList)
                .build());
        if (CollUtil.isNotEmpty(qualityMeasures)){
            qualityMeasureMap = qualityMeasures.stream().collect(Collectors.toMap(ModelSamplingTaskQualityMeasure::getSampleNo, Function.identity(), (k1, k2) -> k2));
        }else {
            qualityMeasureMap = new HashMap<>();
        }


        //查询流程配置版师
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap;
        List<String> taskIdList = modelDetailBarcodeGetVos.stream().map(ModelDetailBarcodeGetVo::getSampleingTaskId).toList();
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).processCode(DataProcessConfigType.PATTERN_MAKER.getCode()).build());
        if (CollUtil.isNotEmpty(samplingTaskProocesses)){
            samplingTaskProocessMap = samplingTaskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity(),(k1,k2)->k2));
        }else {
            samplingTaskProocessMap = new HashMap<>();
        }

        //返回打印数据
        Map<String, String> samplingTaskQualityMeasureIdMap = taskQualityMeasures.stream().collect(Collectors.toMap(ModelSamplingTaskQualityMeasure::getSampleNo, ModelSamplingTaskQualityMeasure::getId, (a1, a2) -> a2));
        modelDetailBarcodeGetVos.forEach(f ->{
            //样衣工
            ModelSamplingTaskQualityMeasure qualityMeasure = qualityMeasureMap.get(f.getSampleNo());
            if (qualityMeasure != null){
                f.setSeamingReportPersonName(qualityMeasure.getSeamingReportPersonName());
            }
            //版师
            ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(f.getSampleingTaskId());
            if (samplingTaskProocess != null){
                f.setMarkerName(samplingTaskProocess.getConfirmUserName());
            }
            f.setSamplingTaskQualityMeasureId(samplingTaskQualityMeasureIdMap.getOrDefault(f.getSampleNo(), null));
        });
        return modelDetailBarcodeGetVos;
    }

    /**
     * 查询填充信息打印数据
     *
     * @param queryVo2Dto
     * @return
     */
    @Override
    public List<ModelStuffingInfoGetVo> queryStuffingInfoPrintList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto) {

        if (StrUtil.isBlank(queryVo2Dto.getId()) && CollUtil.isEmpty(queryVo2Dto.getIdList())) {
            throw new ServiceException("打印填充信息行id列表必填:idList 或 id");
        }
        if (StrUtil.isNotBlank(queryVo2Dto.getId())) {
            queryVo2Dto.setIdList(List.of(queryVo2Dto.getId()));
        }
        //查找质检报工样衣
        List<ModelSamplingTaskQualityMeasure> taskQualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().idList(queryVo2Dto.getIdList()).build());
        if (CollUtil.isEmpty(taskQualityMeasures)) {
            throw new ServiceException("查询不到质检样衣数据");
        }

        //获取任务ID列表
        List<String> taskIdList = taskQualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getSampleingTaskId).distinct().toList();

        //查询BOM信息（任务相关的所有BOM数据）
        List<ModelSamplingTaskBom> taskBomList = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder()
                .sampleingTaskIdList(taskIdList)
                .build());

        List<ModelBomViewDto> modelBomViewList = modelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(taskBomList.stream().map(ModelSamplingTaskBom::getModelId).distinct().toList()).build());
        Map<String, String> materialIdTextureMaps = Optional.ofNullable(modelBomViewList).orElse(new ArrayList<>())
                .stream().filter(f -> f.getModelId() != null && f.getMaterialTexture() != null)
                .collect(Collectors.toMap(ModelBomViewDto::getMaterialId, ModelBomViewDto::getMaterialTexture, (k1, k2) -> k2));

        //组装返回数据
        List<ModelStuffingInfoGetVo> result = new ArrayList<>();

        //按样衣编号分组并去重
        Map<String, List<ModelSamplingTaskQualityMeasure>> sampleNoGroupMap = taskQualityMeasures.stream()
                .collect(Collectors.groupingBy(ModelSamplingTaskQualityMeasure::getSampleNo));

        //处理每个唯一的样衣编号
        for (Map.Entry<String, List<ModelSamplingTaskQualityMeasure>> entry : sampleNoGroupMap.entrySet()) {
            String sampleNo = entry.getKey();
            ModelSamplingTaskQualityMeasure firstMeasure = entry.getValue().get(0); // 取第一个作为代表

            ModelStuffingInfoGetVo infoGetVo = new ModelStuffingInfoGetVo();
            infoGetVo.setSampleNo(sampleNo);
            infoGetVo.setModelCode(firstMeasure.getModelCode());

            //获取该样衣对应的BOM填充信息
            List<ModelStuffingInfoVo> stuffingInfoList = new ArrayList<>();
            if (CollUtil.isNotEmpty(taskBomList)) {
                //筛选出该样衣精确任务ID的BOM数据并去重（按使用部位+物料名称）
                List<ModelSamplingTaskBom> relatedTaskBom = taskBomList.stream()
                        .filter(bom -> bom.getSampleingTaskId().equals(firstMeasure.getSampleingTaskId()))
                        .collect(Collectors.collectingAndThen(
                                Collectors.toMap(
                                        bom -> bom.getUsedPart() + "-" + bom.getMaterialName(),
                                        Function.identity(),
                                        (existing, replacement) -> existing
                                ),
                                map -> new ArrayList<>(map.values())
                        ));

                //转换为填充信息VO
                for (ModelSamplingTaskBom taskBom : relatedTaskBom) {
                    SamplingClothingFillingType fillingType = SamplingClothingFillingType.getByMaterialTexture(materialIdTextureMaps.get(taskBom.getMaterialId()));
                    if (fillingType.equals(SamplingClothingFillingType.OTHER)) {
                        continue;
                    }

                    ModelStuffingInfoVo infoVo = new ModelStuffingInfoVo();
                    infoVo.setUsePart(taskBom.getUsedPart());
                    infoVo.setMaterialName(taskBom.getMaterialName());
                    infoVo.setFillingAmount(BigDecimal.ZERO);
                    infoVo.setFillingType(fillingType.getCode());
                    stuffingInfoList.add(infoVo);
                }
                
                // 根据填充类型排序：羽绒(0) -> 棉(1) -> 其他(2)
                stuffingInfoList.sort(Comparator.comparingInt(ModelStuffingInfoVo::getFillingType));
            }
            infoGetVo.setStuffingInfoList(stuffingInfoList);

            result.add(infoGetVo);
        }

        return result;
    }

    /**
     * 查询样衣码规格打印数据
     * @param queryVo2Dto
     * @return
     */
    @Override
    public ModelSamplingTaskQualityMeasureGetVo querySizeGroupList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto) {
        //校验
        if (StrUtil.isBlank(queryVo2Dto.getId())){
            throw new ServiceException("查询条件主键未空:id");
        }
        //查询样衣质检主数据
        ModelSamplingTaskQualityMeasure qualityMeasure = biz.queryById(queryVo2Dto.getId());
        if (qualityMeasure == null){
            throw new ServiceException("查询不到质检报工数据");
        }
        ModelSamplingTaskQualityMeasureGetVo qualityMeasureGetVo = ModelSamplingTaskQualityMeasureMapper.INSTANCE.entity2Vo(qualityMeasure);

        //查询规格数据
        List<ModelSamplingTaskQualityMeasureDetail> measureDetails = measureDetailBiz.queryList(ModelSamplingTaskQualityMeasureDetailQueryDto.builder().qualityMeasureId(qualityMeasure.getId()).build());
        List<ModelSamplingTaskQualityMeasureDetailGetVo> detailGetVos = BeanUtil.copyToList(measureDetails, ModelSamplingTaskQualityMeasureDetailGetVo.class);
        detailGetVos.stream().forEach(detailGetVo -> {
            detailGetVo.setPartName(detailGetVo.getPartCode()+"-"+detailGetVo.getMeasurementMethhod());
        });
        qualityMeasureGetVo.setQualityMeasureDetailList(detailGetVos);

        //开发订单跟单人
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(qualityMeasure.getSampleingTaskId()).processCode(DataProcessConfigType.DEVELOP_ORDER.getCode()).build());
        if (samplingTaskProocess != null){
            qualityMeasureGetVo.setMerchandiser(samplingTaskProocess.getConfirmUserName());
        }

        //规格表(上下装)
        ModelViewDto modelViewDto = modelClient.queryById(qualityMeasure.getModelId());
        if(modelViewDto != null){
            //上下装设置
            qualityMeasureGetVo.setUdClothingNameJoint("规格表"+"("+modelViewDto.getUdClothingDictionaryDetailName()+")");
        }

        return qualityMeasureGetVo;
    }

    @Override
    public Boolean updatePrintStatus(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto) {


        if (StrUtil.isBlank(queryVo2Dto.getId()) && CollUtil.isEmpty(queryVo2Dto.getIdList())){
            throw new ServiceException("打印样衣码行id列表必填:idList 或 id");
        }
        if (StrUtil.isNotBlank(queryVo2Dto.getId())){
            queryVo2Dto.setIdList(List.of(queryVo2Dto.getId()));
        }
        //查找质检报工样衣
        List<ModelSamplingTaskQualityMeasure> taskQualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().idList(queryVo2Dto.getIdList()).build());
        if (CollUtil.isEmpty(taskQualityMeasures)){
            throw new ServiceException("查询不到质检样衣数据");
        }

        //更新打印状态状态
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = taskQualityMeasures.stream().filter(f -> !f.getSamplePrintStatus()).toList();
        if (CollUtil.isNotEmpty(qualityMeasures)){
            List<ModelSamplingTaskQualityMeasure> measureList = qualityMeasures.stream().map(m -> ModelSamplingTaskQualityMeasure.builder().id(m.getId()).samplePrintStatus(Boolean.TRUE).build()).toList();
            biz.updateBatchById(measureList);
        }

        return true;
    }

    /**
     * 查询质检样衣报工记录
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject queryQualityMeasureRecord(ModelSamplingTaskQualityMeasureQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getSampleingTaskId())){
            throw new ServiceException("任务主键不能为空:sampleingTaskId");
        }
        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(queryVo.getSampleingTaskId());
        if (modelSamplingTask == null){
            throw new ServiceException("查询不到任务");
        }

        List<ModelSamplingTaskQualityMeasure> samplingTaskQualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskId(queryVo.getSampleingTaskId()).build());

        JSONObject returnObject = new JSONObject();
        //当前时间
        returnObject.put("localDate", LocalDateTime.now());
        //质检类型
        returnObject.put("qualityType", "样衣质检");
        //账号
        returnObject.put("userNme", LoginHelper.getNickname()+"("+LoginHelper.getUsername()+")");
        //今日报工
        returnObject.put("todayRecord", 0);
        //总报工
        returnObject.put("totalRecord", 0);
        //款号
        returnObject.put("modelCode", modelSamplingTask.getModelCode());
        //品名
        returnObject.put("styleClassifyName", modelSamplingTask.getStyleClassifyName());
        //累计报工(总报工/总数) 报工进度
        int totalDetailCountNum = 0;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(queryVo.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            totalDetailCountNum = modelDetailSizes.stream().filter(m -> m.getQuantity() != null).mapToInt(ModelDetailSize::getQuantity).sum();
        }
        returnObject.put("progressRecord", "0/" + totalDetailCountNum);

        //查询返工数量
        if (CollUtil.isNotEmpty(samplingTaskQualityMeasures)){
            //今日累计返工
            returnObject.put("todayRecord", samplingTaskQualityMeasures.stream().filter(m -> m.getCreateTime().isAfter(LocalDate.now().atStartOfDay())).count());
            //款累计返工
            returnObject.put("totalRecord", samplingTaskQualityMeasures.size());
            //报工进度
            returnObject.put("progressRecord", samplingTaskQualityMeasures.size() +  "/" + totalDetailCountNum);
        }
        return returnObject;
    }

    /**
     * 批量查询样衣码规格打印数据
     * @param queryVo2Dto 查询条件
     * @return 批量规格打印数据列表
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupListBatch(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto) {
        // 校验
        if (CollUtil.isEmpty(queryVo2Dto.getIdList())) {
            throw new ServiceException("查询条件主键列表为空:idList");
        }

        // 查询样衣质检主数据列表
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = biz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().idList(queryVo2Dto.getIdList()).build());
        if (CollUtil.isEmpty(qualityMeasures)) {
            throw new ServiceException("查询不到质检报工数据");
        }

        List<ModelSamplingTaskQualityMeasureGetVo> result = new ArrayList<>();

        // 获取所有相关的任务ID和款式ID，用于批量查询
//        List<String> taskIds = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getSampleingTaskId).distinct().toList();
        List<String> modelIds = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getModelId).distinct().toList();

//        // 批量查询开发订单跟单人信息
//        Map<String, String> merchandiserMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(taskIds)) {
//            List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(
//                    ModelSamplingTaskProocessQueryDto.builder()
//                            .sampleingTaskIdList(taskIds)
//                            .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
//                            .build()
//            );
//
//            if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
//                merchandiserMap = samplingTaskProocesses.stream()
//                        .collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, ModelSamplingTaskProocess::getConfirmUserName, (k1, k2) -> k2));
//            }
//        }

        // 批量查询款式信息
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIds)) {
            List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(modelIds).build());
            if (CollUtil.isNotEmpty(modelViewDtos)) {
                modelViewDtoMap = modelViewDtos.stream()
                        .collect(Collectors.toMap(ModelViewDto::getModelId, Function.identity()));
            }
        }

        // 获取所有质检记录ID，用于批量查询规格数据
        List<String> qualityMeasureIds = qualityMeasures.stream().map(ModelSamplingTaskQualityMeasure::getId).toList();

        // 批量查询规格数据
        Map<String, List<ModelSamplingTaskQualityMeasureDetailGetVo>> detailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(qualityMeasureIds)) {
            List<ModelSamplingTaskQualityMeasureDetail> measureDetails = measureDetailBiz.queryList(
                    ModelSamplingTaskQualityMeasureDetailQueryDto.builder().qualityMeasureIdList(qualityMeasureIds).build());
            // 校验是否有任何规格数据
            if (CollUtil.isEmpty(measureDetails)) {
                throw new ServiceException("规格数据为空");
            }
            if (CollUtil.isNotEmpty(measureDetails)) {
                Map<String, List<ModelSamplingTaskQualityMeasureDetail>> detailGroupMap = measureDetails.stream()
                        .collect(Collectors.groupingBy(ModelSamplingTaskQualityMeasureDetail::getQualityMeasureId));

                detailGroupMap.forEach((key, value) -> {
                    detailMap.put(key, BeanUtil.copyToList(value, ModelSamplingTaskQualityMeasureDetailGetVo.class));
                });
            }
        }else {
            // 如果没有质检记录ID，说明规格数据为空
            throw new ServiceException("规格数据为空");
        }

        // 组装返回数据
        for (ModelSamplingTaskQualityMeasure qualityMeasure : qualityMeasures) {
            ModelSamplingTaskQualityMeasureGetVo qualityMeasureGetVo = ModelSamplingTaskQualityMeasureMapper.INSTANCE.entity2Vo(qualityMeasure);

            // 设置规格数据
            List<ModelSamplingTaskQualityMeasureDetailGetVo> detailGetVos = detailMap.get(qualityMeasure.getId());
            if (CollUtil.isNotEmpty(detailGetVos)) {
                detailGetVos.stream().forEach(detailGetVo -> {
                    detailGetVo.setPartName(detailGetVo.getPartCode()+"-"+detailGetVo.getMeasurementMethhod());
                });
                qualityMeasureGetVo.setQualityMeasureDetailList(detailGetVos);
            }

//            // 设置开发订单跟单人
//            String merchandiser = merchandiserMap.get(qualityMeasure.getSampleingTaskId());
//            if (StrUtil.isNotBlank(merchandiser)) {
//                qualityMeasureGetVo.setMerchandiser(merchandiser);
//            }

            // 设置规格表(上下装)
            ModelViewDto modelViewDto = modelViewDtoMap.get(qualityMeasure.getModelId());
            if (modelViewDto != null && StrUtil.isNotBlank(modelViewDto.getUdClothingDictionaryDetailName())) {
                qualityMeasureGetVo.setUdClothingNameJoint("规格表" + "(" + modelViewDto.getUdClothingDictionaryDetailName() + ")");
            }

            result.add(qualityMeasureGetVo);
        }

        return result;
    }
}
