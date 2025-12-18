package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedNumModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.service.InstructSpreaderDetailCropNewService;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import com.cnatii.mom.crop.vo.output.ModelBomErGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 拉布记录详情 服务类 (裁剪指令单详情关联数据)
 * </p>
 *
 */
@Service
@AllArgsConstructor
public class InstructSpreaderDetailCropNewServiceImpl implements InstructSpreaderDetailCropNewService {


    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    private InstructFormBedBiz instructFormBedBiz;
    private InstructFormBedNumBiz instructFormBedNumBiz;
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    private InstructSpreaderDetailClothBiz instructSpreaderDetailClothBiz;

    @Resource
    private InstructCropClient instructCropClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private MarkerPropBedClient markerPropBedClient;

    @Resource
    private MarkerPropClient markerPropClient;

    @Resource
    private ProductModelColourGroupClient modelColourGroupClient;
    @Qualifier("com.cnatii.mom.common.product.client.MarkerPropBedNumClient")
    @Autowired
    private MarkerPropBedNumClient markerPropBedNumClient;

    /**
     * 开始拉布|拉布详情 查询裁剪数据  todo   接口还没写完
     * @param detailQueryDto
     * @return
     */
    @Override
    public InstructSpreaderDetailVo queryDetailByFormMarkerProp(InstructSpreaderDetailQueryDto detailQueryDto) {

        //校验裁剪任务唛架主数据
        if (StrUtil.isBlank(detailQueryDto.getCropInstructFormMarkerPropId())){
            throw new ServiceException("裁剪任务主键id异常:cropInstructFormMarkerPropId");
        }

        //查询任务数
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(detailQueryDto.getCropInstructFormMarkerPropId());
        if (markerProp == null){
            throw new ServiceException("该任务查询不到主数据");
        }
        //查询唛架数据(不许要判空，如有空数据说明有问题)
        List<MarkerPropViewDto> markerPropViewDtos = markerPropClient.queryList(MarkerPropQueryDto.builder().id(markerProp.getProductMarkerPropId()).build());
        if (CollUtil.isEmpty(markerPropViewDtos)){
            throw new ServiceException("查询不到唛架，需检查数据");
        }
        MarkerPropViewDto markerPropViewDto = markerPropViewDtos.get(0);

        List<InstructCropViewDto> cropViewDtos = instructCropClient.queryList(InstructCropQueryDto.builder().id(markerProp.getProductInstructCropId()).build());
        if (cropViewDtos == null || !cropViewDtos.get(0).getId().equals(markerProp.getProductInstructCropId())){
            throw new ServiceException("查询不到裁剪指令数据");
        }
        InstructCropViewDto instructCropViewDto = cropViewDtos.get(0);


        //查询该任务下所有的床次数据
        InstructFormBedQueryDto formBedQueryDto = InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).build();
        //按照床次递增
        formBedQueryDto.setSortColumn("+markerBedNum");
        List<InstructFormBed> instructFormBedList = instructFormBedBiz.queryList(formBedQueryDto);
        if (CollUtil.isEmpty(instructFormBedList)){
            throw new ServiceException("该任务查询不到可拉布的床次数据");
        }
        //查询唛架床次数据


