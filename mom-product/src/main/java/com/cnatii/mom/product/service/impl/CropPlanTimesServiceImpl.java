package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.product.CropPlanStatus;
import com.cnatii.mom.common.enums.product.CropPlanTimesDataType;
import com.cnatii.mom.common.enums.product.ProduceStatus;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesDetailAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.CropPlanTimesDetailMapper;
import com.cnatii.mom.product.mapper.CropPlanTimesMapper;
import com.cnatii.mom.product.service.CropPlanTimesService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪计划裁次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
public class CropPlanTimesServiceImpl implements CropPlanTimesService {

    private final CropPlanTimesBiz biz;

    private final CropPlanBiz cropPlanBiz;

    private final MarkerPropBatchBiz markerPropBatchBiz;

    private final CropPlanTimesDetailBiz detailBiz;

    private final CommonLogic commonLogic;

    private final InstructFormCropInfoBiz instructFormCropInfoBiz;

    private final InstructFormCropSortBiz instructFormCropSortBiz;

    private final ModelBomBiz modelBomBiz;

    private final ModelBiz modelBiz;

    private final ModelColourGroupBiz modelColourGroupBiz;

    private final ModelColourGroupService modelColourGroupService;

    @Resource
    private RestockPlanDetailBiz restockPlanDetailBiz;

    @Autowired
    public CropPlanTimesServiceImpl(CropPlanTimesBiz biz, CropPlanBiz cropPlanBiz, MarkerPropBatchBiz markerPropBatchBiz, CropPlanTimesDetailBiz detailBiz, CommonLogic commonLogic, InstructFormCropInfoBiz instructFormCropInfoBiz, InstructFormCropSortBiz instructFormCropSortBiz, ModelBomBiz modelBomBiz, ModelBiz modelBiz, ModelColourGroupBiz modelColourGroupBiz, ModelColourGroupService modelColourGroupService) {
        this.biz = biz;
        this.cropPlanBiz = cropPlanBiz;
        this.markerPropBatchBiz = markerPropBatchBiz;
        this.detailBiz = detailBiz;
        this.commonLogic = commonLogic;
        this.instructFormCropInfoBiz = instructFormCropInfoBiz;
        this.instructFormCropSortBiz = instructFormCropSortBiz;
        this.modelBomBiz = modelBomBiz;
        this.modelBiz = modelBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelColourGroupService = modelColourGroupService;
    }

    /**
     * 通过条件查询裁剪计划裁次表列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanTimesViewDto}>
     */
    @Override
    public List<ProductCropPlanTimesViewDto> queryList(ProductCropPlanTimesQueryDto queryDto) {
        List<CropPlanTimes> cropPlanTimes = biz.queryList(queryDto);
        if (CollUtil.isEmpty(cropPlanTimes)) {
            return null;
        }
        List<ProductCropPlanTimesViewDto> viewDtoList = CropPlanTimesMapper.INSTANCE.entityList2ViewDtoList(cropPlanTimes);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 通过条件查询指定裁次
     *
     * @param queryDto 查询dto
     * @return {@link ProductCropPlanTimesViewDto}
     */
    @Override
    public ProductCropPlanTimesViewDto queryModel(ProductCropPlanTimesQueryDto queryDto) {
        CropPlanTimes cropPlanTimes = biz.queryByModel(queryDto);
        if (cropPlanTimes == null) {
            return null;
        }
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = CropPlanTimesMapper.INSTANCE.entity2ViewDto(cropPlanTimes);
        initVoResult(productCropPlanTimesViewDto);
        return productCropPlanTimesViewDto;
    }

    /**
     * 创建裁次:新
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createTimes(ProductCropPlanTimesAddDto addDto) {
        List<CropPlanTimes> cropPlanTimes = biz.queryList(ProductCropPlanTimesQueryDto.builder()
                .eqCropPlanId(addDto.getCropPlanId())
                .eqPartCode(addDto.getPartCode())
                .eqArticleNo(addDto.getArticleNo()).build());
        int cropTimes = 1;
        if (CollUtil.isNotEmpty(cropPlanTimes)) {
            cropTimes = cropPlanTimes.stream().mapToInt(CropPlanTimes::getCropTimes).max().orElse(0) + 1;
        }
        //查询主表信息,主表中部分数据下沉
        CropPlan cropPlan = cropPlanBiz.queryById(addDto.getCropPlanId());
        addDto.setModelId(cropPlan.getModelId());
        addDto.setInstructFormId(cropPlan.getInstructFormId());
        addDto.setCropTimes(cropTimes);
        addDto.setCropCode(cropPlan.getCropCode());
        addDto.setMainFlag(PartCodeStatus.INDEX.getValue().equals(addDto.getPartCode()) ? Boolean.TRUE : Boolean.FALSE);
        String timesId = biz.add(addDto);
        return StrUtil.isNotBlank(timesId);
    }

    /**
     * 新增裁剪任务，无业务处理逻辑
     *
     * @param addDto 添加dto
     * @return {@link String}
     */
    @Override
    public String createSimpleTimes(ProductCropPlanTimesAddDto addDto) {
        return biz.add(addDto);
    }


    /**
     * 通过工作指令单创建裁次
     *
     * @param addDto 请求参数
     * @return {@link Boolean}
     */
    @Override
    public Boolean addProp(ProductCropPlanTimesAddDto addDto) {
        //解析动态表格JSON
        JSONObject rootObj = JSONUtil.parseObj(addDto.getTableConfig());
        if (rootObj == null) {
            return false;
        }
        //查询当前裁剪计划所有的裁次，以备之后做筛选获得最大的裁次
        CropPlanTimes cropPlanTimes = biz.queryById(addDto.getCropPlanTimesId());
        //查询裁剪计划主表信息
        CropPlan cropPlan = cropPlanBiz.queryById(cropPlanTimes.getCropPlanId());


//        int cropTimes = getCropTimes(addDto);
        //获取所有尺码
        List<String> sizeList = commonLogic.getSizeList(cropPlanTimes.getModelId());
        //获取唛架批次的键值对
        List<MarkerPropBatch> batches = markerPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().eqStyleId(cropPlanTimes.getModelId()).build());
        Map<String, String> batchNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(batches)) {
            batchNameMap = batches.stream().collect(Collectors.toMap(MarkerPropBatch::getId, MarkerPropBatch::getBatchName));
        }

