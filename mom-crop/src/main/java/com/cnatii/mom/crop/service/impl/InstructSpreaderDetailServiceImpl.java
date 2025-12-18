package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.add.BedDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.client.DataDevicePersonClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.SpreaderFromAllMemoEnum;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.crop.TicketPrintStatus;
import com.cnatii.mom.common.enums.data.DevicePersonType;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductCropPlanClient;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailMapper;
import com.cnatii.mom.crop.service.InstructSpreaderDetailService;
import com.cnatii.mom.crop.service.PrintCreateService;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailFormAllPostVo;
import com.cnatii.mom.crop.vo.output.*;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryCheckVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 拉布记录详情 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */

@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructSpreaderDetailServiceImpl implements InstructSpreaderDetailService {

    @Resource
    private CropInstructFormBiz cropInstructFormBiz;


    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;
    @Resource
    private InstructFromAllBiz instructFromAllBiz;

    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;
    @Resource
    private ProductCropPlanClient productCropPlanClient;


    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private BedDetailBiz bedDetailBiz;
    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private InstructSpreaderDetailClothBiz instructSpreaderDetailClothBiz;

    @Resource
    private MessageClient messageClient;

    @Resource
    private DataDeviceClient dataDeviceClient;

    @Resource
    private DataDevicePersonClient dataDevicePersonClient;

    @Resource
    private DeviceBindBiz deviceBindBiz;

    @Override
    public boolean check(InstructSpreaderDetailQueryCheckVo instructSpreaderDetailQueryCheckVo) {

        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructSpreaderDetailQueryCheckVo.getId());

        CropInstructFormViewDto cropInstructFormViewDto = InstructFormMapper.INSTANCE.entity2ViewDto(cropInstructForm);

        List<CropInstructFormViewDto> cropInstructFormViewDtoList = new ArrayList<>();
        cropInstructFormViewDtoList.add(cropInstructFormViewDto);

        Map<String, List<CropInstructFormViewDto>> mapModleIds = cropInstructFormViewDtoList.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId, Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getPartCode()))), ArrayList::new)));

        HashMap<String, List<String>> stringListMap = new HashMap<>();

        for (Map.Entry<String, List<CropInstructFormViewDto>> entry : mapModleIds.entrySet()) {
            List<String> partCodes = entry.getValue().stream().map(CropInstructFormViewDto::getPartCode).collect(Collectors.toList());
            stringListMap.put(entry.getKey(), partCodes);
        }

        HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelBomInstructCondition(stringListMap).build());
        cropInstructFormViewDtoList.forEach(i -> {
            if (CollectionUtil.isNotEmpty(mapHashMap)) {
                for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
                    String item = i.getModelId() + "-" + i.getPartCode();
                    if (item.equals(entry.getKey())) {
                        for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                            if (ent.getKey().equals("materialName")) {
                                i.setMaterialName(ent.getValue());
                            }
                            if (ent.getKey().equals("materialCode")) {
                                i.setMaterialCode(ent.getValue());
                            }
                        }
                    }
                }
            }
        });

        boolean es = cropInstructFormViewDtoList.stream().anyMatch(m -> m.getMaterialCode().equals(instructSpreaderDetailQueryCheckVo.getMaterialCode()));
        return es;
    }


    /**
     * 根据裁剪任务主键查询拉布详情
     * @param id  裁剪任务id
     * @return
     */
    @Override
    public InstructSpreaderDetailVo querySpreaderDetailInput(String id) {

        //1、前置数据处理
        CropInstructForm instructForm = cropInstructFormBiz.queryById(id);
        if (instructForm == null || StrUtil.isBlank(instructForm.getCropInstructFormAllId())) {
            throw new ServiceException("裁剪任务单为空或者裁剪指令单为空");
        }
        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(instructForm.getCropInstructFormAllId());
        //0.3.6需求更改为 不管从哪个平板任务进来，都要根据任务id反查指令单id,然后查询下面所有的任务拉布数据

        //反查下面所有的裁剪任务数据
        //查询裁剪任务单下面的需要裁剪的任务
        CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder().cropInstructFormAllId(instructForm.getCropInstructFormAllId()).build();
        formQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.WAITSPREADER.getValue(),SpreaderStatus.PARTSPREADER.getValue()));
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(formQueryDto);
        if (CollUtil.isEmpty(instructFormList)){
            throw new ServiceException("没有裁剪任务数据");
        }


        //款式
        ModelViewDto modelViewDto = productModelClient.queryById(instructFromAll.getModelId());

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(instructFromAll.getModelId(), Collections.singletonList(instructFromAll.getPartCode()));
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(instructFromAll.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        //裁剪计划数据
        List<String> cropPlanTimesIdList = instructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList();
        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto
                .builder().idList(cropPlanTimesIdList).build();
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(timesQueryDto);
        if (CollectionUtil.isEmpty(cropPlanTimesViewDtos)) {
            throw new ServiceException("裁次列表为空");
        }
        Map<String, ProductCropPlanTimesViewDto> timesByIdMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId,Function.identity()));

        //历史拉布记录
        Map<String, List<InstructSpreaderDetail>> spreaderDetailByFormIdGroup = new HashMap<>();
        List<String> instructFormIdList = instructFormList.stream().map(CropInstructForm::getId).toList();
        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isNotEmpty(spreaderDetails)){
            spreaderDetailByFormIdGroup = spreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getInstructFormId));
        }

        //2、拉布列表数据
        List<InstructSpreaderDetailGetVo> spreaderDetailGetVos = new ArrayList<>();
        for (CropInstructForm cropInstructForm : instructFormList) {

            InstructSpreaderDetailGetVo detailGetVo = InstructSpreaderDetailGetVo.builder().build();

            detailGetVo.setInstructFormId(cropInstructForm.getId());
            detailGetVo.setModelId(cropInstructForm.getModelId());
            detailGetVo.setModelCode(cropInstructForm.getModelCode());
            detailGetVo.setCropCode(cropInstructForm.getCropCode());
            detailGetVo.setArticleNo(cropInstructForm.getArticleNo());
            detailGetVo.setColourDetails(cropInstructForm.getColourDetails());
            detailGetVo.setCropTimes(instructFromAll.getCropTimes());
            detailGetVo.setPartCode(cropInstructForm.getPartCode());
            detailGetVo.setCropPlanTimesId(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setFlowingId(cropInstructForm.getFlowingId());
            detailGetVo.setSeparationPaper(cropInstructForm.getSeparationPaper());
            //实际层数 ---> 拉布层数
            detailGetVo.setSpreaderStorey(null);

            detailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setResidueStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setClothHeadNum(null);
            detailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setUnderdistributionNum(null);
            detailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
//            detailGetVo.setItemColor(cropInstructForm.getItemColour());

            //对应任务货号的 颜色
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                String itemColor = cropInstructForm.getModelId() + "-" + cropInstructForm.getPartCode() + "-" + cropInstructForm.getArticleNo();
                HashMap<String, String> hashMap = colorMapHashMap.get(itemColor);
                if (ObjectUtil.isNotEmpty(hashMap)){
                    detailGetVo.setColor(hashMap.get("itemColour"));
                    //重复一下
                    detailGetVo.setItemColor(hashMap.get("itemColour"));
                }
                detailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            }


            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = timesByIdMap.get(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setInstructFormBedNum(productCropPlanTimesViewDto.getMarkerBedNum());
            detailGetVo.setMarkerProp(productCropPlanTimesViewDto.getMarkerProp());
            detailGetVo.setPlannedStorey(productCropPlanTimesViewDto.getCurrentStorey());
            detailGetVo.setPlannedUsedMarker(productCropPlanTimesViewDto.getYardSum());

            BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);
            detailGetVo.setUserMarkerSum(userMarkerSum);

            //单层用码量
//            BigDecimal userMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().get().getUseMarker();
            detailGetVo.setStoreyUserMarker(cropInstructForm.getUsedNumber());
            //码长
            BigDecimal yardLength = productCropPlanTimesViewDto.getTimesDetailList().get(0).getYardLength();
            detailGetVo.setYardLength(yardLength);
            //计划件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int plannedQuantity = productCropPlanTimesViewDto.getTimesDetailList().stream().mapToInt(f -> f.getCurrentStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            detailGetVo.setPlannedQuantity(plannedQuantity);

            //裁剪尺码已经配比
            String measureAndMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().map(f -> f.getMeasures() + "-" + f.getSizeMarker()).collect(Collectors.joining("/"));
            detailGetVo.setMeasures(measureAndMarker);
            //尺码配比 尺码-尺码/尺码-尺码
            detailGetVo.setColorMeasures(measureAndMarker);
            //剩余层数计算
            int spreaderStoreySum = getSpreaderStoreySum(cropInstructForm, spreaderDetailByFormIdGroup);
            detailGetVo.setResidueStorey(productCropPlanTimesViewDto.getCurrentStorey() - spreaderStoreySum);
            spreaderDetailGetVos.add(detailGetVo);
        }
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVos = spreaderDetailGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailGetVo::getResidueStorey).reversed()).toList();

        //3、bom物料信息
        //bom信息(对应物料 信息和颜色)
        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().build();
        if (CollUtil.isNotEmpty(colorMapHashMap)){
            handle(colorMapHashMap, modelBomErGetVo, instructForm);
        }


        //4、裁剪指令单款号信息

        //国家订单信息
        String country = getCountry(Collections.singletonList(instructFromAll.getProductCropPlanId()), instructFromAll);

        //左侧裁剪指令单信息--->暂时先写成这样子
        ObjectNode instructFormAllNode = JsonUtils.createJson();

        instructFormAllNode.put("country",country);
        instructFormAllNode.put("id",instructFromAll.getId());
        instructFormAllNode.put("cropTimes",instructFromAll.getCropTimes());
        instructFormAllNode.put("modelCode",instructFromAll.getModelCode());
        instructFormAllNode.put("modelId",instructFromAll.getModelId());
        instructFormAllNode.put("partCode",instructFromAll.getPartCode());
        instructFormAllNode.put("quarterDictionaryDetailName",modelViewDto.getQuarterDictionaryDetailName());
        instructFormAllNode.put("styleClassifyName",modelViewDto.getStyleClassifyName());
        instructFormAllNode.put("workshopId",instructFromAll.getWorkshopId());
        instructFormAllNode.put("workshopName",instructFromAll.getWorkshopName());