        //查询床次明细数据
        Map<String, List<InstructFormBedNum>> bedNumGroup;
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).build());
        if (CollUtil.isNotEmpty(instructFormBedNums)){
            bedNumGroup = instructFormBedNums.stream().collect(Collectors.groupingBy(InstructFormBedNum::getCropInstructFormBedId));
        }else {
            bedNumGroup = new HashMap<>();
        }
        //查询原始唛架床次信息
        Map<String, MarkerPropBedViewDto> propBedViewDtoMap = getStringMarkerPropBedViewDtoMap(instructFormBedList);


        //查询已拉布的床次数据
        Map<String, InstructSpreaderDetail> spreaderDetailMap = getInstructSpreaderDetailMap(markerProp);

        //查询拉布明细卷包数据
        Map<String, List<InstructSpreaderDetailCloth>> spreaderDetailClothMap = getSpreaderDetailClothMap(markerProp);

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(markerProp.getModelId(), Collections.singletonList(markerProp.getPartCode()));
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(markerProp.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());
        //3、bom物料信息
        //bom信息(对应物料 信息和颜色)
        HashMap<String, String> articleNoAndItemColorMap = new HashMap<>();
        HashMap<String, String> articleNoAndColorDetailsMap = new HashMap<>();
        ModelBomErGetVo modelBomErGetVo = getModelBomErGetVo(colorMapHashMap, markerProp,articleNoAndItemColorMap,articleNoAndColorDetailsMap,markerPropViewDto);



        //2、拉布列表数据
        List<InstructSpreaderDetailGetVo> spreaderDetailGetVos = new ArrayList<>();
        for (InstructFormBed instructFormBed : instructFormBedList) {

            InstructSpreaderDetailGetVo detailGetVo = InstructSpreaderDetailGetVo.builder().build();
            //唛架任务id
            detailGetVo.setCropInstructFormMarkerPropId(markerProp.getId());
            detailGetVo.setCropInstructFormBedId(instructFormBed.getId());
            //数据填充
            detailGetVo.setModelId(markerProp.getModelId());
            detailGetVo.setModelCode(markerProp.getModelCode());


            detailGetVo.setArticleNo(instructFormBed.getArticleNo());

            //多色合裁的时候，颜色展示需要根据床次货号展示，因为床次货号可能和裁剪任务的货号不同
            detailGetVo.setColourDetails(Arrays.stream(instructFormBed.getArticleNo().split("/")).map(articleNoAndColorDetailsMap::get).distinct().collect(Collectors.joining("/")));
            detailGetVo.setColor(detailGetVo.getColourDetails());
            detailGetVo.setItemColor(Arrays.stream(instructFormBed.getArticleNo().split("/")).map(articleNoAndItemColorMap::get).distinct().collect(Collectors.joining("/")));
            detailGetVo.setArticleNoList(Arrays.stream(instructFormBed.getArticleNo().split("/")).toList());

//            detailGetVo.setArticleNo(markerProp.getArticleNo());
//            detailGetVo.setColourDetails(markerProp.getColourDetails());
//            detailGetVo.setItemColor(markerProp.getItemColour());

            detailGetVo.setPartCode(markerProp.getPartCode());
            detailGetVo.setCropCode(instructCropViewDto.getInstructCropCode());
            //物料颜色
            detailGetVo.setMaterialCode(markerProp.getMaterialCode());
            detailGetVo.setMaterialName(markerProp.getMaterialName());
            detailGetVo.setSuitModelCode(markerProp.getSuitModelCode());
            detailGetVo.setSuit(markerProp.getSuit());
            //床次
            detailGetVo.setBedNum(instructFormBed.getMarkerBedNum());
            List<InstructFormBedNum> formBedNums = bedNumGroup.get(instructFormBed.getId());
            //尺码配比、计划件数
            if (CollUtil.isNotEmpty(formBedNums)){
                //尺码匹配
                //3XL-5/L-5 拼接
                detailGetVo.setColorMeasures(formBedNums.stream().map(m -> m.getMeasures() + "-" + m.getSizeMarker()).collect(Collectors.joining("/")));
                //计划件数  (唛架层数 * 床次唛架数)
                detailGetVo.setPlannedQuantity(instructFormBed.getPlannedStorey() * formBedNums.stream().mapToInt(InstructFormBedNum::getSizeMarker).sum());
                //唛架
                detailGetVo.setMarkerProp(formBedNums.stream().mapToInt(InstructFormBedNum::getSizeMarker).sum());
                //尺码拼接
                detailGetVo.setMeasures(formBedNums.stream().map(InstructFormBedNum::getMeasures).collect(Collectors.joining("/")));
            }

            MarkerPropBedViewDto markerPropBedViewDto = propBedViewDtoMap.get(instructFormBed.getProductMarkerPropBedId());
            if (markerPropBedViewDto != null){
                //马克长度
                detailGetVo.setMarkerPropLength(markerPropBedViewDto.getMarkerPropLength());
                BigDecimal decimal = markerPropBedViewDto.getMarkerPropLength().divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
                detailGetVo.setActualYardLengthMarker(decimal);
            }else {
                detailGetVo.setMarkerPropLength(BigDecimal.ZERO);
            }
            //计划层数
            detailGetVo.setPlannedStorey(instructFormBed.getPlannedStorey());
            //计划用码量 (计划层数 * 马克长度)
            detailGetVo.setPlannedUsedMarker(detailGetVo.getMarkerPropLength().multiply(new BigDecimal(detailGetVo.getPlannedStorey())));
            //剩余拉布层数
            detailGetVo.setResidueStorey(instructFormBed.getSpreaderTorey() == null ? instructFormBed.getPlannedStorey() : instructFormBed.getPlannedStorey() - instructFormBed.getSpreaderTorey());
            //损耗
            detailGetVo.setActualLoss(markerPropViewDto.getCropLoss());
            //用码量

            //实际拉布层数
            detailGetVo.setSpreaderStorey(instructFormBed.getSpreaderTorey());
            //实际用码量
            if (detailGetVo.getSpreaderStorey() != null){
                detailGetVo.setUsedMarker(detailGetVo.getMarkerPropLength().multiply(new BigDecimal(detailGetVo.getSpreaderStorey())));
            }

            //拉布记录数据
            if (spreaderDetailMap.containsKey(instructFormBed.getId())){
                InstructSpreaderDetail spreaderDetail = spreaderDetailMap.get(instructFormBed.getId());
                //记录id
                detailGetVo.setId(spreaderDetail.getId());
                //隔纸数据
                detailGetVo.setSeparationPaper(spreaderDetail.getSeparationPaper());
                //实际拉布层数
                detailGetVo.setSpreaderStorey(spreaderDetail.getSpreaderStorey());
                //领料码数
                detailGetVo.setPickingMarker(spreaderDetail.getPickingMarker());
                //布头数量
                detailGetVo.setClothHeadNum(spreaderDetail.getClothHeadNum());
                //欠布数量
                detailGetVo.setUnderdistributionNum(spreaderDetail.getUnderdistributionNum());
                //仓库备注
                detailGetVo.setWarehouseMemo(spreaderDetail.getWarehouseMemo());
                //菲票备注
                detailGetVo.setPrintMemo(spreaderDetail.getPrintMemo());
            }
            //拉布状态
            detailGetVo.setSpreaderStatusName(SpreaderStatus.getNameByCode(instructFormBed.getSpreaderStatus().intValue()));
            //卷包明细数据
            List<InstructSpreaderDetailCloth> spreaderDetailClothList = spreaderDetailClothMap.get(instructFormBed.getId());
            if (CollUtil.isNotEmpty(spreaderDetailClothList)){
                List<InstructSpreaderDetailClothGetVo> clothGetVos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2VoList(spreaderDetailClothList);
                List<InstructSpreaderDetailClothGetVo> sortList = clothGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailClothGetVo::getRollsNumber)).toList();
                detailGetVo.setInstructSpreaderDetailClothList(sortList);
            }
            //幅宽设置(前端要求)
            detailGetVo.setWidth(modelBomErGetVo.getWidth());
            detailGetVo.setDetailSpreaderRealityEndTime(instructFormBed.getDetailSpreaderRealityEndTime());
            spreaderDetailGetVos.add(detailGetVo);
        }
        List<InstructSpreaderDetailGetVo> instructSpreaderDetailGetVos = spreaderDetailGetVos.stream().sorted(Comparator.comparing(InstructSpreaderDetailGetVo::getResidueStorey).reversed()).toList();



        //4、裁剪指令单款号信息
        //国家订单信息
        //左侧裁剪指令单信息--->暂时先写成这样子
        ObjectNode instructFormAllNode = JsonUtils.createJson();