        JSONArray dataSource = rootObj.getJSONArray("dataSource");
        List<Integer> bedCodeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dataSource)) {
            List<ProductCropPlanTimesDetailAddDto> detailList = new ArrayList<>();
            for (int i = 0; i < dataSource.size(); i++) {
                JSONObject tmpObject = dataSource.getJSONObject(i);
                for (Map.Entry<String, Object> entitySet : tmpObject.entrySet()) {
                    if (sizeList.contains(entitySet.getKey())) {
                        ProductCropPlanTimesDetailAddDto tmpAddDto = getProductCropPlanTimesDetailAddDto(addDto, entitySet, cropPlanTimes, cropPlan, tmpObject, bedCodeList, batchNameMap);
                        detailList.add(tmpAddDto);
                    }
                }
                //如果是添加指令单类型，则需要更新指令单状态
                updateInstructFormCropInfo(addDto, bedCodeList, cropPlan, cropPlanTimes);
            }
            if (CollUtil.isNotEmpty(detailList)) {
                detailBiz.batchAdd(detailList);
            }
        }

        //如果新增的时候，主表状态是待处理，则需要修改为待下发
        if (CropPlanStatus.WAIT.getCode().equals(cropPlan.getStatus())) {
            cropPlanBiz.update(new UpdateWrapper<CropPlan>().lambda()
                    .set(CropPlan::getStatus, CropPlanStatus.WAIT_DISTRIBUTE.getCode())
                    .eq(CropPlan::getId, cropPlan.getId()));
        }
        return true;
    }

    private void updateInstructFormCropInfo(ProductCropPlanTimesAddDto addDto, List<Integer> bedCodeList, CropPlan cropPlan, CropPlanTimes cropPlanTimes) {
        if (CropPlanTimesDataType.INSTRUCT_FORM.getCode().equals(addDto.getDataType())) {
            if (CollUtil.isNotEmpty(bedCodeList)) {
                for (Integer bedCode : bedCodeList) {
                    instructFormCropInfoBiz.update(new LambdaUpdateWrapper<InstructFormCropInfo>()
                            .eq(InstructFormCropInfo::getInstructFormId, cropPlan.getInstructFormId())
                            .eq(InstructFormCropInfo::getArticleNo, cropPlanTimes.getArticleNo())
                            .eq(InstructFormCropInfo::getBedCode, bedCode)
                            .set(InstructFormCropInfo::getProduceStatus, ProduceStatus.ARRANGED.getValue()));
                }
            }
        }
    }

    private static ProductCropPlanTimesDetailAddDto getProductCropPlanTimesDetailAddDto(ProductCropPlanTimesAddDto addDto, Map.Entry<String, Object> entitySet, CropPlanTimes cropPlanTimes, CropPlan cropPlan, JSONObject tmpObject, List<Integer> bedCodeList, Map<String, String> batchNameMap) {
        ProductCropPlanTimesDetailAddDto tmpAddDto = new ProductCropPlanTimesDetailAddDto();
        tmpAddDto.setCropPlanId(cropPlanTimes.getCropPlanId());
        tmpAddDto.setCropPlanTimesId(cropPlanTimes.getId());
        tmpAddDto.setModelId(cropPlanTimes.getModelId());
        tmpAddDto.setCropTimes(cropPlanTimes.getCropTimes());
        tmpAddDto.setArticleNo(cropPlanTimes.getArticleNo());
        tmpAddDto.setPartCode(cropPlanTimes.getPartCode());
        if (CropPlanTimesDataType.INSTRUCT_FORM.getCode().equals(addDto.getDataType())) {
            tmpAddDto.setInstructFormId(cropPlan.getInstructFormId());
            tmpAddDto.setInstructFormBedNum(tmpObject.getInt("bedCode"));
            bedCodeList.add(tmpObject.getInt("bedCode"));
        }
        if (CropPlanTimesDataType.MARKER_PROP.getCode().equals(addDto.getDataType())) {
            tmpAddDto.setMarkerBatchId(addDto.getMarkerBatchId());
            tmpAddDto.setMarkerBedNum(tmpObject.getInt("bedCode"));
            if (CollUtil.isNotEmpty(batchNameMap)) {
                tmpAddDto.setMarkerBatchName(batchNameMap.get(addDto.getMarkerBatchId()));
            }
        }
        //层数
        Integer storey = tmpObject.getInt("storey");
        //唛架长
        if (StrUtil.isBlank(tmpObject.getStr("markerLength"))) {
            throw new ServiceException("引用的工作指令单，唛架长不能为空");
        }
        BigDecimal markerLength = new BigDecimal(tmpObject.getStr("markerLength"));
        //码长
        BigDecimal yardLength = markerLength.divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
        //马克长(损耗)
        BigDecimal markerPropLength = yardLength.multiply(cropPlan.getGeneralLoss());
        //用码量
        BigDecimal useMarker = markerPropLength.multiply(new BigDecimal(storey));
        tmpAddDto.setMarkerLength(markerLength);
        tmpAddDto.setCurrentStorey(tmpObject.getInt("storey"));
        tmpAddDto.setMeasures(entitySet.getKey());
        tmpAddDto.setImageNum(1);
        tmpAddDto.setSizeMarker((Integer) entitySet.getValue());
        tmpAddDto.setYardLength(yardLength);
        tmpAddDto.setMarkerPropLength(markerPropLength);
        tmpAddDto.setUseMarker(useMarker);
        return tmpAddDto;
    }

    /**
     * 删除次数
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteTimes(String id) {
        List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().eqCropPlanTimesId(id).build());
        if (CollUtil.isNotEmpty(detailList)) {
            detailBiz.remove(new QueryWrapper<CropPlanTimesDetail>().lambda().eq(CropPlanTimesDetail::getCropPlanTimesId, id));
        }
        return biz.delete(id);
    }

    /**
     * 通过
     *
     * @param propId 道具id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteIndexPartCodeTimes(String propId) {
        List<CropPlanTimes> cropPlanTimes = biz.queryList(ProductCropPlanTimesQueryDto.builder().eqCropPlanId(propId)/*.eqPartCode(partCode)*/.build());
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropPlanTimes.get(0).getModelId()).colourArticleNoList(cropPlanTimes.stream().map(CropPlanTimes::getArticleNo).distinct().toList()).build());

        //过滤主身面料
        if (CollUtil.isNotEmpty(cropPlanTimes)) {
            cropPlanTimes = cropPlanTimes.stream().filter(f -> articleNoIndexPartCode.get(f.getArticleNo()).equals(f.getPartCode())).toList();
        }

        if (CollUtil.isNotEmpty(cropPlanTimes)) {
            List<String> timesIdList = cropPlanTimes.stream().map(CropPlanTimes::getId).toList();

            biz.removeBatchByIds(timesIdList);

            detailBiz.remove(new LambdaQueryWrapper<CropPlanTimesDetail>().in(CropPlanTimesDetail::getCropPlanTimesId, timesIdList));
        }

        return true;
    }

    /**
     * 批量删除频次
     *
     * @param cropPlanId id列表
     */
    @Override
    public void batchDeleteTimes(String cropPlanId) {
        List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().eqCropPlanId(cropPlanId).build());
        if (CollUtil.isNotEmpty(detailList)) {
            detailBiz.remove(new QueryWrapper<CropPlanTimesDetail>().lambda().eq(CropPlanTimesDetail::getCropPlanId, cropPlanId));
        }
        // 删除补裁计划明细
        List<RestockPlanDetail> restockPlanDetails = restockPlanDetailBiz.queryList(RestockPlanDetailQueryDto.builder().cropPlanId(cropPlanId).build());
        if (CollUtil.isNotEmpty(restockPlanDetails)) {
            restockPlanDetailBiz.remove(new QueryWrapper<RestockPlanDetail>().lambda().eq(RestockPlanDetail::getCropPlanId, cropPlanId));
        }

        biz.remove(new QueryWrapper<CropPlanTimes>().lambda().eq(CropPlanTimes::getCropPlanId, cropPlanId));
    }

    /**
     * 关联顺序号
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean connectSortNumber(ProductCropPlanTimesAddDto addDto) {
        //查询主表数据
        CropPlan cropPlan = cropPlanBiz.queryById(addDto.getCropPlanId());
        //查询工作指令单对应的顺序号列表
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder()
                .eqInstructFormId(cropPlan.getInstructFormId())
                .eqArticleNo(addDto.getArticleNo()).status(1).build());
        //顺序号通过尺码分组
        Map<String, List<InstructFormCropSort>> measureMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormCropSortList)) {
            measureMap = instructFormCropSortList.stream().collect(Collectors.groupingBy(i -> i.getMeasures() + "-" + i.getQuality()));
        }
        //查询所有的裁次详情
        List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder()
                .eqCropPlanId(addDto.getCropPlanId())
                .eqPartCode(PartCodeStatus.INDEX.getValue())
                .eqArticleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(detailList)) {
            for (CropPlanTimesDetail detail : detailList) {
                //查看当前尺码层数和数量是否有顺序号对应
                if (CollUtil.isNotEmpty(measureMap)) {
                    List<InstructFormCropSort> sortList = measureMap.get(detail.getMeasures() + "-" + detail.getCurrentStorey());
                    List<InstructFormCropSort> secondSort = measureMap.get(detail.getMeasures() + "-" + detail.getCurrentStorey() * 2);
                    if (CollUtil.isNotEmpty(sortList)) {
                        if (setSortNumber(detail, sortList)) {
                            continue;
                        }
                    }
                    if (CollUtil.isNotEmpty(secondSort)) {
                        setSortNumber(detail, secondSort);
                    }
                }
            }
            detailBiz.updateBatchById(detailList);
        }
        return true;
    }

    private static boolean setSortNumber(CropPlanTimesDetail detail, List<InstructFormCropSort> sortList) {
        //计算顺序号符合数量和接图张数的差值
        int conformNum = sortList.size() - detail.getImageNum();
        if (conformNum < 0) {
            return true;
        }
        //按照顺序号排序
        sortList = sortList.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).toList();
        //列表移除掉后conformNum个元素
        sortList = sortList.subList(0, sortList.size() - conformNum);
        //整理顺序号并赋值
        detail.setSortNumber(sortList.stream().map(i -> String.valueOf(i.getSerialNumber())).collect(Collectors.joining(",")));
        return false;
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 产品裁剪计划时间视图dto
     */
    private void initVoResult(ProductCropPlanTimesViewDto viewDto) {
        if (viewDto != null) {
            List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().eqCropPlanTimesId(viewDto.getId()).build());
            if (CollUtil.isNotEmpty(detailList)) {
                viewDto.setTimesDetailList(CropPlanTimesDetailMapper.INSTANCE.entityList2ViewDtoList(detailList));
                viewDto.setMarkerSum(detailList.stream().map(CropPlanTimesDetail::getMarkerPropLength).reduce(BigDecimal.ZERO, BigDecimal::add));
                viewDto.setYardSum(detailList.stream().map(CropPlanTimesDetail::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::max));
            }
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(viewDto.getModelId()).partCode(viewDto.getPartCode()).build());
            if (CollUtil.isNotEmpty(modelBomList)) {
                viewDto.setFabricSpecs(modelBomList.stream().map(ModelBom::getUsedPart).collect(Collectors.joining("/")));
                viewDto.setMaterialNo(modelBomList.stream().map(ModelBom::getMaterialCode).filter(Objects::nonNull).findFirst().orElse(null));
                viewDto.setMaterialWidth(modelBomList.stream().map(ModelBom::getWidth).filter(Objects::nonNull).findFirst().orElse(null));
                viewDto.setMaterialWeight(modelBomList.stream().map(ModelBom::getWeight).filter(Objects::nonNull).findFirst().orElse(null));
                viewDto.setMaterialName(modelBomList.stream().map(ModelBom::getMaterialName).filter(Objects::nonNull).findFirst().orElse(null));
            }
            Model model = modelBiz.queryById(viewDto.getModelId());
            if (model != null) {
                viewDto.setStyleClassifyName(model.getStyleClassifyName());
                viewDto.setModelCode(model.getModelCode());
                viewDto.setQuarter(model.getQuarterDictionaryDetailName());
            }
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().modelId(viewDto.getModelId()).colourArticleNo(viewDto.getArticleNo()).build());
            if (modelColourGroup != null) {
                viewDto.setColor(modelColourGroup.getColourDetails());
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<ProductCropPlanTimesViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            Map<String, List<CropPlanTimesDetail>> detailMap = new HashMap<>();
            List<String> idList = viewDtoList.stream().map(ProductCropPlanTimesViewDto::getId).toList();
            if (CollUtil.isNotEmpty(idList)) {
                List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().cropPlanTimesIdList(idList).build());
                if (CollUtil.isNotEmpty(detailList)) {
                    detailMap = detailList.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getCropPlanTimesId));
                }
            }
            //款式键值对取值
            List<String> modelIdList = viewDtoList.stream().map(ProductCropPlanTimesViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, Model> modelMap = commonLogic.getModelMap(modelIdList);
            //款式bom键值对
            Map<String, List<ModelBom>> modelBomMap = commonLogic.getModelBomList(modelIdList);

            //获取颜色的键值对
            List<String> articleNoList = viewDtoList.stream().map(ProductCropPlanTimesViewDto::getArticleNo).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, ModelColourGroup> modelColorMap = commonLogic.getModelColorMap(articleNoList, modelIdList);


            for (ProductCropPlanTimesViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(detailMap)) {
                    List<CropPlanTimesDetail> detailList = detailMap.get(viewDto.getId());
                    if (CollUtil.isNotEmpty(detailList)) {
                        List<ProductCropPlanTimesDetailViewDto> tmpViewDtoList = CropPlanTimesDetailMapper.INSTANCE.entityList2ViewDtoList(detailList);
//                        JSONArray showDetailsList = getShowTimesDetail(viewDto, tmpViewDtoList);
                        viewDto.setTimesDetailList(tmpViewDtoList);
//                        viewDto.setShowTimesDetailList(showDetailsList);
                        //计算总码量等参数
                        getMarkerSumAndYardSum(viewDto, tmpViewDtoList);
                        viewDto.setAllMeasure(tmpViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining("/")));
                    }
                    if (CollUtil.isNotEmpty(modelMap)) {
                        Model model = modelMap.get(viewDto.getModelId());
                        if (model != null) {
                            viewDto.setModelCode(model.getModelCode());
                            viewDto.setStyleClassifyName(model.getStyleClassifyName());
                            viewDto.setQuarter(model.getQuarterDictionaryDetailName());
                        }
                    }
                    if (CollUtil.isNotEmpty(modelColorMap)) {
                        ModelColourGroup modelColourGroup = modelColorMap.get(viewDto.getArticleNo());
                        if (modelColourGroup != null) {
                            viewDto.setColor(modelColourGroup.getColourDetails());
                        }
                    }
                    if (CollUtil.isNotEmpty(modelBomMap)) {
                        List<ModelBom> modelBomList = modelBomMap.get(viewDto.getModelId());
                        if (CollUtil.isNotEmpty(modelBomList)) {
                            String userPartStr = modelBomList.stream().filter(i -> StrUtil.isNotBlank(i.getPartCode()) && i.getPartCode().equals(viewDto.getPartCode())).map(ModelBom::getUsedPart).filter(StrUtil::isNotBlank).collect(Collectors.joining("/"));
                            viewDto.setFabricSpecStr(viewDto.getPartCode() + "【" + userPartStr + "】");
                            viewDto.setFabricSpecs(userPartStr);
                        }
                    }
                }
            }

        }
    }
    /*
     *//**
     * 获取给前端的展示数据
     *
     * @param viewDto        查看dto
     * @param tmpViewDtoList tmp视图dto列表
     * @return {@link JSONArray}
     *//*
    private JSONArray getShowTimesDetail(ProductCropPlanTimesViewDto viewDto, List<ProductCropPlanTimesDetailViewDto> tmpViewDtoList) {
        JSONArray showDetailsList = JSONUtil.createArray();
        if (PartCodeStatus.INDEX.getValue().equals(viewDto.getPartCode())) {
            Map<Integer, List<ProductCropPlanTimesDetailViewDto>> tmpInstructMap = tmpViewDtoList.stream().collect(Collectors.groupingBy(ProductCropPlanTimesDetailViewDto::getInstructFormBedNum));
            tmpInstructMap.forEach((bedNum, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList)) {
                    for (int i = 0; i < tmpList.size(); i++) {
                        JSONObject tmpObj = JSONUtil.parseObj(tmpList.get(i));
                        if (i == 0 && tmpList.size() > 1) {
                            getConfig(tmpList.size(), tmpObj);
                            tmpObj.set("instructFormBedNum_cellConfig", getCellConfig(tmpList.size()));
                        }
                        if (i != 0 && tmpList.size() > 1) {
                            getConfig(0, tmpObj);
                            tmpObj.set("instructFormBedNum_cellConfig", getCellConfig(0));
                        }
                        showDetailsList.add(tmpObj);
                    }
                }
            });
        } else {
            Map<Integer, List<ProductCropPlanTimesDetailViewDto>> tmpMarkerMap = tmpViewDtoList.stream().collect(Collectors.groupingBy(ProductCropPlanTimesDetailViewDto::getMarkerBedNum));
            tmpMarkerMap.forEach((bedNum, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList)) {
                    for (int i = 0; i < tmpList.size(); i++) {
                        JSONObject tmpObj = JSONUtil.parseObj(tmpList.get(i));
                        if (i == 0 && tmpList.size() > 1) {
                            getConfig(tmpList.size(), tmpObj);
                            tmpObj.set("markerBedNum_cellConfig", getCellConfig(tmpList.size()));
                        }
                        if (i != 0 && tmpList.size() > 1) {
                            getConfig(0, tmpObj);
                            tmpObj.set("markerBedNum_cellConfig", getCellConfig(0));
                        }
                        showDetailsList.add(tmpObj);
                    }
                }
            });
        }
        return showDetailsList;
    }*/

    /**
     * 获取详情对象的配置
     *
     * @param size   大小
     * @param tmpObj tmp对象
     */
    private void getConfig(Integer size, JSONObject tmpObj) {
        tmpObj.set("yardLength_cellConfig", getCellConfig(size));
        tmpObj.set("markerPropLength_cellConfig", getCellConfig(size));
        tmpObj.set("useMarker_cellConfig", getCellConfig(size));
        tmpObj.set("currentStorey_cellConfig", getCellConfig(size));
        tmpObj.set("imageNum_cellConfig", getCellConfig(size));
    }


    /**
     * 获取合并单元格配置对象
     *
     * @param rowSpan 行跨度
     * @return {@link JSONObject}
     */
    private JSONObject getCellConfig(Integer rowSpan) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }


    /**
     * 计算马克合计和总码量
     *
     * @param tmpViewDtoList tmp视图dto列表
     */
    private void getMarkerSumAndYardSum(ProductCropPlanTimesViewDto viewDto, List<ProductCropPlanTimesDetailViewDto> tmpViewDtoList) {
        if (CollUtil.isNotEmpty(tmpViewDtoList)) {

            if (CollUtil.isNotEmpty(tmpViewDtoList)) {
                viewDto.setMarkerSum(tmpViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getMarkerPropLength).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
                viewDto.setYardSum(tmpViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::max));
                viewDto.setUseYard(tmpViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::max));
                viewDto.setHistoryUseYard(tmpViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getHistoryUseMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::max));
            }
        }
    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }
}