//        cropInstructFormGetVo.put("usedNumber",);
        String articleNo = instructFormList.stream().map(CropInstructForm::getArticleNo).distinct().collect(Collectors.joining(","));
        String colourDetails = instructFormList.stream().map(CropInstructForm::getColourDetails).distinct().collect(Collectors.joining(","));
        instructFormAllNode.put("articleNo",articleNo);
        instructFormAllNode.put("colourDetails",colourDetails);
        //返回数据处理
        InstructSpreaderDetailVo spreaderDetailVo = InstructSpreaderDetailVo.builder().build();
        spreaderDetailVo.setDetailList(instructSpreaderDetailGetVos);
        spreaderDetailVo.setModelBomErGetVo(modelBomErGetVo);
        spreaderDetailVo.setInstructFormAllNode(instructFormAllNode);

        return spreaderDetailVo;
    }

    private String getCountry(List<String> instructFromAll, InstructFromAll instructFromAll1) {
        String country = "";
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(instructFromAll).build());
        if (CollUtil.isNotEmpty(cropPlanAndCountryMap)) {
            country = cropPlanAndCountryMap.get(instructFromAll1.getProductCropPlanId());
        }
        return country;
    }

    private static int getSpreaderStoreySum(CropInstructForm cropInstructForm, Map<String, List<InstructSpreaderDetail>> spreaderDetailByFormIdGroup) {
        int spreaderStoreySum = 0;
        if (CollUtil.isNotEmpty(spreaderDetailByFormIdGroup)){
            List<InstructSpreaderDetail> instructSpreaderDetails = spreaderDetailByFormIdGroup.get(cropInstructForm.getId());
            if (CollUtil.isNotEmpty(instructSpreaderDetails)){
                spreaderStoreySum = instructSpreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
            }
        }
        return spreaderStoreySum;
    }

    private void handle(HashMap<String, HashMap<String, String>> colorMapHashMap, ModelBomErGetVo modelBomErGetVo, CropInstructForm instructForm) {
        HashMap<String, String> hashMap = colorMapHashMap.get(instructForm.getModelId() + "-" + instructForm.getPartCode() + "-" + instructForm.getArticleNo());
//        Collection<HashMap<String, String>> hashMaps = colorMapHashMap.values();
//        Optional<HashMap<String, String>> optionalMap = hashMaps.stream().findFirst();

        if (hashMap != null){
//            HashMap<String, String> hashMap = optionalMap.get();

            modelBomErGetVo.setMaterialName( hashMap.get("materialName"));
            modelBomErGetVo.setMaterialCode(hashMap.get("materialCode"));
            modelBomErGetVo.setWidth(hashMap.get("width"));
            modelBomErGetVo.setWeight(hashMap.get("weight"));
            modelBomErGetVo.setColor(hashMap.get("itemColour"));
            modelBomErGetVo.setColourDetails(hashMap.get("colourDetails"));
            modelBomErGetVo.setUnit(hashMap.get("unit"));
        }

        ModelBomQueryDto mb = ModelBomQueryDto.builder().modelId(instructForm.getModelId()).articleNo(instructForm.getArticleNo()).eqPartCode(instructForm.getPartCode()).eqMaterialCode(modelBomErGetVo.getMaterialCode()).build();
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(mb);
        if (CollUtil.isNotEmpty(modelBomViewDtoList)){
            //bom的使用部位拼接
            String fabricSpecs = modelBomViewDtoList.stream().map(ModelBomViewDto::getUsedPart).collect(Collectors.joining("/"));
            modelBomErGetVo.setFabricSpecs(fabricSpecs);
        }
    }


    /**
    @Override
    public InstructSpreaderDetailVo querySpreaderDetailInput(String id) {

        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(id);

        if (cropInstructForm == null || StrUtil.isBlank(cropInstructForm.getCropInstructFormAllId())) {
            throw new ServiceException("裁剪任务单为空或者裁剪指令单为空");
        }

        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(cropInstructForm.getCropInstructFormAllId());
        //0.3.6需求更改为 不管从哪个平板任务进来，都要根据任务id反查指令单id,然后查询下面所有的任务拉布数据


        CropInstructFormViewDto cropInstructFormViewDto = InstructFormMapper.INSTANCE.entity2ViewDto(cropInstructForm);
        //裁次是裁剪指令单的
        cropInstructFormViewDto.setCropTimes(instructFromAll.getCropTimes());


        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto
                .builder().id(cropInstructForm.getCropPlanTimesId()).build();
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(timesQueryDto);

        if (CollectionUtil.isEmpty(productCropPlanTimesViewDto.getTimesDetailList())) {
            throw new ServiceException("裁次详情列表为空");
        }

        //国家订单信息
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(Collections.singletonList(cropInstructFormViewDto.getProductCropPlanId())).build());
        if (CollUtil.isNotEmpty(cropPlanAndCountryMap)){
            cropInstructFormViewDto.setCountry(cropPlanAndCountryMap.get(cropInstructFormViewDto.getProductCropPlanId()));
        }

        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(Arrays.asList(cropInstructForm.getArticleNo())).build());

        List<CropInstructFormViewDto> cropInstructFormList = new ArrayList<>();
        cropInstructFormList.add(cropInstructFormViewDto);

        Map<String, List<CropInstructFormViewDto>> mapModleIds = cropInstructFormList.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId, Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getPartCode()))), ArrayList::new)));

        HashMap<String, List<String>> stringListMap = new HashMap<>();

        for (Map.Entry<String, List<CropInstructFormViewDto>> entry : mapModleIds.entrySet()) {
            List<String> partCodes = entry.getValue().stream().map(CropInstructFormViewDto::getPartCode).collect(Collectors.toList());
            stringListMap.put(entry.getKey(), partCodes);
        }

        ModelBomQueryDto modelBomQueryDto = ModelBomQueryDto.builder().modelBomInstructCondition(stringListMap).build();
        String js = JSONUtil.toJsonStr(modelBomQueryDto);
        log.info("js:",js);
        HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(modelBomQueryDto);


        List<String> modelIdList = cropInstructFormList.stream().map(CropInstructFormViewDto::getModelId).toList();

        List<ModelViewDto> modelList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollectionUtil.isEmpty(modelList)) {
            throw new ServiceException("获取款式信息为空");
        }

        Map<String, ModelViewDto> modelViewDtoMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        ModelViewDto dto = modelViewDtoMap.get(cropInstructFormViewDto.getModelId());
        if (!Objects.isNull(dto)) {
            cropInstructFormViewDto.setModelCode(dto.getModelCode());
            cropInstructFormViewDto.setStyleClassifyName(dto.getStyleClassifyName());
            cropInstructFormViewDto.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
            if (CollectionUtil.isNotEmpty(dto.getImgUrlList())) {
                cropInstructFormViewDto.setImage(dto.getImgUrlList().get(0));
            }
        }
        if (CollectionUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            modelColourGroupViewDtoList.stream().forEach(modelColourGroupViewDto -> {
                if (cropInstructFormViewDto.getArticleNo().equals(modelColourGroupViewDto.getColourArticleNo())) {
                    cropInstructFormViewDto.setColor(modelColourGroupViewDto.getColourDetails());
                }
            });
        } else {
            log.info("批量根据获取获取对应的颜色为空");
        }

        if (CollectionUtil.isNotEmpty(mapHashMap)) {
            for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
                String item = cropInstructFormViewDto.getModelId() + "-" + cropInstructFormViewDto.getPartCode();
                if (item.equals(entry.getKey())) {
                    for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                        if (ent.getKey().equals("materialName")) {
                            cropInstructFormViewDto.setMaterialName(ent.getValue());
                        }
                        if (ent.getKey().equals("materialCode")) {
                            cropInstructFormViewDto.setMaterialCode(ent.getValue());
                        }
                    }
                }
            }
        }


        List<Integer> numberSum = new ArrayList<>();
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailList = new ArrayList<>();

        AtomicReference<BigDecimal> yardLength = new AtomicReference<>();
        StringBuffer measureSize = new StringBuffer();
        productCropPlanTimesViewDto.getTimesDetailList().forEach(productCropPlanTimesDetailViewDto -> {
            //本次层数 * 拼图张数 * 唛架配比 = 计划件数
            numberSum.add(productCropPlanTimesDetailViewDto.getCurrentStorey() * productCropPlanTimesDetailViewDto.getImageNum() * productCropPlanTimesDetailViewDto.getSizeMarker());
            //找货号对应的颜色
            if (CollectionUtil.isNotEmpty(modelColourGroupViewDtoList)) {
                modelColourGroupViewDtoList.forEach(modelColourGroupViewDto -> {
                    if (cropInstructForm.getArticleNo().equals(modelColourGroupViewDto.getColourArticleNo())) {
                        cropInstructForm.setColourDetailName(modelColourGroupViewDto.getColourDetails());
                    }
                });
            }

            //Xl-3L/2XL-4
            measureSize.append(productCropPlanTimesDetailViewDto.getMeasures()).append("-").append(productCropPlanTimesDetailViewDto.getSizeMarker()).append("/");
            //同一个批次下的唛架长度(码长都是一样的)
            yardLength.set(productCropPlanTimesDetailViewDto.getYardLength());
        });

        String measures = measureSize.toString();
        String ms = measures.substring(0, measures.length() - 1);

        Integer numberCount = numberSum.stream().mapToInt(Integer::intValue).sum();

        Integer spreaderStoreySum = 0;
        List<InstructSpreaderDetail> instructSpreaderDetailLast = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().eqInstructFormId(cropInstructForm.getId()).build());
        if (CollectionUtil.isNotEmpty(instructSpreaderDetailLast)) {
            spreaderStoreySum = instructSpreaderDetailLast.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
        }

        //单层用码量
        BigDecimal userMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().get().getUseMarker();

        instructSpreaderDetailList.add(InstructSpreaderDetailGetVo.builder()
                .instructFormId(cropInstructForm.getId())
                .modelId(cropInstructForm.getModelId())
                .modelCode(cropInstructForm.getModelCode())
                .cropCode(cropInstructForm.getCropCode())
                .articleNo(cropInstructForm.getArticleNo())
                .cropTimes(instructFromAll.getCropTimes())
                .partCode(cropInstructForm.getPartCode())
                .color(cropInstructForm.getColourDetailName())
                .color_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .measures(ms)
                .cropPlanTimesId(cropInstructForm.getCropPlanTimesId())
                .instructFormBedNum(productCropPlanTimesViewDto.getMarkerBedNum())
                //尺码配比 尺码-尺码/尺码-尺码
                .colorMeasures(ms)
                //颜色测量单元格配置
                .colorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                //计划件数
                .plannedQuantity(numberCount)
                .plannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .markerProp(productCropPlanTimesViewDto.getMarkerProp())
                //.markerPropLength(productCropPlanTimesViewDto.getMarkerPropLength())
                //.markerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                //计划层数
                .plannedStorey(productCropPlanTimesViewDto.getCurrentStorey())
                .plannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .plannedUsedMarker(productCropPlanTimesViewDto.getYardSum())
                .plannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .storeyUserMarker(userMarker)
                //.usedMarker(productCropPlanTimesDetailViewDto.getUseMarker())
                //.usedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                //实际层数 ---> 拉布层数
                .spreaderStorey(null)
                .separationPaper(cropInstructForm.getSeparationPaper())
                //剩余层数
                .residueStorey(productCropPlanTimesViewDto.getCurrentStorey() - spreaderStoreySum)
                .residueStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .spreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .clothHeadNum(null)
                .clothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .underdistributionNum(null)
                .underdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build())
                .flowingId(cropInstructForm.getFlowingId())
                .yardLength(yardLength.get())
                .build());

        instructSpreaderDetailList.forEach(instructSpreaderDetailGetVo -> {
            if (CollectionUtil.isNotEmpty(mapHashMap)) {
                for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
                    String item = instructSpreaderDetailGetVo.getModelId() + "-" + instructSpreaderDetailGetVo.getPartCode();
                    if (item.equals(entry.getKey())) {
                        for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                            if (ent.getKey().equals("materialName")) {
                                instructSpreaderDetailGetVo.setMaterialName(ent.getValue());
                            }
                            if (ent.getKey().equals("materialCode")) {
                                instructSpreaderDetailGetVo.setMaterialCode(ent.getValue());
                            }
                        }
                    }
                }
            }
        });


        ModelBomQueryDto mb =  ModelBomQueryDto.builder().modelId(cropInstructFormViewDto.getModelId()).articleNo(cropInstructFormViewDto.getArticleNo()).eqPartCode(cropInstructFormViewDto.getPartCode()).eqMaterialCode(cropInstructFormViewDto.getMaterialCode()).build();
        String mbs = JSONUtil.toJsonStr(mb);
        log.info("mobs:",mbs);
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(mb);

        BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);

        ModelBomViewDto modelBomViewDto = modelBomViewDtoList.stream().collect(Collectors.collectingAndThen(
                Collectors.toCollection(() -> new TreeSet<>(
                        Comparator.comparing(
                                ModelBomViewDto::getMaterialCode))), ArrayList::new)).get(0);


        CropInstructFormGetVo cropInstructFormGetVo = InstructFormMapper.INSTANCE.viewDto2Vo(cropInstructFormViewDto);


        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().materialCode(modelBomViewDto.getMaterialCode()).materialName(modelBomViewDto.getMaterialName())
                .userMarkerSum(userMarkerSum).width(modelBomViewDto.getWidth()).color(modelBomViewDto.getItemColour()).build();
        modelBomErGetVo.setSeparationPaper(cropInstructForm.getSeparationPaper());

        //bom的使用部位拼接
        String fabricSpecs = modelBomViewDtoList.stream().map(ModelBomViewDto::getUsedPart).collect(Collectors.joining("/"));
        modelBomErGetVo.setFabricSpecs(fabricSpecs);
        if (modelBomViewDto != null) {
            List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialClient.queryList(DataMaterialQueryDto.builder().id(modelBomViewDto.getMaterialId()).build());
            if (CollectionUtil.isNotEmpty(dataMaterialViewDtoList)) {
                DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtoList.stream().findFirst().get();
                if (dataMaterialViewDto != null && CommonStringUtils.isNotEmpty(dataMaterialViewDto.getWeight())) {
                    modelBomErGetVo.setGramWeight(new BigDecimal(dataMaterialViewDto.getWeight()));
                }
            }

        }

        //获取开始时间和结束时间
        CropInstructForm instructForm = cropInstructFormBiz.queryById(id);

        //获取裁剪待裁的列表
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()
                .eqInstructFormId(id).build());
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVoList = null;
        List<InstructSpreaderDetailGetVo> alreadyCropDetailGetVoList = null;


        if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
            instructSpreaderDetailGetVoList = InstructSpreaderDetailMapper.INSTANCE.entityList2VoList(
                    instructSpreaderDetails.stream().filter(i -> Boolean.FALSE.equals(i.getCropFlag())).toList());
            alreadyCropDetailGetVoList = InstructSpreaderDetailMapper.INSTANCE.entityList2VoList(
                    instructSpreaderDetails.stream().filter(i -> Boolean.TRUE.equals(i.getCropFlag())).toList());
        }

        InstructSpreaderDetailVo instructSpreaderDetailVo = InstructSpreaderDetailVo.builder().instructSpreaderDetailList(instructSpreaderDetailList)
                .cropInstructFormGetVo(cropInstructFormGetVo).modelBomErGetVo(modelBomErGetVo).build();
        if (CollUtil.isNotEmpty(instructSpreaderDetailGetVoList)) {
            instructSpreaderDetailVo.setDetailList(instructSpreaderDetailGetVoList);
        }
        //获取已裁剪的列表
        if (CollUtil.isNotEmpty(alreadyCropDetailGetVoList)) {
            instructSpreaderDetailVo.setAlreadyCropDetailList(alreadyCropDetailGetVoList);
        }
        if (instructForm != null) {
            instructSpreaderDetailVo.setCropStartTime(instructForm.getCropRealityStartTime());
            instructSpreaderDetailVo.setCropEndTime(instructForm.getCropRealityEndTime());
        }
        return instructSpreaderDetailVo;
    }
*/
    @Override
    public InstructSpreaderDetailVo querySpreaderDetail(String id) {

        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(id);

        if (cropInstructForm == null || StrUtil.isBlank(cropInstructForm.getCropInstructFormAllId())) {
            return null;
        }

        ModelViewDto modelViewDto = productModelClient.queryById(cropInstructForm.getModelId());

        //从裁剪任务单 查关联裁剪指令单
            InstructFromAll instructFromAll = instructFromAllBiz.queryById(cropInstructForm.getCropInstructFormAllId());

        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().instructFormId(id).build();
        detailQueryDto.setSortColumn("+createTime");

        List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
        if (CollectionUtil.isEmpty(instructSpreaderDetailList)) {
            return null;
        }

        //拉布详情卷包明细
        Map<String, List<InstructSpreaderDetailClothGetVo>> clothGroupByDetailIdMap = getClothGroupByDetailIdMap(instructSpreaderDetailList);

        //拉布明细列表返回
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVoList = InstructSpreaderDetailMapper.INSTANCE.entityList2VoList(instructSpreaderDetailList);
        if (CollUtil.isNotEmpty(instructSpreaderDetailGetVoList)){
            handleSetSpreaderDetailCloth(instructSpreaderDetailGetVoList, clothGroupByDetailIdMap, cropInstructForm);
        }



        Map<Integer, List<InstructSpreaderDetailGetVo>> map = instructSpreaderDetailGetVoList.stream().collect(Collectors.groupingBy(InstructSpreaderDetailGetVo::getInstructFormBedNum));

        for (Map.Entry<Integer, List<InstructSpreaderDetailGetVo>> integerListEntry : map.entrySet()) {

            Integer count = integerListEntry.getValue().size();
            integerListEntry.getValue().forEach(instructSpreaderDetailGetVo -> {
                instructSpreaderDetailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
            });

            //先这样写，时间不够优化，沿用之前的
            integerListEntry.getValue().stream().skip(1).forEach(instructSpreaderDetailGetVo -> {
                instructSpreaderDetailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setFlowingId(cropInstructForm.getFlowingId());
                instructSpreaderDetailGetVo.setCropTimes(instructFromAll.getCropTimes());
            });
        }

        CropInstructFormGetVo cropInstructFormGetVo = InstructFormMapper.INSTANCE.entity2Vo(cropInstructForm);
        cropInstructFormGetVo.setCropTimes(instructFromAll.getCropTimes());
        if (ObjectUtil.isNotEmpty(modelViewDto)){
            cropInstructFormGetVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            cropInstructFormGetVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
        }
        //国家订单信息
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(Collections.singletonList(cropInstructForm.getProductCropPlanId())).build());
        if (CollUtil.isNotEmpty(cropPlanAndCountryMap)){
            cropInstructFormGetVo.setCountry(cropPlanAndCountryMap.get(cropInstructForm.getProductCropPlanId()));
        }

        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(cropInstructFormGetVo.getModelId()).articleNo(cropInstructFormGetVo.getArticleNo()).partCode(cropInstructFormGetVo.getPartCode()).materialCode(cropInstructFormGetVo.getMaterialCode()).build());


        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto
                .builder()
                .id(cropInstructForm.getCropPlanTimesId())
                .build();
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(timesQueryDto);
        if (CollectionUtil.isEmpty(productCropPlanTimesViewDto.getTimesDetailList())) {
            return null;
        }

        BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);

        //单层用码量
        BigDecimal userMarker = BigDecimal.ZERO;
        ProductCropPlanTimesDetailViewDto planTimesDetailViewDto = productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().orElse(null);
        if (planTimesDetailViewDto != null){
            userMarker = planTimesDetailViewDto.getUseMarker();
        }

        BigDecimal finalUserMarker = userMarker;
        instructSpreaderDetailGetVoList.forEach(instructSpreaderDetailGetVo -> {
            instructSpreaderDetailGetVo.setStoreyUserMarker(finalUserMarker);
        });

        ModelBomViewDto modelBomViewDto = modelBomViewDtoList.stream().collect(Collectors.collectingAndThen(
                Collectors.toCollection(() -> new TreeSet<>(
                        Comparator.comparing(
                                ModelBomViewDto::getMaterialCode))), ArrayList::new)).get(0);


        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().materialCode(modelBomViewDto.getMaterialCode()).materialName(modelBomViewDto.getMaterialName())
                .userMarkerSum(userMarkerSum).width(modelBomViewDto.getWidth()).color(modelBomViewDto.getItemColour()).build();
        modelBomErGetVo.setSeparationPaper(cropInstructForm.getSeparationPaper());
        //bom的使用部位拼接
        String fabricSpecs = modelBomViewDtoList.stream().map(ModelBomViewDto::getUsedPart).collect(Collectors.joining("/"));
        modelBomErGetVo.setFabricSpecs(fabricSpecs);
        List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialClient.queryList(DataMaterialQueryDto.builder().id(modelBomViewDto.getMaterialId()).build());
        if (CollectionUtil.isNotEmpty(dataMaterialViewDtoList)) {
            DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtoList.stream().findFirst().orElse(null);
            if (dataMaterialViewDto != null && CommonStringUtils.isNotEmpty(dataMaterialViewDto.getWeight())) {
                modelBomErGetVo.setGramWeight(new BigDecimal(dataMaterialViewDto.getWeight()));
            }
        }

        InstructSpreaderDetailVo instructSpreaderDetailVo = InstructSpreaderDetailVo.builder().instructSpreaderDetailList(instructSpreaderDetailGetVoList)
                .cropInstructFormGetVo(cropInstructFormGetVo).modelBomErGetVo(modelBomErGetVo).startTime(cropInstructForm.getCropRealityStartTime()).endTime(cropInstructForm.getCropRealityEndTime()).build();

        instructSpreaderDetailVo.setCropStartTime(cropInstructForm.getCropRealityStartTime());
        instructSpreaderDetailVo.setCropEndTime(cropInstructForm.getCropRealityEndTime());

        return instructSpreaderDetailVo;
    }

    private Map<String, List<InstructSpreaderDetailClothGetVo>> getClothGroupByDetailIdMap(List<InstructSpreaderDetail> instructSpreaderDetailList) {
        Map<String, List<InstructSpreaderDetailClothGetVo>> clothGroupByDetailIdMap = new HashMap<>();
        List<String> instructSpreaderDetailIdList = instructSpreaderDetailList.stream().map(InstructSpreaderDetail::getId).toList();
        List<InstructSpreaderDetailCloth> spreaderDetailClothList = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().instructSpreaderDetailIdList(instructSpreaderDetailIdList).build());
        if (CollUtil.isNotEmpty(spreaderDetailClothList)){
            List<InstructSpreaderDetailClothGetVo> spreaderDetailClothGetVos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2VoList(spreaderDetailClothList);
            clothGroupByDetailIdMap = spreaderDetailClothGetVos.stream().collect(Collectors.groupingBy(InstructSpreaderDetailClothGetVo::getInstructSpreaderDetailId));
        }
        return clothGroupByDetailIdMap;
    }

    private static void handleSetSpreaderDetailCloth(List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVoList, Map<String, List<InstructSpreaderDetailClothGetVo>> clothGroupByDetailIdMap, CropInstructForm cropInstructForm) {
        AtomicInteger atomicInteger = new AtomicInteger(instructSpreaderDetailGetVoList.get(0).getPlannedStorey());
        Map<String, List<InstructSpreaderDetailClothGetVo>> finalClothGroupByDetailIdMap = clothGroupByDetailIdMap;
        instructSpreaderDetailGetVoList.forEach(f-> {
            f.setItemColor(cropInstructForm.getItemColour());

            int residueStoreyNum = atomicInteger.get() - f.getSpreaderStorey();
            //剩余层数
            f.setResidueStorey(residueStoreyNum);
            atomicInteger.set(residueStoreyNum);

            //损耗 （计划用码量-实际用码量）
            if (f.getPlannedUsedMarker() != null && f.getUsedMarker() != null){
                f.setActualLoss(f.getPlannedUsedMarker().subtract(f.getUsedMarker()));
            }

            //卷包数据
            if (CollUtil.isNotEmpty(finalClothGroupByDetailIdMap)){
                List<InstructSpreaderDetailClothGetVo> spreaderDetailClothGetVos = finalClothGroupByDetailIdMap.get(f.getId());
                if (CollUtil.isNotEmpty(spreaderDetailClothGetVos)){
                    //按照卷号排序
                    List<InstructSpreaderDetailClothGetVo> instructSpreaderDetailClothGetVos = spreaderDetailClothGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailClothGetVo::getRollsNumber)).toList();
                    f.setInstructSpreaderDetailClothList(instructSpreaderDetailClothGetVos);
                }
            }
        });
    }