//        instructFormAllNode.put("country",country);
        instructFormAllNode.put("id",markerProp.getId());
        instructFormAllNode.put("flowingId",markerProp.getFlowingId());
        instructFormAllNode.put("modelCode",instructCropViewDto.getModelCode());
        instructFormAllNode.put("modelId",instructCropViewDto.getModelId());
        instructFormAllNode.put("partCode",markerProp.getSelectPartCode());
//        instructFormAllNode.put("partCode",markerProp.getPartCode());
        instructFormAllNode.put("quarterDictionaryDetailName",instructCropViewDto.getQuarterDictionaryDetailName());
        instructFormAllNode.put("styleClassifyName",instructCropViewDto.getStyleClassifyName());
        instructFormAllNode.put("workshopId",markerProp.getWorkshopId());
        instructFormAllNode.put("workshopName",markerProp.getWorkshopName());
//        cropInstructFormGetVo.put("usedNumber",);
        instructFormAllNode.put("articleNo",markerProp.getArticleNo());
        instructFormAllNode.put("colourDetails",markerProp.getColourDetails());
        //国家
        instructFormAllNode.put("countryName",markerProp.getCountryName());
        instructFormAllNode.putPOJO("articleNoList", Arrays.stream(markerProp.getArticleNo().split("/")).toList());
        //返回数据处理
        InstructSpreaderDetailVo spreaderDetailVo = InstructSpreaderDetailVo.builder().build();
        spreaderDetailVo.setDetailList(instructSpreaderDetailGetVos);
        spreaderDetailVo.setModelBomErGetVo(modelBomErGetVo);
        spreaderDetailVo.setInstructFormAllNode(instructFormAllNode);
        spreaderDetailVo.setStartTime(markerProp.getSpreaderRealityStartTime());
        spreaderDetailVo.setEndTime(markerProp.getSpreaderRealityEndTime());
        return spreaderDetailVo;
    }

    private ModelBomErGetVo getModelBomErGetVo(HashMap<String, HashMap<String, String>> colorMapHashMap, InstructFormMarkerProp markerProp,HashMap<String, String> articleNoAndItemColorMap,HashMap<String, String> articleNoAndColorDetailsMap,MarkerPropViewDto markerPropViewDto) {
        ModelBomErGetVo modelBomErGetVo = ModelBomErGetVo.builder().build();
        if (CollUtil.isNotEmpty(colorMapHashMap)){
            //查询颜色
            Collection<HashMap<String, String>> hashMaps = colorMapHashMap.values();
            //查询物料对应的信息
            Optional<HashMap<String, String>> optionalMap = hashMaps.stream().findFirst();
            if (optionalMap.isPresent()){
                HashMap<String, String> hashMap = optionalMap.get();
                modelBomErGetVo.setMaterialName( hashMap.get("materialName"));
                modelBomErGetVo.setMaterialCode(hashMap.get("materialCode"));
                modelBomErGetVo.setWidth(hashMap.get("width"));
                modelBomErGetVo.setWeight(hashMap.get("weight"));
                modelBomErGetVo.setUnit(hashMap.get("unit"));
                modelBomErGetVo.setColor(markerProp.getColourDetails());
            }
            ModelBomQueryDto mb = ModelBomQueryDto.builder().modelId(markerProp.getModelId()).articleNoList(Arrays.stream(markerProp.getArticleNo().split("/")).toList()).eqPartCode(markerProp.getPartCode()).eqMaterialCode(modelBomErGetVo.getMaterialCode()).build();
            List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(mb);
            if (CollUtil.isNotEmpty(modelBomViewDtoList)){
                //bom的使用部位拼接
                String fabricSpecs = modelBomViewDtoList.stream().map(ModelBomViewDto::getUsedPart).collect(Collectors.joining("/"));
                modelBomErGetVo.setFabricSpecs(fabricSpecs);

                articleNoAndItemColorMap.putAll(modelBomViewDtoList.stream().collect(Collectors.toMap(ModelBomViewDto::getArticleNo, ModelBomViewDto::getItemColour)));
                articleNoAndColorDetailsMap.putAll(modelBomViewDtoList.stream().collect(Collectors.toMap(ModelBomViewDto::getColourArticleNo, ModelBomViewDto::getColourDetails)));
            }
            //如果唛架单独设置唛架单位了，使用唛架单位
            if (StrUtil.isNotBlank(markerPropViewDto.getUnit())){
                modelBomErGetVo.setUnit(markerPropViewDto.getUnit());
            }

        }
        return modelBomErGetVo;
    }

    private Map<String, List<InstructSpreaderDetailCloth>> getSpreaderDetailClothMap(InstructFormMarkerProp markerProp) {
        Map<String, List<InstructSpreaderDetailCloth>> spreaderDetailClothMap;
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).build());
        if (CollUtil.isNotEmpty(spreaderDetailCloths)){
            spreaderDetailClothMap = spreaderDetailCloths.stream().collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getCropInstructFormBedId));
        }else {
            spreaderDetailClothMap = new HashMap<>();
        }
        return spreaderDetailClothMap;
    }

    private Map<String, MarkerPropBedViewDto> getStringMarkerPropBedViewDtoMap(List<InstructFormBed> instructFormBedList) {
        Map<String, MarkerPropBedViewDto> propBedViewDtoMap;
        List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().idList(instructFormBedList.stream().map(InstructFormBed::getProductMarkerPropBedId).collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(markerPropBedViewDtos)){
            propBedViewDtoMap = markerPropBedViewDtos.stream().collect(Collectors.toMap(MarkerPropBedViewDto::getId, Function.identity()));
        }else {
            propBedViewDtoMap = new HashMap<>();
        }
        return propBedViewDtoMap;
    }

    private Map<String, InstructSpreaderDetail> getInstructSpreaderDetailMap(InstructFormMarkerProp markerProp) {
        Map<String, InstructSpreaderDetail> spreaderDetailMap;
        List<InstructSpreaderDetail> spreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).build());
        if (CollUtil.isNotEmpty(spreaderDetails)){
            spreaderDetailMap = spreaderDetails.stream().collect(Collectors.toMap(InstructSpreaderDetail::getCropInstructFormBedId, Function.identity(), (k1, k2) -> k2));
        }else {
            spreaderDetailMap = new HashMap<>();
        }
        return spreaderDetailMap;
    }

    /**
     * 保存拉布记录
     * @param spreaderDetailAddDtos
     * @return
     */
    @Override
    public Boolean saveAndCompleteByFormMarkerProp(List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos) {


        //校验传入的参数是否整
        if (CollUtil.isEmpty(spreaderDetailAddDtos) || StrUtil.isBlank(spreaderDetailAddDtos.get(0).getCropInstructFormMarkerPropId())){
            throw new ServiceException("保存拉布详情数据未传,或者任务分配主键未传:cropInstructFormMarkerPropId");
        }

        //查询裁剪任务床次(过滤出非 完成拉布的数据)
        List<InstructFormBed> filterInstructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto
                .builder()
                .cropInstructFormMarkerPropId(spreaderDetailAddDtos.get(0).getCropInstructFormMarkerPropId())
                .build());
        List<String> filterSaveBedIdList = filterInstructFormBeds.stream()
                .filter(f -> !f.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue()))
                .map(InstructFormBed::getId)
                .toList();


        //有id的不继续保存
        List<InstructSpreaderDetailAddDto> detailAddDtos = spreaderDetailAddDtos.stream()
                .filter(f -> filterSaveBedIdList.contains(f.getCropInstructFormBedId())).toList();
        if (CollUtil.isEmpty(detailAddDtos)){
            throw new ServiceException("没有待拉布的床次数据,已拉布的不处理");
        }
        //裁剪任务id
        String cropInstructFormMarkerPropId = detailAddDtos.get(0).getCropInstructFormMarkerPropId();
        //查询任务唛架布种
        InstructFormMarkerProp formMarkerProp = instructFormMarkerPropBiz.queryById(cropInstructFormMarkerPropId);
        if (formMarkerProp.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())){
            throw new ServiceException("裁剪任务已拉布,请退出刷新");
        }

        //查询该任务对应的货号和颜色
        List<String> articleNoList = Arrays.stream(formMarkerProp.getArticleNo().split("/")).toList();
        List<ModelColourGroupViewDto> colourGroupViewDtos = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().oldArticleNoList(articleNoList).build());
        Map<String, String> colorMap = colourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getOldArticleNo, ModelColourGroupViewDto::getColourDetails, (k1, k2) -> k2));


        //查询历史已经部分拉布过的数据(过滤需要处理的分组数据)
        Map<String, List<String>> spreaderDetailIdGroup = getSpreaderDetailIdGroup(detailAddDtos);

        //遍历保存拉布明细
        for (InstructSpreaderDetailAddDto spreaderDetailAddDto : detailAddDtos) {

            //拉布为null 或 为0  不进行处理
            if (spreaderDetailAddDto.getSpreaderStorey() == null || spreaderDetailAddDto.getSpreaderStorey() == 0){
                continue;
            }
            //卷包保存
            if (CollUtil.isEmpty(spreaderDetailAddDto.getSpreaderDetailClothList())){
                throw new ServiceException("卷包明细必填");
            }

            //如果查询不到不做处理，因为可能被拉布多裁合扣减了
            InstructFormBed instructFormBed = instructFormBedBiz.queryById(spreaderDetailAddDto.getCropInstructFormBedId());
            if (instructFormBed == null){
                continue;
            }
            //处理新增卷包或者修改卷包
            handleAddOrUpdateDetailCloth(spreaderDetailAddDto, spreaderDetailIdGroup, formMarkerProp,colorMap,instructFormBed);

            //更新床次数据
            InstructFormBed updateInstructFormBed = InstructFormBed.builder()
                    .detailSpreaderRealityStartTime(LocalDateTime.now())
                    .id(spreaderDetailAddDto.getCropInstructFormBedId())
                    .plannedStorey(spreaderDetailAddDto.getPlannedStorey())
                    .spreaderTorey(spreaderDetailAddDto.getSpreaderStorey())
                    .build();
            //更新床次拉布状态
            if (spreaderDetailAddDto.getPlannedStorey() <= spreaderDetailAddDto.getSpreaderStorey()){
                //已拉布
                updateInstructFormBed.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
                //已拉布状态---> 更新拉布完成时间
                updateInstructFormBed.setDetailSpreaderRealityEndTime(LocalDateTime.now());
            }else {
                //部分拉布 (实际拉布小于计划拉布状态为部分拉布)
                updateInstructFormBed.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue());
            }
            instructFormBedBiz.updateById(updateInstructFormBed);
        }

        //查询任务(设置拉布状态是部分拉布或者全部拉布),更新任务为全部拉布信息
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(formMarkerProp.getId()).build());
        long notWaitPreaderCount = instructFormBeds.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())).count();
        if (instructFormBeds.size() == notWaitPreaderCount){
            //裁剪任务更新状态
            InstructFormMarkerProp markerProp = InstructFormMarkerProp.builder()
                    .id(formMarkerProp.getId())
                    .spreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue())
                    //完成拉布，更新完成时间
                    .spreaderRealityEndTime(LocalDateTime.now())
                    .build();
            //时间更新
            if (formMarkerProp.getSpreaderRealityStartTime() == null){
                markerProp.setSpreaderRealityStartTime(LocalDateTime.now());
            }

            //更新裁剪任务为已拉布
            instructFormMarkerPropBiz.updateById(markerProp);
        }else if (formMarkerProp.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())){
            //裁剪任务为部分拉布
            instructFormMarkerPropBiz.updateById(InstructFormMarkerProp.builder()
                    .id(formMarkerProp.getId())
                    //部分拉布更新开始时间
                    .spreaderRealityStartTime(LocalDateTime.now())
                    .spreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue())
                    .build());
        }

        return true;
    }

    /**
     * 添加卷包行数计算
     * @param clothGetVo
     * @return
     */
    @Override
    public InstructSpreaderDetailClothGetVo calculateSpreaderDetailCloth(InstructSpreaderDetailClothGetVo clothGetVo) {

        //实际用码量计算
        BigDecimal clothUsedMarker = clothGetVo.getClothUsedMarker();
        if (StrUtil.isNotBlank(clothGetVo.getUnit()) && clothGetVo.getActualYardLength() != null && clothGetVo.getClothSpreaderStorey() != null){
            if ("M".equals(clothGetVo.getUnit())){
                // 唛架实际长度 * 实际拉布层数
                clothUsedMarker = clothGetVo.getActualYardLength()
                        .multiply(BigDecimal.valueOf(clothGetVo.getClothSpreaderStorey()));
            }else if ("Y".equals(clothGetVo.getUnit())){
                // 唛架实际长度 * 实际拉布层数 / 0.9144

                clothUsedMarker = clothGetVo.getActualYardLength()
                        .multiply(BigDecimal.valueOf(clothGetVo.getClothSpreaderStorey()))
                        .divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);;
            }else if ("KG".equals(clothGetVo.getUnit())){
                clothUsedMarker = clothGetVo.getActualYardLength()
                        .multiply(BigDecimal.valueOf(clothGetVo.getClothSpreaderStorey()));
                // 唛架实际长度 * 实际拉布层数 * 实际幅宽 * 克重 / 1000

                //幅宽
                if (clothGetVo.getActualWidth() != null) {
                    clothUsedMarker = clothUsedMarker.multiply(clothGetVo.getActualWidth());
                }
                //克重
                if (StrUtil.isNotBlank(clothGetVo.getWeight())) {
//                    clothUsedMarker = clothUsedMarker.multiply(new BigDecimal(clothGetVo.getWeight()).divide(new BigDecimal("1000")));
                    clothUsedMarker = clothUsedMarker.multiply(new BigDecimal(clothGetVo.getWeight()));
                }
            }
            clothGetVo.setClothUsedMarker(clothUsedMarker);
        }

        //实际码数计算(实际长度/ 0.9144)
        if (clothGetVo.getActualYardLength() != null){
            BigDecimal decimal = clothGetVo.getActualYardLength().divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
            clothGetVo.setActualYardLengthMarker(decimal);
        }

        //欠布数量 （实际用料数 + 布头数量） - 领料数据
        if (clothGetVo.getClothUsedMarker() != null && clothGetVo.getClothHeadNum() != null && clothGetVo.getClothPickingMarker() != null){
            clothGetVo.setClothUnderdistributionNum(clothGetVo.getClothUsedMarker().add(clothGetVo.getClothHeadNum()).subtract(clothGetVo.getClothPickingMarker()));
        }

        return clothGetVo;
    }

    private Map<String, List<String>> getSpreaderDetailIdGroup(List<InstructSpreaderDetailAddDto> detailAddDtos) {
        Map<String, List<String>> spreaderDetailIdGroup = new HashMap<>();
        List<String> detailIdList = detailAddDtos.stream().map(InstructSpreaderDetailAddDto::getId).toList();
        if (CollUtil.isNotEmpty(detailIdList)){
            List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto
                    .builder()
                    .instructSpreaderDetailIdList(detailIdList)
                    .build());
            if (CollUtil.isNotEmpty(spreaderDetailCloths)){
                Map<String, List<String>> map = spreaderDetailCloths.stream()
                        .collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getInstructSpreaderDetailId, Collectors.mapping(InstructSpreaderDetailCloth::getId, Collectors.toList())));
                spreaderDetailIdGroup.putAll( map);
            }
        }
        return spreaderDetailIdGroup;
    }

    private void handleAddOrUpdateDetailCloth(InstructSpreaderDetailAddDto spreaderDetailAddDto, Map<String, List<String>> spreaderDetailIdGroup, InstructFormMarkerProp formMarkerProp,Map<String, String> colorMap,InstructFormBed instructFormBed) {


        //过滤拉布层数大于0的
        List<InstructSpreaderDetailClothAddDto> spreaderDetailClothAddDtos = spreaderDetailAddDto.getSpreaderDetailClothList().stream().filter(f -> f.getClothSpreaderStorey() != null && f.getClothSpreaderStorey() > 0).toList();
        if (CollUtil.isEmpty(spreaderDetailClothAddDtos)){
            throw new ServiceException("请选择拉布层数大于0");
        }
        spreaderDetailAddDto.setSpreaderDetailClothList(spreaderDetailClothAddDtos);


        //如果计划层数小于 拉布总层数
        int sum = spreaderDetailAddDto.getSpreaderDetailClothList().stream().mapToInt(InstructSpreaderDetailClothAddDto::getClothSpreaderStorey).sum();
        //计算扣减层数
        if (spreaderDetailAddDto.getPlannedStorey() < sum){
            //处理超出层数扣减
            handleExceedStorey(spreaderDetailAddDto, instructFormBed, sum);
        }


        //编辑部分拉布数据
        if (StrUtil.isNotBlank(spreaderDetailAddDto.getId())){
            //编辑拉布详情
            InstructSpreaderDetailModifyDto detailModifyDto = BeanUtil.copyProperties(spreaderDetailAddDto, InstructSpreaderDetailModifyDto.class);
            instructSpreaderDetailBiz.update(detailModifyDto);

            //明细id
            List<String> detailClothIdList = spreaderDetailIdGroup.get(spreaderDetailAddDto.getId());

            //卷包编号起始数据
            AtomicInteger clothCodeStartNumAto = new AtomicInteger(0);
            //新增卷包明细数据
            List<InstructSpreaderDetailClothAddDto> detailClothAddDtos = new ArrayList<>();
            //修改卷包明细数据
            List<InstructSpreaderDetailCloth> detailClothModifyDtos = new ArrayList<>();


            spreaderDetailAddDto.getSpreaderDetailClothList().forEach(f ->{

                //卷包颜色设置
                if (StrUtil.isBlank(f.getArticleNoItem())){
                    f.setArticleNoItem(spreaderDetailAddDto.getArticleNo());
                    f.setColourItem(spreaderDetailAddDto.getColor());
                }else {
                    f.setColourItem(colorMap.get(f.getArticleNoItem()));
                }

                if (StrUtil.isNotBlank(f.getId())){
                    //需要删除的层数数据
                    detailClothIdList.remove(f.getId());
                    InstructSpreaderDetailCloth detailClothModifyDto = BeanUtil.copyProperties(f, InstructSpreaderDetailCloth.class);
                    detailClothModifyDtos.add(detailClothModifyDto);
                }else {
                    f.setInstructSpreaderDetailId(spreaderDetailAddDto.getId());
                    f.setCropInstructFormMarkerPropId(spreaderDetailAddDto.getCropInstructFormMarkerPropId());
                    f.setCropInstructFormBedId(spreaderDetailAddDto.getCropInstructFormBedId());
                    f.setBedNum(spreaderDetailAddDto.getBedNum());
                    //编号
                    String clothCode = (clothCodeStartNumAto.get() + 1) + "-" + (clothCodeStartNumAto.get() + f.getClothSpreaderStorey());
                    f.setClothCode(clothCode);
                    detailClothAddDtos.add(f);
                }

                //设置下一个编号起始数据赋值
                clothCodeStartNumAto.set(clothCodeStartNumAto.get() + f.getClothSpreaderStorey());
            });

            Boolean batchSpreaderDetailClothFlg = true;
            //处理需要更新的数据
            if (CollUtil.isNotEmpty(detailClothIdList)){
                UpdateWrapper<InstructSpreaderDetailCloth> updateWrapper = new UpdateWrapper<>();
                updateWrapper.set("del_flag", Boolean.TRUE);
                updateWrapper.set("update_time", LocalDateTime.now());
                updateWrapper.set("updater", LoginHelper.getUserId());
                updateWrapper.set("update_name", LoginHelper.getNickname());
                updateWrapper.in("id", detailClothIdList);
                batchSpreaderDetailClothFlg = instructSpreaderDetailClothBiz.update(updateWrapper);
            }
            if (CollUtil.isNotEmpty(detailClothAddDtos)){
                batchSpreaderDetailClothFlg = instructSpreaderDetailClothBiz.batchAdd(detailClothAddDtos);
            }
            if (CollUtil.isNotEmpty(detailClothModifyDtos)){
                batchSpreaderDetailClothFlg = instructSpreaderDetailClothBiz.updateBatchById(detailClothModifyDtos);
            }
            if (!batchSpreaderDetailClothFlg){
                throw new ServiceException("保存卷布失败");
            }

        }else {
            //拉布机保存 (todo 这里不一定保存这个，得从pad哪里的拉布机进来就是那一个)
            spreaderDetailAddDto.setSpreaderName(formMarkerProp.getSpreaderNameJoin());
            spreaderDetailAddDto.setSpreaderId(formMarkerProp.getSpreaderCodeJoin());
            spreaderDetailAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            //保存拉布明细
            instructSpreaderDetailBiz.add(spreaderDetailAddDto);

            //卷包编号起始数据
            AtomicInteger clothCodeStartNumAto = new AtomicInteger(0);
            spreaderDetailAddDto.getSpreaderDetailClothList().forEach(f ->{

                //卷包颜色设置
                if (StrUtil.isBlank(f.getArticleNoItem())){
                    f.setArticleNoItem(formMarkerProp.getArticleNo());
                    f.setColourItem(formMarkerProp.getColourDetails());
                }else {
                    f.setColourItem(colorMap.get(f.getArticleNoItem()));
                }


                f.setInstructSpreaderDetailId(spreaderDetailAddDto.getId());
                f.setCropInstructFormMarkerPropId(spreaderDetailAddDto.getCropInstructFormMarkerPropId());
                f.setCropInstructFormBedId(spreaderDetailAddDto.getCropInstructFormBedId());
                f.setBedNum(spreaderDetailAddDto.getBedNum());
                //编号
                String clothCode = (clothCodeStartNumAto.get() + 1) + "-" + (clothCodeStartNumAto.get() + f.getClothSpreaderStorey());
                f.setClothCode(clothCode);
                //设置下一个编号起始数据赋值
                clothCodeStartNumAto.set(clothCodeStartNumAto.get() + f.getClothSpreaderStorey());
            });
            Boolean batchSpreaderDetailClothFlg = instructSpreaderDetailClothBiz.batchAdd(spreaderDetailAddDto.getSpreaderDetailClothList());
            if (!batchSpreaderDetailClothFlg){
                throw new ServiceException("保存卷布失败");
            }
        }
    }

    private void handleExceedStorey(InstructSpreaderDetailAddDto spreaderDetailAddDto, InstructFormBed instructFormBed, int sum) {
        //查询当前床次唛架下具体的床次以及明细数据(先查询全部)
        List<MarkerPropBedNumViewDto> propBedNumViewDtos = markerPropBedNumClient.queryList(MarkerPropBedNumQueryDto.builder().propId(instructFormBed.getProductMarkerPropId()).build());
        Map<String, List<MarkerPropBedNumViewDto>> bedIdAndNumGroup = propBedNumViewDtos.stream().collect(Collectors.groupingBy(MarkerPropBedNumViewDto::getPropBedId));
        //查询匹配床次
        List<MarkerPropBedNumViewDto> markerPropBedNumViewDtos = bedIdAndNumGroup.get(instructFormBed.getProductMarkerPropBedId());
        String measuresAndSizeMakerFilter = markerPropBedNumViewDtos.stream().map(m -> m.getMeasures() + "/" + m.getSizeMaker()).sorted().collect(Collectors.joining(","));

        //过滤其他相同唛架的床次
        List<String> bedIdList = new ArrayList<>();
        bedIdAndNumGroup.forEach((bedId, bedNumList) -> {
            String measuresAndSizeMakerJoin = bedNumList.stream().map(m -> m.getMeasures() + "/" + m.getSizeMaker()).sorted().collect(Collectors.joining(","));
            if (measuresAndSizeMakerFilter.equals(measuresAndSizeMakerJoin) && !bedId.equals(instructFormBed.getProductMarkerPropBedId())){
                bedIdList.add(bedId);
            }
        });
        if (CollUtil.isEmpty(bedIdList)){
            throw new ServiceException("没有多余相同床次唛架可扣减");
        }

        //只查询已经下发的床次
        ArrayList<String> allBedIdList = new ArrayList<>(bedIdList);
        //将已下发和自己查询出来
        allBedIdList.add(instructFormBed.getProductMarkerPropBedId());
        List<MarkerPropBedViewDto> markerPropBedViewList = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().idList(allBedIdList).cropPushStatus(Boolean.TRUE).build());
        if (CollUtil.isEmpty(markerPropBedViewList)){
            throw new ServiceException("多余可扣减相同床次未下发");
        }
        Map<String, MarkerPropBedViewDto> markerPropBedViewDtoMap = markerPropBedViewList.stream().collect(Collectors.toMap(MarkerPropBedViewDto::getId, Function.identity()));


        //超出的层数