/*
    *//**
     * 根据裁剪单主键查询拉布详情
     * @param formAllocationId 分配id
     *//*
    @Override
    public InstructSpreaderDetailVo querySpreaderDetailInputByAllocationId(String formAllocationId) {

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(formAllocationId);
        if (ObjectUtil.isEmpty(formAllocation)){
            throw new ServiceException("没有分配数据");
        }

        //1、前置数据处理
        CropInstructForm instructForm = cropInstructFormBiz.queryById(formAllocation.getInstructFormId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单为空或者裁剪指令单为空");
        }

        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(formAllocation.getCropInstructFormAllId());

        //不管从哪个平板任务进来，都要根据任务id反查指令单id,然后查询下面所有的任务拉布数据
        //反查下面所有的裁剪任务数据
        //查询裁剪任务单下面的需要裁剪的任务

        InstructFormAllocationQueryDto formAllocationQueryDto = InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build();
        formAllocationQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.WAITSPREADER.getValue().byteValue(),SpreaderStatus.PARTSPREADER.getValue().byteValue()));
        //同一裁次下，多个任务时，排序按照相同颜色层数从高到低排序（按照任务id排序和相同颜色同理，按照分配层数倒序排序）
        formAllocationQueryDto.setSortColumn("+instructFormId,-allocatedStorey");
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(formAllocationQueryDto);
        if (CollUtil.isEmpty(formAllocations)){
            throw new ServiceException("没有裁剪任务数据");
        }

        //款式
        ModelViewDto modelViewDto = productModelClient.queryById(instructFromAll.getModelId());

        //裁剪任务列表
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).toList()).build());
        Map<String, CropInstructForm> cropInstructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(instructFromAll.getModelId(), Collections.singletonList(instructFromAll.getPartCode()));
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(instructFromAll.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        //裁剪计划数据
        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto.builder().idList(cropInstructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList()).build();
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(timesQueryDto);
        if (CollectionUtil.isEmpty(cropPlanTimesViewDtos)) {
            throw new ServiceException("裁次列表为空");
        }
        Map<String, ProductCropPlanTimesViewDto> timesByIdMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId,Function.identity()));


        //历史拉布记录
        Map<String, Integer> formAllocationIdAndStorey = new HashMap<>();
        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).build());
        if (CollUtil.isNotEmpty(spreaderDetails)){
            formAllocationIdAndStorey = spreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId,Collectors.summingInt(InstructSpreaderDetail::getSpreaderStorey)));
        }

        //2、拉布列表数据
        List<InstructSpreaderDetailGetVo> spreaderDetailGetVos = new ArrayList<>();
        for (InstructFormAllocation instructFormAllocation : formAllocations) {

            CropInstructForm cropInstructForm = cropInstructFormMap.get(instructFormAllocation.getInstructFormId());

            InstructSpreaderDetailGetVo detailGetVo = InstructSpreaderDetailGetVo.builder().build();

            detailGetVo.setCropInstructFormAllocationId(instructFormAllocation.getId());

            detailGetVo.setInstructFormId(cropInstructForm.getId());
            detailGetVo.setModelId(cropInstructForm.getModelId());
            detailGetVo.setModelCode(cropInstructForm.getModelCode());
            detailGetVo.setCropCode(cropInstructForm.getCropCode());
            detailGetVo.setArticleNo(cropInstructForm.getArticleNo());
            detailGetVo.setColourDetails(cropInstructForm.getColourDetails());
            detailGetVo.setCropTimes(instructFromAll.getCropTimes());
            detailGetVo.setPartCode(cropInstructForm.getPartCode());
            detailGetVo.setCropPlanTimesId(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setFlowingId(cropInstructForm.getFlowingId());
            //实际层数 ---> 拉布层数
            detailGetVo.setSpreaderStorey(null);

            detailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setResidueStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setClothHeadNum(null);
            detailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            detailGetVo.setUnderdistributionNum(null);
            detailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
//            detailGetVo.setItemColor(cropInstructForm.getItemColour());

            //对应任务货号的 颜色
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                String itemColor = cropInstructForm.getModelId() + "-" + cropInstructForm.getPartCode() + "-" + cropInstructForm.getArticleNo();
                HashMap<String, String> hashMap = colorMapHashMap.get(itemColor);
                if (ObjectUtil.isNotEmpty(hashMap)){
                    detailGetVo.setColor(hashMap.get("itemColour"));
                    //重复一下
                    detailGetVo.setItemColor(hashMap.get("itemColour"));
                }
                detailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            }


            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = timesByIdMap.get(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setInstructFormBedNum(productCropPlanTimesViewDto.getMarkerBedNum());
            detailGetVo.setMarkerProp(productCropPlanTimesViewDto.getMarkerProp());
            detailGetVo.setPlannedStorey(productCropPlanTimesViewDto.getCurrentStorey());
            detailGetVo.setPlannedUsedMarker(productCropPlanTimesViewDto.getYardSum());

            BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::max).setScale(3, RoundingMode.CEILING);
            detailGetVo.setUserMarkerSum(userMarkerSum);

            //单层用码量
//            BigDecimal userMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().get().getUseMarker();
            detailGetVo.setStoreyUserMarker(cropInstructForm.getUsedNumber());
            //码长
//            BigDecimal yardLength = productCropPlanTimesViewDto.getTimesDetailList().get(0).getYardLength();
            // 唛架长度
            BigDecimal markerLength = productCropPlanTimesViewDto.getTimesDetailList().get(0).getMarkerLength();
            detailGetVo.setYardLength(markerLength);
            //计划件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int plannedQuantity = productCropPlanTimesViewDto.getTimesDetailList().stream().mapToInt(f -> f.getCurrentStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            detailGetVo.setPlannedQuantity(plannedQuantity);

            //裁剪尺码已经配比
            String measureAndMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().map(f -> f.getMeasures() + "-" + f.getSizeMarker()).collect(Collectors.joining("/"));
            detailGetVo.setMeasures(measureAndMarker);
            //尺码配比 尺码-尺码/尺码-尺码
            detailGetVo.setColorMeasures(measureAndMarker);

            //剩余层数计算
            Integer spreaderStoreySum = formAllocationIdAndStorey.get(instructFormAllocation.getId());
            if (spreaderStoreySum == null){
                spreaderStoreySum = 0;
            }
            detailGetVo.setResidueStorey(instructFormAllocation.getAllocatedStorey() - spreaderStoreySum);


            detailGetVo.setAllocationStorey(instructFormAllocation.getAllocatedStorey());
            //分配件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int allocationQuantity = productCropPlanTimesViewDto.getTimesDetailList().stream().mapToInt(f -> instructFormAllocation.getAllocatedStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            detailGetVo.setAllocationQuantity(allocationQuantity);
            detailGetVo.setSeparationPaper(instructFormAllocation.getSeparationPaper());

            spreaderDetailGetVos.add(detailGetVo);
        }
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVos = spreaderDetailGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailGetVo::getResidueStorey).reversed()).toList();

        //3、bom物料信息
        //bom信息(对应物料 信息和颜色)
        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().build();
        if (CollUtil.isNotEmpty(colorMapHashMap)){

            handle(colorMapHashMap, modelBomErGetVo, instructForm);
        }

        //4、裁剪指令单款号信息
        //国家订单信息
        String country = getCountry(Collections.singletonList(instructFromAll.getProductCropPlanId()), instructFromAll);

        //左侧裁剪指令单信息--->暂时先写成这样子
        ObjectNode instructFormAllNode = JsonUtils.createJson();

        instructFormAllNode.put("country",country);
        instructFormAllNode.put("id",instructFromAll.getId());
        instructFormAllNode.put("cropTimes",instructFromAll.getCropTimes());
        instructFormAllNode.put("modelCode",instructFromAll.getModelCode());
        instructFormAllNode.put("modelId",instructFromAll.getModelId());
        instructFormAllNode.put("partCode",instructFromAll.getPartCode());
        instructFormAllNode.put("quarterDictionaryDetailName",modelViewDto.getQuarterDictionaryDetailName());
        instructFormAllNode.put("styleClassifyName",modelViewDto.getStyleClassifyName());
        instructFormAllNode.put("workshopId",instructFromAll.getWorkshopId());
        instructFormAllNode.put("workshopName",instructFromAll.getWorkshopName());
//        cropInstructFormGetVo.put("usedNumber",);
        instructFormAllNode.put("articleNo",cropInstructFormList.stream().map(CropInstructForm::getArticleNo).distinct().collect(Collectors.joining(",")));
        instructFormAllNode.put("colourDetails",cropInstructFormList.stream().map(CropInstructForm::getColourDetails).distinct().collect(Collectors.joining(",")));
        //返回数据处理
        InstructSpreaderDetailVo spreaderDetailVo = InstructSpreaderDetailVo.builder().build();
        spreaderDetailVo.setDetailList(instructSpreaderDetailGetVos);
        spreaderDetailVo.setModelBomErGetVo(modelBomErGetVo);
        spreaderDetailVo.setInstructFormAllNode(instructFormAllNode);

        return spreaderDetailVo;
    }*/

    /**
     * 根据裁剪单主键查询拉布详情
     * @param formAllocationId 分配id
     */
    @Override
    public InstructSpreaderDetailVo querySpreaderDetailInputByAllocationId(String formAllocationId) {

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(formAllocationId);
        if (ObjectUtil.isEmpty(formAllocation)){
            throw new ServiceException("没有分配数据");
        }
        //1、前置数据处理
        CropInstructForm instructForm = cropInstructFormBiz.queryById(formAllocation.getInstructFormId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单为空或者裁剪指令单为空");
        }
        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(formAllocation.getCropInstructFormAllId());

        //不管从哪个平板任务进来，都要根据任务id反查指令单id,然后查询下面所有的任务拉布数据
        //反查下面所有的裁剪任务数据
        //查询裁剪任务单下面的需要裁剪的任务

        InstructFormAllocationQueryDto formAllocationQueryDto = InstructFormAllocationQueryDto.builder()
                .cropInstructFormAllId(formAllocation.getCropInstructFormAllId())
                .eqArticleNo(instructForm.getArticleNo())
                .productCropPlanId(instructForm.getProductCropPlanId())
                .build();
        //查询全部的拉布状态数据
//        formAllocationQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.WAITSPREADER.getValue().byteValue(),SpreaderStatus.PARTSPREADER.getValue().byteValue()));
        //同一裁次下，多个任务时，排序按照相同颜色层数从高到低排序（按照任务id排序和相同颜色同理，按照分配层数倒序排序）
        formAllocationQueryDto.setSortColumn("+instructFormId,-allocatedStorey");
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(formAllocationQueryDto);
        if (CollUtil.isEmpty(formAllocations)){
            throw new ServiceException("没有裁剪任务数据");
        }
        //款式
        ModelViewDto modelViewDto = productModelClient.queryById(instructFromAll.getModelId());

        //裁剪任务列表
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).toList()).build());
        Map<String, CropInstructForm> cropInstructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(instructFromAll.getModelId(), Collections.singletonList(instructFromAll.getPartCode()));
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(instructFromAll.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        //裁剪计划数据
        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto.builder().idList(cropInstructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList()).build();
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(timesQueryDto);
        if (CollectionUtil.isEmpty(cropPlanTimesViewDtos)) {
            throw new ServiceException("裁次列表为空");
        }
        Map<String, ProductCropPlanTimesViewDto> timesByIdMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId,Function.identity()));


        //2、拉布列表数据
        List<InstructSpreaderDetailGetVo> spreaderDetailGetVos = getInstructSpreaderDetailGetVos(formAllocations, cropInstructFormMap, instructFromAll, timesByIdMap);
        //按照层数排序
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVos = spreaderDetailGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailGetVo::getResidueStorey).reversed()).toList();

        //3、bom物料信息
        //bom信息(对应物料 信息和颜色)
        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().build();
        if (CollUtil.isNotEmpty(colorMapHashMap)){
            handle(colorMapHashMap, modelBomErGetVo, instructForm);
        }
        //4、裁剪指令单款号信息
        //国家订单信息
        String country = getCountry(Collections.singletonList(instructFromAll.getProductCropPlanId()), instructFromAll);
        //左侧裁剪指令单信息--->暂时先写成这样子
        ObjectNode instructFormAllNode = getInstructFormAllNode(formAllocation,country, instructFromAll, modelViewDto, cropInstructFormList);

        //5、拉布明细表头数据、数据源
        List<Column> columnList = getColumnList(instructSpreaderDetailGetVos);
        List<JSONObject> dataSourceList = getDataSourceList(formAllocations);

        //拉布记录合计用量信息
        JSONObject totalInformation = new JSONObject();
        //计划用码数
        BigDecimal plannedUsedMarker = spreaderDetailGetVos.stream().map(InstructSpreaderDetailGetVo::getPlannedUsedMarker).reduce(BigDecimal.ZERO, BigDecimal::add);
        totalInformation.put("plannedUsedMarker",plannedUsedMarker);
        //实际用码数
        BigDecimal usedMarker = spreaderDetailGetVos.stream().map(InstructSpreaderDetailGetVo::getUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        totalInformation.put("usedMarker",usedMarker);
        //越码数
        totalInformation.put("exceedMarker",plannedUsedMarker.subtract(usedMarker));
        //拉布备注 (1-短码 2-改版 3-超耗)
        totalInformation.put("spreaderMemoStatus", instructFromAll.getSpreaderMemoStatus());
        totalInformation.put("spreaderMemo", SpreaderFromAllMemoEnum.getNameByCode(instructFromAll.getSpreaderMemoStatus()));


        //返回数据处理
        InstructSpreaderDetailVo spreaderDetailVo = InstructSpreaderDetailVo.builder().build();
        spreaderDetailVo.setDetailList(instructSpreaderDetailGetVos);
        spreaderDetailVo.setModelBomErGetVo(modelBomErGetVo);
        spreaderDetailVo.setInstructFormAllNode(instructFormAllNode);


        spreaderDetailVo.setColumnList(columnList);
        spreaderDetailVo.setDataSourceList(dataSourceList);
        spreaderDetailVo.setTotalInformation(totalInformation);

        return spreaderDetailVo;
    }

    private static List<Column> getColumnList(List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVos) {
        List<Column> columnList = new ArrayList<>();
        columnList.add(Column.builder().code("cylinderNumber").name("缸号").build());
        columnList.add(Column.builder().code("pickingMarker").name("领料数").build());
        columnList.add(Column.builder().code("headNum").name("布头").build());
        columnList.add(Column.builder().code("printMemo").name("菲票备注").build());
        //任务id
        instructSpreaderDetailGetVos.forEach(f -> columnList.add(Column.builder().code(f.getFlowingId().toString()).name("层数").build()));
        return columnList;
    }

    private List<JSONObject> getDataSourceList(List<InstructFormAllocation> formAllocations) {

        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).build());


        List<JSONObject> dataSourceList = new ArrayList<>();
        //列表数据
        InstructSpreaderDetailClothQueryDto clothQueryDto = InstructSpreaderDetailClothQueryDto.builder()
                .cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).build();
        if (CollUtil.isNotEmpty(spreaderDetails)){
            clothQueryDto.setInstructSpreaderDetailIdList(spreaderDetails.stream().map(InstructSpreaderDetail::getId).toList());
        }
        //查询拉布明细倒序处理
        clothQueryDto.setSortColumn("-instructSpreaderDetailParentId");
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(clothQueryDto);


        //查询已经拉布的明细
        Map<String, String> allocationToMemoIdMap = new HashMap<>();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).build());
        if (CollUtil.isNotEmpty(instructSpreaderDetails)){
            instructSpreaderDetails.forEach(f -> {
                if (StrUtil.isBlank(f.getInstructSpreaderDetailParentId())){
                    //这里如果是空的数据则处理一下，防止历史数据影响
                    f.setInstructSpreaderDetailParentId("123");
                }
            });
            Map<String, String> map = instructSpreaderDetails.stream()
                    .collect(Collectors.toMap(InstructSpreaderDetail::getInstructSpreaderDetailParentId, InstructSpreaderDetail::getPrintMemo, (k1, k2) -> k1));
            allocationToMemoIdMap.putAll( map);
        }

        if (CollUtil.isNotEmpty(spreaderDetailCloths) && StrUtil.isNotBlank(spreaderDetailCloths.get(0).getInstructSpreaderDetailParentId())){
            spreaderDetailCloths.forEach(f -> {
                if (StrUtil.isBlank(f.getInstructSpreaderDetailParentId())){
                    //这里如果是空的数据则处理一下，防止历史数据影响
                    f.setInstructSpreaderDetailParentId("123");
                }
            });
            //按照缸号分组
            LinkedHashMap<String, List<InstructSpreaderDetailCloth>> cylinderNumberGroup = spreaderDetailCloths.stream().collect(Collectors.groupingBy(g -> g.getCylinderNumber() + "," + g.getRollsNumber() +","+ g.getInstructSpreaderDetailParentId(), LinkedHashMap::new, Collectors.toList()));
            cylinderNumberGroup.forEach((cylinderNumber, instructSpreaderDetailCloths) -> {

                JSONObject jsonObject = new JSONObject();
                //上面做了分组，这里要特殊处理一下
                jsonObject.put("cylinderNumber", cylinderNumber.split(",")[0]);
                jsonObject.put("pickingMarker", instructSpreaderDetailCloths.get(0).getClothPickingMarker());
                jsonObject.put("headNum", instructSpreaderDetailCloths.get(0).getClothHeadNum());
                jsonObject.put("printMemo", allocationToMemoIdMap.get(instructSpreaderDetailCloths.get(0).getInstructSpreaderDetailParentId()));
                //拉布单次保存父级id
                jsonObject.put("instructSpreaderDetailParentId", instructSpreaderDetailCloths.get(0).getInstructSpreaderDetailParentId());

                Map<String, List<InstructSpreaderDetailCloth>> detailClothGroup = instructSpreaderDetailCloths.stream().collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getCropInstructFormAllocationId));
                formAllocations.forEach(allocation -> {
                    List<InstructSpreaderDetailCloth> spreaderDetailClothList = detailClothGroup.get(allocation.getId());
                    if (CollUtil.isNotEmpty(spreaderDetailClothList)){
                        jsonObject.put(allocation.getFlowingId().toString(), spreaderDetailClothList.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum());
                    }
                });
                dataSourceList.add(jsonObject);
            });
        }
        return dataSourceList;
    }

    private  List<InstructSpreaderDetailGetVo> getInstructSpreaderDetailGetVos(List<InstructFormAllocation> formAllocations,
                                                                                     Map<String, CropInstructForm> cropInstructFormMap,
                                                                                     InstructFromAll instructFromAll,
                                                                                     Map<String, ProductCropPlanTimesViewDto> timesByIdMap) {
        //历史拉布记录
        Map<String, List<InstructSpreaderDetail>> formAllocationIdGroup = new HashMap<>();
        Map<String, List<BigDecimal>>  userMarkerMap  = new HashMap<>();
        Map<String, Integer> formAllocationIdAndStorey = new HashMap<>();
        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).build());
        if (CollUtil.isNotEmpty(spreaderDetails)){
            formAllocationIdAndStorey = spreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId,Collectors.summingInt(InstructSpreaderDetail::getSpreaderStorey)));
            userMarkerMap = spreaderDetails.stream().filter(m -> m.getUsedMarker() != null).collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId, Collectors.mapping(InstructSpreaderDetail::getUsedMarker, Collectors.toList())));
        }

        List<InstructSpreaderDetailGetVo> spreaderDetailGetVos = new ArrayList<>();
        for (InstructFormAllocation instructFormAllocation : formAllocations) {

            CropInstructForm cropInstructForm = cropInstructFormMap.get(instructFormAllocation.getInstructFormId());

            InstructSpreaderDetailGetVo detailGetVo = InstructSpreaderDetailGetVo.builder().build();

            detailGetVo.setCropInstructFormAllocationId(instructFormAllocation.getId());

            detailGetVo.setInstructFormId(cropInstructForm.getId());
            detailGetVo.setModelId(cropInstructForm.getModelId());
            detailGetVo.setModelCode(cropInstructForm.getModelCode());
            detailGetVo.setCropCode(cropInstructForm.getCropCode());
            detailGetVo.setArticleNo(cropInstructForm.getArticleNo());
            detailGetVo.setColourDetails(cropInstructForm.getColourDetails());
            detailGetVo.setCropTimes(instructFromAll.getCropTimes());
            detailGetVo.setPartCode(cropInstructForm.getPartCode());
            detailGetVo.setCropPlanTimesId(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setFlowingId(cropInstructForm.getFlowingId());
            //实际层数 ---> 拉布层数
            detailGetVo.setSpreaderStorey(null);

            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = timesByIdMap.get(cropInstructForm.getCropPlanTimesId());
            detailGetVo.setInstructFormBedNum(productCropPlanTimesViewDto.getMarkerBedNum());
            detailGetVo.setMarkerProp(productCropPlanTimesViewDto.getMarkerProp());
            detailGetVo.setPlannedStorey(productCropPlanTimesViewDto.getCurrentStorey());
            detailGetVo.setPlannedUsedMarker(productCropPlanTimesViewDto.getYardSum());

            List<BigDecimal> userMarkerList = userMarkerMap.get(instructFormAllocation.getId());
            if (CollUtil.isNotEmpty(userMarkerList)){
                detailGetVo.setUsedMarker(userMarkerList.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
            }

            BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::max).setScale(3, RoundingMode.CEILING);
            detailGetVo.setUserMarkerSum(userMarkerSum);

            //单层用码量
            detailGetVo.setStoreyUserMarker(cropInstructForm.getUsedNumber());
            // 唛架长度
            detailGetVo.setMarkerLength(productCropPlanTimesViewDto.getTimesDetailList().get(0).getMarkerLength());
            //码长
            detailGetVo.setYardLength(productCropPlanTimesViewDto.getTimesDetailList().get(0).getYardLength());
            //马克长
            detailGetVo.setMarkerPropLength(productCropPlanTimesViewDto.getTimesDetailList().get(0).getMarkerPropLength());
            //计划件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int plannedQuantity = productCropPlanTimesViewDto.getTimesDetailList().stream().mapToInt(f -> f.getCurrentStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            detailGetVo.setPlannedQuantity(plannedQuantity);

            //裁剪尺码已经配比
            String measureAndMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().map(f -> f.getMeasures() + "-" + f.getSizeMarker()).collect(Collectors.joining("/"));



            detailGetVo.setMeasures(measureAndMarker);
            //尺码配比 尺码-尺码/尺码-尺码
            detailGetVo.setColorMeasures(measureAndMarker);

            //剩余层数计算
            Integer spreaderStoreySum = formAllocationIdAndStorey.get(instructFormAllocation.getId());
            if (spreaderStoreySum == null){
                spreaderStoreySum = 0;
            }
            detailGetVo.setResidueStorey(instructFormAllocation.getAllocatedStorey() - spreaderStoreySum);

            detailGetVo.setAllocationStorey(instructFormAllocation.getAllocatedStorey());
            //分配件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int allocationQuantity = productCropPlanTimesViewDto.getTimesDetailList().stream().mapToInt(f -> instructFormAllocation.getAllocatedStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            detailGetVo.setAllocationQuantity(allocationQuantity);
            detailGetVo.setSeparationPaper(instructFormAllocation.getSeparationPaper());

            spreaderDetailGetVos.add(detailGetVo);
        }
        return spreaderDetailGetVos;
    }

    private static ObjectNode getInstructFormAllNode(InstructFormAllocation formAllocation,String country, InstructFromAll instructFromAll, ModelViewDto modelViewDto, List<CropInstructForm> cropInstructFormList) {
        ObjectNode instructFormAllNode = JsonUtils.createJson();

        instructFormAllNode.put("country", country);
        instructFormAllNode.put("id", formAllocation.getCropInstructFormAllId());
        instructFormAllNode.put("cropTimes", instructFromAll.getCropTimes());
        instructFormAllNode.put("modelCode", instructFromAll.getModelCode());
        instructFormAllNode.put("modelId", instructFromAll.getModelId());
        instructFormAllNode.put("partCode", instructFromAll.getPartCode());
        instructFormAllNode.put("quarterDictionaryDetailName", modelViewDto.getQuarterDictionaryDetailName());
        instructFormAllNode.put("styleClassifyName", modelViewDto.getStyleClassifyName());
        instructFormAllNode.put("workshopId", instructFromAll.getWorkshopId());
        instructFormAllNode.put("workshopName", instructFromAll.getWorkshopName());
//        cropInstructFormGetVo.put("usedNumber",);
        instructFormAllNode.put("articleNo", cropInstructFormList.stream().map(CropInstructForm::getArticleNo).distinct().collect(Collectors.joining(",")));
        instructFormAllNode.put("colourDetails", cropInstructFormList.stream().map(CropInstructForm::getColourDetails).distinct().collect(Collectors.joining(",")));
        instructFormAllNode.put("instructFormAllId",formAllocation.getCropInstructFormAllId());
        return instructFormAllNode;
    }

    /**
     * 根据裁剪单主键查询拉布详情历史信息
     * @param formAllocationId 分配id
     * @return
     */
    @Override
    public InstructSpreaderDetailVo querySpreaderDetailInfoByAllocationId(String formAllocationId) {

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(formAllocationId);
        if (ObjectUtil.isEmpty(formAllocation)){
            throw new ServiceException("没有分配数据");
        }

        //1、前置数据处理
        CropInstructForm instructForm = cropInstructFormBiz.queryById(formAllocation.getInstructFormId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单为空或者裁剪指令单为空");
        }

        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(formAllocation.getCropInstructFormAllId());

        //查询款式数据
        ModelViewDto modelViewDto = productModelClient.queryById(instructForm.getModelId());


        //查询拉布记录
        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationId(formAllocationId).build();
        detailQueryDto.setSortColumn("+createTime");
        List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
        if (CollectionUtil.isEmpty(instructSpreaderDetailList)) {
            return null;
        }

        //查询拉布详情卷包明细
        Map<String, List<InstructSpreaderDetailClothGetVo>> clothGroupByDetailIdMap = new HashMap<>();
        List<InstructSpreaderDetailCloth> spreaderDetailClothList = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().instructSpreaderDetailIdList(instructSpreaderDetailList.stream().map(InstructSpreaderDetail::getId).toList()).build());
        if (CollUtil.isNotEmpty(spreaderDetailClothList)){
            clothGroupByDetailIdMap = InstructSpreaderDetailClothMapper.INSTANCE.entityList2VoList(spreaderDetailClothList).stream().collect(Collectors.groupingBy(InstructSpreaderDetailClothGetVo::getInstructSpreaderDetailId));
        }

        //拉布明细列表返回
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVoList = getInstructSpreaderDetailGetVos(instructSpreaderDetailList, formAllocation, clothGroupByDetailIdMap, instructForm);
        //合并单元格返回
        Map<Integer, List<InstructSpreaderDetailGetVo>> map = instructSpreaderDetailGetVoList.stream().collect(Collectors.groupingBy(InstructSpreaderDetailGetVo::getInstructFormBedNum));
        for (Map.Entry<Integer, List<InstructSpreaderDetailGetVo>> integerListEntry : map.entrySet()) {

            Integer count = integerListEntry.getValue().size();
            integerListEntry.getValue().forEach(instructSpreaderDetailGetVo -> {
                instructSpreaderDetailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                instructSpreaderDetailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
            });
            //先这样写，时间不够优化，沿用之前的
            integerListEntry.getValue().stream().skip(1).forEach(instructSpreaderDetailGetVo -> {
                instructSpreaderDetailGetVo.setColor_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setColorMeasures_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedQuantity_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setPlannedUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setSpreaderStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setClothHeadNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setUnderdistributionNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                instructSpreaderDetailGetVo.setFlowingId(instructForm.getFlowingId());
                instructSpreaderDetailGetVo.setCropTimes(instructFromAll.getCropTimes());
            });
        }


        //裁剪任务返回
        CropInstructFormGetVo cropInstructFormGetVo = InstructFormMapper.INSTANCE.entity2Vo(instructForm);
        cropInstructFormGetVo.setCropTimes(instructFromAll.getCropTimes());
        if (ObjectUtil.isNotEmpty(modelViewDto)){
            cropInstructFormGetVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            cropInstructFormGetVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
        }

        //国家订单信息
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(Collections.singletonList(instructForm.getProductCropPlanId())).build());
        if (CollUtil.isNotEmpty(cropPlanAndCountryMap)){
            cropInstructFormGetVo.setCountry(cropPlanAndCountryMap.get(instructForm.getProductCropPlanId()));
        }

        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder().id(instructForm.getCropPlanTimesId()).build());
        if (CollectionUtil.isEmpty(productCropPlanTimesViewDto.getTimesDetailList())) {
            return null;
        }
        //用码量
        BigDecimal userMarkerSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);
        //单层用码量
        BigDecimal userMarker = BigDecimal.ZERO;
        ProductCropPlanTimesDetailViewDto planTimesDetailViewDto = productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().orElse(null);
        if (planTimesDetailViewDto != null){
            userMarker = planTimesDetailViewDto.getUseMarker();
        }
        //详情用码量
        BigDecimal finalUserMarker = userMarker;
        instructSpreaderDetailGetVoList.forEach(instructSpreaderDetailGetVo -> {
            instructSpreaderDetailGetVo.setStoreyUserMarker(finalUserMarker);
        });

        //返回bom去重
        ModelBomErGetVo modelBomErGetVo = getModelBomErGetVo(cropInstructFormGetVo, userMarkerSum, instructForm);


        //返回数据
        return InstructSpreaderDetailVo.builder()
                .instructSpreaderDetailList(instructSpreaderDetailGetVoList)
                .cropInstructFormGetVo(cropInstructFormGetVo)
                .modelBomErGetVo(modelBomErGetVo)
                .startTime(formAllocation.getCropRealityStartTime())
                .endTime(formAllocation.getCropRealityEndTime())
                .cropStartTime(formAllocation.getCropRealityStartTime())
                .cropEndTime(formAllocation.getCropRealityEndTime())
                .build();
    }

    private static List<InstructSpreaderDetailGetVo> getInstructSpreaderDetailGetVos(List<InstructSpreaderDetail> instructSpreaderDetailList, InstructFormAllocation formAllocation, Map<String, List<InstructSpreaderDetailClothGetVo>> clothGroupByDetailIdMap, CropInstructForm instructForm) {
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVoList = InstructSpreaderDetailMapper.INSTANCE.entityList2VoList(instructSpreaderDetailList);
        if (CollUtil.isNotEmpty(instructSpreaderDetailGetVoList)){

            //计划层数变更为分配层数
            AtomicInteger atomicInteger = new AtomicInteger(formAllocation.getAllocatedStorey());
            //卷包数据
            Map<String, List<InstructSpreaderDetailClothGetVo>> finalClothGroupByDetailIdMap = clothGroupByDetailIdMap;
            //拉布明细
            instructSpreaderDetailGetVoList.forEach(f-> {
                f.setItemColor(instructForm.getItemColour());

                int residueStoreyNum = atomicInteger.get() - f.getSpreaderStorey();
                //剩余层数
                f.setResidueStorey(residueStoreyNum);
                //分配剩余层数
                atomicInteger.set(residueStoreyNum);

                //损耗 （计划用码量-实际用码量）
                if (f.getPlannedUsedMarker() != null && f.getUsedMarker() != null){
                    f.setActualLoss(f.getPlannedUsedMarker().subtract(f.getUsedMarker()));
                }

                //卷包数据
                if (CollUtil.isNotEmpty(finalClothGroupByDetailIdMap)){
                    List<InstructSpreaderDetailClothGetVo> spreaderDetailClothGetVos = finalClothGroupByDetailIdMap.get(f.getId());
                    if (CollUtil.isNotEmpty(spreaderDetailClothGetVos)){
                        //按照卷号排序
                        List<InstructSpreaderDetailClothGetVo> instructSpreaderDetailClothGetVos = spreaderDetailClothGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailClothGetVo::getRollsNumber)).toList();
                        f.setInstructSpreaderDetailClothList(instructSpreaderDetailClothGetVos);
                    }
                }

                if (f.getUsedMarker() == null){
                    //实际用码量 按照层数计算
                    BigDecimal usedMarker = f.getPlannedUsedMarker().divide(BigDecimal.valueOf(f.getPlannedStorey()), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(f.getSpreaderStorey()));
                    f.setUsedMarker(usedMarker);
                }
            });
        }
        return instructSpreaderDetailGetVoList;
    }

    private ModelBomErGetVo getModelBomErGetVo(CropInstructFormGetVo cropInstructFormGetVo, BigDecimal userMarkerSum, CropInstructForm instructForm) {
        //查询bom数据
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(cropInstructFormGetVo.getModelId()).articleNo(cropInstructFormGetVo.getArticleNo()).partCode(cropInstructFormGetVo.getPartCode()).materialCode(cropInstructFormGetVo.getMaterialCode()).build());

        ModelBomViewDto modelBomViewDto = modelBomViewDtoList.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ModelBomViewDto::getMaterialCode))), ArrayList::new)).get(0);

        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().materialCode(modelBomViewDto.getMaterialCode()).materialName(modelBomViewDto.getMaterialName())
                .userMarkerSum(userMarkerSum).width(modelBomViewDto.getWidth()).color(modelBomViewDto.getItemColour()).build();
        modelBomErGetVo.setSeparationPaper(instructForm.getSeparationPaper());

        //bom的使用部位拼接
        String fabricSpecs = modelBomViewDtoList.stream().map(ModelBomViewDto::getUsedPart).collect(Collectors.joining("/"));
        modelBomErGetVo.setFabricSpecs(fabricSpecs);

        if (StrUtil.isNotBlank(modelBomViewDto.getMaterialId()) || StrUtil.isNotBlank(modelBomViewDto.getMaterialCode())){
            DataMaterialQueryDto materialQueryDto = DataMaterialQueryDto.builder().code(modelBomViewDto.getMaterialCode()).id(modelBomViewDto.getMaterialId()).build();

            List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialClient.queryList(materialQueryDto);
            if (CollectionUtil.isNotEmpty(dataMaterialViewDtoList)) {
//            DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtoList.stream().findFirst().get();
                DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtoList.stream().findFirst().orElse(null);
                if (dataMaterialViewDto!= null  && CommonStringUtils.isNotEmpty(dataMaterialViewDto.getWeight())) {
                    modelBomErGetVo.setGramWeight(new BigDecimal(dataMaterialViewDto.getWeight()));
                }
            }
        }
        return modelBomErGetVo;
    }

    /**
     * 删除裁剪拉布记录
     * @param deleteInfoVo
     * @return
     */
    @Override
    public boolean deleteSpreaderDetail(DeleteInfoVo deleteInfoVo) {


        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(deleteInfoVo.getCropInstructFormAllocationId());
        //查询指令单下面全部数据
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder()
                .cropInstructFormAllId(formAllocation.getCropInstructFormAllId())
                .productCropPlanId(formAllocation.getProductCropPlanId())
                .articleNo(formAllocation.getArticleNo())
                .build());
//        List<InstructFormAllocation> formAllocations = List.of(formAllocation);
        //校验菲票是否先删除了
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNumber(deleteInfoVo.getBedNum()).build());

        if (CollUtil.isNotEmpty(instructFormPrints)) {
            throw new ServiceException("当前床次:" + deleteInfoVo.getBedNum() + ",菲票未先删除,请先删除菲票!");
        }


        //删除拉布明细
        QueryWrapper<InstructSpreaderDetail> queryWrapper =  new QueryWrapper();
        queryWrapper.in("instruct_form_id", formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
        queryWrapper.eq("bed_num", deleteInfoVo.getBedNum());
        boolean modifyFlag = instructSpreaderDetailBiz.remove(queryWrapper);
        if (!modifyFlag) {
            throw new ServiceException("删除拉布记录失败");
        }


        QueryWrapper<InstructSpreaderDetailCloth> queryWrapperCloth =  new QueryWrapper();
        queryWrapperCloth.in("instruct_form_id", formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
        queryWrapperCloth.eq("bed_num", deleteInfoVo.getBedNum());
        boolean modifyClothFlag = instructSpreaderDetailClothBiz.remove(queryWrapperCloth);
        if (!modifyClothFlag) {
            throw new ServiceException("删除拉布记录卷包失败");
        }

        //更新裁剪任务的 拉布状态
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        formAllocations.forEach(instructFormAllocation -> {
            //更新裁剪任务
            List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationId(instructFormAllocation.getId()).instructFormId(instructFormAllocation.getInstructFormId()).build());
            if (CollUtil.isNotEmpty(spreaderDetails)) {
                instructFormAllocation.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue());
            } else {
                instructFormAllocation.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
            }
            boolean upFlag = instructFormAllocationBiz.updateById(instructFormAllocation);
            if (!upFlag){
                atomicBoolean.set(false);
            }
        });

        //更新裁剪指令单拉布状态
        InstructFromAll instructFromAll = InstructFromAll.builder().build();
        instructFromAll.setId(formAllocation.getCropInstructFormAllId());

        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());
        List<InstructFormAllocation> filterinstructFormAllocationList = instructFormAllocationList.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())).toList();
        if (CollUtil.isNotEmpty(instructFormAllocationList) && instructFormAllocationList.size() == filterinstructFormAllocationList.size()) {
            //指令单下面全部是已拉布，则是已拉布
            instructFromAll.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
        } else {
            //本身进入删除这一步，当前裁剪任务一定不会是已拉布，所以只需要判断  待拉布和部分拉布了
            instructFromAll.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue());
        }
        boolean updateAllFlag = instructFromAllBiz.updateById(instructFromAll);
        if (!updateAllFlag){
            atomicBoolean.set(false);
        }

        formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList().forEach(instructFormId -> {

            //待分配不做更新
            CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructFormId);
            if (cropInstructForm.getSpreaderStatus().equals(SpreaderStatus.WAITALLOCATION.getValue())) {
                return;
            }
            //更新裁剪任务单
            CropInstructForm instructForm = CropInstructForm.builder().build();
            instructForm.setId(instructFormId);

            List<InstructFormAllocation> formAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().instructFormId(instructFormId).build());
            List<InstructFormAllocation> filterFormAllocationList = instructFormAllocationList.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())).toList();

            if (CollUtil.isNotEmpty(formAllocationList) && formAllocationList.size() == filterFormAllocationList.size()) {
                //指令单下面全部是已拉布，则是已拉布
                instructForm.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue());
            } else {
                //本身进入删除这一步，当前裁剪任务一定不会是已拉布，所以只需要判断  待拉布和部分拉布了
                instructForm.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue());
            }
            boolean updateAllFlag2 = cropInstructFormBiz.updateById(instructForm);
            if (!updateAllFlag2){
                atomicBoolean.set(false);
            }
        });


        //裁剪指令床次表删除
        List<BedDetail> bedDetails = bedDetailBiz.queryList(BedDetailQueryDto.builder().cropInstructFormAllocationIdList(instructFormAllocationList.stream().map(InstructFormAllocation::getId).toList()).bedNum(deleteInfoVo.getBedNum()).build());
        if (CollUtil.isNotEmpty(bedDetails)){
            bedDetailBiz.removeBatchByIds(bedDetails);
        }

        return atomicBoolean.get();
    }

    /**
     * 查询最新分配裁剪单
     * @param param
     * @return
     */
    @Override
    public JSONObject queryLastAllocationForm(String param) {

        //解析查询参数 (拉布机)
        JSONObject paramJSON = JSON.parseObject(param);

        boolean spreaderCodeHas = paramJSON.containsKey("spreaderId");
        if (!spreaderCodeHas){
            throw new ServiceException("拉布机必填");
        }


        JSONObject returnJSON = new JSONObject();

        //查询裁剪分配（最新的待拉布数据）
        InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto.builder().spreaderId(paramJSON.getString("spreaderId")).spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue()).build();
        allocationQueryDto.setSortColumn("-createTime");
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryByModel(allocationQueryDto);
        if (ObjectUtil.isEmpty(formAllocation)){
            return returnJSON;
        }


        //查询裁剪任务
        CropInstructForm instructForm = cropInstructFormBiz.queryById(formAllocation.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)){
            return returnJSON;
        }


        //返回提示
        String returnStr = instructForm.getModelCode()+"款,"+instructForm.getPartCode()+"布种,"+instructForm.getFlowingId()+"任务id,"+formAllocation.getCreateTime()+"已分配,计划完成时间:"+formAllocation.getSpreaderEndTime()+",请及时拉布";
        String id = formAllocation.getId();
        returnJSON.put("id",id);
        returnJSON.put("memo",returnStr);

        return returnJSON;
    }

    /**
     * 明细中增加按钮:快速填充拉布记录（目的:菲票生成后发现拉布记录填写错误或错误删除拉布记录，拉布员回到平板上快速填充上一次填写记录/快速填充后修改，提高现场作业效率）
     * 平板拉布-快速填充卷包拉布记录
     * @param param
     * @return
     */
    @Override
    public List<InstructSpreaderDetailClothGetVo> fastFillDetailCloth(String param) {

        //解析查询参数 (拉布机)
        JSONObject paramJSON = JSON.parseObject(param);

        boolean instructFormIdHas = paramJSON.containsKey("instructFormId");
        if (!instructFormIdHas){
            throw new ServiceException("裁剪任务id必填");
        }

        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().instructFormId(paramJSON.getString("instructFormId")).build());
        if (CollUtil.isEmpty(spreaderDetailCloths)){
            return new ArrayList<>();
        }

        Map.Entry<Integer, List<InstructSpreaderDetailCloth>> listEntry = spreaderDetailCloths.stream().map(m -> m.setBedNum(m.getBedNum() == null ? 0 : m.getBedNum()))
                .collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getBedNum))
                .entrySet()
                .stream().max(Comparator.comparingInt(Map.Entry::getKey)).orElse(null);
        if (listEntry == null || listEntry.getKey() == 0){
            return new ArrayList<>();
        }

        //返回给前端
        List<InstructSpreaderDetailCloth> instructSpreaderDetailCloths = listEntry.getValue().stream().sorted(Comparator.comparing(InstructSpreaderDetailCloth::getId)).toList();
        List<InstructSpreaderDetailClothGetVo> spreaderDetailClothGetVos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2VoList(instructSpreaderDetailCloths);

        spreaderDetailClothGetVos.forEach(f -> f.setId(null));

        return spreaderDetailClothGetVos;
    }

    /**
     * 分配层数退回
     * @param param
     * @return
     */
    @Override
    public String returnAllocatedStorey(String param) {

        //展示待定为一个任务
        JSONObject paramJSON = JSON.parseObject(param);

        boolean idHas = paramJSON.containsKey("id");
        if (!idHas){
            throw new ServiceException("裁剪任务分配id必填");
        }

        //查询裁剪任务分配
        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(paramJSON.getString("id"));
        if (ObjectUtil.isEmpty(instructFormAllocation)){
            throw new ServiceException("裁剪任务分配查询为空");
        }
        //查询拉布明细(修改剩余数量)
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationId(instructFormAllocation.getId()).build());
        //实际拉布层数
        int spreaderStoreySum = instructSpreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
        //更新任务分配状态,任务分配层数
        instructFormAllocation.setAllocatedStorey(spreaderStoreySum);
        instructFormAllocation.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
        boolean updateAllocation = instructFormAllocationBiz.updateById(instructFormAllocation);

        CropInstructForm instructForm = cropInstructFormBiz.queryById(instructFormAllocation.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)){
            throw new ServiceException("裁剪任务查询为空");
        }
        //裁剪任务-更改为待分配，供可分配
        instructForm.setSpreaderStatus(SpreaderStatus.WAITALLOCATION.getValue());

        boolean updateForm = cropInstructFormBiz.updateById(instructForm);
        if (!updateAllocation || !updateForm){
            throw new ServiceException("回退失败");
        }


        return "任务id"+instructForm.getFlowingId()+"回退成功";
    }


    @Override
    public boolean batchAdd(List<InstructSpreaderDetailAddDto> instructSpreaderDetailAddDtoList) {
        //校验
        if (CollectionUtil.isEmpty(instructSpreaderDetailAddDtoList) || instructSpreaderDetailAddDtoList.size() == 0) {
            throw new ServiceException("提交数据不能为空");
        }
        //校验实际拉布层数是否为空
        List<InstructSpreaderDetailAddDto> detailAddDtos = instructSpreaderDetailAddDtoList.stream().filter(f -> f.getSpreaderStorey() == null || f.getSpreaderStorey() <= 0).toList();
        if (CollUtil.isNotEmpty(detailAddDtos)) {
            throw new ServiceException("实际拉布层数输入小于或等于0");
        }

        //拉布接口这个任务单id应该是一样的，取第一个就行
        List<String> instructFormIdList = instructSpreaderDetailAddDtoList.stream().map(InstructSpreaderDetailAddDto::getInstructFormId).toList();
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        Map<String, String> instructFormIdToTimesIdMap = instructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getCropPlanTimesId));

        //直接拿第一个就行，反正只需要任务单id
        InstructSpreaderDetailAddDto instructSpreaderDetailAddDto = instructSpreaderDetailAddDtoList.get(0);

        InstructSpreaderDetailQueryDto spreaderDetailQueryDto = InstructSpreaderDetailQueryDto
                .builder()
                .eqInstructFormId(instructSpreaderDetailAddDto.getInstructFormId())
                .build();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(spreaderDetailQueryDto);

        //床次默认为1就行了=
        int count = instructSpreaderDetails.stream().mapToInt(InstructSpreaderDetail::getBedNum).max().orElse(0) + 1;

        Integer finalCount = count;
        instructSpreaderDetailAddDtoList.forEach(instructSpreaderDetailAddDto1 -> {

            //计算校验实际拉布层数和历史拉布层数
            //查询历史保存记录
            List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().instructFormId(instructSpreaderDetailAddDto1.getInstructFormId()).build());
            if (CollUtil.isNotEmpty(spreaderDetails)) {
                //已保存记录的实际拉布层数
                int spreaderStorey = spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
                //计划拉布层数
                Integer plannedStorey = instructSpreaderDetailAddDto1.getPlannedStorey();
                //新保存实际拉布层数
                Integer spreaderStoreyNew = instructSpreaderDetailAddDto1.getSpreaderStorey();
                if (spreaderStorey == plannedStorey) {
                    throw new ServiceException("已保存记录的实际拉布层数等于计划拉布层数,不可再进行保存操作,计划拉布层数:" + plannedStorey + ",已保存记录实际拉布层数:" + spreaderStorey);
                } else if ((spreaderStorey + spreaderStoreyNew) > plannedStorey) {
                    throw new ServiceException("已保存记录的实际拉布层数+新实际拉布层数:" + (spreaderStorey + spreaderStoreyNew) + ",大于计划拉布层数:" + plannedStorey);
                }
            } else if (instructSpreaderDetailAddDto1.getPlannedStorey() < instructSpreaderDetailAddDto1.getSpreaderStorey()) {
                throw new ServiceException("计划拉布层数小于实际拉布层数,计划拉布层数:" + instructSpreaderDetailAddDto1.getPlannedStorey() + ",实际拉布层数:" + instructSpreaderDetailAddDto1.getSpreaderStorey());
            }


            instructSpreaderDetailAddDto1.setBedNum(finalCount);
            String cropPlanTimesId = instructFormIdToTimesIdMap.get(instructSpreaderDetailAddDto1.getInstructFormId());
            instructSpreaderDetailAddDto1.setCropPlanTimesId(cropPlanTimesId);
        });

        Boolean save = instructSpreaderDetailBiz.batchAdd(instructSpreaderDetailAddDtoList);
        if (!save) {
            throw new ServiceException("保存拉布数据失败");
        }
        //新增裁剪记录
        CropInstructForm instructForm = cropInstructFormBiz.queryById(instructSpreaderDetailAddDto.getInstructFormId());
        //从裁剪任务单 查关联裁剪指令单
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(instructForm.getCropInstructFormAllId());


        bedDetailBiz.add(BedDetailAddDto.builder()
                .instructFormId(instructForm.getId())
                .modelId(instructForm.getModelId())
                .modelCode(instructForm.getModelCode())
                .cropCode(instructForm.getCropCode())
                .articleNo(instructForm.getArticleNo())
                .partCode(instructForm.getPartCode())
                .cropTimes(instructFromAll.getCropTimes())
                .bedNum(count)
                .cropPlanTimesId(instructForm.getCropPlanTimesId())
                .workshopId(instructForm.getWorkshopId())
                .cropFlag(Boolean.FALSE).build());
        return true;
    }

    @Override
    public boolean updateTime(String id) {

        //这里做兼容，如果是裁剪任务分配的，直接更新裁剪任务分配，如果是裁剪任务则更新裁剪任务
        //跟老接口数据做兼容
        //这里做兼容,从裁剪任务分配列表进来的数据直接查询任务分配，查询不到才查任务
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(id);
        if (ObjectUtil.isNotEmpty(formAllocation)){
            formAllocation.setSpreaderRealityStartTime(LocalDateTime.now());
            return instructFormAllocationBiz.updateById(formAllocation);
        }

        LambdaUpdateWrapper<CropInstructForm> wrapper = new LambdaUpdateWrapper();
        wrapper.eq(CropInstructForm::getId, id);
        wrapper.set(CropInstructForm::getSpreaderRealityStartTime, LocalDateTime.now());
        return cropInstructFormBiz.update(wrapper);
    }


    @Override
    public List<Integer> queryTaskTimes(String instructFormOrAllocationId) {


        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(instructFormOrAllocationId);
        if (ObjectUtil.isEmpty(instructFormAllocation)){
            throw new ServiceException("当前主键查询不到裁剪任务分配");
        }
        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().build();
        if (StrUtil.isNotBlank(instructFormAllocation.getMergeHostAllocationId())){
            detailQueryDto.setCropInstructFormAllocationId(instructFormAllocation.getMergeHostAllocationId());
        }else {
            detailQueryDto.setCropInstructFormAllocationId(instructFormOrAllocationId);
        }
        detailQueryDto.setCropPlanTimesId(instructFormAllocation.getCropPlanTimesId());

        //从裁剪任务单 查关联裁剪指令单
        List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
        //返回床次
        return instructSpreaderDetailList.stream().map(InstructSpreaderDetail::getBedNum).distinct().sorted().toList();
    }

    /**
     * 修改裁剪标志
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyCropFlag(InstructSpreaderDetailModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            return Boolean.TRUE;
        }

        return instructSpreaderDetailBiz.update(new LambdaUpdateWrapper<InstructSpreaderDetail>()
                .set(InstructSpreaderDetail::getCropFlag, Boolean.TRUE)
                .in(InstructSpreaderDetail::getId, modifyDto.getIdList()));

    }



    /**
     * 保存拉布详情,根据裁剪任务分配来进行，一个工作指令单对应的是多个裁剪任务分配数据
     * @param spreaderDetailAddDtos 保存拉布明细列表
     * @return
     */
    @Override
    public JSONArray saveAndCompleteByAllocationFromAll(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos){

        InstructFormAllocation formAllocation = getInstructFormAllocation(spreaderDetailAddDtos);
        //工作指令单(主要为了防止前端没把对应的裁剪指令单传过来导致数据异常)
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(formAllocation.getCropInstructFormAllId());


        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>(1);
        modelIdPartCodeGroup.put(instructFromAll.getModelId(), spreaderDetailAddDtos.stream().map(InstructSpreaderDetailAddDto::getPartCode).distinct().toList());
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(instructFromAll.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        //查询裁剪任务
        List<CropInstructForm> instructFormList = getCropInstructFormList(spreaderDetailAddDtos.stream().map(InstructSpreaderDetailAddDto::getInstructFormId));
        //校验是否被拉过布了
        boolean anyMatch = instructFormList.stream().anyMatch(instructForm -> instructForm.getStopUseStatus() != null && instructForm.getStopUseStatus());
        if (anyMatch){
            throw new ServiceException("裁剪任务已被暂停使用,不可进行拉布操作!");
        }
        Map<String, CropInstructForm> instructFormMap = instructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));


        List<String> instructFormAllocationIdList = spreaderDetailAddDtos.stream().map(InstructSpreaderDetailAddDto::getCropInstructFormAllocationId).distinct().toList();
        //查询裁剪任务分配
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(instructFormAllocationIdList).build());
        Map<String, InstructFormAllocation> instructFormAllocatioMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormList)){
            instructFormAllocatioMap = formAllocations.stream().collect(Collectors.toMap(InstructFormAllocation::getId, Function.identity()));
        }
        //查询裁剪拉布记录
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(instructFormAllocationIdList).build());
        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormList)){
            instructSpreaderDetailGroup = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
        }

        //查询拉布机对应的操作人员
        String operatePersonIdJoin = getOperatePersonIdJoin();

        // 获取当前裁剪任务分配的拉布机对应的菲票专员
        Map<String, List<DataDeviceViewDto>> dataDeviceViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(formAllocations)){
            List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(formAllocations.stream().map(InstructFormAllocation::getSpreaderId).distinct().toList()).build());
            if (CollUtil.isNotEmpty(dataDeviceViewDtos)){
                dataDeviceViewDtoMap = dataDeviceViewDtos.stream().filter(d -> StrUtil.isNotBlank(d.getTicketPerson())).collect(Collectors.groupingBy(DataDeviceViewDto::getDeviceCode));
            }
        }

        //返回数据
        JSONArray returnJSONArray = new JSONArray();
        //遍历保存拉布明细
        for (InstructSpreaderDetailAddDto spreaderDetailAddDto : spreaderDetailAddDtos) {

            //保存拉布明细-操作人员信息
            spreaderDetailAddDto.setOperatePersonIdJoin(operatePersonIdJoin);

            //保存拉布明细-物料名称信息反查询
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                HashMap<String, String> hashMap = colorMapHashMap.get(instructFromAll.getModelId() + "-" + spreaderDetailAddDto.getPartCode() + "-" + spreaderDetailAddDto.getArticleNo());
                if (hashMap != null){
                    String materialName = hashMap.get("materialName");
                    String materialCode = hashMap.get("materialCode");
                    spreaderDetailAddDto.setMaterialName(materialName != null? materialName : spreaderDetailAddDto.getMaterialName());
                    spreaderDetailAddDto.setMaterialCode(materialCode != null? materialCode : spreaderDetailAddDto.getMaterialCode());
                }
            }

            //查询下任务分配相关数据
            //裁剪任务分配
            InstructFormAllocation instructFormAllocation = instructFormAllocatioMap.get(spreaderDetailAddDto.getCropInstructFormAllocationId());
            //裁剪任务
            CropInstructForm instructFormCreatePrint =instructFormMap.get(spreaderDetailAddDto.getInstructFormId());
            //查询历史拉布保存记录
            List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailGroup.get(spreaderDetailAddDto.getCropInstructFormAllocationId());

            if (instructFormAllocation != null){
                if (dataDeviceViewDtoMap.containsKey(instructFormAllocation.getSpreaderId())){
                    spreaderDetailAddDto.setTicketPerson(dataDeviceViewDtoMap.get(instructFormAllocation.getSpreaderId()).get(0).getTicketPerson());
                    spreaderDetailAddDto.setOtherPersonList(dataDeviceViewDtoMap.get(instructFormAllocation.getSpreaderId()).get(0).getOtherPersonList());
                }
                spreaderDetailAddDto.setSpreaderName(instructFormAllocation.getSpreaderName());
                spreaderDetailAddDto.setSpreaderId(instructFormAllocation.getSpreaderId());
                spreaderDetailAddDto.setSeparationPaper(instructFormAllocation.getSeparationPaper());
            }

            //校验拉布数据 并且校验当前拉布状态
            Integer spreaderStatus = checkAndGetSpreaderStatusByAllocation(spreaderDetailAddDto, spreaderDetails,instructFormCreatePrint, instructFormAllocation);
            //处理拉布状态 和 新增裁剪指令记录 ()
            saveSpreaderDetailAndSaveBedDetailByAllocation(spreaderDetailAddDto, instructFormCreatePrint, instructFromAll,spreaderDetails,instructFormAllocation);
            //处理裁剪任务 和裁剪指令单 的状态
            handleFromAndFromAllStatusByAllocation(spreaderStatus, instructFromAll,instructFormCreatePrint,instructFormAllocation);

            //A布种菲票现在默认自己生成，不自动生成了