//        int exceedStorey = sum - spreaderDetailAddDto.getPlannedStorey();

        AtomicInteger exceedStorey = new AtomicInteger(sum - spreaderDetailAddDto.getPlannedStorey());

        //需要删除的床次
        List<String> deleteFormBedIdList = new ArrayList<>();
        //需要修改的床次
        List<InstructFormBed> updateFormBedList = new ArrayList<>();
        //待删除的唛架床次
        List<String> deleteMarkerBedList = new ArrayList<>();
        //待修改的唛架床次
        List<MarkerPropBedModifyDto> bedMarkerModifyDtos = new ArrayList<>();
        //修改的唛架床次详情
        List<MarkerPropBedNumModifyDto> bedNumModifyDtoList = new ArrayList<>();

        //先查询处理已下发同唛架的床次(只查询已下发的床次)
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder()
//                    .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                .productMarkerPropBedIdList(bedIdList)
                .productMarkerPropId(instructFormBed.getProductMarkerPropId())
                .build());
        if (CollUtil.isNotEmpty(instructFormBeds)){
            //过滤未拉布的床次
            List<InstructFormBed> waitFormBeds = instructFormBeds.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())).toList();
            if (CollUtil.isNotEmpty(waitFormBeds)){
                //按照床次最大先扣减(id倒序排序即可)
                List<InstructFormBed> formBeds = waitFormBeds.stream().sorted(Comparator.comparing(InstructFormBed::getProductMarkerPropBedId).reversed()).toList();

                //遍历待拉布床次，扣减数量
                for (InstructFormBed formBed : formBeds) {

                    if (exceedStorey.get() == 0){
                        //超出层数小于0不做处理
                        break;
                    }else if (formBed.getPlannedStorey() > exceedStorey.get()){
                        //如果计划床次大于超出直接扣减
                        int storey = formBed.getPlannedStorey() - exceedStorey.get();
                        InstructFormBed updateFormBed = InstructFormBed.builder().id(formBed.getId()).plannedStorey(storey).build();
                        //任务床次更改
                        updateFormBedList.add(updateFormBed);


                        handleSetUpdateStorey(formBed, updateFormBed.getPlannedStorey(), markerPropBedViewDtoMap, bedMarkerModifyDtos, bedIdAndNumGroup, bedNumModifyDtoList);

                        exceedStorey.set(0);
                    }else {
                        //删除床次
                        deleteFormBedIdList.add(formBed.getId());
                        deleteMarkerBedList.add(formBed.getProductMarkerPropBedId());

                        exceedStorey.set(exceedStorey.get() - formBed.getPlannedStorey());
                    }
                }
            }
        }


        //后面需求更改为 只能针对已经下发的床次，这里不错需求处理了