/*            //处理菲票
            if ("A".equals(spreaderDetailAddDto.getPartCode())){
                handlePhilippineTickeByAllocation(instructFormCreatePrint, spreaderDetailAddDto,instructFormAllocation);
            }*/


            //校验获取是否有剩余层数没拉完回退（仅部分拉布校验即可）
            handleRemainingStorey(instructFormAllocation, spreaderStatus, spreaderDetails, spreaderDetailAddDto, instructFormCreatePrint, returnJSONArray);


        }

        // 分组 发送消息通知
        spendEmailAndDingDing(spreaderDetailAddDtos);

        // 更新分配表的菲票打印状态
        updateTickePrintePrintStatus(formAllocation);

        //查询更新后的状态
//        InstructFromAll fromAll = instructFromAllBiz.queryById(instructFromAll.getId());

//        //返回提示
//        String resultStr = "计划层数部分完成成功";
//        if (fromAll.equals(SpreaderStatus.ONSPREADER.getValue())) {
//            resultStr = "计划层数全部完成成功";
//        }

        return returnJSONArray;
    }

    private List<CropInstructForm> getCropInstructFormList(Stream<String> spreaderDetailAddDtos) {
        List<String> instructFormIdList = spreaderDetailAddDtos.distinct().toList();
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructFormList)) {
            throw new ServiceException("裁剪任务已被删除回退,请退出刷新!");
        }
        return instructFormList;
    }

    private InstructFormAllocation getInstructFormAllocation(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos) {
        //校验传入的参数是否整
        if (CollUtil.isEmpty(spreaderDetailAddDtos) || StrUtil.isBlank(spreaderDetailAddDtos.get(0).getCropInstructFormAllocationId())){
            throw new ServiceException("保存拉布详情数据未传,或者任务分配主键未传");
        }
        //裁剪任务分配id
        String cropInstructFormAllocationId = spreaderDetailAddDtos.get(0).getCropInstructFormAllocationId();
        //任务分配
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(cropInstructFormAllocationId);
        if (ObjectUtil.isEmpty(formAllocation)){
            throw new ServiceException("任务分配已被删除回退,请退出刷新!");
        }
        return formAllocation;
    }


    /**
     * 新-拉布记录--保存/完成
     * @param postVo
     * @return
     */
    @Override
    public JSONArray saveAndCompleteByAllocationFromAllNew(@Valid InstructSpreaderDetailFormAllPostVo postVo){

        List<JSONObject> filterDataSource = checkData(postVo);
        String instructFormAllId = getInstructFormAllId(postVo);

        //查询裁剪指令单下所有分配任务
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto
                .builder()
                .cropInstructFormAllId(instructFormAllId)
                .build());

        //解析保存的数据
        List<InstructSpreaderDetailClothAddDto> detailCloths = getParseInstructSpreaderDetailClothAddDtos(filterDataSource, instructFormAllocations);

        //工作指令单(主要为了防止前端没把对应的裁剪指令单传过来导致数据异常)
        InstructFromAll instructFromAll = instructFromAllBiz.queryById(instructFormAllId);
        //查询拉布机对应的操作人员
        String operatePersonIdJoin = getOperatePersonIdJoin();
        // 获取当前裁剪任务分配的拉布机对应的菲票专员
        Map<String, List<DataDeviceViewDto>> dataDeviceViewDtoMap = getDataDeviceViewDtoMap(instructFormAllocations);

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>(1);
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(instructFromAll.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());

        //查询关联任务
        List<CropInstructForm> instructFormList = getCropInstructFormList(instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId));

        //校验是否被暂停、拉过布了
        boolean anyMatch = instructFormList.stream().anyMatch(instructForm -> instructForm.getStopUseStatus() != null && instructForm.getStopUseStatus());
        if (anyMatch){
            throw new ServiceException("裁剪任务已被暂停使用,不可进行拉布操作!");
        }
        Map<String, CropInstructForm> instructFormMap = instructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));

        //查询裁剪拉布记录
        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailGroup = getDetailGroup(instructFormAllocations, instructFormList);

        //查询裁剪计划床次
        List<ProductCropPlanTimesViewDto> planTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().cropPlanId(instructFromAll.getProductCropPlanId()).build());
        Map<String, ProductCropPlanTimesViewDto> timesByIdMap = planTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));


        String instructSpreaderDetailParentId = IdUtil.getSnowflakeNextIdStr();
        List<InstructSpreaderDetailAddDto> detailAddDtos = new ArrayList<>();
        //处理新增数据
        Map<String, List<InstructSpreaderDetailClothAddDto>> detailClothGroup = detailCloths.stream().collect(Collectors.groupingBy(InstructSpreaderDetailClothAddDto::getCropInstructFormAllocationId));
        //返回数据
        JSONArray returnJSONArray = new JSONArray();
        instructFormAllocations.forEach(allocation -> {
            //查询分配数据
            List<InstructSpreaderDetailClothAddDto> instructSpreaderDetailCloths = detailClothGroup.get(allocation.getId());
            if (instructSpreaderDetailCloths == null){
                return;
            }

            //这里不做校验
            CropInstructForm cropInstructForm = instructFormMap.get(allocation.getInstructFormId());

            InstructSpreaderDetailAddDto spreaderDetailAddDto = InstructSpreaderDetailAddDto.builder().build();
            spreaderDetailAddDto.setInstructSpreaderDetailParentId(instructSpreaderDetailParentId);
            //处理拉布具体的数据
            spreaderDetailAddDto.setCropInstructFormAllocationId(allocation.getId());

            spreaderDetailAddDto.setInstructFormId(cropInstructForm.getId());
            spreaderDetailAddDto.setModelId(cropInstructForm.getModelId());
            spreaderDetailAddDto.setModelCode(cropInstructForm.getModelCode());
            spreaderDetailAddDto.setCropCode(cropInstructForm.getCropCode());
            spreaderDetailAddDto.setArticleNo(cropInstructForm.getArticleNo());
            spreaderDetailAddDto.setColor(cropInstructForm.getColourDetails());
            spreaderDetailAddDto.setCropTimes(instructFromAll.getCropTimes());
            spreaderDetailAddDto.setPartCode(cropInstructForm.getPartCode());
            spreaderDetailAddDto.setCropPlanTimesId(cropInstructForm.getCropPlanTimesId());
            spreaderDetailAddDto.setFlowingId(cropInstructForm.getFlowingId());
//            //实际层数 ---> 拉布层数
//            spreaderDetailAddDto.setSpreaderStorey(null);

            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = timesByIdMap.get(cropInstructForm.getCropPlanTimesId());
            if (productCropPlanTimesViewDto != null){
                spreaderDetailAddDto.setInstructFormBedNum(productCropPlanTimesViewDto.getMarkerBedNum());
                spreaderDetailAddDto.setMarkerProp(productCropPlanTimesViewDto.getMarkerProp());
                spreaderDetailAddDto.setPlannedStorey(productCropPlanTimesViewDto.getCurrentStorey());
                spreaderDetailAddDto.setPlannedUsedMarker(productCropPlanTimesViewDto.getYardSum());
            }

            //计划件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            spreaderDetailAddDto.setPlannedQuantity(allocation.getPlannedStorey());

            //裁剪尺码已经配比
            String measureAndMarker = productCropPlanTimesViewDto.getTimesDetailList().stream().map(f -> f.getMeasures() + "-" + f.getSizeMarker()).collect(Collectors.joining("/"));
            spreaderDetailAddDto.setMeasures(measureAndMarker);
            //尺码配比 尺码-尺码/尺码-尺码
            spreaderDetailAddDto.setAllocationStorey(allocation.getAllocatedStorey());
            //分配件数   本次层数 * 拼图张数 * 唛架配比 = 计划件数
            int allocationQuantity = productCropPlanTimesViewDto
                    .getTimesDetailList().stream().mapToInt(f -> allocation.getAllocatedStorey() * f.getImageNum() * f.getSizeMarker()).sum();
            spreaderDetailAddDto.setAllocationQuantity(allocationQuantity);
            spreaderDetailAddDto.setSeparationPaper(allocation.getSeparationPaper());
            //保存拉布明细-操作人员信息
            spreaderDetailAddDto.setOperatePersonIdJoin(operatePersonIdJoin);
            //保存拉布明细-物料名称信息反查询
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                HashMap<String, String> hashMap = colorMapHashMap.get(allocation.getModelId() + "-" + cropInstructForm.getPartCode() + "-" + cropInstructForm.getArticleNo());
                if (hashMap != null){
                    String materialName = hashMap.get("materialName");
                    String materialCode = hashMap.get("materialCode");
                    spreaderDetailAddDto.setMaterialName(materialName != null? materialName : spreaderDetailAddDto.getMaterialName());
                    spreaderDetailAddDto.setMaterialCode(materialCode != null? materialCode : spreaderDetailAddDto.getMaterialCode());
                }
            }
            //菲票专员
            if (dataDeviceViewDtoMap.containsKey(allocation.getSpreaderId())){
                spreaderDetailAddDto.setTicketPerson(dataDeviceViewDtoMap.get(allocation.getSpreaderId()).get(0).getTicketPerson());
                spreaderDetailAddDto.setOtherPersonList(dataDeviceViewDtoMap.get(allocation.getSpreaderId()).get(0).getOtherPersonList());
            }
            spreaderDetailAddDto.setSpreaderName(allocation.getSpreaderName());
            spreaderDetailAddDto.setSpreaderId(allocation.getSpreaderId());
            spreaderDetailAddDto.setSeparationPaper(allocation.getSeparationPaper());
            //实际拉布层数
            spreaderDetailAddDto.setSpreaderStorey(instructSpreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailClothAddDto::getClothSpreaderStorey).sum());
            //布头数量
            spreaderDetailAddDto.setClothHeadNum(instructSpreaderDetailCloths.stream().map(InstructSpreaderDetailClothAddDto::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO,BigDecimal::add));
            //菲票备注(特殊处理了)
            spreaderDetailAddDto.setPrintMemo(detailCloths.get(0).getPrintMemo());
            //拉布明细设置
            AtomicInteger rollsNumber = new AtomicInteger(1);
            //实际用码量
            AtomicReference<BigDecimal> usedMarker = new AtomicReference<BigDecimal>(BigDecimal.ZERO);

            // 唛架长度
            BigDecimal markerLength = productCropPlanTimesViewDto.getTimesDetailList().get(0).getMarkerLength();
            //处理卷包具体的数据
            instructSpreaderDetailCloths.forEach(cloth -> {
                cloth.setInstructSpreaderDetailParentId(instructSpreaderDetailParentId);
                cloth.setYardLength(markerLength);
                cloth.setBedNum(spreaderDetailAddDto.getBedNum());
                cloth.setCropPlanTimesId(spreaderDetailAddDto.getCropPlanTimesId());
                cloth.setRollsNumber(rollsNumber.getAndIncrement());

                //唛架长*层数 = 卷布实际用码量
                cloth.setClothUsedMarker(BigDecimal.valueOf(cloth.getClothSpreaderStorey()).multiply(cloth.getYardLength()));
                usedMarker.set(usedMarker.get().add(cloth.getClothUsedMarker()));
            });
            //实际用码量
            spreaderDetailAddDto.setUsedMarker(usedMarker.get());
            spreaderDetailAddDto.setSpreaderDetailClothList(instructSpreaderDetailCloths);
            //查询历史拉布保存记录
            List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailGroup.get(allocation.getId());
            //校验拉布数据 并且校验当前拉布状态
            Integer spreaderStatus = checkAndGetSpreaderStatusByAllocation(spreaderDetailAddDto, spreaderDetails,cropInstructForm, allocation);
            //处理拉布状态 和 新增裁剪指令记录 ()
            saveSpreaderDetailAndSaveBedDetailByAllocation(spreaderDetailAddDto, cropInstructForm, instructFromAll,spreaderDetails,allocation);
            //处理裁剪任务 和裁剪指令单 的状态
            handleFromAndFromAllStatusByAllocation(spreaderStatus, instructFromAll,cropInstructForm,allocation);
            detailAddDtos.add(spreaderDetailAddDto);

            //拉布完剩余层数通知
            handleRemainingStorey(allocation, spreaderStatus, spreaderDetails, spreaderDetailAddDto, cropInstructForm, returnJSONArray);

        });


        //修改拉布备注
        JSONObject totalInformation = postVo.getTotalInformation();
        Integer spreaderMemoStatus = totalInformation.getInteger("spreaderMemoStatus");
        instructFromAll.setSpreaderMemoStatus(spreaderMemoStatus);
        if (spreaderMemoStatus == null){
            instructFromAll.setSpreaderMemoStatus(0);
        }
        instructFromAllBiz.updateById(instructFromAll);


        // 分组 发送消息通知
        spendEmailAndDingDing(detailAddDtos);
        // 更新分配表的菲票打印状态
        updateTickePrintePrintStatus(instructFormAllocations.get(0));

        return returnJSONArray;
    }

    private Map<String, List<InstructSpreaderDetail>> getDetailGroup(List<InstructFormAllocation> instructFormAllocations, List<CropInstructForm> instructFormList) {
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz
                .queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).toList()).build());
        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailGroup;
        if (CollUtil.isNotEmpty(instructFormList)){
            instructSpreaderDetailGroup = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
        }else {
            instructSpreaderDetailGroup = new HashMap<>();
        }
        return instructSpreaderDetailGroup;
    }

    private String getInstructFormAllId(InstructSpreaderDetailFormAllPostVo postVo) {
        String instructFormAllId = postVo.getInstructFormAllNode().getString("instructFormAllId");

        if (CollUtil.isNotEmpty(postVo.getDetailList()) && StrUtil.isNotBlank(postVo.getDetailList().get(0).getCropInstructFormAllocationId())){
            InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(postVo.getDetailList().get(0).getCropInstructFormAllocationId());
            instructFormAllId = formAllocation.getCropInstructFormAllId();
        }
        return instructFormAllId;
    }

    private static List<JSONObject> checkData(InstructSpreaderDetailFormAllPostVo postVo) {
        if (CollUtil.isEmpty(postVo.getDataSourceList())){
            throw new ServiceException("保存拉布详情数据未传");
        }
        if (!postVo.getInstructFormAllNode().containsKey("instructFormAllId")){
            throw new ServiceException("裁剪指令单未传");
        }
        //过滤掉没有 instructSpreaderDetailParentId
        List<JSONObject> filterDataSource = postVo.getDataSourceList().stream().filter(f -> StrUtil.isBlank(f.getString("instructSpreaderDetailParentId"))).toList();
        if (CollUtil.isEmpty(filterDataSource)){
            throw new ServiceException("没有需要新增的数据");
        }
        return filterDataSource;
    }


    private static void handleRemainingStorey(InstructFormAllocation allocation, Integer spreaderStatus, List<InstructSpreaderDetail> spreaderDetails, InstructSpreaderDetailAddDto spreaderDetailAddDto, CropInstructForm cropInstructForm, JSONArray returnJSONArray) {
        //校验获取是否有剩余层数没拉完回退（仅部分拉布校验即可）
        if (spreaderStatus.equals(SpreaderStatus.PARTSPREADER.getValue())){

            int spreaderStoreySum = 0;
            if (CollUtil.isNotEmpty(spreaderDetails)){
                //历史层数
                spreaderStoreySum = spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
            }
            //当前分配,部分层数计算汇总
            spreaderStoreySum = spreaderStoreySum + spreaderDetailAddDto.getSpreaderStorey();


            String memo = allocation.getModelCode()
                    +"款"+ spreaderDetailAddDto.getPartCode() 
                    + "布种任务ID"+ cropInstructForm.getFlowingId()
                    +"分配层数"
                    + allocation.getAllocatedStorey()
                    +"层,实际拉布层数"
                    +spreaderStoreySum
                    +"层，剩余层数"
                    +(allocation.getAllocatedStorey()-spreaderStoreySum)
                    +"层，是否退回裁剪任务重新分配";

            JSONObject jsonObject = new JSONObject();

            jsonObject.put("id", allocation.getId());
            jsonObject.put("memo",memo);
            returnJSONArray.add(jsonObject);
        }
    }

    private Map<String, List<DataDeviceViewDto>> getDataDeviceViewDtoMap(List<InstructFormAllocation> instructFormAllocations) {
        Map<String, List<DataDeviceViewDto>> dataDeviceViewDtoMap;
        List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(instructFormAllocations.stream().map(InstructFormAllocation::getSpreaderId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(dataDeviceViewDtos)){
            dataDeviceViewDtoMap = dataDeviceViewDtos.stream().filter(d -> StrUtil.isNotBlank(d.getTicketPerson())).collect(Collectors.groupingBy(DataDeviceViewDto::getDeviceCode));
        }else {
            dataDeviceViewDtoMap = new HashMap<>();
        }
        return dataDeviceViewDtoMap;
    }

    private static List<InstructSpreaderDetailClothAddDto> getParseInstructSpreaderDetailClothAddDtos(List<JSONObject> filterDataSource, List<InstructFormAllocation> instructFormAllocations) {
        List<InstructSpreaderDetailClothAddDto> detailCloths = new ArrayList<>();

        AtomicReference<String> printMemo = new AtomicReference<>("");
        filterDataSource.forEach(dataSource -> {
            //如果包含父级拉布id,这个层数不做处理
            if (dataSource.containsKey("instructSpreaderDetailParentId") && dataSource.getString("instructSpreaderDetailParentId") != null){
                return;
            }

            //缸号
            String cylinderNumber = dataSource.getString("cylinderNumber");
            //领料数
            BigDecimal pickingMarker = dataSource.getBigDecimal("pickingMarker");
            //布头
            BigDecimal headNum = dataSource.getBigDecimal("headNum");
            if (headNum == null){
                headNum = BigDecimal.ZERO;
            }

            //菲票备注
            String getPrintMemo = dataSource.getString("printMemo");
            if (StrUtil.isNotBlank(getPrintMemo)){
                printMemo.set(getPrintMemo);
            }



            BigDecimal finalHeadNum = headNum;
            instructFormAllocations.forEach(allocation -> {
                //查询任务层数
                Integer clothSpreaderStorey = dataSource.getInteger(allocation.getFlowingId().toString());

                if (clothSpreaderStorey != null){
                    detailCloths.add(InstructSpreaderDetailClothAddDto.builder()
                            .cylinderNumber(cylinderNumber)
                            .clothHeadNum(finalHeadNum)
                            .clothSpreaderStorey(clothSpreaderStorey)
                            .clothPickingMarker(pickingMarker)
                            .instructFormId(allocation.getInstructFormId())
                            .cropInstructFormAllocationId(allocation.getId())
                            .build());
                }
            });
        });

        detailCloths.forEach(f -> {
            f.setPrintMemo(printMemo.get());
        });
//        detailCloths = detailCloths.stream().map(m -> m.setPrintMemo(printMemo.get())).toList();
        return detailCloths;
    }


    private void spendEmailAndDingDing(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos) {
        List<MessageAddDto> messageList = new ArrayList<>();
        Map<String, List<InstructSpreaderDetailAddDto>> instructSpreaderDetailAddDtoGroup = spreaderDetailAddDtos.stream().collect(Collectors.groupingBy(s -> s.getSpreaderName() + "-" + s.getPartCode() + "-" + s.getModelCode()+"-"+s.getTicketPerson()));
        instructSpreaderDetailAddDtoGroup.forEach((key, value) -> {
            InstructSpreaderDetailAddDto v = value.get(0);
            if (StrUtil.isBlank(v.getTicketPerson())){
                return;
            }
            // 裁剪任务拉布后，生成预警消息通知菲票专员进行打菲
            for (InstructSpreaderDetailAddDto instructSpreaderDetailAddDto : value) {
                // 查询条件
                JSONObject params = new JSONObject();
                params.put("spreaderId", instructSpreaderDetailAddDto.getSpreaderId());
                params.put("modelCode", instructSpreaderDetailAddDto.getModelCode());
                params.put("flowingId", instructSpreaderDetailAddDto.getFlowingId());
                params.put("articleNo", instructSpreaderDetailAddDto.getArticleNo());
                MessageAddDto stationMail = MessageAddDto.builder()
                        .tenantId(LoginHelper.getTenantId())
                        .msgType(MsgType.WARNING.getCode())
                        .topic("裁剪任务拉布完成")
                        .content(instructSpreaderDetailAddDto.getSpreaderName() + instructSpreaderDetailAddDto.getModelCode() + "款 " +
                                "布种:" + instructSpreaderDetailAddDto.getPartCode() + "任务ID:" + instructSpreaderDetailAddDto.getFlowingId() + "时间:" +
                                LocalDateTimeUtil.format(LocalDateTime.now(), "yyyy-MM-dd HH:mm:ss") + "拉布完成，请打印菲票。")
                        .status(0)
//                        .recipientList(Collections.singletonList(v.getTicketPerson()))
//                        .recipientList(List.of(v.getTicketPerson()))
                        .channelList(CollUtil.toList(Channel.STATION_MAIL.getCode()))
                        .selectParams(params.toJSONString())
                        .recipient(v.getTicketPerson())
                        .menuName("filipino-mating-manager-production-manager")
                        .channel("1")
                        .build();


                List<String> recipientList = new ArrayList<>();
                recipientList.add(v.getTicketPerson());
                if (CollUtil.isNotEmpty(v.getOtherPersonList())){
                    recipientList.addAll(v.getOtherPersonList());
                }
                stationMail.setRecipientList(recipientList);

                messageList.add(stationMail);
            }

            // 发送钉钉消息
            MessageAddDto dingTalk = MessageAddDto.builder()
                    .tenantId(LoginHelper.getTenantId())
                    .msgType(MsgType.WARNING.getCode())
                    .topic("裁剪任务拉布完成")
                    .status(0)
//                    .recipientList(Collections.singletonList(v.getTicketPerson()))
//                    .recipientList(List.of(v.getTicketPerson()))
                    .channelList(CollUtil.toList(Channel.DING_TALK.getCode()))
                    .recipient(v.getTicketPerson())
                    .build();
            List<String> recipientList = new ArrayList<>();
            recipientList.add(v.getTicketPerson());
            if (CollUtil.isNotEmpty(v.getOtherPersonList())){
                recipientList.addAll(v.getOtherPersonList());
            }
            dingTalk.setRecipientList(recipientList);
            String content = v.getSpreaderName()+","+v.getPartCode()+"布种," + "款号 :"+ v.getModelCode()+" 已拉布完成,明细如下:";
            List<String> contentList = new ArrayList<>();
            value.stream().collect(Collectors.groupingBy(InstructSpreaderDetailAddDto::getMeasures)).forEach((measure, tmpList)->{
                InstructSpreaderDetailAddDto i = tmpList.get(0);
                if (StrUtil.isBlank(i.getSeparationPaper())){
                    i.setSeparationPaper(" ");
                }
                contentList.add("货号【"+i.getArticleNo()+"】，任务ID【"+i.getFlowingId()+"】，尺码【"+i.getMeasures()+"】拉布层数:" + i.getSpreaderStorey()+"隔纸信息:"+i.getSeparationPaper());
            });
            content = content + "\n" + StrUtil.join("\n", contentList);
            dingTalk.setContent(content);
            messageList.add(dingTalk);
        });

        if (CollUtil.isNotEmpty(messageList)){
            messageClient.batchAddMessage(messageList);
        }
    }

    /**
     * 获取操作人员信息
     * @return
     */
    private String getOperatePersonIdJoin() {
        String operatePersonIdJoin = "";
        List<DeviceBind> deviceBinds = deviceBindBiz.queryList(DeviceBindQueryDto.builder().eqUserId(LoginHelper.getUserId()).bindType(2).build());
        if (CollUtil.isEmpty(deviceBinds)){
            List<DevicePersonViewDto> personViewDtos = dataDevicePersonClient.queryList(DevicePersonQueryDto.builder().deviceIdList(deviceBinds.stream().map(DeviceBind::getDeviceId).distinct().toList()).personType(DevicePersonType.SPREADER_PERSON.getCode()).build());
            if (CollUtil.isNotEmpty(personViewDtos)){
                operatePersonIdJoin = personViewDtos.stream().map(DevicePersonViewDto::getUserId).distinct().collect(Collectors.joining(","));
            }
        }
        return operatePersonIdJoin;
    }

    private void updateTickePrintePrintStatus(InstructFormAllocation allocation) {

        //任务分配(这里需要重新查一下，因为这里是之前的记录，有些状态没更新)
//        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(allocation.getId());
        InstructFormAllocation formAllocation = InstructFormAllocation.builder()
                .id(allocation.getId())
                .instructFormId(allocation.getInstructFormId())
                .cropPlanTimesId(allocation.getCropPlanTimesId())
                .modelId(allocation.getModelId())
                .build();
        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailMap = new HashMap<>();
        Map<String, List<InstructFormPrint>> instructFormPrintMap = new HashMap<>();
        //获取床次信息
        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().build();
        detailQueryDto.setCropInstructFormAllocationId(formAllocation.getId());
        detailQueryDto.setCropPlanTimesId(formAllocation.getCropPlanTimesId());
        //从裁剪任务单 查关联裁剪指令单
        List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
        if (CollUtil.isNotEmpty(instructSpreaderDetailList)){
            instructSpreaderDetailMap = instructSpreaderDetailList.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
        }

        // 获取分配表下面的所有床的菲票打印记录
        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().cropInstructFormAllocationId(formAllocation.getId()).build());
        if (CollUtil.isNotEmpty(instructFormPrintList)){
            instructFormPrintMap = instructFormPrintList.stream().collect(Collectors.groupingBy(InstructFormPrint::getCropInstructFormAllocationId));
        }


        // 未打印：系统未点击“打印”或者“批量打印”按钮
        // 部分打印：系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮（即分2床拉，第2床已经拉完点击保存时将打印状态重置为部分打印）
        // 全部打印：系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
        Map<Integer, List<InstructFormPrint>> integerListMap = new HashMap<>();
        if (instructFormPrintMap.containsKey(formAllocation.getId())){
            integerListMap = instructFormPrintMap.get(formAllocation.getId()).stream().filter(m -> m.getPrintNumber() > 0).collect(Collectors.groupingBy(InstructFormPrint::getBedNumber));
        }

        // 判断是否多床 多床的情况下，需要判断每床下的菲票是否有打印记录
        List<Integer> bedNumList = new ArrayList<>();
        if (instructSpreaderDetailMap.containsKey(formAllocation.getId())){
            List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailMap.get(formAllocation.getId());
            bedNumList = instructSpreaderDetails.stream().map(InstructSpreaderDetail::getBedNum).toList();
        }
        // 多床情况下，判断每床下的菲票是否有打印记录
        if (bedNumList.size() == integerListMap.keySet().size()){
            //系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
            // 更新全部打印状态
            formAllocation.setTicketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue());
        }else if ((bedNumList.size() > integerListMap.keySet().size()) && (integerListMap.keySet().size() > 0)){
            // 系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮
            // 更新部分打印状态
            formAllocation.setTicketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue());
        }
        instructFormAllocationBiz.updateById(formAllocation);
    }

    /*
    *//**
     * 处理菲票
     *
     * @param instructFormId
     * @param instructFromAll
     *//*
    private void handlePhilippineTicket(CropInstructForm instructForm, String instructFormId,Integer spreaderStatus, InstructFromAll instructFromAll,InstructSpreaderDetailAddDto addDto) {
        if (spreaderStatus.equals(SpreaderStatus.PARTSPREADER.getValue())){
            log.warn("拉布部分完成，产生非票:{}",instructForm.getId());
        }else {
            log.warn("拉布全部完成，产生非票:{]",instructForm.getId());
        }
        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto
                .builder()
                .eqInstructFormId(instructFormId)
                .cropPlanTimesId(instructForm.getCropPlanTimesId())
//                .cropTimes(instructFromAll.getCropTimes())
                .build();

        List<InstructSpreaderDetail> instructSpreaderDetailListLast = instructSpreaderDetailBiz.queryList(detailQueryDto);
        if (CollectionUtil.isEmpty(instructSpreaderDetailListLast)) {
            log.error("无匹配的拉布数据:{}", JSONUtil.toJsonStr(detailQueryDto));
            throw new ServiceException("无匹配的拉布数据:" + JSONUtil.toJsonStr(detailQueryDto));
        }


        InstructFormPrintCreateVo instructFormPrintCreateVo = InstructFormPrintCreateVo.builder().instructFormId(instructFormId)
                .bedNumber(addDto.getBedNum())
                .cropPlanTimesId(addDto.getCropPlanTimesId())
                .cropTimes(addDto.getCropTimes())
                .plannedStorey(addDto.getPlannedStorey())
                .spreaderStorey(addDto.getSpreaderStorey())
                .printType(CropPrintType.MIN.getValue())
                .build();


//        log.info("发送新增下发菲票打印开始:{}", JSONUtil.toJsonStr(instructFormPrintCreateVo));
        boolean add = print.createPrintNew(instructFormPrintCreateVo);
        if (!add) {
            throw new ServiceException("生成菲票失败");
        }
        log.info("发送新增下发菲票打印完成");
    }*/