//        //查询待下发的床次(依次扣减待下发床次层数)
//        if (exceedStorey.get() > 0){
////            MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().idList(bedIdList).cropPushStatus(Boolean.FALSE).build();
////            List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(propBedQueryDto);
//
//            List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedViewList.stream().filter(f -> !f.getCropPushStatus()).toList();
//            if (CollUtil.isNotEmpty(markerPropBedViewDtos)){
//                //查询待下发的床次进行扣减层数
//                List<MarkerPropBedViewDto> propBedViewDtos = markerPropBedViewDtos.stream().sorted(Comparator.comparing(MarkerPropBedViewDto::getId).reversed()).toList();
//
//                //遍历待拉布床次，扣减数量
//                for (MarkerPropBedViewDto formBed : propBedViewDtos) {
//
//                    if (formBed.getStorey() > exceedStorey.get()){
//                        //如果计划床次大于超出直接扣减
//                        int storey = formBed.getStorey() - exceedStorey.get();
//                        //床次层数更改
//                        bedMarkerModifyDtos.add(MarkerPropBedModifyDto.builder()
//                                .id(formBed.getId())
//                                .storey(storey)
//                                .clothUsage(formBed.getMarkerPropLength().multiply(new BigDecimal(storey)))
//                                .build());
//                        //床次详情更改
//                        List<MarkerPropBedNumViewDto> bedNumViewDtos = bedIdAndNumGroup.get(formBed.getId());
//                        List<MarkerPropBedNumModifyDto> bedNumModifyDtos = bedNumViewDtos.stream().map(m -> {
//                            return MarkerPropBedNumModifyDto.builder().id(m.getId()).quality((long) storey * m.getSizeMaker()).build();
//                        }).toList();
//                        bedNumModifyDtoList.addAll(bedNumModifyDtos);
//
//                        exceedStorey.set(0);
//                        break;
//                    }else {
//                        //删除床次
//                        deleteMarkerBedList.add(formBed.getId());
//                        exceedStorey.set(exceedStorey.get() - formBed.getStorey());
//                        break;
//                    }
//                }
//            }
//        }


        handleSetUpdateStorey(instructFormBed, sum, markerPropBedViewDtoMap, bedMarkerModifyDtos, bedIdAndNumGroup, bedNumModifyDtoList);


        //处理多拉布删除或者更新
        handleExceedUpdateAndDelete(exceedStorey, deleteFormBedIdList, updateFormBedList, bedMarkerModifyDtos, deleteMarkerBedList, bedNumModifyDtoList);

        spreaderDetailAddDto.setPlannedStorey(sum);
    }

    private static void handleSetUpdateStorey(InstructFormBed instructFormBed, int sum, Map<String, MarkerPropBedViewDto> markerPropBedViewDtoMap, List<MarkerPropBedModifyDto> bedMarkerModifyDtos, Map<String, List<MarkerPropBedNumViewDto>> bedIdAndNumGroup, List<MarkerPropBedNumModifyDto> bedNumModifyDtoList) {
        MarkerPropBedViewDto markerPropBedViewDto = markerPropBedViewDtoMap.get(instructFormBed.getProductMarkerPropBedId());
        //唛架床次更改
        bedMarkerModifyDtos.add(MarkerPropBedModifyDto.builder()
                .id(instructFormBed.getProductMarkerPropBedId())
                .storey(sum)
                .clothUsage(markerPropBedViewDto.getMarkerPropLength().multiply(new BigDecimal(sum)))
                .build());

        //床次详情更改
        List<MarkerPropBedNumViewDto> bedNumViewDtos = bedIdAndNumGroup.get(markerPropBedViewDto.getId());
        List<MarkerPropBedNumModifyDto> bedNumModifyDtos = bedNumViewDtos.stream().map(m -> {
            return MarkerPropBedNumModifyDto.builder().id(m.getId()).quality((long) sum * m.getSizeMaker()).build();
        }).toList();
        bedNumModifyDtoList.addAll(bedNumModifyDtos);
    }

    private void handleExceedUpdateAndDelete(AtomicInteger exceedStorey, List<String> deleteFormBedIdList, List<InstructFormBed> updateFormBedList, List<MarkerPropBedModifyDto> bedMarkerModifyDtos, List<String> deleteMarkerBedList, List<MarkerPropBedNumModifyDto> bedNumModifyDtoList) {
        //多余床次层数扣减失败
        if (exceedStorey.get() > 0){
            throw new ServiceException("多余床次层数扣减失败,剩余"+ exceedStorey +"未扣减成功");
        }

        if (CollUtil.isNotEmpty(deleteFormBedIdList)){
            instructFormBedBiz.removeBatchByIds(deleteFormBedIdList);
        }
        if (CollUtil.isNotEmpty(updateFormBedList)){
            instructFormBedBiz.updateBatchById(updateFormBedList);
        }

        //删除或者修改床次层数
        if (CollUtil.isNotEmpty(bedMarkerModifyDtos) || CollUtil.isNotEmpty(deleteMarkerBedList) || CollUtil.isNotEmpty(bedNumModifyDtoList)){
            MarkerPropBedModifyDto propBedModifyDto = MarkerPropBedModifyDto.builder()
                    .idList(deleteMarkerBedList)
                    .bedMarkerModifyDtoList(bedMarkerModifyDtos)
                    .bedNumMarkerModifyDtoList(bedNumModifyDtoList)
                    .build();
            markerPropBedClient.deleteAndDeductBedStorey(propBedModifyDto);
        }
    }
}