/*    *//**
     * 处理菲票
     *//*
    private void handlePhilippineTickeByAllocation(CropInstructForm instructForm, InstructSpreaderDetailAddDto addDto,InstructFormAllocation instructFormAllocation) {


        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().eqInstructFormId(instructForm.getId()).cropPlanTimesId(instructForm.getCropPlanTimesId()).cropInstructFormAllocationId(instructFormAllocation.getId()).build();

        List<InstructSpreaderDetail> instructSpreaderDetailListLast = instructSpreaderDetailBiz.queryList(detailQueryDto);
        if (CollectionUtil.isEmpty(instructSpreaderDetailListLast)) {
            log.error("无匹配的拉布数据:{}", JSONUtil.toJsonStr(detailQueryDto));
            throw new ServiceException("无匹配的拉布数据:" + JSONUtil.toJsonStr(detailQueryDto));
        }

        InstructFormPrintCreateVo instructFormPrintCreateVo = InstructFormPrintCreateVo.builder()
                .instructFormId(instructForm.getId())
                .cropInstructFormAllocationId(instructFormAllocation.getId())
                .bedNumber(addDto.getBedNum())
                .cropPlanTimesId(addDto.getCropPlanTimesId())
                .cropTimes(addDto.getCropTimes())
                .plannedStorey(addDto.getPlannedStorey())
                .spreaderStorey(addDto.getSpreaderStorey())
                .printType(CropPrintType.MIN.getValue())
                .build();


        log.info("发送新增下发菲票打印开始:{}", JSONUtil.toJsonStr(instructFormPrintCreateVo));
        boolean add = printCreateService.createPrintNew(instructFormPrintCreateVo);
        if (!add) {
            throw new ServiceException("生成菲票失败");
        }
        log.info("发送新增下发菲票打印完成");
    }*/

    /**
     * 校验拉布数据是否合法
     * 根据任务分配数据校验保存的数据是否合法，或者未刷新然后保存了
     * @param addDto
     * @param spreaderDetails
     * @return
     */
    private Integer checkAndGetSpreaderStatusByAllocation(InstructSpreaderDetailAddDto addDto, List<InstructSpreaderDetail> spreaderDetails,CropInstructForm cropInstructForm, InstructFormAllocation instructFormAllocation) {
        //拉布状态 --> 实际 计划  已拉布
        Integer spreaderStatus = SpreaderStatus.PARTSPREADER.getValue();
        checkParam(addDto, instructFormAllocation);

        //已保存记录的实际拉布层数
        //计算校验实际拉布层数和历史拉布层数
        int oldSpreaderStorey = CollUtil.isNotEmpty(spreaderDetails) ? spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum() : 0;

        //校验
        checkStorey(addDto, cropInstructForm, instructFormAllocation, oldSpreaderStorey);

        //任务分配层数 = 已保存记录的实际拉布层数 + 新保存的实际拉布层数
        spreaderStatus = initSpreaderStatus(addDto, instructFormAllocation, oldSpreaderStorey, spreaderStatus);

        //任务id
        addDto.setFlowingId(cropInstructForm.getFlowingId());


        //校验卷布数据
        List<InstructSpreaderDetailClothAddDto> detailClothList = addDto.getSpreaderDetailClothList();
        if (CollUtil.isNotEmpty(detailClothList) && detailClothList.size() != 0){
            BigDecimal clothUsedMarkerTotal = BigDecimal.ZERO;
            int clothSpreaderStoreyTotal = 0;
            BigDecimal clothHeadNumTotal = BigDecimal.ZERO;
            BigDecimal clothUnderdistributionNum = BigDecimal.ZERO;
            BigDecimal clothPickingMarker = BigDecimal.ZERO;
            for (InstructSpreaderDetailClothAddDto clothAddDto : detailClothList) {
                checkInfo(clothAddDto);

//                clothAddDto.setClothUsedMarker(clothAddDto.getClothUsedMarker().setScale(3,RoundingMode.UP));

                //实际用码量统计
//                clothUsedMarkerTotal = clothUsedMarkerTotal.add(clothAddDto.getClothUsedMarker());
                //实际层数
                clothSpreaderStoreyTotal = clothSpreaderStoreyTotal + clothAddDto.getClothSpreaderStorey();

                clothHeadNumTotal = initClothHeadNumTotal(clothAddDto, clothHeadNumTotal);
                clothUnderdistributionNum = initClothUnderdistributionNum(clothAddDto, clothUnderdistributionNum);
                clothPickingMarker = initClothPickingMarker(clothAddDto, clothPickingMarker);
            }

//            addDto.setUsedMarker(clothUsedMarkerTotal);
            addDto.setClothHeadNum(clothHeadNumTotal);
            addDto.setUnderdistributionNum(clothUnderdistributionNum);
            addDto.setPickingMarker(clothPickingMarker);
            //校验计算全部的数据
            checkResult(addDto, clothSpreaderStoreyTotal, detailClothList);
        }else {
            initUserMarker(addDto);
            initClothHeadNum(addDto);
            initUnderDistributionNum(addDto);
            initPickingMarker(addDto);
        }



        return spreaderStatus;
    }

    /**
     * init撒布器状态
     *
     * @param addDto                 添加dto
     * @param instructFormAllocation 指示表格分配
     * @param oldSpreaderStorey      旧撒布机层
     * @param spreaderStatus         撒布机状态
     * @return {@link Integer }
     */
    private Integer initSpreaderStatus(InstructSpreaderDetailAddDto addDto, InstructFormAllocation instructFormAllocation, int oldSpreaderStorey, Integer spreaderStatus) {
        if (instructFormAllocation.getAllocatedStorey() == addDto.getSpreaderStorey() + oldSpreaderStorey) {
            spreaderStatus = SpreaderStatus.ONSPREADER.getValue();
        }
        return spreaderStatus;
    }

    /**
     * 检查楼层
     *
     * @param addDto                 添加dto
     * @param cropInstructForm       作物指示表
     * @param instructFormAllocation 指示表格分配
     * @param oldSpreaderStorey      旧撒布机层
     */
    private void checkStorey(InstructSpreaderDetailAddDto addDto, CropInstructForm cropInstructForm, InstructFormAllocation instructFormAllocation, int oldSpreaderStorey) {
        if (instructFormAllocation.getAllocatedStorey() < addDto.getSpreaderStorey() + oldSpreaderStorey){
            throw new ServiceException("任务id:"+ cropInstructForm.getFlowingId()+",任务分配层数"+ instructFormAllocation.getAllocatedStorey()+",小于拉布层数记录+当前实际拉布层数,拉布记录" + oldSpreaderStorey + ",实际拉布层数:" + addDto.getSpreaderStorey());
        }
    }

    /**
     * 初始化拾取标记
     *
     * @param addDto 添加dto
     */
    private void initPickingMarker(InstructSpreaderDetailAddDto addDto) {
        if (addDto.getPickingMarker() != null){
            addDto.setPickingMarker(addDto.getPickingMarker().setScale(3,RoundingMode.UP));
        }
    }

    /**
     * init下发行号
     *
     * @param addDto 添加dto
     */
    private void initUnderDistributionNum(InstructSpreaderDetailAddDto addDto) {
        if (addDto.getUnderdistributionNum() != null){
            addDto.setUnderdistributionNum(addDto.getUnderdistributionNum().setScale(3,RoundingMode.UP));
        }
    }

    /**
     * init布头编号
     *
     * @param addDto 添加dto
     */
    private void initClothHeadNum(InstructSpreaderDetailAddDto addDto) {
        if (addDto.getClothHeadNum() != null){
            addDto.setClothHeadNum(addDto.getClothHeadNum().setScale(3,RoundingMode.UP));
        }
    }

    /**
     * init用户标记
     *
     * @param addDto 添加dto
     */
    private void initUserMarker(InstructSpreaderDetailAddDto addDto) {
        if (addDto.getUsedMarker() != null){
            addDto.setUsedMarker(addDto.getUsedMarker().setScale(3,RoundingMode.UP));
        }else {
            //实际用码量 按照层数计算
            BigDecimal usedMarker = addDto.getPlannedUsedMarker().divide(BigDecimal.valueOf(addDto.getPlannedStorey()), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(addDto.getSpreaderStorey()));
            addDto.setUsedMarker(usedMarker);
        }
    }

    /**
     * 检查结果
     *
     * @param addDto                   添加dto
     * @param clothSpreaderStoreyTotal 布铺层总数
     * @param detailClothList          详细布料清单
     */
    private void checkResult(InstructSpreaderDetailAddDto addDto, int clothSpreaderStoreyTotal, List<InstructSpreaderDetailClothAddDto> detailClothList) {
        if (!addDto.getSpreaderStorey().equals(clothSpreaderStoreyTotal)){
            throw new ServiceException("实际层数校验错误,应该为:"+ clothSpreaderStoreyTotal);
        }
        if (addDto.getRollsNumberSize() != null && addDto.getRollsNumberSize() != detailClothList.size()){
            throw new ServiceException("卷数统计错误");
        }
    }

    /**
     * init选布标记
     *
     * @param clothAddDto        布料添加dto
     * @param clothPickingMarker 拣布标记
     * @return {@link BigDecimal }
     */
    private BigDecimal initClothPickingMarker(InstructSpreaderDetailClothAddDto clothAddDto, BigDecimal clothPickingMarker) {
        if (clothAddDto.getClothPickingMarker() !=null){
            clothAddDto.setClothPickingMarker(clothAddDto.getClothPickingMarker().setScale(3,RoundingMode.UP));
            clothPickingMarker = clothPickingMarker.add(clothAddDto.getClothPickingMarker());
        }
        return clothPickingMarker;
    }

    /**
     * 初始布料分配编号
     *
     * @param clothAddDto               布料添加dto
     * @param clothUnderdistributionNum 布料分配数量
     * @return {@link BigDecimal }
     */
    private BigDecimal initClothUnderdistributionNum(InstructSpreaderDetailClothAddDto clothAddDto, BigDecimal clothUnderdistributionNum) {
        if (clothAddDto.getClothUnderdistributionNum() != null){
            clothAddDto.setClothUnderdistributionNum(clothAddDto.getClothUnderdistributionNum().setScale(3,RoundingMode.UP));
            clothUnderdistributionNum = clothUnderdistributionNum.add(clothAddDto.getClothUnderdistributionNum());
        }
        return clothUnderdistributionNum;
    }

    /**
     * 初始布头总数
     *
     * @param clothAddDto       布料添加dto
     * @param clothHeadNumTotal 布头总数
     * @return {@link BigDecimal }
     */
    private BigDecimal initClothHeadNumTotal(InstructSpreaderDetailClothAddDto clothAddDto, BigDecimal clothHeadNumTotal) {
        if (clothAddDto.getClothHeadNum() != null){
            clothAddDto.setClothHeadNum(clothAddDto.getClothHeadNum().setScale(3,RoundingMode.UP));
            clothHeadNumTotal = clothHeadNumTotal.add(clothAddDto.getClothHeadNum());
        }
        return clothHeadNumTotal;
    }

    /**
     * 检查信息
     *
     * @param clothAddDto 布料添加dto
     */
    private void checkInfo(InstructSpreaderDetailClothAddDto clothAddDto) {
//        if (clothAddDto.getClothUsedMarker() == null
//                || clothAddDto.getYardLength() == null
//                || clothAddDto.getClothSpreaderStorey() == null) {
//            throw new ServiceException("实际码数、唛架长度、实际层数都不能为空");
//        }
//        if (clothAddDto.getClothUsedMarker().compareTo(BigDecimal.ZERO) <= 0){
//            throw new ServiceException("实际码数不能小于或等于0");
//        }
        if (clothAddDto.getClothSpreaderStorey() <= 0){
            throw new ServiceException("实际拉布层数不能小于或等于0");
        }
//        if (clothAddDto.getClothUnderdistributionNum()!= null && clothAddDto.getClothUnderdistributionNum().compareTo(BigDecimal.ZERO) < 0){
//            throw new ServiceException("欠布数量数不能小于0");
//        }
        if (clothAddDto.getClothHeadNum()!= null && clothAddDto.getClothHeadNum().compareTo(BigDecimal.ZERO) < 0){
            throw new ServiceException("布头数量不能小于0");
        }
    }

    /**
     * 检查参数
     *
     * @param addDto                 添加dto
     * @param instructFormAllocation 指示表格分配
     */
    private void checkParam(InstructSpreaderDetailAddDto addDto, InstructFormAllocation instructFormAllocation) {
        //教育数据
        if (instructFormAllocation.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())) {
            throw new ServiceException("任务分配已完成拉布，退出刷新");
        }
        //校验实际拉布层数是否为空
        if (addDto.getSpreaderStorey() == null || addDto.getSpreaderStorey() == 0) {
            throw new ServiceException("实际拉布层数输入小于或等于0");
        }
    }

    /**
     * 新增拉布记录详情 和 新增裁剪指令记录
     *
     * @param addDto
     * @param instructForm
     * @param instructFromAll
     */
    private void saveSpreaderDetailAndSaveBedDetailByAllocation(InstructSpreaderDetailAddDto addDto,
                                                            CropInstructForm instructForm,
                                                            InstructFromAll instructFromAll,
                                                            List<InstructSpreaderDetail> instructSpreaderDetails,
                                                                InstructFormAllocation instructFormAllocation) {

        //床次默认为1就行了
//        int count = instructSpreaderDetails.stream().mapToInt(InstructSpreaderDetail::getBedNum).max().orElse(0) + 1;


        //床次按照拉布计算，拉布一次就是一床
        //场景: 一个任务 分配两次层数   第一次层数 拉布一次 床次为1，第二次层数拉布一次 床次为2，第一次层数拉布第二次床次为 3
        QueryWrapper<InstructSpreaderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("bed_num");
        queryWrapper.eq("instruct_form_id", instructForm.getId());
        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.list(queryWrapper);
        int newBedNum = spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getBedNum).max().orElse(0) + 1;

        addDto.setBedNum(newBedNum);

        //新增拉布详情
        addDto.setCropPlanTimesId(instructForm.getCropPlanTimesId());
        Boolean addFlg = instructSpreaderDetailBiz.add(addDto);
        if (!addFlg) {
            throw new ServiceException("保存拉布数据失败");
        }



        //校验之前有没有未删除的，如果有需要删除之前的历史卷包数据
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().instructFormId(addDto.getInstructFormId()).bedNum(addDto.getBedNum()).build());
        if (CollUtil.isNotEmpty(spreaderDetailCloths)) {
            instructSpreaderDetailClothBiz.removeBatchByIds(spreaderDetailCloths);
        }


        //保存拉布详情卷布信息
        if (CollUtil.isNotEmpty(addDto.getSpreaderDetailClothList())){
            addDto.getSpreaderDetailClothList().forEach(f ->{
                f.setInstructSpreaderDetailId(addDto.getId());
                f.setInstructFormId(addDto.getInstructFormId());
                f.setCropPlanTimesId(addDto.getCropPlanTimesId());
                f.setCropInstructFormAllocationId(instructFormAllocation.getId());
                f.setBedNum(newBedNum);
            });
            Boolean batchSpreaderDetailClothFlg = instructSpreaderDetailClothBiz.batchAdd(addDto.getSpreaderDetailClothList());
            if (!batchSpreaderDetailClothFlg){
                throw new ServiceException("保存卷布失败");
            }
        }



        //新增裁剪指令床次表  -----> 新增裁剪记录
        Boolean saveBedDetailFlag = bedDetailBiz.add(BedDetailAddDto.builder()
                .instructFormId(instructForm.getId())
                .cropInstructFormAllocationId(instructFormAllocation.getId())
                .modelId(instructForm.getModelId())
                .modelCode(instructForm.getModelCode())
                .cropCode(instructForm.getCropCode())
                .articleNo(instructForm.getArticleNo())
                .partCode(instructForm.getPartCode())
                .cropTimes(instructFromAll.getCropTimes())
                .bedNum(newBedNum)
                .cropPlanTimesId(instructForm.getCropPlanTimesId())
                .workshopId(instructFormAllocation.getWorkshopId())
                .cropFlag(Boolean.FALSE).build());
        if (!saveBedDetailFlag) {
            throw new ServiceException("保存裁剪记录失败");
        }
    }


    /**
     * 处理裁剪任务 和裁剪指令单 的状态
     *
     * @param
     * @param spreaderStatus
     * @param instructFromAll
     * @param instructForm
     * @param instructFormAllocation
     */
    private void handleFromAndFromAllStatusByAllocation(
                                            Integer spreaderStatus,
                                            InstructFromAll instructFromAll,
                                            CropInstructForm instructForm,
                                            InstructFormAllocation instructFormAllocation) {

        //更新裁剪任务状态

        //更新裁剪任务分配
        instructFormAllocation.setCropStatus(CropStatus.WAITCROP.getValue().byteValue());
        instructFormAllocation.setSpreaderStatus(spreaderStatus.byteValue());
        //全部拉布，实际拉布结束时间更新
        instructFormAllocation.setSpreaderRealityStartTime(LocalDateTime.now());
        if (instructFormAllocation.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())){
            instructFormAllocation.setSpreaderRealityEndTime(LocalDateTime.now());
        }
        instructFormAllocationBiz.updateById(instructFormAllocation);


        //统计裁剪指令单未完成的任务剩余多少个
        QueryWrapper<InstructFormAllocation> allocationQueryWrapper = new QueryWrapper<>();
        allocationQueryWrapper
                .eq("crop_instruct_form_all_id",instructFromAll.getId())
                .ne("spreader_status",SpreaderStatus.ONSPREADER.getValue());
        long count = instructFormAllocationBiz.count(allocationQueryWrapper);


        //判断是否有为完成的任务单，修改指令单对应的状态，没有未完成的，指令单更改为已完成
        if (count == 0) {
            instructFromAll.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
            instructFromAll.setCropStatus(CropStatus.WAITCROP.getValue().byteValue());
            instructFromAll.setSpreaderRealityEndTime(LocalDateTime.now());
        } else {
            instructFromAll.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue());
            instructFromAll.setSpreaderRealityEndTime(LocalDateTime.now());
        }
        instructFromAllBiz.updateById(instructFromAll);



        //更新裁剪任务状态
        //统计裁剪指令单未完成的任务剩余多少个
        QueryWrapper<InstructFormAllocation> formQueryWrapper = new QueryWrapper<>();
        formQueryWrapper
                .eq("instruct_form_id",instructForm.getId())
                .ne("spreader_status",SpreaderStatus.ONSPREADER.getValue());
        long formCount = instructFormAllocationBiz.count(formQueryWrapper);
        if (formCount == 0 ) {
            //如果当前任务下面任务分配全部已完成 (如果之前是待拉布\或者部分拉布则是更新拉布为已完成)
            if (instructForm.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue()) || instructForm.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue())){
                instructForm.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue());
            }
        } else if (instructForm.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue())){
            //如果之前是待拉布，则变成部分拉布
            instructForm.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue());
        }
        cropInstructFormBiz.updateById(instructForm);

        // 添加菲票打印消息预警
//        addMessageList(instructForm,instructFormAllocation,spreaderDetailAddDtos);

    }

    /**
     * 添加消息列表
     *
     * @param instructForm 指示表格
     * @author lifuhao
     * @date 2024/11/20 11:19:07
     */
    private void addMessageList(CropInstructForm instructForm,InstructFormAllocation instructFormAllocation,
                                List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos) {
        // 获取当前裁剪任务分配的拉布机对应的菲票专员
        String ticketPerson = null;
        List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCode(instructFormAllocation.getSpreaderId()).build());
        if (CollUtil.isNotEmpty(dataDeviceViewDtos)){
            DataDeviceViewDto dataDeviceViewDto = dataDeviceViewDtos.stream().filter(d -> StrUtil.isNotBlank(d.getTicketPerson())).findFirst().orElse(null);
            if (dataDeviceViewDto != null){
                ticketPerson = dataDeviceViewDto.getTicketPerson();
            }
        }
        if (StrUtil.isNotBlank(ticketPerson)){

            // 查询条件
            JSONObject params = new JSONObject();
            params.put("spreaderId", instructFormAllocation.getSpreaderId());
            params.put("modelCode", instructForm.getModelCode());
            params.put("flowingId", instructForm.getFlowingId());
            params.put("articleNo", instructForm.getArticleNo());

            // 裁剪任务拉布后，生成预警消息通知菲票专员进行打菲
            List<MessageAddDto> messageList = new ArrayList<>();
            MessageAddDto stationMail = MessageAddDto.builder()
                    .tenantId(instructForm.getTenantId())
                    .msgType(MsgType.WARNING.getCode())
                    .topic("裁剪任务拉布完成")
                    .content(instructFormAllocation.getSpreaderName() + instructForm.getModelCode() + "款 " +
                            "布种:" + instructForm.getPartCode() + "任务ID:" + instructForm.getFlowingId() + "时间:" +
                            LocalDateTimeUtil.format(LocalDateTime.now(), "yyyy-MM-dd HH:mm:ss") + "拉布完成，请打印菲票。")
                    .status(0)
                    .recipientList(Collections.singletonList(ticketPerson))
                    .channelList(CollUtil.toList(Channel.STATION_MAIL.getCode()))
                    .selectParams(params.toJSONString())
                    .recipient(ticketPerson)
                    .menuName("filipino-mating-manager-production-manager")
                    .channel("1")
                    .build();
            messageList.add(stationMail);
            MessageAddDto dingTalk = MessageAddDto.builder()
                    .tenantId(instructForm.getTenantId())
                    .msgType(MsgType.WARNING.getCode())
                    .topic("裁剪任务拉布完成")
                    .status(0)
                    .recipientList(Collections.singletonList(ticketPerson))
                    .channelList(CollUtil.toList(Channel.DING_TALK.getCode()))
                    .selectParams(params.toJSONString())
                    .recipient(ticketPerson)
                    .build();
            String content = instructFormAllocation.getSpreaderName()+","+instructForm.getPartCode()+"布种," + "款号 :"+ instructForm.getModelCode()+" 已拉布完成,明细如下:";
            List<String> contentList = new ArrayList<>();
            spreaderDetailAddDtos.stream().collect(Collectors.groupingBy(InstructSpreaderDetailAddDto::getMeasures)).forEach((measure, tmpList)->{
                contentList.add("货号【"+tmpList.get(0).getArticleNo()+"】，任务ID【"+tmpList.get(0).getFlowingId()+"】，尺码【"+tmpList.get(0).getMeasures()+"】拉布层数:" + tmpList.get(0).getSpreaderStorey()+"隔纸信息:"+instructFormAllocation.getSeparationPaper());
            });
            content = content + StrUtil.join("\n", contentList);
            dingTalk.setContent(content);
            messageList.add(dingTalk);
            messageClient.batchAddMessage(messageList);
        }
    }

    /**
     * @param num1 实际层数
     * @param num2 计划层数
     * @return
     */
    public static boolean le(BigDecimal num1, BigDecimal num2) {
        return num1.compareTo(num2) <= 0;
    }

}
