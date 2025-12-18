package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.ClassMeteClient;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.client.InstructSpreaderDetailClient;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.third.client.ThirdAtDingTalkClient;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkRobotMessage;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.CropPlanMapper;
import com.cnatii.mom.product.mapper.CropPlanTimesDetailMapper;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.input.CropPlanRestockDetailsPostVo;
import com.cnatii.mom.product.vo.input.CropPlanRestockPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪计划主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class CropPlanServiceImpl implements CropPlanService {

    @Resource
    private CropPlanBiz biz;

    @Resource
    private CropPlanTimesService timesService;

    @Resource
    private CropPlanTimesBiz timesBiz;

    @Resource
    private CropPlanTimesDetailBiz timesDetailBiz;

    @Resource
    private ModelService modelService;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelColourGroupService modelColourGroupService;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private ModelBomService modelBomService;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Resource
    private InstructSpreaderDetailClient instructSpreaderDetailClient;

    @Resource
    private ClassMeteClient classMeteClient;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private InstructFormCropInfoBiz instructFormCropInfoBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;


    @Resource
    private MarkerPropBiz markerPropBiz;

    @Resource
    private MarkerPropBatchBiz markerPropBatchBiz;

    @Resource
    private MarkerPropBedBiz markerPropBedBiz;

    @Resource
    private MarkerPropBedService markerPropBedService;

    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;

    @Resource
    private DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Resource
    private MessagePushServce messagePushServce;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private ModelWorkshopCourseBiz modelWorkshopCourseBiz;

    @Resource
    private ModelWorkshopTimeBiz modelWorkshopTimeBiz;

    @Resource
    private ModelPartBiz modelPartBiz;

    @Resource
    private MessageClient messageClient;

    @Resource
    private RestockPlanDetailBiz restockPlanDetailBiz;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private ThirdAtDingTalkClient atDingTalkClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    private final String OVERSEAS = "海外";
    private static final List<Character> REPLACEMENT_LETTERS = Arrays.asList('1', '2', '3', '4', '5');

    private static final BigDecimal ONE = BigDecimal.ONE;


    /**
     * 创建一个裁剪计划(ps.提供给工作指令单的新增方法，裁剪计划管理页面是没有新增的。)
     * 裁剪中的任务自动生成。
     * 必传字段：款式主键，通用损耗，工作指令单主键，工作制令单号
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createEmptyCropPlan(ProductCropPlanAddDto addDto) {
        if (StrUtil.isBlank(addDto.getModelId())) {
            throw new ServiceException("没有关联上款式");
        }
        //获取工作指令单信息
        InstructForm instructForm = instructFormBiz.queryById(addDto.getInstructFormId());
        //用工作指令单号去做查询，如果存在裁剪指令单，则报错
        if (instructForm == null) {
            throw new ServiceException("对应的工作指令单数据找不到，数据异常");
        }
        //工作指令单款式设置信息
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(addDto.getInstructFormId()).build());
        //获取唛架信息
        List<MarkerProp> markerPropsList = markerPropBiz.queryList(MarkerPropQueryDto.builder().eqBatchId(instructSettingSort.getMarkerPropBatchId()).build());

        Map<String, Set<String>> markerPropPartCodeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(markerPropsList)){
            markerPropPartCodeMap = markerPropsList.stream().collect(Collectors.groupingBy(MarkerProp::getArticleNo, Collectors.mapping(MarkerProp::getPartCode, Collectors.toSet())));
        }
        //查询bom数据
        Map<String, ModelBom> modelBomMap = new HashMap<>();
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(instructSettingSort.getModelId()).build());
        if (CollUtil.isNotEmpty(modelBomList)) {
            modelBomMap = modelBomList.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));
        }
        // 查询bom明细数据
        Map<String, List<String>> modelBomItemColourPartCodeGroup = getModelBomItemColourPartCodeGroup(instructSettingSort, modelBomMap);

        // 校验货号唛架布种在bom中是否存在
        markerPropPartCodeMap.forEach((articleNo, partCodeSet) -> {
            List<String> partCodeList = new ArrayList<>();
            if (modelBomItemColourPartCodeGroup.containsKey(articleNo)){
                List<String> bomPartCodeList = modelBomItemColourPartCodeGroup.get(articleNo);
                for (String s : partCodeSet) {
                    if (!bomPartCodeList.contains(s)){
                        partCodeList.add(s);
                    }
                }
            }
            if (CollUtil.isNotEmpty(partCodeList)){
                throw new ServiceException("唛架货号：" + articleNo + " 对应的部件代码：" + StringUtils.join(partCodeList,",") + " 不在bom中，请检查");
            }
        });

        //反查通用损耗
        ModelViewDto modelViewDto = modelService.queryById(addDto.getModelId());
        //校验套装主身布种是否重复
        checkArticleNoIndexPartCodeRepeat(addDto, modelViewDto);
        addDto.setGeneralLoss(modelViewDto.getCommonLoss());
        log.info("裁剪指令单:{}", JSONUtil.toJsonStr(instructForm));

        addDto.setCropCode(getCropNumber());
        addDto.setInstructFormCode(instructForm.getInstructFormCode());
        addDto.setStatus(CropPlanStatus.WAIT_DISTRIBUTE.getCode());
        addDto.setUpdater(addDto.getCreator());
        addDto.setUpdateName(addDto.getCreateName());
        addDto.setCreateTime(LocalDateTime.now());
        addDto.setUpdateTime(LocalDateTime.now());
        //获取裁剪计划主键
        String cropId = biz.add(addDto);
        if (StrUtil.isBlank(cropId)) {
            throw new ServiceException("服务异常，裁剪计划主键获取失败。");
        }
        //批量插入的列表
        List<ProductCropPlanTimesDetailAddDto> batchAddList = new ArrayList<>();


        //工作指令单款式设置信息
//        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(addDto.getInstructFormId()).build());
        //工作指令单订单信息
//        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());

        //获取工作指令单裁剪信息
        List<InstructFormCropInfo> instructFormCropInfoList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(instructForm.getId()).build());
        //获取工作指令单裁剪信息对应的顺序号
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().trainNextStatus(Boolean.FALSE).eqInstructFormId(instructForm.getId()).build());

        //先将工作指令单的信息写入批量插入的列表中


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(addDto.getModelId()).build());


        AtomicInteger flowingIdInteger = new AtomicInteger(1);
        insertInstructCropInfo(modelViewDto, cropId, batchAddList, instructFormCropInfoList, instructFormCropSorts, addDto, flowingIdInteger, instructSettingSort, articleNoIndexPartCode);

//        //获取唛架信息
//        List<MarkerProp> markerPropsList = markerPropBiz.queryList(MarkerPropQueryDto.builder().eqBatchId(instructSettingSort.getMarkerPropBatchId()).build());
        List<MarkerProp> markerProps = markerPropsList.stream().filter(markerProp -> !articleNoIndexPartCode.getOrDefault(markerProp.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(markerProp.getPartCode())).toList();
        if (CollUtil.isNotEmpty(markerProps) && !markerProps.isEmpty()) {
            List<String> propIdList = markerProps.stream().map(MarkerProp::getId).toList();
            //获取唛架床次信息
            List<MarkerPropBedViewDto> bedViewDtoList = markerPropBedService.queryList(MarkerPropBedQueryDto.builder().propIdList(propIdList).build());
            //写入唛架的数据
//            insertMarkerInfo(instructSettingOrders, markerProps, bedViewDtoList, modelViewDto, batchAddList, instructSettingSort, cropId, addDto,flowingIdInteger);
            insertMarkerInfoNew(instructFormCropSorts, markerProps, bedViewDtoList, modelViewDto, batchAddList, cropId, addDto, flowingIdInteger, articleNoIndexPartCode);
        }


        return timesDetailBiz.batchAdd(batchAddList);
    }

    private Map<String, List<String>> getModelBomItemColourPartCodeGroup(InstructSettingSort instructSettingSort, Map<String, ModelBom> modelBomMap) {
        Map<String, List<String>> modelBomItemColourPartCodeGroup = new HashMap<>();
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(instructSettingSort.getModelId()).build());
        if (CollUtil.isNotEmpty(modelBomItems)){
            Map<String, List<ModelBomItem>> modelBomItemColourArticleNoGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getColourArticleNo));
            Map<String, ModelBom> finalModelBomMap = modelBomMap;
            modelBomItemColourArticleNoGroup.forEach((colourArticleNo, list) -> {
                Set<String> partCodeSet = new HashSet<>();
                for (ModelBomItem modelBomItem : list) {
                    if (finalModelBomMap.containsKey(modelBomItem.getModelBomId())){
                        ModelBom modelBom = finalModelBomMap.get(modelBomItem.getModelBomId());
                        if (StrUtil.isNotBlank(modelBom.getPartCode())){
                            partCodeSet.add(modelBom.getPartCode());
                        }
                    }
                }
                modelBomItemColourPartCodeGroup.put(colourArticleNo, partCodeSet.stream().toList());
            });
        }
        return modelBomItemColourPartCodeGroup;
    }

    /**
     * 校验套装主身布种是否重复
     *
     * @param addDto    添加dto
     * @param modelViewDto 模型视图dto
     */
    private void checkArticleNoIndexPartCodeRepeat(ProductCropPlanAddDto addDto, ModelViewDto modelViewDto) {
        if (modelViewDto.getSuitFlag()) {
            //校验套装主身布种是否重复
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(addDto.getModelId()).build());
            //不需要校验空数据，货号为空不可能走到这里
//            Map<String, Long> articleNoIndexPartCodeCount = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, Collectors.mapping(ModelColourGroup::getIndexPartCode, Collectors.counting())));
            Map<String, Long> articleNoIndexPartCodeCount = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getColourArticleNo, Collectors.mapping(ModelColourGroup::getIndexPartCode, Collectors.counting())));
            //过滤
            boolean anyMatch = articleNoIndexPartCodeCount.entrySet().stream().anyMatch(entry -> entry.getValue() > 1);
            if (anyMatch){
                throw new ServiceException("同一套装货号主身布种重复，请检查");
            }
        }
    }

    /**
     * 自动更新裁剪计划
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateAutoCropPlan(ProductCropPlanModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getModelId())) {
            throw new ServiceException("没有关联上款式");
        }
        //反查通用损耗
        ModelViewDto modelViewDto = modelService.queryById(modifyDto.getModelId());

        CropPlan cropPlan = biz.queryByModel(ProductCropPlanQueryDto.builder().eqInstructFormId(modifyDto.getInstructFormId()).build());
        if (cropPlan == null) {
            throw new ServiceException("没有对应的裁剪计划记录，更新失败。");
        }

        List<ProductCropPlanTimesDetailAddDto> batchAddList = new ArrayList<>();

        //获取工作指令单裁剪信息
        List<InstructFormCropInfo> instructFormCropInfoList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(modifyDto.getInstructFormId()).build());
        //获取工作指令单裁剪信息对应的顺序号
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().trainNextStatus(Boolean.FALSE).eqInstructFormId(modifyDto.getInstructFormId()).build());

        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(modifyDto.getInstructFormId()).build());
        if (instructSettingSort == null) {
            throw new CheckedException("没有找到对应的唛架批次信息，更新失败");
        }
        //先删后查
        timesService.deleteIndexPartCodeTimes(cropPlan.getId());

        ProductCropPlanAddDto addDto = new ProductCropPlanAddDto();
        addDto.setCropCode(cropPlan.getCropCode());
        addDto.setTenantId(cropPlan.getTenantId());
        addDto.setCreator(modifyDto.getUpdater());
        addDto.setCreateName(modifyDto.getUpdateName());
        addDto.setUpdater(modifyDto.getUpdater());
        addDto.setUpdateName(modifyDto.getUpdateName());


        AtomicInteger flowingIdInteger = new AtomicInteger(1);

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(addDto.getModelId()).build());


        insertInstructCropInfo(modelViewDto, cropPlan.getId(), batchAddList, instructFormCropInfoList, instructFormCropSorts, addDto, flowingIdInteger, instructSettingSort, articleNoIndexPartCode);

        return timesDetailBiz.batchAdd(batchAddList);
    }


    /**
     * 马克配比分解并添加
     *
     * @param instructFormCropSorts 指示设置顺序列表
     * @param markerProps           标记支柱
     * @param bedViewDtoList        床视图dto列表
     * @param modelViewDto          模型视图dto
     * @param batchAddList          批量添加列表
     * @param cropPlanId            作物计划id
     */
    private void insertMarkerInfoNew(List<InstructFormCropSort> instructFormCropSorts,
                                     List<MarkerProp> markerProps,
                                     List<MarkerPropBedViewDto> bedViewDtoList,
                                     ModelViewDto modelViewDto,
                                     List<ProductCropPlanTimesDetailAddDto> batchAddList,
                                     String cropPlanId,
                                     ProductCropPlanAddDto cropPlanAddDto, AtomicInteger flowingIdInteger, Map<String, String> articleNoIndexPartCode) {

        Map<String, List<ModelBom>> paramsMap = getParamsMap(instructFormCropSorts, markerProps, modelViewDto);
        if (paramsMap == null) {
            return;
        }

        Map<String, Map<String, Integer>> articleNoAndMeasureAndSumGroup = instructFormCropSorts.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo, Collectors.groupingBy(InstructFormCropSort::getMeasures, Collectors.summingInt(InstructFormCropSort::getQuality))));

//        Map<String, List<InstructSettingOrder>> settingOrderByArticleNoGroup = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo));

        //唛架床按照唛架分组
        Map<String, List<MarkerPropBedViewDto>> propBedByPropIdGroup = bedViewDtoList.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId));


        //遍历唛架
        for (MarkerProp markerProp : markerProps) {


            //当前货号订单数量
//            List<InstructSettingOrder> settingOrderList = settingOrderByArticleNoGroup.get(markerProp.getArticleNo());
            //对应的尺码订单数量
            Map<String, Integer> waitMeasuresAndCropNumMap = articleNoAndMeasureAndSumGroup.get(markerProp.getArticleNo());
            if (CollUtil.isEmpty(waitMeasuresAndCropNumMap)) {
                continue;
            }

            //需要复制一下，不然对象引用多个使用的话数据会错乱
            Map<String, Integer> measuresAndCropNumMap = new HashMap<>();
            BeanUtil.copyProperties(waitMeasuresAndCropNumMap, measuresAndCropNumMap);

//            Map<String, Integer> measuresAndCropNumMap = settingOrderList.stream().collect(Collectors.toMap(InstructSettingOrder::getMeasures, InstructSettingOrder::getSumNum));

            //当前唛架床次
            List<MarkerPropBedViewDto> propBedViewDtos = propBedByPropIdGroup.get(markerProp.getId());
            if (CollUtil.isEmpty(propBedViewDtos)) {
                continue;
            }

            //唛架床次排序  --> 混排尺码多的优先排序    排第一: XL  L S  排第二：L 2XL 依次类推  如果出现 XL  L 和  XL  S,则根据唛架床次顺序为准
            List<MarkerPropBedViewDto> bedViewDtos = propBedViewDtos.stream()
                    .map(m -> m.setMeasureNum(m.getBedNumList().size()))
                    .sorted(Comparator.comparing(MarkerPropBedViewDto::getMeasureNum)
                            .reversed()
                            .thenComparing(MarkerPropBedViewDto::getBedCode))
                    .toList();


            //处理床次数据
            for (MarkerPropBedViewDto bedViewDto : bedViewDtos) {

                //层数计算
                int storey = 0;
                if (markerProp.getMakeCodeStatus()) {
                    //如果是通码计算层数
                    //计算规则为订单数量相加 / 唛架合计数
                    storey = computeTStorey(bedViewDto, measuresAndCropNumMap);
                } else {
                    //非通码计算，混排多排优先
                    //床次尺码唛架明细
                    List<MarkerPropBedNumViewDto> bedNumList = bedViewDto.getBedNumList();

                    //过滤最小层数计算
                    Optional<MarkerPropBedNumViewDto> optionalBedNumViewDto = computeNotTStorey(bedNumList, measuresAndCropNumMap);
                    if (optionalBedNumViewDto.isEmpty()) {
                        continue;
                    }
                    MarkerPropBedNumViewDto propBedNumViewDto = optionalBedNumViewDto.get();

                    //最小尺码数据剩余裁剪数量
                    Integer residueCropNum = measuresAndCropNumMap.get(propBedNumViewDto.getMeasures());
                    if (residueCropNum == null) {
                        continue;
                    }

                    //计算最小层数
                    storey = new BigDecimal(residueCropNum).divide(new BigDecimal(propBedNumViewDto.getSizeMaker()), 0, RoundingMode.UP).intValue();
                }

                if (storey == 0) {
                    continue;
                }

                //数据组装
                ProductCropPlanTimesAddDto jobAdd = new ProductCropPlanTimesAddDto();
                jobAdd.setCropPlanId(cropPlanId);
                jobAdd.setCropCode(cropPlanAddDto.getCropCode());
                jobAdd.setModelId(markerProp.getStyleId());
                jobAdd.setArticleNo(bedViewDto.getArticleNo());
                jobAdd.setPartCode(bedViewDto.getPartCode());
                jobAdd.setPartCodeMemo(markerProp.getPartCodeMemo());
                jobAdd.setMarkerBatchId(markerProp.getBatchId());
                jobAdd.setMarkerBedNum(bedViewDto.getBedCode());
                jobAdd.setCropTimes(1);
                jobAdd.setMainFlag(articleNoIndexPartCode.getOrDefault(bedViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(bedViewDto.getPartCode()) ? Boolean.TRUE : Boolean.FALSE);
                jobAdd.setMarkerLength(bedViewDto.getMarkerLength());
                jobAdd.setCurrentStorey(storey);
                jobAdd.setTenantId(cropPlanAddDto.getTenantId());
                jobAdd.setCreator(cropPlanAddDto.getCreator());
                jobAdd.setCreateName(cropPlanAddDto.getCreateName());
                jobAdd.setUpdater(cropPlanAddDto.getCreator());
                jobAdd.setUpdateName(cropPlanAddDto.getCreateName());
                jobAdd.setInstructFormId(cropPlanAddDto.getInstructFormId());
                jobAdd.setStopUseStatus(Boolean.FALSE);

                //0.3.4 流水id
                jobAdd.setFlowingId(flowingIdInteger.getAndIncrement());
                String timesId = timesService.createSimpleTimes(jobAdd);
                for (MarkerPropBedNumViewDto numViewDto : bedViewDto.getBedNumList()) {

                    ProductCropPlanTimesDetailAddDto tmpAdd = new ProductCropPlanTimesDetailAddDto();
                    tmpAdd.setCropPlanId(cropPlanId);
                    tmpAdd.setModelId(modelViewDto.getId());
                    tmpAdd.setCropTimes(1);
                    tmpAdd.setCropPlanTimesId(timesId);
                    tmpAdd.setArticleNo(markerProp.getArticleNo());
                    tmpAdd.setPartCode(markerProp.getPartCode());
                    tmpAdd.setMeasures(numViewDto.getMeasures());
                    tmpAdd.setMarkerBatchId(markerProp.getBatchId());
                    tmpAdd.setMarkerBedNum(bedViewDto.getBedCode());
                    tmpAdd.setImageNum(1);
                    tmpAdd.setSizeMarker(numViewDto.getSizeMaker());
                    tmpAdd.setMarkerLength(bedViewDto.getMarkerLength());
                    tmpAdd.setCurrentStorey(storey);
                    tmpAdd.setTenantId(cropPlanAddDto.getTenantId());
                    tmpAdd.setCreator(cropPlanAddDto.getCreator());
                    tmpAdd.setCreateName(cropPlanAddDto.getCreateName());
                    tmpAdd.setUpdater(cropPlanAddDto.getCreator());
                    tmpAdd.setUpdateName(cropPlanAddDto.getCreateName());
                    tmpAdd.setInstructFormId(cropPlanAddDto.getInstructFormId());

                    //用码量计算
                    useMarkerHandle(paramsMap, tmpAdd, null);


                    //不是通码的没必要算，因为通码的层数是固定的，而且只有一床次
                    if (!markerProp.getMakeCodeStatus()) {
                        //剩余数量 --->  这个地方是为了后面给单排通知还剩多少件未排
                        Integer remainingQuantity = measuresAndCropNumMap.get(tmpAdd.getMeasures());
                        if (remainingQuantity == null) {
                            continue;
                        }
                        int residue = remainingQuantity - tmpAdd.getSizeMarker() * tmpAdd.getCurrentStorey();
                        if (residue > 0) {
                            measuresAndCropNumMap.put(tmpAdd.getMeasures(), residue);
                        } else {
                            measuresAndCropNumMap.remove(tmpAdd.getMeasures());
                        }
                    }


                    batchAddList.add(tmpAdd);

                }
            }
        }
    }

    private Map<String, List<ModelBom>> getParamsMap(List<InstructFormCropSort> instructFormCropSorts, List<MarkerProp> markerProps, ModelViewDto modelViewDto) {
        //没有唛架
        if (CollUtil.isEmpty(markerProps)) {
            return null;
        }

        //bom校验
        //获取款式bom  布种+货号对应的bom明细数据
        Map<String, List<ModelBom>> paramsMap = getModelBomPartCodeAndArticleNoMap(modelViewDto.getId());
        if (paramsMap == null) {
            return null;
        }

//        Map<String, List<ModelBom>> paramsMap = modelBomList.stream().filter(i -> StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getPartCode));


        //订单按货号分组
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            return null;
        }
        return paramsMap;
    }

    /**
     * 计算不存储
     *
     * @param bedNumList            床号列表
     * @param measuresAndCropNumMap 措施和作物数量图
     * @return {@link Optional }<{@link MarkerPropBedNumViewDto }>
     */
    private Optional<MarkerPropBedNumViewDto> computeNotTStorey(List<MarkerPropBedNumViewDto> bedNumList, Map<String, Integer> measuresAndCropNumMap) {
        Optional<MarkerPropBedNumViewDto> optionalBedNumViewDto = bedNumList.stream().filter(m -> measuresAndCropNumMap.get(m.getMeasures()) != null).min(Comparator.comparing(m -> {
            //剩余裁剪数量
            Integer residueCropNum = measuresAndCropNumMap.get(m.getMeasures());
            int intValue = 0;
            if (residueCropNum != null) {
                //计算层数
                intValue = new BigDecimal(residueCropNum).divide(new BigDecimal(m.getSizeMaker()), 0, RoundingMode.UP).intValue();
            }
            return intValue;
        }));
        return optionalBedNumViewDto;
    }

    /**
     * 计算存储
     *
     * @param bedViewDto            床视图dto
     * @param measuresAndCropNumMap 措施和作物数量图
     * @return int
     */
    private int computeTStorey(MarkerPropBedViewDto bedViewDto, Map<String, Integer> measuresAndCropNumMap) {
        int storey;
        int measuresQualitySum = bedViewDto.getBedNumList().stream().mapToInt(m -> {
            Integer measuresCropSum = measuresAndCropNumMap.get(m.getMeasures());
            if (measuresCropSum == null) {
                measuresCropSum = 0;
            }
            return measuresCropSum;
        }).sum();
        storey = new BigDecimal(measuresQualitySum).divide(new BigDecimal(bedViewDto.getMarker()), 0, RoundingMode.UP).intValue();
        return storey;
    }

    /**
     * 使用标记手柄
     *
     * @param paramsMap 参数图
     * @param tmpAdd    tmp添加
     */
    private void useMarkerHandle(Map<String, List<ModelBom>> paramsMap, ProductCropPlanTimesDetailAddDto tmpAdd, CropPlan cropPlan) {
        String unit = "M";
        //固定的
//        BigDecimal fixedLoss = new BigDecimal("1.01");
        //可变的
        BigDecimal generalLoss = new BigDecimal("1.01");

        //幅宽
        String width = null;
        //克重
        String weight = null;
        List<ModelBom> modelBoms = new ArrayList<>();
        if (CollUtil.isNotEmpty(paramsMap)) {
            modelBoms = paramsMap.get(tmpAdd.getPartCode() + "-" + tmpAdd.getArticleNo());
            if (CollUtil.isNotEmpty(modelBoms)) {
                ModelBom modelBom = modelBoms.get(0);
                if (StrUtil.isNotBlank(modelBom.getUnit())) {
                    unit = modelBom.getUnit();
                }
                if (modelBom.getGeneralLoss() != null) {
                    generalLoss = modelBom.getGeneralLoss();
                }
                //幅宽
                width = modelBom.getWidth();
                //克重
                weight = modelBom.getWeight();

            }
        }
        if (cropPlan != null) {
            generalLoss = cropPlan.getGeneralLoss();
        }
        //唛架长度
        BigDecimal markerLength = tmpAdd.getMarkerLength();
        //码长
        BigDecimal yardLength = BigDecimal.ZERO;


        String unitUpperCase = unit.toUpperCase();
        if ("M".equals(unitUpperCase)) {
            yardLength = markerLength;
        } else if ("Y".equals(unitUpperCase)) {
            yardLength = markerLength.divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
        } else if ("KG".equals(unitUpperCase)) {
            yardLength = markerLength;
            //幅宽
            if (StrUtil.isNotBlank(width)) {
                yardLength = yardLength.multiply(new BigDecimal(width));
            }
            //克重
            if (StrUtil.isNotBlank(weight)) {
                yardLength = yardLength.multiply(new BigDecimal(weight));
            }
        }

        //码长(损耗)
        BigDecimal markerPropLength = yardLength.multiply(generalLoss);
        //用码量
        BigDecimal currentStorey = new BigDecimal(tmpAdd.getCurrentStorey());
        BigDecimal useMarker = currentStorey.multiply(markerPropLength);


        tmpAdd.setYardLength(yardLength);
        tmpAdd.setMarkerPropLength(markerPropLength);
        tmpAdd.setUseMarker(useMarker);

        tmpAdd.setHistoryYardLength(yardLength);
        tmpAdd.setHistoryMarkerPropLength(markerPropLength);
        tmpAdd.setHistoryUseMarker(useMarker);

        tmpAdd.setYdYard(tmpAdd.getUseMarker().multiply(new BigDecimal("1.093")));

    }


    /**
     * 将工作指令单的数据写入批量添加列表
     *
     * @param modelViewDto             模型视图dto
     * @param cropId                   作物id
     * @param batchAddList             批量添加列表
     * @param instructFormCropInfoList 指示表单裁剪信息列表
     * @param instructFormCropSorts    指示作物分类
     * @param cropPlanAddDto           作物计划添加数据
     * @param flowingIdInteger         流动id整数
     * @param instructSettingSort      指令设置排序
     */
    private void insertInstructCropInfo(ModelViewDto modelViewDto,
                                        String cropId,
                                        List<ProductCropPlanTimesDetailAddDto> batchAddList,
                                        List<InstructFormCropInfo> instructFormCropInfoList,
                                        List<InstructFormCropSort> instructFormCropSorts,
                                        ProductCropPlanAddDto cropPlanAddDto, AtomicInteger flowingIdInteger,
                                        InstructSettingSort instructSettingSort, Map<String, String> articleNoIndexPartCode) {
        if (CollUtil.isNotEmpty(instructFormCropInfoList)) {

            //获取款式bom  布种+货号对应的bom明细数据
            Map<String, List<ModelBom>> paramsMap = getModelBomPartCodeAndArticleNoMap(modelViewDto.getId());

            Map<String, List<InstructFormCropSort>> sortMap = new HashMap<>();
            if (CollUtil.isNotEmpty(instructFormCropSorts)) {
                sortMap = instructFormCropSorts.stream().collect(Collectors.groupingBy(InstructFormCropSort::getInstructFormCropInfoId));
            }
            List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().eqBatchId(instructSettingSort.getMarkerPropBatchId()).build());
            Map<String, String> partCodeMemoMap = new HashMap<>();
            if (CollUtil.isNotEmpty(markerProps)) {
                partCodeMemoMap = markerProps.stream().filter(i -> StrUtil.isNotBlank(i.getPartCodeMemo())).collect(Collectors.toMap(f -> f.getArticleNo() + "-" + f.getPartCode(), MarkerProp::getPartCodeMemo, (k1, k2) -> k2));
            }

//            //流水id递增 --> 流水idmap
            //key = 货号 + 床次 + 序号
            Map<String, List<InstructFormCropInfo>> cropInfoMap = instructFormCropInfoList.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "," + i.getBedCode() + "," + i.getSort(), LinkedHashMap::new, Collectors.toList()));
            Map<String, List<InstructFormCropSort>> finalSortMap = sortMap;
            Map<String, List<ModelBom>> finalParamsMap = paramsMap;
            Map<String, String> finalPartCodeMemoMap = partCodeMemoMap;
            cropInfoMap.forEach((k, v) -> {
                ProductCropPlanTimesAddDto timesAddDto = new ProductCropPlanTimesAddDto();
                timesAddDto.setCropPlanId(cropId);
                timesAddDto.setCropCode(cropPlanAddDto.getCropCode());
                timesAddDto.setModelId(modelViewDto.getId());
                timesAddDto.setArticleNo(k.split(",")[0]);
                timesAddDto.setPartCode(articleNoIndexPartCode.getOrDefault(timesAddDto.getArticleNo(), PartCodeStatus.INDEX.getValue()));
                if (CollUtil.isNotEmpty(finalPartCodeMemoMap)) {

                    InstructFormCropInfo info = v.get(0);
                    String key = info.getArticleNo() + "-" + timesAddDto.getPartCode();
//                    timesAddDto.setPartCodeMemo(finalPartCodeMemoMap.get(k.split(",")[0]));
                    timesAddDto.setPartCodeMemo(finalPartCodeMemoMap.get(key));
                }
                timesAddDto.setMarkerBedNum(Integer.valueOf(k.split(",")[1]));
                timesAddDto.setCropTimes(Integer.valueOf(k.split(",")[2]));
                timesAddDto.setMainFlag(Boolean.TRUE);
                v.stream().findFirst().ifPresent(instructFormCropInfo -> timesAddDto.setMarkerLength(instructFormCropInfo.getMarkerLength()));
                v.stream().findFirst().ifPresent(instructFormCropInfo -> timesAddDto.setCurrentStorey(instructFormCropInfo.getStorey()));
                timesAddDto.setTenantId(cropPlanAddDto.getTenantId());
                timesAddDto.setCreator(cropPlanAddDto.getCreator());
                timesAddDto.setCreateName(cropPlanAddDto.getCreateName());
                timesAddDto.setUpdater(cropPlanAddDto.getCreator());
                timesAddDto.setUpdateName(cropPlanAddDto.getCreateName());
                //流水id生成规则  生成规则按照货号-1，-2，-3。 布种A/B/C/D从1依次向下生成
                timesAddDto.setFlowingId(flowingIdInteger.getAndIncrement());
                timesAddDto.setInstructFormId(cropPlanAddDto.getInstructFormId());
                timesAddDto.setMarkerBatchId(instructSettingSort.getMarkerPropBatchId());
                timesAddDto.setStopUseStatus(Boolean.FALSE);


                String timesId = timesService.createSimpleTimes(timesAddDto);
                for (InstructFormCropInfo cropInfo : v) {
                    ProductCropPlanTimesDetailAddDto addDto = new ProductCropPlanTimesDetailAddDto();
                    addDto.setCropPlanId(cropId);
                    addDto.setModelId(modelViewDto.getId());
                    addDto.setArticleNo(cropInfo.getArticleNo());
                    addDto.setCropPlanTimesId(timesId);
                    addDto.setPartCode(timesAddDto.getPartCode());
                    addDto.setInstructFormId(cropPlanAddDto.getInstructFormId());
                    addDto.setInstructFormCropInfoId(cropInfo.getId());
                    addDto.setCropTimes(cropInfo.getSort());
                    addDto.setMarkerLength(cropInfo.getMarkerLength());
                    addDto.setMarkerBedNum(cropInfo.getBedCode());
                    addDto.setCurrentStorey(cropInfo.getStorey());
                    addDto.setMeasures(cropInfo.getMeasures());
                    addDto.setImageNum(1);
                    addDto.setSizeMarker(cropInfo.getMarkerProp());
                    addDto.setTenantId(cropPlanAddDto.getTenantId());
                    addDto.setCreator(cropPlanAddDto.getCreator());
                    addDto.setCreateName(cropPlanAddDto.getCreateName());
                    addDto.setUpdater(cropPlanAddDto.getCreator());
                    addDto.setUpdateName(cropPlanAddDto.getCreateName());
                    addDto.setMarkerBatchId(instructSettingSort.getMarkerPropBatchId());


                    useMarkerHandle(finalParamsMap, addDto, null);

//                    addDto.setYdYard(addDto.getUseMarker().multiply(new BigDecimal("1.093")));
                    if (CollUtil.isNotEmpty(finalSortMap)) {
                        List<InstructFormCropSort> tmpSortList = finalSortMap.get(cropInfo.getId());
                        if (CollUtil.isNotEmpty(tmpSortList)) {
                            addDto.setSortNumber(tmpSortList.stream().map(i -> String.valueOf(i.getSerialNumber())).collect(Collectors.joining("/")));
                            addDto.setSortQuality(tmpSortList.stream().map(i -> i.getSerialNumber() + ":" + i.getQuality()).collect(Collectors.joining(",")));
                        }
                    }
                    batchAddList.add(addDto);
                }
            });

        }
    }


    /**
     * 保存裁剪计划
     *
     * @param addDto 添加dto
     * @return {@link String}
     */
    private String saveCropPlan(ProductCropPlanAddDto addDto) {
        //反查通用损耗
        ModelViewDto modelViewDto = modelService.queryById(addDto.getModelId());
        if (modelViewDto != null) {
            addDto.setGeneralLoss(modelViewDto.getCommonLoss());
        }

        addDto.setCropCode(getCropNumber());
        //写入默认的状态
        addDto.setStatus(CropPlanStatus.WAIT.getCode());
        //获取裁剪计划主键
        return biz.add(addDto);
    }

    /**
     * 查询裁剪计划列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanViewDto}>
     */
    @Override
    public List<ProductCropPlanViewDto> queryCropPlanList(ProductCropPlanQueryDto queryDto) {
        List<CropPlan> cropPlans = biz.queryList(queryDto);
        if (CollUtil.isEmpty(cropPlans)) {
            return null;
        }
        List<ProductCropPlanViewDto> viewDtoList = CropPlanMapper.INSTANCE.entityList2ViewDtoList(cropPlans);
        initListResult(viewDtoList);
        return viewDtoList;

    }

    /**
     * 分页查询裁剪计划列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ProductCropPlanViewDto}>
     */
    @Override
    public PageInfo<ProductCropPlanViewDto> queryCropPlanPage(ProductCropPlanQueryDto queryDto) {
        if (initQuery(queryDto)) {
            return null;
        }
        PageInfo<ProductCropPlanViewDto> pageInfo = biz.queryCropPlanPage(queryDto);
        if (pageInfo != null) {
            initListResult(pageInfo.getList());
        }
        return pageInfo;
    }

    /**
     * 通过主键查询裁剪计划详情
     *
     * @param id 裁剪计划主键
     * @return {@link ProductCropPlanViewDto}
     */
    @Override
    public ProductCropPlanViewDto queryById(String id) {
        CropPlan cropPlan = biz.queryById(id);
        if (cropPlan == null) {
            return null;
        }
        ProductCropPlanViewDto viewDto = CropPlanMapper.INSTANCE.entity2ViewDto(cropPlan);
        initVoResult(viewDto);
        return viewDto;
    }


    /**
     * 删除裁剪计划
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteCropPlan(String id) {
        timesService.batchDeleteTimes(id);
        return biz.delete(id);
    }

    @Override
    public JSONObject createCropInstructFormCheck(String id) {
        CropPlan cropPlan = biz.queryById(id);

        JSONObject returnJson = new JSONObject();

        //加工方案校验
        List<String> returnList = new ArrayList<>();
        //校验加工方案是否已经制作
        List<ModelWorkScheme> workSchemeDtos = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().modelId(cropPlan.getModelId()).build());
        if (CollUtil.isEmpty(workSchemeDtos)) {
            returnList.add("加工方案未制定");
            returnJson.set("returnList", returnList);
            returnJson.set("status", false);
            return returnJson;
        }


        //查询所有裁剪计划数据
        List<CropPlanTimes> cropPlanTimes = timesBiz.queryList(ProductCropPlanTimesQueryDto.builder().stopUseStatus(Boolean.FALSE).cropPlanId(id).build());
        List<CropPlanTimesDetail> planTimesDetails = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().stopUseStatus(Boolean.FALSE).cropPlanId(id).build());


        //工作指令单款式设置信息、工作指令单订单信息、对应货号和尺码所需要的数量
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(cropPlan.getInstructFormId()).build());
//        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());
//        Map<String, Integer> articleNoMeasuresAndSumMap = instructSettingOrders.stream().collect(Collectors.groupingBy(m -> m.getArticleNo() + "-" + m.getMeasures(), Collectors.summingInt(InstructSettingOrder::getSumNum)));

        //获取工作指令单裁剪信息
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().trainNextStatus(Boolean.FALSE).eqInstructFormId(cropPlan.getInstructFormId()).build());
        Map<String, Integer> articleNoMeasuresAndSumMap = instructFormCropSortList.stream().collect(Collectors.groupingBy(m -> m.getArticleNo() + "-" + m.getMeasures(), Collectors.summingInt(InstructFormCropSort::getQuality)));


        //对应货号总数量
        Map<String, Integer> alticleNoAndQualitySumMap = instructFormCropSortList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo, Collectors.summingInt(InstructFormCropSort::getQuality)));


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropPlan.getModelId()).build());


        //查询非A唛架数据
        List<MarkerProp> markerPropList = markerPropBiz.queryList(MarkerPropQueryDto.builder().styleId(cropPlan.getModelId()).batchId(instructSettingSort.getMarkerPropBatchId()).build());

        //过滤非主身面料数据
        List<MarkerProp> markerProps = markerPropList.stream().filter(f -> !articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).toList();
        List<MarkerPropBedViewDto> bedViewDtoList = markerPropBedService.queryList(MarkerPropBedQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());

        //唛架相关映射关系
        Map<String, MarkerProp> articleNoPartCodeAndPropMap = markerProps.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "-" + m.getPartCode(), Function.identity(), (k1, k2) -> k2));
        Map<String, Map<Integer, MarkerPropBedViewDto>> propGroupAndBedCodeMap = bedViewDtoList.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId, Collectors.toMap(MarkerPropBedViewDto::getBedCode, Function.identity(), (a, b) -> a)));


        //按裁次分组统计裁剪总数量
        //返回提示（订单校验）
        List<String> orderCheckList = new ArrayList<>();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        Map<String, Map<String, Integer>> timesDetailArticleNoGroupAndPartCodeGroup = planTimesDetails.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getArticleNo, Collectors.groupingBy(CropPlanTimesDetail::getPartCode, Collectors.summingInt(m -> m.getSizeMarker() * m.getCurrentStorey()))));
        timesDetailArticleNoGroupAndPartCodeGroup.forEach((articleNo, partCodeGroupTimesDatail) -> {
            //工作指令单货号订单回收
            Integer sortOrderNum = alticleNoAndQualitySumMap.get(articleNo);
            //布种、裁剪计划裁次(布种对应的裁剪数量)
            partCodeGroupTimesDatail.forEach((partCode, cropNumSum) -> {
                if (sortOrderNum > cropNumSum) {
                    orderCheckList.add(articleNo + "货号" + partCode + ",订单数" + sortOrderNum + "大于裁剪数" + cropNumSum);
                    atomicBoolean.set(false);
                }
            });
        });
        //订单校验设置
        if (CollUtil.isEmpty(orderCheckList)) {
            returnList.add("所有校验订单数小于裁剪数");
        } else {
            returnList.addAll(orderCheckList);
        }


        //返回提示
        List<String> makeCodeList = new ArrayList<>();
        //裁剪计划分组
        Map<String, Map<String, List<CropPlanTimes>>> articleNoGroupAndPartCodeGroup = cropPlanTimes.stream().collect(Collectors.groupingBy(CropPlanTimes::getArticleNo, Collectors.groupingBy(CropPlanTimes::getPartCode)));
        //遍历货号、布种裁剪计划
        articleNoGroupAndPartCodeGroup.forEach((articleNo, partCodeGroupTimes) -> {
            //布种、裁剪计划裁次
            partCodeGroupTimes.forEach((partCode, timesList) -> {
                //通码校验(A布种不校验)
                if (articleNoIndexPartCode.getOrDefault(articleNo, PartCodeStatus.INDEX.getValue()).equals(partCode)) {
                    return;
                }
                //唛架id
                MarkerProp markerProp = articleNoPartCodeAndPropMap.get(articleNo + "-" + partCode);
                if (markerProp == null) {
                    return;
                }

                //唛架床次
                Map<Integer, MarkerPropBedViewDto> bedCodeMap = propGroupAndBedCodeMap.get(markerProp.getId());
                if (bedCodeMap == null) {
                    return;
                }
                boolean checkBoolean = false;
                //遍历裁次 计算通码层数
                for (CropPlanTimes planTimes : timesList) {
                    //已校验处理不用再计算(计算一床即可)
                    if (checkBoolean) {
                        continue;
                    }
                    MarkerPropBedViewDto bedViewDto = bedCodeMap.get(planTimes.getMarkerBedNum());
                    //如果是通码计算层数
                    //计算规则为订单数量相加 / 唛架合计数
                    int measuresQualitySum = bedViewDto.getBedNumList().stream().mapToInt(m -> {
                        Integer measuresCropSum = articleNoMeasuresAndSumMap.get(articleNo + "-" + m.getMeasures());
                        return measuresCropSum == null ? 0 : measuresCropSum;
                    }).sum();
                    int storey = new BigDecimal(measuresQualitySum).divide(new BigDecimal(bedViewDto.getMarker()), 0, RoundingMode.UP).intValue();

                    if (planTimes.getCurrentStorey() != storey) {
                        checkBoolean = true;
                    }
                }
                if (checkBoolean) {

                    String makeCodeStatussName = "非通码";
                    if (markerProp.getMakeCodeStatus()) {
                        makeCodeStatussName = "通码";
                    }
                    returnList.add(articleNo + "货号" + makeCodeStatussName + partCode + "布种裁剪数与计划数不符,请核对");
                }


            });
        });
        //通码校验设置
        if (CollUtil.isEmpty(makeCodeList)) {
            returnList.add("非A布裁剪与计划数校验正常");
        } else {
            returnList.addAll(makeCodeList);
        }


        //返回设置点击状态
        returnJson.set("status", atomicBoolean.get());
        returnJson.set("returnList", returnList);

        return returnJson;
    }


    /**
     * 创建裁剪任务表单
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean createCropInstructForm(String id) {

        // 应用码数校验
        check(id);

        CropPlan cropPlan = biz.queryById(id);
        //获取款式信息
        Model model = modelBiz.queryById(cropPlan.getModelId());

        //获取款式下所有颜色
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(model.getId()).build());
        Map<String, String> colorMap = new HashMap<>();
        List<String> articleNoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelColourGroupList)) {
            colorMap = modelColourGroupList.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails, (k1, k2) -> k2));
            //暂时这样
            articleNoList = modelColourGroupList.stream().map(ModelColourGroup::getColourArticleNo).toList();
        }


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropPlan.getModelId()).build());


        //获取订单下各个颜色的订单数量的键值对
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqStyleId(cropPlan.getModelId()).build());
        Map<String, List<OrderDetails>> orderNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderNumMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo));
        }
        //获取所有裁次列表
        List<ProductCropPlanTimesViewDto> timesList = timesService.queryList(ProductCropPlanTimesQueryDto.builder().stopUseStatus(Boolean.FALSE).eqCropPlanId(id).build());
        //获取所有裁次详情，通过颜色分组的键值对
        //需求不是很清楚，线上存在问题，暂时先将布种的限制给注释掉。
        List<CropPlanTimesDetail> detailList = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().stopUseStatus(Boolean.FALSE).eqCropPlanId(id).build());
        Map<String, List<CropPlanTimesDetail>> detailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(detailList)) {
            detailMap = detailList.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getArticleNo));
        }
        //校验是否都匹配到了顺序号
        for (CropPlanTimesDetail cropPlanTimesDetail : detailList) {
            if (articleNoIndexPartCode.getOrDefault(cropPlanTimesDetail.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(cropPlanTimesDetail.getPartCode()) && StrUtil.isBlank(cropPlanTimesDetail.getSortNumber())) {
                throw new ServiceException("存在没有匹配顺序号的记录，请匹配完顺序号在进行裁剪指令单下发。");
            }
        }

        //查询 bom对应的物料信息
        HashMap<String, String> materialColorMap = getMaterialColorMap(timesList, cropPlan, articleNoList);


        //生成裁剪指令单
        List<CropInstructFormAddDto> cropInstructFormAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(timesList)) {

            int flowingId = 1;
            //编码时间戳生成
            long l = System.currentTimeMillis();

            for (ProductCropPlanTimesViewDto viewDto : timesList) {
                String cropTaskCode = "CJRWD" + (l + flowingId);
                cropInstructFormAddDtoList.add(getCropInstructFormAddDto(viewDto, cropPlan, model, colorMap, cropTaskCode, materialColorMap, articleNoIndexPartCode));
                flowingId++;
            }
        }
        cropInstructFormClient.addBatch(cropInstructFormAddDtoList);

        //生成裁剪计划班组分配
        if (CollUtil.isNotEmpty(detailMap)) {
            handle(colorMap, orderNumMap, detailMap, cropPlan, model);
        }

/*        InstructForm modifyInstructForm = InstructForm.builder().build();
        modifyInstructForm.setId(cropPlan.getInstructFormId());
        modifyInstructForm.setUsed(UsedStatus.USED.getValue());

        instructFormBiz.updateById(modifyInstructForm);*/

        // 外单关联大货
        foreignOrderBulkGoods(model);

        // 加工方案复制设置
        copyWorkScheme(model);
        // 群消息推送
        messageReminder(model);


        return biz.update(new LambdaUpdateWrapper<CropPlan>().set(CropPlan::getStatus, CropPlanStatus.DISTRIBUTE.getCode())
                .eq(CropPlan::getId, id));


    }

    /**
     * 外单关联大货
     *
     * @param model 模型
     */
    private void foreignOrderBulkGoods(Model model) {
        if (!model.getRelationModelFlag() || StrUtil.isBlank(model.getRelationModelId())) {
            return;
        }
        // 查询这个对应的是否有加工方案如果有的话就跳出
        List<ModelWorkScheme> outboundWorkSchemeList = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder()
                .modelId(model.getId()).build());
        // 查询对应的大货款号的加工方案
        List<ModelWorkScheme> bulkWorkScheme = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder()
                .modelId(model.getRelationModelId()).build());
        if (CollUtil.isNotEmpty(outboundWorkSchemeList) || CollUtil.isEmpty(bulkWorkScheme)) {
            return;
        }
        Map<String, ModelPart> modelPartMap = getModelPartMap(model);
        if (modelPartMap == null) {
            return;
        }
        List<MessageAddDto> messageAddDtoList = new ArrayList<>();
        // 假入说当前款是套装
        if (model.getSuitFlag()) {
            // 判断对应大货的是否存在套装对应的加工方案
            Map<String, ModelWorkScheme> bulkWorkSchemeMap = bulkWorkScheme.stream()
                    .filter(scheme -> StrUtil.isNotBlank(scheme.getSuit()))
                    .collect(Collectors.groupingBy(ModelWorkScheme::getSuit, Collectors.collectingAndThen(Collectors
                    .maxBy(Comparator.comparing(ModelWorkScheme::getCreateTime)), Optional::orElseThrow)));
            if (CollUtil.isEmpty(bulkWorkSchemeMap)) {
                return;
            }
            bulkWorkSchemeMap.forEach((suit, workScheme) ->
            copyWorkSchemeAndRelatedData(model, modelPartMap, workScheme, messageAddDtoList));
        } else {
            copyWorkSchemeAndRelatedData(model, modelPartMap, bulkWorkScheme.get(0), messageAddDtoList);
        }

        if (CollUtil.isNotEmpty(messageAddDtoList)) {
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }

    /**
     *  群消息推送
     *
     * @param model 模型
     */
    private void messageReminder(Model model) {
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().modelId(model.getId()).build());
        if (modelWorkScheme != null) {
            return;
        }
        BasicInfoConfigDto configDto = dataBasicInfoConfigClient.queryDataByCode(TenantEnum.CHANGTING.getCode(),
                BasicInfoConfigCodeEnum.WORKSCHEMEROBOTBYCT.getCode());
        if (configDto == null) {
            return;
        }

        String sbMessage = "款号：" + model.getModelCode() + "裁剪任务已下发，无加工方案信息，请及时创建。";
        DingTalkRobotMessage build = new DingTalkRobotMessage().builder()
                .token(configDto.getExdStr1())
                .secret(configDto.getExdStr2())
                .title("加工方案创建提醒")
                .content(sbMessage)
                .build();
        try {
            atDingTalkClient.sendRobotTextMessage(build);
        } catch (Exception e) {
            log.error("发送钉钉消息失败", e);
        }
    }

    /**
     * 应用码数校验
     * @param id
     */
    private void check(String id) {
        List<ProductCropPlanSumViewDto> productCropPlanSumViewDtos = this.queryCropMaterial(ProductCropPlanQueryDto.builder().id(id).build());
        if (CollUtil.isNotEmpty(productCropPlanSumViewDtos)) {
            List<ProductCropPlanSumViewDto> messageViewDtoList = productCropPlanSumViewDtos.stream().filter(m -> m.getQuality().compareTo(BigDecimal.ZERO) == 0).toList();
            if (CollUtil.isNotEmpty(messageViewDtoList)) {
                List<String> partCodeList = messageViewDtoList.stream().map(ProductCropPlanSumViewDto::getPartCode).distinct().toList();
                List<String> materialNameList = messageViewDtoList.stream().map(ProductCropPlanSumViewDto::getMaterialName).distinct().toList();
                throw new ServiceException("布种：" + StringUtils.join(partCodeList, ",") + " 物料名称：" + StringUtils.join(materialNameList, ",") + " 的裁剪应用码数为0，请先排除再处理！");
            }
        }
    }

    private void handle(Map<String, String> colorMap, Map<String, List<OrderDetails>> orderNumMap, Map<String, List<CropPlanTimesDetail>> detailMap, CropPlan cropPlan, Model model) {
        List<ClassMeteAddDto> classMeteAddDtoList = new ArrayList<>();
        Map<String, String> finalColorMap = colorMap;
        Map<String, List<OrderDetails>> finalOrderNumMap = orderNumMap;
        detailMap.forEach((articleNo, list) -> {
            ClassMeteAddDto tmpAddDto = new ClassMeteAddDto();
            tmpAddDto.setModelId(cropPlan.getModelId());
            tmpAddDto.setTenantId(cropPlan.getTenantId());
            tmpAddDto.setModelCode(model.getModelCode());
            tmpAddDto.setArticleNo(articleNo);
            if (CollUtil.isNotEmpty(finalColorMap)) {
                tmpAddDto.setItemColour(finalColorMap.get(articleNo));
            }
            //默认0
            tmpAddDto.setNumber(0);
            if (CollUtil.isNotEmpty(finalOrderNumMap)) {
                List<OrderDetails> tmpOrderDetailList = finalOrderNumMap.get(articleNo);
                if (CollUtil.isNotEmpty(tmpOrderDetailList)) {
                    tmpAddDto.setNumber(tmpOrderDetailList.stream().mapToInt(i -> Math.toIntExact(i.getNumber())).sum());
                }
            }
            if (CollUtil.isNotEmpty(list)) {
                tmpAddDto.setCropNumber(list.stream().mapToInt(i -> i.getSizeMarker() * i.getCurrentStorey() * i.getImageNum()).sum());
            }
            tmpAddDto.setCropPlanId(cropPlan.getId());
            tmpAddDto.setCropPlanNo(cropPlan.getCropCode());
            tmpAddDto.setStatus(MeteStatusEnum.NO_METE.getCode());
            tmpAddDto.setCreator(LoginHelper.getUserId());
            tmpAddDto.setCreateName(LoginHelper.getUsername());
            tmpAddDto.setUpdater(LoginHelper.getUserId());
            tmpAddDto.setUpdateName(LoginHelper.getUsername());
            classMeteAddDtoList.add(tmpAddDto);
        });
        classMeteClient.batchAdd(classMeteAddDtoList);
    }

    private HashMap<String, String> getMaterialColorMap(List<ProductCropPlanTimesViewDto> timesList, CropPlan cropPlan, List<String> articleNoList) {
        HashMap<String, String> materialColorMap = new HashMap<>();
        List<String> partCodes = timesList.stream().map(ProductCropPlanTimesViewDto::getPartCode).toList();
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(cropPlan.getModelId(), partCodes);
        HashMap<String, HashMap<String, String>> colorMapHashMap = modelBomService.getMapHashMap(ModelBomQueryDto.builder().modelId(cropPlan.getModelId()).articleNoList(articleNoList).modelBomInstructCondition(modelIdPartCodeGroup).build());
        if (CollUtil.isNotEmpty(colorMapHashMap)) {
            Optional<HashMap<String, String>> optionalHashMap = colorMapHashMap.values().stream().findFirst();
            if (optionalHashMap.isPresent()) {
                materialColorMap = optionalHashMap.get();
            }
        }
        return materialColorMap;
    }

    /**
     * 复制加工方案
     *
     * @param model 款式
     */
    private void copyWorkScheme(Model model) {
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().modelId(model.getId()).build());
        if (Optional.ofNullable(modelWorkScheme).isPresent()) {
            return;
        }

        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).noMemo("1").build();
        List<DataDictionaryDetailViewDto> dataDictionaryViewDtos = dataDictionaryDetailClient.queryList(queryDto);
        if (CollUtil.isEmpty(dataDictionaryViewDtos)) {
            return;
        }
        List<String> dataDictionaryCodeList = dataDictionaryViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode)
                .distinct().toList();
        // 这个是查翻单的
        List<ModelWorkScheme> modelWorkSchemes = getModelWorkSchemes(model, dataDictionaryCodeList);

        // 查询外单
        modelWorkSchemes = getFedexModelWorkSchemes(model, modelWorkSchemes, dataDictionaryCodeList);
        if (CollUtil.isEmpty(modelWorkSchemes)) {
            return;
        }

        // 获取当前款式的裁片信息
        Map<String, ModelPart> modelPartMap = getModelPartMap(model);
        if (modelPartMap == null) {
            return;
        }
        List<MessageAddDto> messageAddDtoList = new ArrayList<>();
        // 该款式如果是套装的话就要复制两次
        if (model.getSuitFlag()) {
            Map<String, ModelWorkScheme> modelWorkSchemeMap = modelWorkSchemes
                    .stream().peek(m -> m.setSuit(StringUtils.defaultString(m.getSuit())))
                    .collect(Collectors.groupingBy(ModelWorkScheme::getSuit, Collectors.collectingAndThen(
                            Collectors.maxBy(Comparator.comparing(ModelWorkScheme::getCreateTime)), opt -> opt.orElse(null))));
            if (CollUtil.isEmpty(modelWorkSchemeMap)) {
                return;
            }
            modelWorkSchemeMap.forEach((suit, workScheme) -> copyWorkSchemeAndRelatedData(model, modelPartMap, workScheme, messageAddDtoList));
        } else {
            copyWorkSchemeAndRelatedData(model, modelPartMap, modelWorkSchemes.get(0), messageAddDtoList);
        }
        if (CollUtil.isNotEmpty(messageAddDtoList)) {
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }

    private Map<String, ModelPart> getModelPartMap(Model model) {
        List<ModelPart> modelParts = modelPartBiz.queryList(
                ModelPartQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelParts)) {
            return null;
        }
        return modelParts.stream()
                .collect(Collectors.toMap(p -> p.getPartCode() + p.getPartName(), Function.identity()));
    }

    /**
     * 大货款式对应的加工方案
     *
     * @param model                  款式信息
     * @param modelWorkSchemes       加工方案
     * @param dataDictionaryCodeList 数据字典
     * @return {@link List }<{@link ModelWorkScheme }>
     */
    private List<ModelWorkScheme> getFedexModelWorkSchemes(Model model, List<ModelWorkScheme> modelWorkSchemes, List<String> dataDictionaryCodeList) {
        if (CollUtil.isNotEmpty(modelWorkSchemes) || !model.getBusinessPieceName().contains(OVERSEAS)) {
            return modelWorkSchemes;
        }
        List<String> abroadModelCodeList = commonLogic.matchingModelCode(model.getModelCode(), REPLACEMENT_LETTERS, "1");
        // 查询款式信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(abroadModelCodeList).quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode()).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        List<Model> fedexModelList = modelList
                .stream()
                .filter(m -> dataDictionaryCodeList.contains(m.getStageDictionaryDetailCode()))
                .toList();
        if (CollUtil.isEmpty(fedexModelList)) {
            return null;
        }
        // 查询加工方案
        modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto
                .builder()
                .modelIdList(fedexModelList.stream().map(Model::getId).distinct().toList()).build());

        return modelWorkSchemes;
    }

    /**
     * 翻单查询加工方案
     *
     * @param model                  款式
     * @param dataDictionaryCodeList 数据字典
     * @return {@link List }<{@link ModelWorkScheme }>
     */
    private List<ModelWorkScheme> getModelWorkSchemes(Model model, List<String> dataDictionaryCodeList) {
        List<String> modelIdList = getModelIdList(model, dataDictionaryCodeList);
        if (modelIdList == null) {
            return null;
        }
        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelWorkSchemes)) {
            return null;
        }
        return modelWorkSchemes;
    }

    /**
     * 获取款式信息主键列表
     *
     * @param model 款式信息
     * @return {@link List }<{@link String }>
     */
    private List<String> getModelIdList(Model model, List<String> dataDictionaryCodeList) {


        ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                .neModelId(model.getId())
                .eqModelCode(model.getModelCode()).stageDictionaryDetailCodeList(dataDictionaryCodeList)
                .build();
        List<Model> modelList = modelBiz.queryList(modelQueryDto);

        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        return modelList.stream().map(Model::getId).distinct().toList();
    }


    /**
     * 复制加工方案及关联数据（工段分派、裁片流向、工段时间）
     *
     * @param targetModel 目标款式（新款式）
     * @param modelPartMap 当前款式的裁片映射表
     */
    private void copyWorkSchemeAndRelatedData(Model targetModel,
                                              Map<String, ModelPart> modelPartMap,
                                              ModelWorkScheme sourceWorkScheme,
                                              List<MessageAddDto> messageAddDtoList) {
        if (sourceWorkScheme == null || StrUtil.isBlank(sourceWorkScheme.getId())) {
            return;
        }

        // 创建新加工方案
        ModelWorkSchemeAddDto addDto = new ModelWorkSchemeAddDto();
        addDto.setModelId(targetModel.getId());
        addDto.setModelCode(targetModel.getModelCode());
        addDto.setStyleClassifyId(targetModel.getStyleClassifyId());
        addDto.setStyleClassifyName(targetModel.getStyleClassifyName());
        addDto.setReleaseTime(sourceWorkScheme.getReleaseTime());
        addDto.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
        addDto.setSuit(sourceWorkScheme.getSuit());

        String workSchemeId = modelWorkSchemeBiz.add(addDto);

        // 复制工段分派
        List<ModelWorkshopAllocation> allocationList = modelWorkshopAllocationBiz.queryList(
                ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(sourceWorkScheme.getId()).build());
        List<ModelWorkshopAllocationAddDto> allocationAddDtoList = new ArrayList<>();

        Set<String> accountUserIdList = new HashSet<>();
        Set<String> checkPartList = new HashSet<>();

        for (ModelWorkshopAllocation item : allocationList) {
            ModelWorkshopAllocationAddDto allocationAddDto = new ModelWorkshopAllocationAddDto();
            allocationAddDto.setModelId(targetModel.getId());
            allocationAddDto.setStatus(StrUtil.isNotBlank(item.getAccountUserId()) ? WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode() : WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
            allocationAddDto.setAccountUserId(item.getAccountUserId());
            allocationAddDto.setAccountUserName(item.getAccountUserName());
            allocationAddDto.setType(item.getType());
            allocationAddDto.setDataWorkshopId(item.getDataWorkshopId());
            allocationAddDto.setDataWorkshopCode(item.getDataWorkshopCode());
            allocationAddDto.setDataWorkshopName(item.getDataWorkshopName());
            allocationAddDto.setDataWorkshopAbbreviation(item.getDataWorkshopAbbreviation());
            allocationAddDto.setWorkSchemeId(workSchemeId);
            allocationAddDto.setPerfectTime(LocalDateTime.now());
            allocationAddDto.setPlanCompleteTime(item.getPlanCompleteTime());
            allocationAddDto.setSort(item.getSort());
            allocationAddDtoList.add(allocationAddDto);
            if (StrUtil.isNotBlank(item.getAccountUserId())) {
                accountUserIdList.add(item.getAccountUserId());
            }
        }

        if (CollUtil.isNotEmpty(allocationAddDtoList)) {
            modelWorkshopAllocationBiz.batchAdd(allocationAddDtoList);
        }

        // 复制裁片流向
        List<ModelWorkshopCourse> courseList = modelWorkshopCourseBiz.queryList(
                ModelWorkshopCourseQueryDto.builder().workSchemeId(sourceWorkScheme.getId()).build());
        List<ModelWorkshopCourseAddDto> courseAddDtoList = new ArrayList<>();

        buildAndAddCourses(targetModel, courseList, workSchemeId, courseAddDtoList, modelPartMap, checkPartList);

        if (CollUtil.isNotEmpty(courseAddDtoList)) {
            modelWorkshopCourseBiz.batchAdd(courseAddDtoList);
        }

        // 复制工段时间
        List<ModelWorkshopTime> timeList = modelWorkshopTimeBiz.queryList(
                ModelWorkshopTimeQueryDto.builder().workSchemeId(sourceWorkScheme.getId()).build());
        List<ModelWorkshopTimeAddDto> timeAddDtoList = new ArrayList<>();

        for (ModelWorkshopTime time : timeList) {
            ModelWorkshopTimeAddDto timeAddDto = new ModelWorkshopTimeAddDto();
            timeAddDto.setModelId(targetModel.getId());
            timeAddDto.setWorkSchemeId(workSchemeId);
            timeAddDto.setDataWorkshopId(time.getDataWorkshopId());
            timeAddDto.setDataWorkshopCode(time.getDataWorkshopCode());
            timeAddDto.setDataWorkshopName(time.getDataWorkshopName());
            timeAddDtoList.add(timeAddDto);
        }

        if (CollUtil.isNotEmpty(timeAddDtoList)) {
            modelWorkshopTimeBiz.batchAdd(timeAddDtoList);
        }

        // 发送消息通知
        if (CollUtil.isNotEmpty(checkPartList) && CollUtil.isNotEmpty(accountUserIdList)) {
            MessageAddDto messageAddDto = getMessageAddDto(targetModel, sourceWorkScheme,
                    String.join(",", checkPartList), new ArrayList<>(accountUserIdList));
            messageAddDtoList.add(messageAddDto);
        }
    }


    /**
     * 消息通知
     *
     * @param model 款式
     * @param scheme 复制加工方案
     * @param partCodeStr 校验裁片
     * @param noticeUserIdList 通知人
     * @return {@link MessageAddDto }
     */
    private MessageAddDto getMessageAddDto(Model model, ModelWorkScheme scheme, String partCodeStr, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(TenantEnum.CHANGTING.getCode());
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic("加工方案复制裁片差异");
        String modelCode = !Objects.isNull(model) ? model.getModelCode() : "";
        String copyModelCode = !Objects.isNull(scheme) ? scheme.getModelCode() : "";
        String content = "款号：" + modelCode + "裁片与款号：" + copyModelCode + "存在差异，请确认是否需要勾选加工方案差异裁片：" + partCodeStr;
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(),Channel.MAIL.getCode()));
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        return tmpAdd;
    }

    /**
     * 裁片流向构建逻辑封装
     *
     * @param model 复制款式
     * @param modelWorkshopCourseList 裁片流向列表
     * @param workSchemeId 加工方案主键
     * @param modelPartMap 裁片信息集合
     * @param checkPartList 检测的裁片名称集合
     * @param courseAddDtoList 新增裁片流向列表
     */
    private void buildAndAddCourses(Model model, List<ModelWorkshopCourse> modelWorkshopCourseList,
                                    String workSchemeId, List<ModelWorkshopCourseAddDto> courseAddDtoList,
                                    Map<String, ModelPart> modelPartMap, Set<String> checkPartList) {
        modelWorkshopCourseList.forEach(cause -> {
            String partCode = cause.getPartCode() + cause.getPartName();
            ModelPart part = modelPartMap.get(partCode);
            if (Optional.ofNullable(part).isEmpty()) {
                checkPartList.add(cause.getPartName() + "(" + cause.getPartCode() + ")");
                return;
            }
            ModelWorkshopCourseAddDto courseAddDto = new ModelWorkshopCourseAddDto();
            courseAddDto.setModelId(model.getId());
            courseAddDto.setWorkSchemeId(workSchemeId);
            courseAddDto.setModelPartId(part.getId());
            courseAddDto.setPartCode(part.getPartCode());
            courseAddDto.setPartName(part.getPartName());
            courseAddDto.setPackageMemo(cause.getPackageMemo());
            courseAddDto.setStatus(cause.getStatus());
            courseAddDto.setDataWorkshopId(cause.getDataWorkshopId());
            courseAddDto.setDataWorkshopCode(cause.getDataWorkshopCode());
            courseAddDto.setDataWorkshopName(cause.getDataWorkshopName());
            courseAddDto.setDataWorkshopAbbreviation(cause.getDataWorkshopAbbreviation());
            courseAddDto.setShowStatus(cause.getShowStatus());
            courseAddDto.setAccountUserId(cause.getAccountUserId());
            courseAddDtoList.add(courseAddDto);
        });
    }


    /**
     * 撤销裁剪指令表
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean revokeCropInstructForm(String id) {
        CropPlan cropPlan = biz.queryById(id);

        try {
            cropInstructFormClient.deleteByCropCode(cropPlan.getId());
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }

        classMeteClient.delByCropPlanId(id);

        //撤回之后,使用状态变为未使用
        instructFormBiz.update(new LambdaUpdateWrapper<InstructForm>().set(InstructForm::getUsed, UsedStatus.NOTUSED.getValue())
                .eq(InstructForm::getId, cropPlan.getInstructFormId()));

        return biz.update(new LambdaUpdateWrapper<CropPlan>().set(CropPlan::getStatus, CropPlanStatus.BACK.getCode())
                .eq(CropPlan::getId, id));
    }

    /**
     *  撤销补裁裁剪计划
     *
     * @param id 补裁裁剪计划id
     * @return {@link Boolean }
     */
    @Override
    public Boolean revokeRestockInstructForm(String id) {
        CropPlan cropPlan = biz.queryById(id);
        if (cropPlan == null || !CropPlanStatus.DISTRIBUTE.getCode().equals(cropPlan.getStatus())) {
            throw new ServiceException("该补裁裁剪计划不存在或状态异常");
        }
        try {
            cropInstructFormClient.deleteByCropCode(cropPlan.getId());
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }

        classMeteClient.delByCropPlanId(id);

        return biz.update(new LambdaUpdateWrapper<CropPlan>().set(CropPlan::getStatus, CropPlanStatus.BACK.getCode())
                .eq(CropPlan::getId, id));
    }


    /**
     * 保存裁剪计划
     *
     * @param modifyDto 裁剪计划保存实体类
     * @return {@link Boolean}
     */
    @Override
    public Boolean saveCropPlan(ProductCropPlanModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getDetailList())) {
            timesDetailBiz.updateBatchById(CropPlanTimesDetailMapper.INSTANCE.modifyDtoList2EntityList(modifyDto.getDetailList()));
        }
        return biz.update(modifyDto);
    }

    /**
     * 更新通用损耗
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateCommonLoss(ProductCropPlanModifyDto modifyDto) {
        List<CropPlanTimesDetail> detailList = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().eqCropPlanId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(detailList)) {
            for (CropPlanTimesDetail cropPlanTimesDetail : detailList) {
                //重新计算马克长
                cropPlanTimesDetail.setMarkerPropLength(cropPlanTimesDetail.getYardLength().multiply(modifyDto.getGeneralLoss()));
                //计算用码量
                cropPlanTimesDetail.setUseMarker(cropPlanTimesDetail.getMarkerPropLength().multiply(new BigDecimal(cropPlanTimesDetail.getCurrentStorey())));
            }
            timesDetailBiz.updateBatchById(detailList);
        }
        //防止前端传入过多参数
        return biz.update(ProductCropPlanModifyDto.builder().id(modifyDto.getId()).generalLoss(modifyDto.getGeneralLoss()).build());
    }

    /**
     * 一键更新用量
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateUsage(String id) {

        //裁剪计划主表
        CropPlan cropPlan = biz.queryById(id);

        //工作指令单款式设置信息
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(cropPlan.getInstructFormId()).build());


        //裁剪计划裁次列表
        List<CropPlanTimes> cropPlanTimesList = timesBiz.queryList(ProductCropPlanTimesQueryDto.builder().stopUseStatus(Boolean.FALSE).eqCropPlanId(id).build());
        List<String> idList = cropPlanTimesList.stream().map(CropPlanTimes::getId).toList();
        List<CropPlanTimesDetail> detailList = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().stopUseStatus(Boolean.FALSE).cropPlanTimesIdList(idList).build());
        Map<String, List<CropPlanTimesDetail>> detailMap = detailList.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getCropPlanTimesId));


        //查询对应批次全部唛架信息
        List<MarkerProp> markerPropList = markerPropBiz.queryList(MarkerPropQueryDto.builder().styleId(cropPlan.getModelId()).batchId(instructSettingSort.getMarkerPropBatchId()).build());
        //组装数据
        Map<String, String> keyAndPropIdMap = markerPropList.stream().collect(Collectors.toMap(f -> {
//            String markerBatchId = f.getBatchId();
            String styleId = f.getStyleId();
            String articleNo = f.getArticleNo();
            String partCode = f.getPartCode();
            String partCodeMemo = f.getPartCodeMemo() != null ? f.getPartCodeMemo() : "";

            return styleId + articleNo + partCode + partCodeMemo;
        }, MarkerProp::getId, (k1, k2) -> k2));

        List<String> markerPropIdList = markerPropList.stream().map(MarkerProp::getId).toList();
        List<MarkerPropBed> markerPropBedViewDtos = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
        Map<String, List<MarkerPropBed>> propIdAndBedCodeMarkerPropBedGroupMap = markerPropBedViewDtos.stream().collect(Collectors.groupingBy(f -> f.getPropId() + "-" + f.getBedCode()));


        //查询bom的单位
//        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(cropPlan.getModelId()).build());
//        Map<String, List<ModelBom>> paramsMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(modelBomList)) {
//            paramsMap = modelBomList.stream().filter(i->StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getPartCode));
//        }

        //bom校验
        //获取款式bom  布种+货号对应的bom明细数据
        Map<String, List<ModelBom>> paramsMap = getModelBomPartCodeAndArticleNoMap(cropPlan.getModelId());


        //变了裁剪计划数据
        List<CropPlanTimes> timesModifyDtoArrayList = new ArrayList<>();
        List<CropPlanTimesDetail> detailModifyDtoArrayList = new ArrayList<>();
        for (CropPlanTimes cropPlanTimes : cropPlanTimesList) {

            String modelId = cropPlanTimes.getModelId();
            String articleNo = cropPlanTimes.getArticleNo();
            String partCode = cropPlanTimes.getPartCode();
            String partCodeMemo = cropPlanTimes.getPartCodeMemo() != null ? cropPlanTimes.getPartCodeMemo() : "";

            //获取唛架批次数据
            String key = modelId + articleNo + partCode + partCodeMemo;
            String propId = keyAndPropIdMap.get(key);

            List<MarkerPropBed> markerPropBedViewDtoList = propIdAndBedCodeMarkerPropBedGroupMap.get(propId + "-" + cropPlanTimes.getMarkerBedNum());

            if (CollUtil.isEmpty(markerPropBedViewDtoList)) {
                continue;
            }
            //最新唛架长度
            BigDecimal markerLength = markerPropBedViewDtoList.get(0).getMarkerLength();

            //更新裁次的数据
            CropPlanTimes planTimesModifyDto = CropPlanTimes.builder().id(cropPlanTimes.getId()).markerLength(markerLength).build();
            planTimesModifyDto.setHistoryMarkerLength(cropPlanTimes.getHistoryMarkerLength() != null ? cropPlanTimes.getHistoryMarkerLength() : cropPlanTimes.getMarkerLength());

            timesModifyDtoArrayList.add(planTimesModifyDto);

            //循环处理唛更新裁剪计划裁次详情表
            List<CropPlanTimesDetail> cropPlanTimesDetails = detailMap.get(cropPlanTimes.getId());
            for (CropPlanTimesDetail cropPlanTimesDetail : cropPlanTimesDetails) {

                CropPlanTimesDetail planTimesDetailModifyDto = CropPlanTimesDetail.builder().build();
                planTimesDetailModifyDto.setId(cropPlanTimesDetail.getId());
                planTimesDetailModifyDto.setMarkerLength(markerLength);
                planTimesDetailModifyDto.setCurrentStorey(cropPlanTimesDetail.getCurrentStorey());
                planTimesDetailModifyDto.setPartCode(cropPlanTimesDetail.getPartCode());


                //历史数据赋值
                planTimesDetailModifyDto.setHistoryMarkerPropLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
                planTimesDetailModifyDto.setHistoryUseMarker(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
                planTimesDetailModifyDto.setHistoryYardLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
                planTimesDetailModifyDto.setHistoryMarkerLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
                planTimesDetailModifyDto.setHistoryYdYard(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryYdYard() : cropPlanTimesDetail.getYdYard());

                //用量一些数据重新计算
                useMarkerUpdateHandle(paramsMap, planTimesDetailModifyDto, cropPlanTimesDetail, cropPlan);

                detailModifyDtoArrayList.add(planTimesDetailModifyDto);
            }
        }

        //更新裁剪计划数量
        timesBiz.updateBatchById(timesModifyDtoArrayList);
        timesDetailBiz.updateBatchById(detailModifyDtoArrayList);

        //同步应用码数
        updateUsageBatch(id, timesModifyDtoArrayList);


        //裁剪计划更新用量消息推送
        Model model = modelBiz.queryById(cropPlan.getModelId());
        //XX款裁剪计划XX布种用量已更新，请重新生成领料单。
        messagePushServce.pushMessage(model.getModelCode() + "款裁剪计划" + JSON.toJSONString(cropPlanTimesList.stream().map(CropPlanTimes::getPartCode).distinct().sorted().toList()) + "布种用量已更新，请重新生成领料单。",
                List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName(), RoleEnum.CGS.getName(), RoleEnum.CKGLY.getName()), "裁剪计划更新用量", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));


        return true;
    }


    /**
     * 唛架更新一键更新裁剪计划唛架
     *
     * @param id
     * @return
     */
    @Override
    public Boolean updateReplaceMarker(String id) {


        //裁剪计划主表
        CropPlan cropPlan = biz.queryById(id);
        //获取款式信息
        Model model = modelBiz.queryById(cropPlan.getModelId());
        //获取款式下所有颜色
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(model.getId()).build());
        Map<String, String> colorMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelColourGroupList)) {
            colorMap = modelColourGroupList.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));
        }


        //工作指令单款式设置信息
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(cropPlan.getInstructFormId()).build());
//        //工作指令单订单信息
//        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());
//        Map<String, List<InstructSettingOrder>> settingOrderByArticleNoGroup = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo));

        //获取工作指令单裁剪信息
        List<InstructFormCropSort> instructFormCropInfoList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().trainNextStatus(Boolean.FALSE).eqInstructFormId(cropPlan.getInstructFormId()).build());
        Map<String, List<InstructFormCropSort>> settingOrderByArticleNoGroup = instructFormCropInfoList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo));


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropPlan.getModelId()).build());


        //查询需要更新的对应批次全部唛架信息
        List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().markerUpdateStatus(Boolean.TRUE).styleId(cropPlan.getModelId()).batchId(instructSettingSort.getMarkerPropBatchId()).build());

        //过滤非出来非主身面料的唛架
        List<MarkerProp> markerPropList = markerProps.stream().filter(f -> !articleNoIndexPartCode.getOrDefault(f.getArticleNo(),
                PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).toList();
        //查询需要新增的的唛架布种信息(业务前景如 : 唛架里面之前新增没有布种C,然后生成了裁剪计划, 后面想新增布种C,所以需要比较是否有唛架新增的布种，然后生成裁剪计划)
        List<MarkerProp> allMarkerPropList = markerPropBiz.queryList(MarkerPropQueryDto.builder().styleId(cropPlan.getModelId()).batchId(instructSettingSort.getMarkerPropBatchId()).build());
        List<CropPlanTimes> cropPlanTimesList = timesBiz.queryList(ProductCropPlanTimesQueryDto.builder()
                .stopUseStatus(Boolean.FALSE).eqCropPlanId(id).build());
        //比较过滤出来需要新增的布种
        List<String> filterPartCode = cropPlanTimesList.stream().map(CropPlanTimes::getPartCode).toList();
        List<MarkerProp> newMarkerPropList = allMarkerPropList.stream().filter(markerProp -> !articleNoIndexPartCode.getOrDefault(markerProp.getArticleNo(),
                PartCodeStatus.INDEX.getValue()).equals(markerProp.getPartCode()) && !filterPartCode.contains(markerProp.getPartCode())).toList();
        List<String> newPartCodeList = markerPropList.stream().map(MarkerProp::getPartCode).toList();
        if (CollUtil.isEqualList(filterPartCode, newPartCodeList)) {
            throw new ServiceException("唛架没有更新过 或没有新增的唛架");
        }

        //数据处理(因有新增唛架问题，更新其实就叫新增，有更新叫更新，没更新叫新增)
        List<MarkerProp> handleMarkerProps = new ArrayList<>(markerPropList);
        handleMarkerProps.addAll(newMarkerPropList);

        //唛架新增、有可能是会手动新增、也有可能是导入，所有不知道这个状态，然后可以去重一下
        //对handleMarkerProps 去重
        handleMarkerProps = handleMarkerProps.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(MarkerProp::getId))), ArrayList::new));


        //过滤需要处理的唛架
        List<String> markerPropIdList = getMarkerPropIdList(markerPropList, newMarkerPropList);

        List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedService.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
        if (CollUtil.isEmpty(markerPropBedViewDtos)) {
            throw new ServiceException("查询不到唛架床次数据");
        }


        //唛架id ---> 分组
        Map<String, List<MarkerPropBedViewDto>> markerPropBedByPropIdGroup = markerPropBedViewDtos.stream().collect(Collectors
                .groupingBy(MarkerPropBedViewDto::getPropId));


        //裁剪计划裁次列表
//        QueryWrapper<CropPlanTimes> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("crop_plan_id" , cropPlan.getId());

        //任务id依次递增
        long count = timesBiz.count(new QueryWrapper<CropPlanTimes>().eq("crop_plan_id", cropPlan.getId())) + 1;
        AtomicInteger flowingIdInteger = new AtomicInteger((int) count);

        //裁剪计划裁次列表
//        List<CropPlanTimes> cropPlanTimesList = timesBiz.queryList(ProductCropPlanTimesQueryDto.builder().stopUseStatus(Boolean.FALSE).eqCropPlanId(id).build());
        List<CropPlanTimesDetail> detailList = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().stopUseStatus(Boolean.FALSE).cropPlanId(id).build());
        Map<String, List<CropPlanTimesDetail>> detailMap = detailList.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getCropPlanTimesId));

        //裁剪计划床次分组(需要更新的数据)
        Map<String, List<CropPlanTimes>> cropPlanTimesGroup = cropPlanTimesList.stream().collect(Collectors.groupingBy(f -> {
            String styleId = f.getModelId();
            String articleNo = f.getArticleNo();
            String partCode = f.getPartCode();
            String partCodeMemo = f.getPartCodeMemo() != null ? f.getPartCodeMemo() : "";
            return styleId + "-" + articleNo + "-" + partCode + "-" + partCodeMemo;
        }));


        //裁剪任务数据
        List<String> cropPlanTimesIdList = cropPlanTimesList.stream().map(CropPlanTimes::getId).toList();
        Map<String, CropInstructFormViewDto> instructFormViewDtoMap = new HashMap<>();
        Map<String, List<InstructSpreaderDetailViewDto>> spreaderDetailByFormIdGroup = new HashMap<>();

        //拉布任务
        List<CropInstructFormViewDto> instructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().cropPlanTimesIdList(cropPlanTimesIdList).build());
        if (CollUtil.isNotEmpty(instructFormViewDtos)) {
            instructFormViewDtoMap = instructFormViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getCropPlanTimesId, Function.identity(), (v1, v2) -> v2));

            List<String> formIdList = instructFormViewDtos.stream().map(CropInstructFormViewDto::getId).toList();

            //已拉过的任务详情
            List<InstructSpreaderDetailViewDto> spreaderDetailViewDtos = instructSpreaderDetailClient.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(formIdList).build());
            if (CollUtil.isNotEmpty(spreaderDetailViewDtos)) {
                spreaderDetailByFormIdGroup = spreaderDetailViewDtos.stream().collect(Collectors.groupingBy(InstructSpreaderDetailViewDto::getInstructFormId));
            }
        }


        //获取款式bom  布种+货号对应的bom明细数据
        Map<String, List<ModelBom>> paramsMap = getModelBomPartCodeAndArticleNoMap(cropPlan.getModelId());


        //删除的裁剪任务
        List<String> instructFormViewDtoIdList = new ArrayList<>();
        List<CropInstructFormModifyDto> cropInstructFormModifyDtoList = new ArrayList<>();
        //新增裁剪计划明细
        List<ProductCropPlanTimesDetailAddDto> batchAddList = new ArrayList<>();
        //裁剪计划详情id
        List<String> newCropPlanTimesIdList = new ArrayList<>();


        List<CropPlanTimes> timesArrayList = new ArrayList<>();
        List<CropPlanTimesDetail> timesDetailArrayList = new ArrayList<>();

        //循环处理需要更新的唛架
        for (MarkerProp markerProp : handleMarkerProps) {
            handle(markerProp, settingOrderByArticleNoGroup, cropPlanTimesGroup, timesArrayList, detailMap, timesDetailArrayList, instructFormViewDtoMap, instructFormViewDtoIdList, cropInstructFormModifyDtoList, spreaderDetailByFormIdGroup, markerPropBedByPropIdGroup, cropPlan, articleNoIndexPartCode, flowingIdInteger, newCropPlanTimesIdList, paramsMap, batchAddList);
        }

        //入库
        saveData(timesArrayList, timesDetailArrayList, instructFormViewDtoIdList, cropInstructFormModifyDtoList, batchAddList);

        //同步裁剪任务(已下发才展示更新)
        if (CollUtil.isNotEmpty(newCropPlanTimesIdList) && cropPlan.getStatus() != null && cropPlan.getStatus().equals(CropPlanStatus.DISTRIBUTE.getCode())) {
            syncData(newCropPlanTimesIdList, cropPlan, model, colorMap, articleNoIndexPartCode);
        }

        //裁剪计划更新用量消息推送
        //XX款裁剪计划XX布种麦架已更新，请重新生成领料单。
        if (CollUtil.isNotEmpty(timesArrayList)) {
            messagePushServce.pushMessage(model.getModelCode() + "款裁剪计划" + JSON.toJSONString(timesArrayList.stream().map(CropPlanTimes::getPartCode).distinct().sorted().toList()) + "布种唛架已更新，请重新生成领料单。", List.of(RoleEnum.CJZZ.getName(), RoleEnum.CGS.getName(), RoleEnum.CKGLY.getName()), "裁剪计划更新唛架", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }


        return true;
    }

    private void saveData(List<CropPlanTimes> timesArrayList, List<CropPlanTimesDetail> timesDetailArrayList, List<String> instructFormViewDtoIdList, List<CropInstructFormModifyDto> cropInstructFormModifyDtoList, List<ProductCropPlanTimesDetailAddDto> batchAddList) {
        //更新裁剪计划裁次数据
        if (CollUtil.isNotEmpty(timesArrayList)) {
            timesBiz.updateBatchById(timesArrayList);
        }
        if (CollUtil.isNotEmpty(timesDetailArrayList)) {
            timesDetailBiz.updateBatchById(timesDetailArrayList);
        }

        //删除裁剪任务
        if (CollUtil.isNotEmpty(instructFormViewDtoIdList)) {
            Boolean aBoolean = cropInstructFormClient.deleteBatch(instructFormViewDtoIdList);
            if (!aBoolean) {
                throw new ServiceException("删除裁剪任务异常");
            }
        }
        //更新裁剪任务
        if (CollUtil.isNotEmpty(cropInstructFormModifyDtoList)) {
            Boolean aBoolean = cropInstructFormClient.updateBatch(cropInstructFormModifyDtoList);
            if (!aBoolean) {
                throw new ServiceException("更新已拉布裁剪任务异常");
            }
        }
        //新增裁剪计划
        if (CollUtil.isNotEmpty(batchAddList)) {
            Boolean aBoolean = timesDetailBiz.batchAdd(batchAddList);
            if (!aBoolean) {
                throw new ServiceException("新增裁剪计划异常");
            }
        }
    }

    private void handle(MarkerProp markerProp, Map<String, List<InstructFormCropSort>> settingOrderByArticleNoGroup, Map<String, List<CropPlanTimes>> cropPlanTimesGroup, List<CropPlanTimes> timesArrayList, Map<String, List<CropPlanTimesDetail>> detailMap, List<CropPlanTimesDetail> timesDetailArrayList, Map<String, CropInstructFormViewDto> instructFormViewDtoMap, List<String> instructFormViewDtoIdList, List<CropInstructFormModifyDto> cropInstructFormModifyDtoList, Map<String, List<InstructSpreaderDetailViewDto>> spreaderDetailByFormIdGroup, Map<String, List<MarkerPropBedViewDto>> markerPropBedByPropIdGroup, CropPlan cropPlan, Map<String, String> articleNoIndexPartCode, AtomicInteger flowingIdInteger, List<String> newCropPlanTimesIdList, Map<String, List<ModelBom>> paramsMap, List<ProductCropPlanTimesDetailAddDto> batchAddList) {
        //当前货号订单数量
        List<InstructFormCropSort> settingOrderList = settingOrderByArticleNoGroup.get(markerProp.getArticleNo());
        if (CollUtil.isEmpty(settingOrderList)) {
            return;
        }
        //对应的尺码订单数量
//            Map<String, Integer> measuresAndCropNumMap = settingOrderList.stream().collect(Collectors.toMap(InstructFormCropInfo::getMeasures, InstructFormCropInfo::getRealityNum));
        Map<String, Integer> measuresAndCropNumMap = settingOrderList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getMeasures, Collectors.summingInt(InstructFormCropSort::getQuality)));


        String styleId = markerProp.getStyleId();
        String articleNo = markerProp.getArticleNo();
        String partCode = markerProp.getPartCode();
        String partCodeMemo = markerProp.getPartCodeMemo() != null ? markerProp.getPartCodeMemo() : "";
        String key = styleId + "-" + articleNo + "-" + partCode + "-" + partCodeMemo;

        //当前唛架下面的裁剪计划裁次数据
        List<CropPlanTimes> cropPlanTimes = cropPlanTimesGroup.get(key);
        if (CollUtil.isNotEmpty(cropPlanTimes)) {
            //更改停止使用状态 ---->生成新的裁剪计划
            handleData(cropPlanTimes, timesArrayList, detailMap, timesDetailArrayList, instructFormViewDtoMap, instructFormViewDtoIdList, cropInstructFormModifyDtoList, spreaderDetailByFormIdGroup, measuresAndCropNumMap);
        }


        //生成裁剪计划
        //当前唛架床次
        List<MarkerPropBedViewDto> propBedViewDtos = markerPropBedByPropIdGroup.get(markerProp.getId());
        if (CollUtil.isEmpty(propBedViewDtos)) {
            return;
        }

        //唛架床次排序  --> 混排尺码多的优先排序    排第一: XL  L S  排第二：L 2XL 依次类推
        List<MarkerPropBedViewDto> bedViewDtos = propBedViewDtos.stream()
                .map(m -> m.setMeasureNum(m.getBedNumList().size()))
                .sorted(Comparator.comparing(MarkerPropBedViewDto::getMeasureNum).reversed()).toList();


        //处理床次数据
        for (MarkerPropBedViewDto bedViewDto : bedViewDtos) {
            handleData(markerProp, bedViewDto, measuresAndCropNumMap, cropPlan, articleNoIndexPartCode, flowingIdInteger, newCropPlanTimesIdList, paramsMap, batchAddList);
        }
    }

    private void handleData(MarkerProp markerProp, MarkerPropBedViewDto bedViewDto, Map<String, Integer> measuresAndCropNumMap,
                            CropPlan cropPlan, Map<String, String> articleNoIndexPartCode, AtomicInteger flowingIdInteger,
                            List<String> newCropPlanTimesIdList, Map<String, List<ModelBom>> paramsMap,
                            List<ProductCropPlanTimesDetailAddDto> batchAddList) {
        //层数计算
        int storey = 0;
        if (markerProp.getMakeCodeStatus()) {
            //如果是通码计算层数
            //计算规则为订单数量相加 / 唛架合计数
            int measuresQualitySum = bedViewDto.getBedNumList().stream().mapToInt(m -> {
                Integer measuresCropSum = measuresAndCropNumMap.get(m.getMeasures());
                if (measuresCropSum == null) {
                    measuresCropSum = 0;
                }
                return measuresCropSum;
            }).sum();
            storey = new BigDecimal(measuresQualitySum).divide(new BigDecimal(bedViewDto.getMarker()), 0, RoundingMode.UP).intValue();
        } else {
            //非通码计算，混排多排优先
            //床次尺码唛架明细
            List<MarkerPropBedNumViewDto> bedNumList = bedViewDto.getBedNumList();

            //过滤最层数计算
            Optional<MarkerPropBedNumViewDto> optionalBedNumViewDto = computeNotTStorey(bedNumList, measuresAndCropNumMap);
            if (optionalBedNumViewDto.isEmpty()) {
                return;
            }
            MarkerPropBedNumViewDto propBedNumViewDto = optionalBedNumViewDto.get();

            //最小尺码数据剩余裁剪数量
            Integer residueCropNum = measuresAndCropNumMap.get(propBedNumViewDto.getMeasures());
            if (residueCropNum == null) {
                return;
            }

            //计算最小层数
            storey = new BigDecimal(residueCropNum).divide(new BigDecimal(propBedNumViewDto.getSizeMaker()), 0, RoundingMode.UP).intValue();
        }

        if (storey == 0) {
            return;
        }

        //数据组装
        ProductCropPlanTimesAddDto jobAdd = new ProductCropPlanTimesAddDto();
        jobAdd.setCropPlanId(cropPlan.getId());
        jobAdd.setCropCode(cropPlan.getCropCode());
        jobAdd.setModelId(markerProp.getStyleId());
        jobAdd.setArticleNo(bedViewDto.getArticleNo());
        jobAdd.setPartCode(bedViewDto.getPartCode());
        jobAdd.setPartCodeMemo(markerProp.getPartCodeMemo());
        jobAdd.setMarkerBatchId(markerProp.getBatchId());
        jobAdd.setMarkerBedNum(bedViewDto.getBedCode());
        jobAdd.setCropTimes(1);
        jobAdd.setMainFlag(articleNoIndexPartCode.getOrDefault(bedViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(bedViewDto.getPartCode()) ? Boolean.TRUE : Boolean.FALSE);
        jobAdd.setMarkerLength(bedViewDto.getMarkerLength());
        jobAdd.setCurrentStorey(storey);
        jobAdd.setTenantId(cropPlan.getTenantId());
        jobAdd.setCreator(cropPlan.getCreator());
        jobAdd.setCreateName(cropPlan.getCreateName());
        jobAdd.setUpdater(cropPlan.getCreator());
        jobAdd.setUpdateName(cropPlan.getCreateName());
        jobAdd.setInstructFormId(cropPlan.getInstructFormId());
        jobAdd.setStopUseStatus(Boolean.FALSE);

        //0.3.4 流水id
        jobAdd.setFlowingId(flowingIdInteger.getAndIncrement());
        String timesId = timesService.createSimpleTimes(jobAdd);
        newCropPlanTimesIdList.add(timesId);

        for (MarkerPropBedNumViewDto numViewDto : bedViewDto.getBedNumList()) {

            ProductCropPlanTimesDetailAddDto tmpAdd = getProductCropPlanTimesDetailAddDto(markerProp, bedViewDto, numViewDto, cropPlan, timesId, storey, paramsMap, measuresAndCropNumMap);
            if (tmpAdd == null) {
                continue;
            }
            batchAddList.add(tmpAdd);
        }
    }

    private void syncData(List<String> newCropPlanTimesIdList, CropPlan cropPlan, Model model, Map<String, String> colorMap, Map<String, String> articleNoIndexPartCode) {
        //获取所有裁次列表
        List<ProductCropPlanTimesViewDto> timesList = timesService.queryList(ProductCropPlanTimesQueryDto.builder().idList(newCropPlanTimesIdList).build());

        //查询 bom对应的物料信息
        HashMap<String, String> materialColorMap = new HashMap<>();
        List<String> partCodes = timesList.stream().map(ProductCropPlanTimesViewDto::getPartCode).toList();
        List<String> articleNoList = timesList.stream().map(ProductCropPlanTimesViewDto::getArticleNo).toList();
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(cropPlan.getModelId(), partCodes);
        HashMap<String, HashMap<String, String>> colorMapHashMap = modelBomService.getMapHashMap(ModelBomQueryDto.builder().modelId(cropPlan.getModelId()).articleNoList(articleNoList).modelBomInstructCondition(modelIdPartCodeGroup).build());
        if (CollUtil.isNotEmpty(colorMapHashMap)) {
            Optional<HashMap<String, String>> optionalHashMap = colorMapHashMap.values().stream().findFirst();
            if (optionalHashMap.isPresent()) {
                materialColorMap = optionalHashMap.get();
            }
        }


        //唛架更新，裁剪班组分配状态更改
        boolean isClassMete = false;
        ClassMeteViewDto classMeteViewDto = classMeteClient.queryByCropPlanId(cropPlan.getId());
        if (ObjectUtil.isNotEmpty(classMeteViewDto) && classMeteViewDto.getStatus().equals(BooleanEnum.YES.getCode())) {
            isClassMete = true;
        }

        List<CropInstructFormAddDto> cropInstructFormAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(timesList)) {

            int flowingId = 1;
            //编码时间戳生成
            long l = System.currentTimeMillis();

            for (ProductCropPlanTimesViewDto viewDto : timesList) {
                String cropTaskCode = "CJRWD" + (l + flowingId);
                CropInstructFormAddDto instructFormAddDto = getCropInstructFormAddDto(viewDto, cropPlan, model, colorMap, cropTaskCode, materialColorMap, articleNoIndexPartCode);
                instructFormAddDto.setIsClassMete(isClassMete);
                cropInstructFormAddDtoList.add(instructFormAddDto);
                flowingId++;
            }
        }
        cropInstructFormClient.addBatch(cropInstructFormAddDtoList);
    }

    private ProductCropPlanTimesDetailAddDto getProductCropPlanTimesDetailAddDto(MarkerProp markerProp, MarkerPropBedViewDto bedViewDto,
                                                                                 MarkerPropBedNumViewDto numViewDto, CropPlan cropPlan,
                                                                                 String timesId, int storey, Map<String, List<ModelBom>> paramsMap,
                                                                                 Map<String, Integer> measuresAndCropNumMap) {
        ProductCropPlanTimesDetailAddDto tmpAdd = new ProductCropPlanTimesDetailAddDto();
        tmpAdd.setCropPlanId(cropPlan.getId());
        tmpAdd.setModelId(cropPlan.getModelId());
        tmpAdd.setCropTimes(1);
        tmpAdd.setCropPlanTimesId(timesId);
        tmpAdd.setArticleNo(markerProp.getArticleNo());
        tmpAdd.setPartCode(markerProp.getPartCode());
        tmpAdd.setMeasures(numViewDto.getMeasures());
        tmpAdd.setMarkerBatchId(markerProp.getBatchId());
        tmpAdd.setMarkerBedNum(bedViewDto.getBedCode());
        tmpAdd.setImageNum(1);
        tmpAdd.setSizeMarker(numViewDto.getSizeMaker());
        tmpAdd.setMarkerLength(bedViewDto.getMarkerLength());
        tmpAdd.setCurrentStorey(storey);
        tmpAdd.setTenantId(cropPlan.getTenantId());
        tmpAdd.setCreator(cropPlan.getCreator());
        tmpAdd.setCreateName(cropPlan.getCreateName());
        tmpAdd.setUpdater(cropPlan.getCreator());
        tmpAdd.setUpdateName(cropPlan.getCreateName());
        tmpAdd.setInstructFormId(cropPlan.getInstructFormId());

        //用码量计算
        useMarkerHandle(paramsMap, tmpAdd, cropPlan);


        //不是通码的没必要算，因为通码的层数是固定的，而且只有一床次
        if (!markerProp.getMakeCodeStatus()) {
            //剩余数量 --->  这个地方是为了后面给单排通知还剩多少件未排
            Integer remainingQuantity = measuresAndCropNumMap.get(tmpAdd.getMeasures());
            if (remainingQuantity == null) {
                return null;
            }
            int residue = remainingQuantity - tmpAdd.getSizeMarker() * tmpAdd.getCurrentStorey();
            if (residue > 0) {
                measuresAndCropNumMap.put(tmpAdd.getMeasures(), residue);
            } else {
                measuresAndCropNumMap.remove(tmpAdd.getMeasures());
            }
        }
        return tmpAdd;
    }

    private static void handleData(List<CropPlanTimes> cropPlanTimes, List<CropPlanTimes> timesArrayList, Map<String, List<CropPlanTimesDetail>> detailMap, List<CropPlanTimesDetail> timesDetailArrayList, Map<String, CropInstructFormViewDto> instructFormViewDtoMap, List<String> instructFormViewDtoIdList, List<CropInstructFormModifyDto> cropInstructFormModifyDtoList, Map<String, List<InstructSpreaderDetailViewDto>> spreaderDetailByFormIdGroup, Map<String, Integer> measuresAndCropNumMap) {
        for (CropPlanTimes cropPlanTime : cropPlanTimes) {
            cropPlanTime.setStopUseStatus(Boolean.TRUE);
            timesArrayList.add(cropPlanTime);

            //裁剪计划床次详情
            List<CropPlanTimesDetail> planTimesDetails = detailMap.get(cropPlanTime.getId());
            planTimesDetails.forEach(f -> {
                f.setStopUseStatus(Boolean.TRUE);
            });
            timesDetailArrayList.addAll(planTimesDetails);


            //需要过滤出来已经拉过多少布
            CropInstructFormViewDto instructFormViewDto = instructFormViewDtoMap.get(cropPlanTime.getId());
            if (instructFormViewDto != null) {
                //删除待分配数据  (其他状态更改状态) (唛架更新只处理待分配的，待拉布的是只裁剪任务分配过后的数据，不可随便删除)
                if (instructFormViewDto.getSpreaderStatus().equals(SpreaderStatus.WAITALLOCATION.getValue())
                        || instructFormViewDto.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue())) {

                    String instructFormViewDtoId = instructFormViewDto.getId();
                    instructFormViewDtoIdList.add(instructFormViewDtoId);
                    continue;
                }

                //裁剪任务停用 (部分拉布和全部拉布都需要设置为已经停用)
                cropInstructFormModifyDtoList.add(CropInstructFormModifyDto.builder().id(instructFormViewDto.getId()).stopUseStatus(Boolean.TRUE).build());


                List<InstructSpreaderDetailViewDto> detailViewDtos = spreaderDetailByFormIdGroup.get(instructFormViewDto.getId());
                //已经拉过多布
                if (CollUtil.isNotEmpty(detailViewDtos)) {
                    //计算需要减去已经拉布过的尺码数量
                    for (InstructSpreaderDetailViewDto detailViewDto : detailViewDtos) {
                        //实际层数
                        Integer spreaderStorey = detailViewDto.getSpreaderStorey();
                        //尺码数量
                        for (CropPlanTimesDetail planTimesDetail : planTimesDetails) {
                            //尺码实际拉布的数量
                            int measuresStoreyNum = planTimesDetail.getSizeMarker() * spreaderStorey;


                            //计算需要减去已经拉布过的尺码数量
                            Integer measuresNumTotal = measuresAndCropNumMap.get(planTimesDetail.getMeasures());
                            if (measuresNumTotal == null) {
                                continue;
                            }
                            int subtractNum = measuresNumTotal - measuresStoreyNum;
                            if (subtractNum > 0) {
                                measuresAndCropNumMap.put(planTimesDetail.getMeasures(), subtractNum);
                            } else {
                                measuresAndCropNumMap.remove(planTimesDetail.getMeasures());
                            }
                        }
                    }

                }
            }
        }
    }

    private static List<String> getMarkerPropIdList(List<MarkerProp> markerPropList, List<MarkerProp> newMarkerPropList) {
        List<String> markerPropIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(markerPropList)) {
            markerPropIdList.addAll(markerPropList.stream().map(MarkerProp::getId).toList());
        }
        if (CollUtil.isNotEmpty(newMarkerPropList)) {
            markerPropIdList.addAll(newMarkerPropList.stream().map(MarkerProp::getId).toList());
        }
        return markerPropIdList;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchUpdateCropPlanMakeCode(List<String> modelCodeList) {
        if (CollUtil.isEmpty(modelCodeList) || modelCodeList.size() == 0) {
            return false;
        }

        //找款式
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        List<String> modelIdList = modelList.stream().map(Model::getId).toList();

        //找工作指令单
        List<InstructForm> instructForms = instructFormBiz.queryList(InstructFormQueryDto.builder().styleIdList(modelIdList).build());

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());


        //推送map
        HashMap<String, HashSet<String>> modelCodeAndPartCodeList = new HashMap<>();

        //按照不同工作指令单设置
        for (InstructForm instructForm : instructForms) {
            handleData(instructForm, articleNoIndexPartCode, modelCodeAndPartCodeList);

        }
        //工作指令单通码更新推送消息
        if (CollUtil.isNotEmpty(modelCodeAndPartCodeList)) {
            //任务分配推送
            messagePushServce.pushMessage(JSON.toJSONString(modelCodeAndPartCodeList) + ",款工作指令单已通码更新，请重新生成领料单。", List.of(RoleEnum.CJZZ.getName(), RoleEnum.CGS.getName(), RoleEnum.CKGLY.getName()), "通码用量更新", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }


        return true;
    }

    private void handleData(InstructForm instructForm, Map<String, String> articleNoIndexPartCode,
                            HashMap<String, HashSet<String>> modelCodeAndPartCodeList) {
        //工作指令单款式设置信息
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructForm.getId()).build());
        //工作指令单订单信息
//            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());

        //获取工作指令单裁剪信息
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().trainNextStatus(Boolean.FALSE).eqInstructFormId(instructForm.getId()).build());


        //订单按货号分组
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            return;
        }
        Map<String, Map<String, Integer>> articleNoAndMeasureAndSumGroup = instructFormCropSortList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo, Collectors.groupingBy(InstructFormCropSort::getMeasures, Collectors.summingInt(InstructFormCropSort::getQuality))));


//            Map<String, List<InstructSettingOrder>> settingOrderByArticleNoGroup = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo));


        //查询唛架 (查询是通码的唛架数据)
        List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().styleId(instructForm.getStyleId()).makeCodeStatus(Boolean.TRUE).eqBatchId(instructSettingSort.getMarkerPropBatchId()).build());
        if (CollUtil.isNotEmpty(markerProps)) {
            markerProps = markerProps.stream().filter(f -> !articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).toList();
        }
//            List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().styleId(instructForm.getStyleId()).makeCodeStatus(Boolean.TRUE).eqBatchId(instructSettingSort.getMarkerPropBatchId()).nePartCode(PartCodeStatus.INDEX.getValue()).build());
        if (CollUtil.isEmpty(markerProps)) {
            //没有通码的不进行处理
            return;
        }

        //唛架床次/唛架尺码
        List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();
        List<MarkerPropBedViewDto> propBedViewDtos = markerPropBedService.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
        if (CollUtil.isEmpty(propBedViewDtos)) {
            return;
        }
        Map<String, List<MarkerPropBedViewDto>> markerPropBedByPropIdGroup = propBedViewDtos.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId));


        //查询bom的单位
//            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(instructForm.getStyleId()).build());
//            Map<String, List<ModelBom>> paramsMap = new HashMap<>();
//            if (CollUtil.isNotEmpty(modelBomList)) {
//                paramsMap = modelBomList.stream().filter(i->StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getPartCode));
//            }

        //bom校验
        //获取款式bom  布种+货号对应的bom明细数据
        Map<String, List<ModelBom>> paramsMap = getModelBomPartCodeAndArticleNoMap(instructForm.getStyleId());

        //查询对应通码布种的 唛架的裁剪计划
        for (MarkerProp markerProp : markerProps) {
            if (!markerProp.getMakeCodeStatus()) {
                continue;
            }

            //对应的订单数量
            Map<String, Integer> measuresAndCropNumMap = articleNoAndMeasureAndSumGroup.get(markerProp.getArticleNo());
//                List<InstructSettingOrder> settingOrderList = settingOrderByArticleNoGroup.get(markerProp.getArticleNo());
            if (CollUtil.isEmpty(measuresAndCropNumMap)) {
                continue;
            }
            //对应的尺码订单数量
//                Map<String, Integer> measuresAndCropNumMap = settingOrderList.stream().collect(Collectors.toMap(InstructSettingOrder::getMeasures, InstructSettingOrder::getSumNum));


            //查询对应的裁剪计划裁次
            ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto
                    .builder()
                    .instructFormId(instructForm.getId())
                    .modelId(instructForm.getStyleId())
                    .partCode(markerProp.getPartCode())
                    .partCodeMemo(markerProp.getPartCodeMemo())
//                        .markerBatchId(markerProp.getBatchId())
                    .eqArticleNo(markerProp.getArticleNo())
                    .stopUseStatus(Boolean.FALSE)
                    .build();
            List<CropPlanTimes> cropPlanTimes = timesBiz.queryList(timesQueryDto);
            //裁剪计划详情去除
            if (CollUtil.isEmpty(cropPlanTimes)) {
                continue;
            }
            //获取对应裁剪计划列表
            List<String> cropPlanIdList = cropPlanTimes.stream().map(CropPlanTimes::getCropPlanId).distinct().toList();
            Map<String, CropPlan> cropPlanMap = getStringCropPlanMap(cropPlanIdList);
            Map<Integer, CropPlanTimes> cropPlanTimesMap = cropPlanTimes.stream().collect(Collectors.toMap(CropPlanTimes::getMarkerBedNum, Function.identity()));

            //裁次详情
            List<String> cropPlanTimeIdList = cropPlanTimes.stream().map(CropPlanTimes::getId).toList();
            List<CropPlanTimesDetail> cropPlanTimesDetails = timesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().cropPlanTimesIdList(cropPlanTimeIdList).build());
            if (CollUtil.isEmpty(cropPlanTimesDetails)) {
                continue;
            }
            Map<String, List<CropPlanTimesDetail>> cropPlanTimesDetailByPlanTimesIdGroup = cropPlanTimesDetails.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getCropPlanTimesId));


            //裁剪任务数据
            Map<String, CropInstructFormViewDto> formViewDtoByPlanTimesIdMap = new HashMap<>();
            CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder().cropPlanTimesIdList(cropPlanTimeIdList).modelId(markerProp.getStyleId()).build();
            List<CropInstructFormViewDto> instructFormViewDtos = cropInstructFormClient.queryList(formQueryDto);
            if (CollUtil.isNotEmpty(instructFormViewDtos)) {
                formViewDtoByPlanTimesIdMap = instructFormViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getCropPlanTimesId, Function.identity()));
            }


            //唛架床次循环处理
            List<MarkerPropBedViewDto> markerPropBedList = markerPropBedByPropIdGroup.get(markerProp.getId());
            if (markerPropBedList == null) {
                continue;
            }


            //床次数据循环处理
            for (MarkerPropBedViewDto markerPropBed : markerPropBedList) {
                handleMarkerPropBed(markerPropBed, measuresAndCropNumMap, cropPlanTimesMap, formViewDtoByPlanTimesIdMap,
                        cropPlanTimesDetailByPlanTimesIdGroup, paramsMap, cropPlanMap);
            }


            //
            HashSet<String> hashSet = modelCodeAndPartCodeList.get(instructForm.getModelCode());
            if (CollUtil.isNotEmpty(hashSet)) {
                hashSet.add(markerProp.getPartCode());
            } else {
                hashSet = new HashSet<>();
                hashSet.add(markerProp.getPartCode());
                modelCodeAndPartCodeList.put(instructForm.getModelCode(), hashSet);
            }
        }
    }

    private Map<String, CropPlan> getStringCropPlanMap(List<String> cropPlanIdList) {
        Map<String, CropPlan> cropPlanMap = null;
        if (CollUtil.isNotEmpty(cropPlanIdList)) {
            List<CropPlan> cropPlans = biz.queryList(ProductCropPlanQueryDto.builder().idList(cropPlanIdList).build());
            if (CollUtil.isNotEmpty(cropPlans)) {
                cropPlanMap = cropPlans.stream().collect(Collectors.toMap(CropPlan::getId, Function.identity()));
            }
        }
        return cropPlanMap;
    }

    private void handleMarkerPropBed(MarkerPropBedViewDto markerPropBed, Map<String, Integer> measuresAndCropNumMap,
                                     Map<Integer, CropPlanTimes> cropPlanTimesMap, Map<String, CropInstructFormViewDto> formViewDtoByPlanTimesIdMap,
                                     Map<String, List<CropPlanTimesDetail>> cropPlanTimesDetailByPlanTimesIdGroup, Map<String, List<ModelBom>> paramsMap,
                                     Map<String, CropPlan> cropPlanMap) {
        //计算规则为订单数量相加 / 唛架合计数
        int storey = getStorey(markerPropBed, measuresAndCropNumMap);


        //对应床次裁剪计划数据 --->
        CropPlanTimes planTimes = cropPlanTimesMap.get(markerPropBed.getBedCode());

        //唛架混排可能存在  唛架和裁剪计划对不起来的情况
        if (ObjectUtil.isEmpty(planTimes)) {
            return;
        }

        //裁次对应的裁剪任务
        CropInstructFormViewDto instructFormViewDto = formViewDtoByPlanTimesIdMap.get(planTimes.getId());


        //已拉过布的不重新计算(已拉布和部分拉布不计算了)
        if (ObjectUtil.isNotEmpty(instructFormViewDto)
                && (instructFormViewDto.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue())
                || instructFormViewDto.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue()))) {
            return;
//                        throw new ServiceException("货号:"+markerPropBed.getArticleNo() + ",布种:"+markerPropBed.getPartCode() + ",床次:"+markerPropBed.getBedCode()+",已拉过布");
        }

        //直接更新裁剪计划
        planTimes.setCurrentStorey(storey);


        //裁剪计划裁次详情
        List<CropPlanTimesDetail> planTimesDetails = cropPlanTimesDetailByPlanTimesIdGroup.get(planTimes.getId());


        ArrayList<CropPlanTimesDetail> detailModifyDtoArrayList = new ArrayList<>();
        for (CropPlanTimesDetail cropPlanTimesDetail : planTimesDetails) {

            CropPlanTimesDetail planTimesDetailModifyDto = CropPlanTimesDetail.builder().build();
            planTimesDetailModifyDto.setId(cropPlanTimesDetail.getId());
            planTimesDetailModifyDto.setMarkerLength(cropPlanTimesDetail.getMarkerLength());
            planTimesDetailModifyDto.setCurrentStorey(planTimes.getCurrentStorey());
            planTimesDetailModifyDto.setPartCode(cropPlanTimesDetail.getPartCode());


            //历史数据赋值
            planTimesDetailModifyDto.setHistoryMarkerPropLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
            planTimesDetailModifyDto.setHistoryUseMarker(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
            planTimesDetailModifyDto.setHistoryYardLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
            planTimesDetailModifyDto.setHistoryMarkerLength(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryMarkerPropLength() : cropPlanTimesDetail.getMarkerPropLength());
            planTimesDetailModifyDto.setHistoryYdYard(cropPlanTimesDetail.getHistoryMarkerLength() != null ? cropPlanTimesDetail.getHistoryYdYard() : cropPlanTimesDetail.getYdYard());
            //获取裁剪计划主表数据
            CropPlan cropPlan = null;
            if (CollUtil.isNotEmpty(cropPlanMap) && cropPlanMap.containsKey(cropPlanTimesDetail.getCropPlanId())) {
                cropPlan = cropPlanMap.get(cropPlanTimesDetail.getCropPlanId());
            }
            //用量一些数据重新计算
            useMarkerUpdateHandle(paramsMap, planTimesDetailModifyDto, cropPlanTimesDetail, cropPlan);

            detailModifyDtoArrayList.add(planTimesDetailModifyDto);
        }

        //修改唛架尺码数据
        timesBiz.updateById(planTimes);
        timesDetailBiz.updateBatchById(detailModifyDtoArrayList);

        //修改裁剪任务的层数据
        if (ObjectUtil.isNotEmpty(instructFormViewDto)) {
            CropInstructFormModifyDto cropInstructForm = CropInstructFormModifyDto.builder().build();
            cropInstructForm.setId(instructFormViewDto.getId());
            cropInstructForm.setHistoryUsedNumber(instructFormViewDto.getHistoryUsedNumber() != null ? instructFormViewDto.getHistoryUsedNumber() : instructFormViewDto.getUsedNumber());
            cropInstructForm.setUsedNumber(detailModifyDtoArrayList.stream().map(CropPlanTimesDetail::getUseMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::max));
            cropInstructFormClient.updateUsageBatch(List.of(CropInstructFormModifyDto.builder().id(instructFormViewDto.getId()).build()));
        }
    }

    private static int getStorey(MarkerPropBedViewDto markerPropBed, Map<String, Integer> measuresAndCropNumMap) {
        int measuresQualitySum = markerPropBed.getBedNumList().stream().mapToInt(m -> {
            Integer measuresCropSum = measuresAndCropNumMap.get(m.getMeasures());
            if (measuresCropSum == null) {
                measuresCropSum = 0;
            }
            return measuresCropSum;
        }).sum();
        return new BigDecimal(measuresQualitySum).divide(new BigDecimal(markerPropBed.getMarker()), 0, RoundingMode.UP).intValue();
    }

    @Override
    public HashMap<String, String> queryCountry(List<String> cropPlanIdList) {


        List<CropPlan> cropPlanList = biz.queryList(ProductCropPlanQueryDto.builder().idList(cropPlanIdList).build());

        if (CollUtil.isEmpty(cropPlanList)) {
            return null;
        }
        List<String> instructFormIdList = cropPlanList.stream().map(CropPlan::getInstructFormId).toList();

        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return null;
        }
        Map<String, String> stringStringMap = instructSettingSorts.stream().collect(Collectors.toMap(InstructSettingSort::getInstructFormId, InstructSettingSort::getCountryNameJoint));

        HashMap<String, String> hashMap = new HashMap<>(cropPlanList.size());

        for (CropPlan cropPlan : cropPlanList) {
            String countryNameJoint = stringStringMap.get(cropPlan.getInstructFormId());

            hashMap.put(cropPlan.getId(), countryNameJoint);
        }
        return hashMap;
    }

    @Override
    public HashMap<String, HashMap<String, String>> queryCountryObj(List<String> cropPlanIdList) {


        List<CropPlan> cropPlanList = biz.queryList(ProductCropPlanQueryDto.builder().idList(cropPlanIdList).build());

        if (CollUtil.isEmpty(cropPlanList)) {
            return null;
        }
        List<String> instructFormIdList = cropPlanList.stream().map(CropPlan::getInstructFormId).toList();

        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return null;
        }
        Map<String, String> formIdruleBrandIdMap = instructSettingSorts.stream().collect(Collectors.toMap(InstructSettingSort::getInstructFormId, InstructSettingSort::getMergingRuleBrandId));

        List<String> mergingRuleBrandIdList = instructSettingSorts.stream().map(InstructSettingSort::getMergingRuleBrandId).toList();

        //国家
        Map<String, List<DataMergingRuleCountryViewDto>> mergingCountryGroup = new HashMap<>();
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().mergingRuleBrandIdList(mergingRuleBrandIdList).build());
        if (CollUtil.isNotEmpty(ruleCountryViewDtos)) {
            mergingCountryGroup = ruleCountryViewDtos.stream().collect(Collectors.groupingBy(DataMergingRuleCountryViewDto::getMergingRuleBrandId, LinkedHashMap::new, Collectors.toList()));
        }

        //返回数据
        HashMap<String, HashMap<String, String>> hashMap = new HashMap<>(cropPlanList.size());

        for (CropPlan cropPlan : cropPlanList) {
            if (CollUtil.isNotEmpty(mergingCountryGroup)) {

                List<DataMergingRuleCountryViewDto> countryViewDtos = mergingCountryGroup.get(formIdruleBrandIdMap.get(cropPlan.getInstructFormId()));
                if (CollUtil.isNotEmpty(countryViewDtos)) {

                    String countryIdJion = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).collect(Collectors.joining(","));
                    String countryCodeJion = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryCode).collect(Collectors.joining(","));
                    String countryNameJion = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryName).collect(Collectors.joining(","));

                    HashMap<String, String> stringHashMap = new HashMap<>(3);

                    stringHashMap.put("countryIdJoint", countryIdJion);
                    stringHashMap.put("countryCodeJoint", countryCodeJion);
                    stringHashMap.put("countryNameJoint", countryNameJion);

                    hashMap.put(cropPlan.getId(), stringHashMap);
                }
            }
        }
        return hashMap;

    }

    @Override
    public List<String> queryPlanIdByCountry(String country) {
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().notBlankInstructFormId(Boolean.TRUE).countryNameJoint(country).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return null;
        }

        List<String> instructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).collect(Collectors.toList());

        List<CropPlan> planList = biz.queryList(ProductCropPlanQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(planList)) {
            return null;
        }

        return planList.stream().map(CropPlan::getId).toList();
    }

    @Override
    public List<String> queryPlanIdList(ProductCropPlanQueryDto cropPlanQueryDto) {

        //按照批次查询订单批次id,再反查工作指令单
        List<String> propBatcheIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(cropPlanQueryDto.getBatchNo())) {
            List<MarkerPropBatch> propBatches = markerPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().eqBatchNo(cropPlanQueryDto.getBatchNo()).styleIdList(cropPlanQueryDto.getModelIdList()).build());
            if (CollUtil.isNotEmpty(propBatches)) {
                propBatcheIdList = propBatches.stream().map(MarkerPropBatch::getId).toList();
            }
        }

        //查询工作指令单id
        InstructSettingSortQueryDto settingSortQueryDto = InstructSettingSortQueryDto.builder()
                .modelIdList(cropPlanQueryDto.getModelIdList())
                .markerPropBatchIdList(propBatcheIdList)
                .notBlankInstructFormId(Boolean.TRUE)
                .countryNameJoint(cropPlanQueryDto.getCountry()).build();
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(settingSortQueryDto);
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return null;
        }

        List<String> instructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).collect(Collectors.toList());

        List<CropPlan> planList = biz.queryList(ProductCropPlanQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(planList)) {
            return null;
        }

        return planList.stream().map(CropPlan::getId).toList();
    }

    @Override
    public HashMap<String, String> queryBatch(List<String> cropPlanIdList) {

        List<CropPlan> cropPlanList = biz.queryList(ProductCropPlanQueryDto.builder().idList(cropPlanIdList).build());

        if (CollUtil.isEmpty(cropPlanList)) {
            return null;
        }
        List<String> instructFormIdList = cropPlanList.stream().map(CropPlan::getInstructFormId).toList();

        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return null;
        }
        List<String> markerPropBatchIdList = instructSettingSorts.stream().map(InstructSettingSort::getMarkerPropBatchId).collect(Collectors.toList());
        Map<String, InstructSettingSort> instructSettingSortMap = instructSettingSorts.stream().collect(Collectors.toMap(InstructSettingSort::getInstructFormId, Function.identity()));

        List<MarkerPropBatch> propBatches = markerPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().idList(markerPropBatchIdList).build());
        Map<String, MarkerPropBatch> propBatchMap = propBatches.stream().collect(Collectors.toMap(MarkerPropBatch::getId, Function.identity()));


        HashMap<String, String> hashMap = new HashMap<>(cropPlanList.size());
        for (CropPlan cropPlan : cropPlanList) {
            InstructSettingSort instructSettingSort = instructSettingSortMap.get(cropPlan.getInstructFormId());
            if (ObjectUtil.isNotEmpty(instructSettingSort)) {

                MarkerPropBatch markerPropBatch = propBatchMap.get(instructSettingSort.getMarkerPropBatchId());
                hashMap.put(cropPlan.getId(), markerPropBatch.getBatchName());
            }
        }

        return hashMap;
    }


    private void useMarkerUpdateHandle(Map<String, List<ModelBom>> paramsMap, CropPlanTimesDetail planTimesDetailModifyDto,
                                       CropPlanTimesDetail cropPlanTimesDetail, CropPlan cropPlan) {
        String unit = "M";
        //固定的
//        BigDecimal fixedLoss = new BigDecimal("1.01");
        //可变的
        BigDecimal generalLoss = new BigDecimal("1.01");

        //幅宽
        String width = null;
        //克重
        String weight = null;
        List<ModelBom> modelBoms = new ArrayList<>();
        if (CollUtil.isNotEmpty(paramsMap)) {
            modelBoms = paramsMap.get(cropPlanTimesDetail.getPartCode() + "-" + cropPlanTimesDetail.getArticleNo());
            if (CollUtil.isNotEmpty(modelBoms)) {
                ModelBom modelBom = modelBoms.get(0);
                if (StrUtil.isNotBlank(modelBom.getUnit())) {
                    unit = modelBom.getUnit();
                }
                if (modelBom.getGeneralLoss() != null) {
                    generalLoss = modelBom.getGeneralLoss();
                }
                //幅宽
                width = modelBom.getWidth();
                //克重
                weight = modelBom.getWeight();

            }
        }
        if (cropPlan != null) {
            generalLoss = cropPlan.getGeneralLoss();
        }
        //唛架长度
        BigDecimal markerLength = planTimesDetailModifyDto.getMarkerLength();
        //码长
        BigDecimal yardLength = BigDecimal.ZERO;


        String unitUpperCase = unit.toUpperCase();
        if ("M".equals(unitUpperCase)) {
            yardLength = markerLength;
        } else if ("Y".equals(unitUpperCase)) {
            yardLength = markerLength.divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
        } else if ("KG".equals(unitUpperCase)) {
            yardLength = markerLength;
            //幅宽
            if (StrUtil.isNotBlank(width)) {
                yardLength = yardLength.multiply(new BigDecimal(width));
            }
            //克重
            if (StrUtil.isNotBlank(weight)) {
                yardLength = yardLength.multiply(new BigDecimal(weight));
            }
        }

        //码长(损耗)
        BigDecimal markerPropLength = yardLength.multiply(generalLoss);
        //用码量
        BigDecimal currentStorey = new BigDecimal(planTimesDetailModifyDto.getCurrentStorey());
        BigDecimal useMarker = currentStorey.multiply(markerPropLength);


        planTimesDetailModifyDto.setYardLength(yardLength);
        planTimesDetailModifyDto.setMarkerPropLength(markerPropLength);
        planTimesDetailModifyDto.setUseMarker(useMarker);

        planTimesDetailModifyDto.setYdYard(planTimesDetailModifyDto.getUseMarker().multiply(new BigDecimal("1.093")));


        if (cropPlanTimesDetail.getHistoryYardLength() == null) {
            planTimesDetailModifyDto.setHistoryYardLength(cropPlanTimesDetail.getYardLength());
        }

        if (cropPlanTimesDetail.getHistoryMarkerPropLength() == null) {
            planTimesDetailModifyDto.setHistoryMarkerPropLength(cropPlanTimesDetail.getMarkerPropLength());
        }
        if (cropPlanTimesDetail.getHistoryUseMarker() == null) {
            planTimesDetailModifyDto.setHistoryUseMarker(cropPlanTimesDetail.getUseMarker());
        }

        if (cropPlanTimesDetail.getHistoryYdYard() == null) {
            planTimesDetailModifyDto.setHistoryYdYard(cropPlanTimesDetail.getYdYard());
        }
    }


    /**
     * 初始化查询条件
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    private Boolean initQuery(ProductCropPlanQueryDto queryDto) {


        if (StrUtil.isNotBlank(queryDto.getCountry())) {
            List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().notBlankInstructFormId(Boolean.TRUE).countryNameJoint(queryDto.getCountry()).build());
            if (CollUtil.isEmpty(instructSettingSorts)) {
                return true;
            }
            List<String> instructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).collect(Collectors.toList());
            queryDto.setInstructFormIdList(instructFormIdList);
        }

        if (queryDto.getQuarter() != null || queryDto.getStage() != null || queryDto.getStyleClassify() != null || queryDto.getLikeModelCode() != null) {

            List<Model> models = modelBiz.queryList(ModelQueryDto.builder()
                    .quarterDictionaryDetailCode(queryDto.getQuarter())
                    .stageDictionaryDetailCode(queryDto.getStage())
                    .styleClassifyId(queryDto.getStyleClassify())
                    .likeModelCode(queryDto.getLikeModelCode())
                    .build());
            if (CollUtil.isEmpty(models)) {
                return true;
            }
            queryDto.setModelIdList(models.stream().map(Model::getId).toList());
        }

        return false;
    }


    /**
     * 获取裁剪任务单添加dto
     *
     * @param viewDto  查看dto
     * @param cropPlan 作物计划
     * @return {@link CropInstructFormAddDto}
     */
    private CropInstructFormAddDto getCropInstructFormAddDto(ProductCropPlanTimesViewDto viewDto, CropPlan cropPlan, Model model, Map<String, String> colorMap, String cropTaskCode, HashMap<String, String> materialColorMap, Map<String, String> articleNoIndexPartCode) {
        CropInstructFormAddDto tmpAddDto = new CropInstructFormAddDto();
        tmpAddDto.setModelId(cropPlan.getModelId());
        tmpAddDto.setTenantId(LoginHelper.getTenantId());
        tmpAddDto.setModelCode(model.getModelCode());
        tmpAddDto.setCropCode(cropPlan.getCropCode());
        tmpAddDto.setArticleNo(viewDto.getArticleNo());
        if (CollUtil.isNotEmpty(colorMap)) {
            tmpAddDto.setColourDetails(colorMap.get(viewDto.getArticleNo()));
        }

        if (CollUtil.isNotEmpty(materialColorMap)) {
            tmpAddDto.setItemColour(materialColorMap.get(viewDto.getArticleNo()));
        }
        tmpAddDto.setPartCode(viewDto.getPartCode());
        tmpAddDto.setPartCodeMemo(viewDto.getPartCodeMemo());
//        tmpAddDto.setCropTimes(viewDto.getCropTimes());
        tmpAddDto.setCropStatus(CropStatus.WAITCROP.getValue());
        tmpAddDto.setSpreaderStatus(SpreaderStatus.WAITALLOCATION.getValue());
        tmpAddDto.setPickingStatus(PickingStatus.ONPICKING.getValue());
//        tmpAddDto.setCreator(LoginHelper.getUserId());
//        tmpAddDto.setCreateName(LoginHelper.getUsername());
//        tmpAddDto.setUpdater(LoginHelper.getUserId());
//        tmpAddDto.setUpdateName(LoginHelper.getUsername());
        tmpAddDto.setCropPlanTimesId(viewDto.getId());
        tmpAddDto.setProductCropPlanId(cropPlan.getId());
        //流水id
        tmpAddDto.setFlowingId(viewDto.getFlowingId());
        //尺码/顺序号
        if (CollUtil.isNotEmpty(viewDto.getTimesDetailList())) {
            if (articleNoIndexPartCode.getOrDefault(tmpAddDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(viewDto.getPartCode())) {
                tmpAddDto.setSizeOrderNum(viewDto.getTimesDetailList().stream().map(i -> i.getMeasures() + ":" + i.getSortNumber()).collect(Collectors.joining(" ")));
            } else {
                tmpAddDto.setSizeOrderNum(viewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).collect(Collectors.joining("/")));
            }
            //新增配比以及尺码
            tmpAddDto.setSizeMarker(viewDto.getTimesDetailList().stream().map(i -> i.getMeasures() + "*" + i.getSizeMarker()).collect(Collectors.joining(",")));
            tmpAddDto.setSizeMarkerJoint(viewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getSizeMarker).map(Object::toString).collect(Collectors.joining("/")));

            //统计总件数
            List<Integer> sumNumberList = new ArrayList<>();

            viewDto.getTimesDetailList().stream().forEach(productCropPlanTimesDetailViewDto -> {
                String nextQuality = productCropPlanTimesDetailViewDto.getSortQuality();
                if (ObjectUtil.isNotEmpty(nextQuality)) {
                    String[] sqs = nextQuality.split(",");
                    for (int i = 0; i < sqs.length; i++) {
                        String[] sq = sqs[i].split(":");
                        if (sq.length != 2) {
                            throw new ServiceException("顺序号对应的件数数据格式异常");
                        }
                        Integer quality = Integer.valueOf(sq[1]);
                        sumNumberList.add(quality);
                    }
                }
            });

            Integer sumQuality = sumNumberList.stream().mapToInt(Integer::intValue).sum();

            if (ObjectUtil.isNotEmpty(sumQuality)) {
                tmpAddDto.setSumQuality(sumQuality);
            }

        }


        //应用码数 (之前是取这里的)
        tmpAddDto.setUsedNumber(viewDto.getUseYard());
//        tmpAddDto.setUsedNumber(viewDto.getYardSum());
        //裁剪任务单单号
        tmpAddDto.setCropTaskCode(cropTaskCode);

        return tmpAddDto;
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(ProductCropPlanViewDto viewDto) {
        if (viewDto != null) {
            viewDto.setStyleId(viewDto.getModelId());
            //款式列表
            ModelViewDto modelViewDto = modelService.queryById(viewDto.getModelId());
            if (modelViewDto != null) {
                viewDto.setModelList(CollUtil.toList(modelViewDto));
            }
            //查询主身布种
            Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(viewDto.getModelId()).build());
            //赋值颜色层级列表
            List<ProductCropPlanColorStoreyViewDto> colorStoreyList = new ArrayList<>();
            //写入颜色层级
            List<ModelColourGroup> colorGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(viewDto.getModelId()).build());
            if (CollUtil.isNotEmpty(colorGroupList)) {
                for (ModelColourGroup modelColourGroup : colorGroupList) {
                    ProductCropPlanColorStoreyViewDto tmpColorStorey = new ProductCropPlanColorStoreyViewDto();
                    tmpColorStorey.setArticleNo(modelColourGroup.getColourArticleNo());
                    tmpColorStorey.setColor(modelColourGroup.getColourDetails());
                    tmpColorStorey.setColorName(modelColourGroup.getColourArticleNo() + " " + modelColourGroup.getColourDetails());
                    colorStoreyList.add(tmpColorStorey);
                }
            }
            //写入布种层级
            List<ProductCropPlanPartCodeViewDto> partCodeStoreyList = new ArrayList<>();
            ModelBomQueryDto modelBomQueryDto = ModelBomQueryDto.builder().modelId(viewDto.getModelId()).build();
            modelBomQueryDto.setSortColumn("+partCode");
            List<ModelBom> modelBomList = modelBomBiz.queryList(modelBomQueryDto);
            if (CollUtil.isNotEmpty(modelBomList)) {

                List<String> modelBomIdList = modelBomList.stream().map(ModelBom::getId).toList();
                List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBomIdList).build());


                Map<String, List<ModelBom>> paramsMap = modelBomList.stream().filter(i -> StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getEscmPartCode, LinkedHashMap::new, Collectors.toList()));
                if (CollUtil.isNotEmpty(paramsMap)) {
                    handleData(paramsMap, modelBomItems, articleNoIndexPartCode, partCodeStoreyList, viewDto);
                }
            }
            //布种层级加入颜色层级
            if (CollUtil.isNotEmpty(colorStoreyList)) {
                handleColorData(colorStoreyList, partCodeStoreyList);
            }


            //创建用量合计列表
            List<ProductCropPlanSumViewDto> sumList = new ArrayList<>();
            // 获取该裁剪计划对应的工作指令单详情
            List<InstructFormCropInfo> instructFormCropInfoList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(viewDto.getInstructFormId()).build());

            List<ProductCropPlanTimesViewDto> viewDtoList = timesService.queryList(ProductCropPlanTimesQueryDto.builder().eqCropPlanId(viewDto.getId()).build());
            if (CollUtil.isNotEmpty(viewDtoList) && CollUtil.isNotEmpty(colorStoreyList) && CollUtil.isNotEmpty(partCodeStoreyList)) {
                Map<String, List<ProductCropPlanTimesViewDto>> timesMap = viewDtoList.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "," + i.getPartCode()));
                for (ProductCropPlanColorStoreyViewDto colorStoreyViewDto : colorStoreyList) {
                    handleData(colorStoreyViewDto, timesMap, articleNoIndexPartCode, instructFormCropInfoList, sumList);
                }
            }
            //写入用量合计
            if (CollUtil.isNotEmpty(sumList)) {
                viewDto.setSumList(sumList);
                viewDto.setAllSum(sumList.stream().map(ProductCropPlanSumViewDto::getQuality).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            viewDto.setColorList(colorStoreyList);
        }
    }

    private void handleData(ProductCropPlanColorStoreyViewDto colorStoreyViewDto,
                            Map<String, List<ProductCropPlanTimesViewDto>> timesMap, Map<String, String> articleNoIndexPartCode,
                            List<InstructFormCropInfo> instructFormCropInfoList, List<ProductCropPlanSumViewDto> sumList) {
        //已经暂停的数据(更新过的裁剪计划会暂停使用)
        List<ProductCropPlanPartCodeViewDto> planPartCodeViewDtos = new ArrayList<>();

        for (ProductCropPlanPartCodeViewDto partCodeViewDto : colorStoreyViewDto.getPartCodeList()) {
            List<ProductCropPlanTimesViewDto> tmpTimes = timesMap.get(colorStoreyViewDto.getArticleNo() + "," + partCodeViewDto.getPartCode());
            if (CollUtil.isNotEmpty(tmpTimes)) {
                //已经停止使用的裁剪计划 (非A 布种， 已停用状态)
                handStopUseData(partCodeViewDto, tmpTimes, articleNoIndexPartCode, planPartCodeViewDtos);
                //正常使用
                handNormalUseData(colorStoreyViewDto, partCodeViewDto, tmpTimes, instructFormCropInfoList, sumList);
            } else {
                partCodeViewDto.setJobNumber(0);
            }
        }

        //暂停需要标红的数据
        List<ProductCropPlanPartCodeViewDto> partCodeList = colorStoreyViewDto.getPartCodeList();
        if (CollUtil.isNotEmpty(planPartCodeViewDtos)) {
            partCodeList.addAll(planPartCodeViewDtos);
        }
    }

    private static void handleColorData(List<ProductCropPlanColorStoreyViewDto> colorStoreyList, List<ProductCropPlanPartCodeViewDto> partCodeStoreyList) {
        for (ProductCropPlanColorStoreyViewDto storeyViewDto : colorStoreyList) {
            List<ProductCropPlanPartCodeViewDto> tmpPartCodeStoreyList = new ArrayList<>();
            for (ProductCropPlanPartCodeViewDto partCodeViewDto : partCodeStoreyList) {
                if (!partCodeViewDto.getArticleNo().equals(storeyViewDto.getArticleNo())) {
                    continue;
                }
                ProductCropPlanPartCodeViewDto tmpPart = CropPlanMapper.INSTANCE.partView2PartView(partCodeViewDto);
//
//                        String articleNoAndBomIdKey = storeyViewDto.getArticleNo() + partCodeViewDto.getModelBomId();
//                        String itemColour = articleNoAndBomIdMap.get(articleNoAndBomIdKey);
//                        tmpPart.setItemColour(itemColour);
                tmpPartCodeStoreyList.add(tmpPart);
            }
            storeyViewDto.setPartCodeList(tmpPartCodeStoreyList);
        }
    }

    private static void handleData(Map<String, List<ModelBom>> paramsMap, List<ModelBomItem> modelBomItems,
                                   Map<String, String> articleNoIndexPartCode, List<ProductCropPlanPartCodeViewDto> partCodeStoreyList,
                                   ProductCropPlanViewDto productCropPlanViewDto) {
        paramsMap.forEach((escmPartCode, bomList) -> {

            //会出现这种情况   C --> C1   C--> C,那就只有先匹配C布种的了


            //之前bom -> bomitem  是一对多的关系，然后允许重复，所以取第一条
            //现在修改为  一对一的关系，允许重读，所以不能取第一条，需要根据bomitem 货号去重优化
            //历史设计问题，有点绕
            //查询关联的所有布bomitem货号数据
            if (CollUtil.isNotEmpty(modelBomItems)) {
                List<ModelBomItem> modelBomItemList = modelBomItems.stream().filter(f -> bomList.stream().map(ModelBom::getId).toList().contains(f.getModelBomId())).toList();
                if (CollUtil.isNotEmpty(modelBomItemList)) {
                    //去重bomItems
                    List<ModelBomItem> bomItemArrayList = modelBomItemList.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ModelBomItem::getColourArticleNo))), ArrayList::new));
                    //过滤出货号唯一的bomid ，和bomList  里面比较取出 符合唯一条件的数据
                    List<String> bomIdList = bomItemArrayList.stream().map(ModelBomItem::getModelBomId).toList();

                    //过滤出来唯一的bom数据---> 历史的modelBoms 一般只有一条数据了，后面维护的基本是多条数据
                    List<ModelBom> modelBoms = bomList.stream().filter(f -> bomIdList.contains(f.getId())).toList();
                    for (ModelBom modelBom : modelBoms) {
                        //查询符合条件的bomitem列表
                        List<ModelBomItem> bomItemList = bomItemArrayList.stream().filter(fm -> fm.getModelBomId().equals(modelBom.getId())).toList();
                        for (ModelBomItem modelBomItem : bomItemList) {
                            ProductCropPlanPartCodeViewDto tmpView = new ProductCropPlanPartCodeViewDto();
                            tmpView.setPartCode(modelBom.getPartCode());
                            tmpView.setMaterialCode(modelBom.getMaterialCode());
                            tmpView.setName(modelBom.getMaterialName());
                            tmpView.setMaterialWidth(modelBom.getWidth());
                            tmpView.setGeneralLoss(productCropPlanViewDto.getGeneralLoss());
                            tmpView.setUnit(modelBom.getUnit());
                            tmpView.setModelBomId(modelBom.getId());
                            tmpView.setOneAmountUsed(modelBom.getOneAmountUsed());
                            tmpView.setItemColour(modelBomItem.getItemColour());

                            tmpView.setFabricSpecs(bomList.stream().map(ModelBom::getUsedPart).collect(Collectors.joining(",")));
                            if (articleNoIndexPartCode.getOrDefault(modelBomItem.getColourArticleNo(), PartCodeStatus.INDEX.getValue()).equals(modelBom.getPartCode())) {
                                tmpView.setMainFlag(Boolean.TRUE);
                            } else {
                                tmpView.setMainFlag(Boolean.FALSE);
                            }
                            tmpView.setArticleNo(modelBomItem.getColourArticleNo());
                            partCodeStoreyList.add(tmpView);
                        }

                    }

                }
            }


/*
            ModelBom modelBom = bomList.iterator().next();
            List<ModelBomItem> bomItemList = finalModelBomIdMap.get(modelBom.getId());
            if (CollUtil.isNotEmpty(bomItemList)){
                for (ModelBomItem modelBomItem : bomItemList) {
                    ProductCropPlanPartCodeViewDto tmpView = new ProductCropPlanPartCodeViewDto();
                    tmpView.setPartCode(modelBom.getPartCode());
                    tmpView.setMaterialCode(modelBom.getMaterialCode());
                    tmpView.setName(modelBom.getMaterialName());
                    tmpView.setMaterialWidth(modelBom.getWidth());
                    tmpView.setGeneralLoss(modelBom.getGeneralLoss());
                    tmpView.setUnit(modelBom.getUnit());
                    tmpView.setModelBomId(modelBom.getId());
                    tmpView.setOneAmountUsed(modelBom.getOneAmountUsed());

                    tmpView.setFabricSpecs(bomList.stream().map(ModelBom::getUsedPart).collect(Collectors.joining(",")));
                    if ("A".equals(modelBom.getPartCode())) {
                        tmpView.setMainFlag(Boolean.TRUE);
                    } else {
                        tmpView.setMainFlag(Boolean.FALSE);
                    }
                    tmpView.setArticleNo(modelBomItem.getColourArticleNo());
                    partCodeStoreyList.add(tmpView);
                }

            }*/

        });
    }

    private void handStopUseData(ProductCropPlanPartCodeViewDto partCodeViewDto, List<ProductCropPlanTimesViewDto> tmpTimes, Map<String, String> articleNoIndexPartCode, List<ProductCropPlanPartCodeViewDto> planPartCodeViewDtos) {
        List<ProductCropPlanTimesViewDto> stopUseTimes = tmpTimes.stream().filter(f -> f.getStopUseStatus() && !f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()))).toList();
        //暂停使用
        if (CollUtil.isNotEmpty(stopUseTimes)) {
            ProductCropPlanPartCodeViewDto stopPlanPartCodeViewDto = new ProductCropPlanPartCodeViewDto();
            BeanUtil.copyProperties(partCodeViewDto, stopPlanPartCodeViewDto);

            //停止使用标红
            stopPlanPartCodeViewDto.setStopUseStatus(Boolean.TRUE);
            //前端根据有没有值标红
            stopPlanPartCodeViewDto.setStopUseStatusName("停用");

            //插入详情前端展示数据
            stopPlanPartCodeViewDto.setDetailList(mixDetailData(stopUseTimes, stopPlanPartCodeViewDto));
            //写入任务数量
            stopPlanPartCodeViewDto.setJobNumber(stopUseTimes.size());
            //写入部位代码的注释
            stopPlanPartCodeViewDto.setPartCodeMemo(stopUseTimes.stream().map(ProductCropPlanTimesViewDto::getPartCodeMemo).filter(StrUtil::isNotBlank).distinct().findFirst().orElse(null));
            planPartCodeViewDtos.add(stopPlanPartCodeViewDto);
        }
    }

    private void handNormalUseData(ProductCropPlanColorStoreyViewDto colorStoreyViewDto, ProductCropPlanPartCodeViewDto partCodeViewDto, List<ProductCropPlanTimesViewDto> tmpTimes, List<InstructFormCropInfo> instructFormCropInfoList, List<ProductCropPlanSumViewDto> sumList) {
        List<ProductCropPlanTimesViewDto> notStopUseTimes = tmpTimes.stream().filter(f -> !f.getStopUseStatus()).toList();
        if (CollUtil.isNotEmpty(notStopUseTimes)) {
            //插入详情前端展示数据
            partCodeViewDto.setDetailList(mixDetailData(notStopUseTimes, partCodeViewDto));
            //写入任务数量
            partCodeViewDto.setJobNumber(notStopUseTimes.size());
            //写入部位代码的注释
            partCodeViewDto.setPartCodeMemo(notStopUseTimes.stream().map(ProductCropPlanTimesViewDto::getPartCodeMemo).filter(StrUtil::isNotBlank).distinct().findFirst().orElse(null));
            //写入每条任务总数
            ProductCropPlanSumViewDto tmpSum = new ProductCropPlanSumViewDto();
            tmpSum.setMaterialCode(partCodeViewDto.getMaterialCode());
            tmpSum.setMaterialName(partCodeViewDto.getName());
            tmpSum.setMaterialColor(partCodeViewDto.getItemColour());
            tmpSum.setColor(colorStoreyViewDto.getColor());
            tmpSum.setPartCode(partCodeViewDto.getPartCode());
            // 裁剪应用码数
            BigDecimal quality = notStopUseTimes.stream().map(ProductCropPlanTimesViewDto::getUseYard).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            tmpSum.setQuality(quality);
            tmpSum.setHistoryQuality(notStopUseTimes.stream().map(ProductCropPlanTimesViewDto::getHistoryUseYard).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            // 以下新增字段展示
            // 该货号下计划数量之和
            List<InstructFormCropInfo> cropInfoList = instructFormCropInfoList.stream().filter(item -> item.getArticleNo().equals(colorStoreyViewDto.getArticleNo())).collect(Collectors.toList());
            int cropSum = cropInfoList.stream().mapToInt(InstructFormCropInfo::getCropNum).sum();
            tmpSum.setUnit(partCodeViewDto.getUnit());
            if (cropSum == 0) {
                tmpSum.setCalculateOneAmountUsed(BigDecimal.ZERO);
            } else {
                tmpSum.setCalculateOneAmountUsed(NumberUtil.div(quality, cropSum, 2));
            }
            tmpSum.setOneAmountUsed(partCodeViewDto.getOneAmountUsed());
            tmpSum.setDifferenceOneAmountUsed(NumberUtil.sub(partCodeViewDto.getOneAmountUsed(), tmpSum.getCalculateOneAmountUsed()));
            tmpSum.setAmountUsedSum(NumberUtil.mul(tmpSum.getCalculateOneAmountUsed(), cropSum));
            tmpSum.setDifferenceAmountUsedSum(NumberUtil.sub(tmpSum.getAmountUsedSum(), quality));
            if (tmpSum.getDifferenceAmountUsedSum().compareTo(BigDecimal.ZERO) == 0) {
                tmpSum.setRedRemark(Boolean.FALSE);
            } else {
                tmpSum.setRedRemark(NumberUtil.div(tmpSum.getDifferenceOneAmountUsed(), tmpSum.getDifferenceAmountUsedSum()).compareTo(BigDecimal.ZERO) != 1);
            }
            sumList.add(tmpSum);
        }
    }

    /**
     * 按照条件查询裁剪计划物料数据
     * 1、查询条件，物料编号、物料名称、物料颜色，关联裁剪计划的款式id
     * 2、查询组合用到的数据  bom表(物料编号、物料名称)，model_colour_group(颜色-货号)
     * 3、针对裁剪应用码数、BOM单件用量、单件差异数、BOM总用量增加以及总用量差异数都需要纵向合计
     * 4、排序按照相同物料名称/编码排在一起，排完一个在下一个，按照ABCD布种名称排序
     *
     * @param queryCropPlanDto
     * @return
     */
    @Override
    public List<ProductCropPlanSumViewDto> queryCropMaterial(ProductCropPlanQueryDto queryCropPlanDto) {

        //裁剪计划主数据
        CropPlan cropPlan = biz.queryById(queryCropPlanDto.getId());
        if (ObjectUtil.isEmpty(cropPlan)) {
            throw new ServiceException("查询不到裁剪计划数据");
        }
        String instructFormId = cropPlan.getInstructFormId();

        //当前颜色--按照颜色查询数据
        ModelBomItemQueryDto bomItemQueryDto = ModelBomItemQueryDto.builder().modelId(cropPlan.getModelId()).itemColour(queryCropPlanDto.getColor()).build();
        if (StrUtil.isNotBlank(queryCropPlanDto.getColor())) {
            bomItemQueryDto.setItemColour(queryCropPlanDto.getColor());
        }
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(bomItemQueryDto);
        if (CollUtil.isEmpty(modelBomItems)) {
            return null;
        }

        //当前颜色--按照颜色查询数据
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(cropPlan.getModelId()).colourArticleNoList(modelBomItems.stream().map(ModelBomItem::getColourArticleNo).distinct().toList()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }

        //主身面料
        Map<String, String> articleNoIndexPartCode = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getIndexPartCode, (v1, v2) -> v1));


        List<String> queryModelBomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).distinct().toList();

        //条件--->查询 物料编号、物料名称
        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder().idList(queryModelBomIdList).modelId(cropPlan.getModelId()).materialCode(queryCropPlanDto.getMaterialCode()).materialName(queryCropPlanDto.getMaterialName()).build();
        //bom数据
        List<ModelBom> modelBomList = modelBomBiz.queryList(bomQueryDto);
        if (CollUtil.isEmpty(modelBomList)) {
            return null;
        }

        //处理bomitem --> bom 一对一处理数据
        Map<String, List<ModelBom>> paramsMap = new HashMap<>();
        Map<String, List<ModelBomItem>> bomIdGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
        modelBomList.forEach(modelBom -> {
            List<ModelBomItem> modelBomItemList = bomIdGroup.get(modelBom.getId());
            if (CollUtil.isNotEmpty(modelBomItemList)) {
                modelBomItemList.forEach(modelBomItem -> {
                    ModelBom modelBomCopy = BeanUtil.copyProperties(modelBom, ModelBom.class);
                    modelBomCopy.setItemColour(modelBomItem.getItemColour());
                    paramsMap.put(modelBomItem.getColourArticleNo() + "-" + modelBom.getPartCode(), Collections.singletonList(modelBomCopy));
                });
            }
        });


        //处理数据bom对应的明细数据
//        List<ProductCropPlanPartCodeViewDto> partCodeStoreyList = new ArrayList<>();
        HashMap<String, ProductCropPlanPartCodeViewDto> codeViewDtoHashMap = new HashMap<>();
//        Map<String, List<ModelBom>> paramsMap = modelBomList.stream().filter(i->StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getEscmPartCode));
        if (CollUtil.isNotEmpty(paramsMap)) {
            matchBomData(paramsMap, articleNoIndexPartCode, codeViewDtoHashMap);
        }


        //处理返回数据
        List<ProductCropPlanSumViewDto> sumList = new ArrayList<>();
        BigDecimal qualityTotal = BigDecimal.ZERO;
        BigDecimal historyQualityTotal = BigDecimal.ZERO;
        BigDecimal calculateOneAmountUsedTotal = BigDecimal.ZERO;
        BigDecimal oneAmountUsedTotal = BigDecimal.ZERO;
        BigDecimal differenceOneAmountUsedTotal = BigDecimal.ZERO;
        BigDecimal amountUsedSumTotal = BigDecimal.ZERO;
        BigDecimal differenceAmountUsedSumTotal = BigDecimal.ZERO;

        //查询工作指令单数据、裁剪计划明细数据
        List<InstructFormCropInfo> instructFormCropInfoList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(instructFormId).build());
        //查询全部裁剪计划
        List<ProductCropPlanTimesViewDto> notStopUseTimes = timesService.queryList(ProductCropPlanTimesQueryDto.builder().stopUseStatus(Boolean.FALSE).eqCropPlanId(cropPlan.getId()).build());
        //遍历处理
        if (CollUtil.isNotEmpty(notStopUseTimes) && CollUtil.isNotEmpty(modelColourGroups)) {

            //按照货号区分裁剪计划数据
            Map<String, Map<String, List<ProductCropPlanTimesViewDto>>> notTimesArticleNoGroupAndPartCode = notStopUseTimes.stream().collect(Collectors.groupingBy(ProductCropPlanTimesViewDto::getArticleNo, Collectors.groupingBy(ProductCropPlanTimesViewDto::getPartCode)));


            //遍历货号查询对应的裁次数据
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                //查询裁剪计划-当前货号
                Map<String, List<ProductCropPlanTimesViewDto>> partGroup = notTimesArticleNoGroupAndPartCode.get(modelColourGroup.getColourArticleNo());
                if (CollUtil.isEmpty(partGroup)) {
                    continue;
                }

                //按照布种处理对应的裁剪计划裁次数据
                for (Map.Entry<String, List<ProductCropPlanTimesViewDto>> partCodeEntry : partGroup.entrySet()) {
                    //布种数据  货号+ 布种 = key
                    String partCodeEntryKey = modelColourGroup.getColourArticleNo() + "-" + partCodeEntry.getKey();
                    // 查询对应的bom数据
                    ProductCropPlanPartCodeViewDto partCodeViewDto = codeViewDtoHashMap.get(partCodeEntryKey);
                    //没有对应布种
                    if (ObjectUtil.isEmpty(partCodeViewDto)) {
                        continue;
                    }
                    ProductCropPlanSumViewDto tmpSum = getProductCropPlanSumViewDto(modelColourGroup, partCodeEntry, partCodeViewDto, instructFormCropInfoList);
                    sumList.add(tmpSum);

                    //合计数据
                    qualityTotal = qualityTotal.add(tmpSum.getQuality());
                    historyQualityTotal = historyQualityTotal.add(tmpSum.getHistoryQuality());
                    calculateOneAmountUsedTotal = calculateOneAmountUsedTotal.add(tmpSum.getCalculateOneAmountUsed());
                    oneAmountUsedTotal = oneAmountUsedTotal.add(tmpSum.getOneAmountUsed());
                    differenceOneAmountUsedTotal = differenceOneAmountUsedTotal.add(tmpSum.getDifferenceOneAmountUsed());
                    amountUsedSumTotal = amountUsedSumTotal.add(tmpSum.getAmountUsedSum());
                    differenceAmountUsedSumTotal = differenceAmountUsedSumTotal.add(tmpSum.getDifferenceAmountUsedSum());
                }
            }

        }

        //排序按照相同物料名称/编码排在一起，排完一个在下一个，按照ABCD布种名称排序
        if (CollUtil.isNotEmpty(sumList)) {
            return getProductCropPlanSumViewDtos(sumList, qualityTotal, historyQualityTotal, calculateOneAmountUsedTotal, oneAmountUsedTotal, differenceOneAmountUsedTotal, amountUsedSumTotal, differenceAmountUsedSumTotal);
        }
        return sumList;

    }

    private static ProductCropPlanSumViewDto getProductCropPlanSumViewDto(ModelColourGroup modelColourGroup, Map.Entry<String, List<ProductCropPlanTimesViewDto>> partCodeEntry, ProductCropPlanPartCodeViewDto partCodeViewDto, List<InstructFormCropInfo> instructFormCropInfoList) {
        //统计数量问题
        ProductCropPlanSumViewDto tmpSum = new ProductCropPlanSumViewDto();
        tmpSum.setPartCode(partCodeViewDto.getPartCode());
        tmpSum.setMaterialCode(partCodeViewDto.getMaterialCode());
        tmpSum.setMaterialName(partCodeViewDto.getName());
        //货号色组颜色
//                    tmpSum.setColor(modelColourGroup.getColourDetails());

        //颜色按照对应的bom物料
        tmpSum.setColor(partCodeViewDto.getItemColour());


        // 裁剪应用码数
        List<ProductCropPlanTimesViewDto> planTimesViewDtos = partCodeEntry.getValue();
        //当前布种+货号的用码量计算汇总
        BigDecimal quality = planTimesViewDtos.stream().map(ProductCropPlanTimesViewDto::getUseYard).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        tmpSum.setQuality(quality);

        //历史用码量汇总
        tmpSum.setHistoryQuality(planTimesViewDtos.stream().map(ProductCropPlanTimesViewDto::getHistoryUseYard).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));

        // 以下新增字段展示
        List<InstructFormCropInfo> cropInfoList = instructFormCropInfoList.stream().filter(item -> item.getArticleNo().equals(modelColourGroup.getColourArticleNo())).toList();
        int cropSum = cropInfoList.stream().mapToInt(InstructFormCropInfo::getCropNum).sum();
        tmpSum.setUnit(partCodeViewDto.getUnit());
        if (cropSum == 0) {
            tmpSum.setCalculateOneAmountUsed(BigDecimal.ZERO);
        } else {
            tmpSum.setCalculateOneAmountUsed(NumberUtil.div(quality, cropSum, 2));
        }
        tmpSum.setOneAmountUsed(partCodeViewDto.getOneAmountUsed());
        tmpSum.setDifferenceOneAmountUsed(NumberUtil.sub(partCodeViewDto.getOneAmountUsed(), tmpSum.getCalculateOneAmountUsed()));
        tmpSum.setAmountUsedSum(NumberUtil.mul(tmpSum.getCalculateOneAmountUsed(), cropSum));
        tmpSum.setDifferenceAmountUsedSum(NumberUtil.sub(tmpSum.getAmountUsedSum(), quality));
        if (tmpSum.getDifferenceAmountUsedSum().compareTo(BigDecimal.ZERO) == 0) {
            tmpSum.setRedRemark(Boolean.FALSE);
        } else {
            tmpSum.setRedRemark(NumberUtil.div(tmpSum.getDifferenceOneAmountUsed(), tmpSum.getDifferenceAmountUsedSum()).compareTo(BigDecimal.ZERO) != 1);
        }
        return tmpSum;
    }

    private static void matchBomData(Map<String, List<ModelBom>> paramsMap, Map<String, String> articleNoIndexPartCode, HashMap<String, ProductCropPlanPartCodeViewDto> codeViewDtoHashMap) {
        //同一个bom的布种，以C布种为例子，   货号1的ESCM 是C  货号ESCM的布种是C1

        //按照货号+布种匹配bom数据
        paramsMap.forEach((colourArticleNoAndPartCode, bomList) -> {
            //会出现这种情况   C --> C1   C--> C,那就只有先匹配C布种的了
            ModelBom modelBom = bomList.iterator().next();

            ProductCropPlanPartCodeViewDto tmpView = new ProductCropPlanPartCodeViewDto();
            tmpView.setPartCode(modelBom.getPartCode());
            tmpView.setMaterialCode(modelBom.getMaterialCode());
            tmpView.setName(modelBom.getMaterialName());
            tmpView.setMaterialWidth(modelBom.getWidth());
            tmpView.setGeneralLoss(modelBom.getGeneralLoss());
            tmpView.setUnit(modelBom.getUnit());
            tmpView.setModelBomId(modelBom.getId());
            tmpView.setItemColour(modelBom.getItemColour());
            //防止单间用量为空
            tmpView.setOneAmountUsed(modelBom.getOneAmountUsed() == null ? BigDecimal.ZERO : modelBom.getOneAmountUsed());
            tmpView.setFabricSpecs(bomList.stream().map(ModelBom::getUsedPart).collect(Collectors.joining(",")));
            //货号上面组装了，这里拆分一下
            if (articleNoIndexPartCode.getOrDefault(colourArticleNoAndPartCode.replace("-" + modelBom.getPartCode(), ""), PartCodeStatus.INDEX.getValue()).equals(modelBom.getPartCode())) {
                tmpView.setMainFlag(Boolean.TRUE);
            } else {
                tmpView.setMainFlag(Boolean.FALSE);
            }
            codeViewDtoHashMap.put(colourArticleNoAndPartCode, tmpView);
        });
    }

    private static List<ProductCropPlanSumViewDto> getProductCropPlanSumViewDtos(List<ProductCropPlanSumViewDto> sumList, BigDecimal qualityTotal, BigDecimal historyQualityTotal, BigDecimal calculateOneAmountUsedTotal, BigDecimal oneAmountUsedTotal, BigDecimal differenceOneAmountUsedTotal, BigDecimal amountUsedSumTotal, BigDecimal differenceAmountUsedSumTotal) {
        List<ProductCropPlanSumViewDto> sumViewDtos = sumList.stream().sorted(Comparator.comparing(f -> f.getPartCode() + "-" + f.getMaterialCode())).toList();

        List<ProductCropPlanSumViewDto> returnSumList = new ArrayList<>(sumViewDtos);
        //合计数据
        ProductCropPlanSumViewDto tmpSum = new ProductCropPlanSumViewDto();
        tmpSum.setQuality(qualityTotal);
        tmpSum.setHistoryQuality(historyQualityTotal);
        tmpSum.setCalculateOneAmountUsed(calculateOneAmountUsedTotal);
        tmpSum.setOneAmountUsed(oneAmountUsedTotal);
        tmpSum.setDifferenceOneAmountUsed(differenceOneAmountUsedTotal);
        tmpSum.setAmountUsedSum(amountUsedSumTotal);
        tmpSum.setDifferenceAmountUsedSum(differenceAmountUsedSumTotal);

        tmpSum.setMaterialCode("合计");
        HashMap<String, Integer> hashMap = new HashMap<>(1);
        hashMap.put("colSpan", 4);
        tmpSum.setMaterialCode_cellConfig(hashMap);

        returnSumList.add(tmpSum);


        return returnSumList;
    }


    /**
     * 组合详情数据
     *
     * @param timesViewDtos tmp时间
     * @return {@link JSONArray}
     */
    private JSONArray mixDetailData(List<ProductCropPlanTimesViewDto> timesViewDtos, ProductCropPlanPartCodeViewDto partCodeViewDto) {

        JSONArray returnArray = new JSONArray();
        if (CollUtil.isNotEmpty(timesViewDtos)) {
            Map<String, List<ProductCropPlanTimesViewDto>> stringListMap = timesViewDtos.stream().collect(Collectors.groupingBy(i -> String.valueOf(i.getFlowingId())));

            stringListMap.forEach((flowingId, tmpTimes) -> {
                //第一次按照床次分组
                Map<String, List<ProductCropPlanTimesViewDto>> timesMap = tmpTimes.stream().collect(Collectors.groupingBy(i -> String.valueOf((i.getMarkerBedNum()))));
                timesMap.forEach((bedNum, detailList) -> {
                    if (CollUtil.isNotEmpty(detailList)) {
                        //第二次分组通过任务分组
                        Map<Integer, List<ProductCropPlanTimesViewDto>> storeyMap = detailList.stream().collect(Collectors.groupingBy(ProductCropPlanTimesViewDto::getCropTimes));
                        storeyMap.forEach((jobTimes, timesList) -> {
                            if (CollUtil.isNotEmpty(timesList)) {
                                //第三次按照层数分组
                                JSONArray tmpDetailArray = JSONUtil.createArray();
                                Map<Integer, List<ProductCropPlanTimesViewDto>> storeyList = timesList.stream().collect(Collectors.groupingBy(ProductCropPlanTimesViewDto::getCurrentStorey));
                                storeyList.forEach((storey, tmpStoreyList) -> {
                                    if (CollUtil.isNotEmpty(tmpStoreyList)) {

                                        for (int i = 0; i < tmpStoreyList.size(); i++) {
                                            if (i == 0) {
                                                if (CollUtil.isNotEmpty(tmpStoreyList.get(0).getTimesDetailList())) {
                                                    for (int j = 0; j < tmpStoreyList.get(0).getTimesDetailList().size(); j++) {
                                                        ProductCropPlanTimesDetailViewDto detailViewDto = tmpStoreyList.get(i).getTimesDetailList().get(j);
                                                        JSONObject tmpObj = JSONUtil.parseObj(detailViewDto);
                                                        tmpObj.set("jobNumber", tmpStoreyList.size());
                                                        tmpObj.set("flowingId", tmpStoreyList.get(0).getFlowingId());
                                                        //裁剪计划单位
                                                        //总件数=层数*唛架配比
                                                        int qualityTotal = detailViewDto.getCurrentStorey() * detailViewDto.getSizeMarker();
                                                        tmpObj.set("qualityTotal", qualityTotal);


                                                        if (tmpStoreyList.get(0).getTimesDetailList().size() > 1) {
                                                            if (j == 0) {
                                                                tmpObj.set("yardLength_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                tmpObj.set("markerPropLength_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                tmpObj.set("useMarker_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                tmpObj.set("currentStorey_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                tmpObj.set("jobNumber_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                //流水id
                                                                tmpObj.set("flowingId_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                //尺码
//                                                            tmpObj.set("measures_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                //唛架配比
//                                                            tmpObj.set("sizeMarker_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                                //用码量yd 合计
                                                                tmpObj.set("ydYard_cellConfig", getRowSpan(tmpStoreyList.get(i).getTimesDetailList().size()));
                                                            } else {
                                                                tmpObj.set("yardLength_cellConfig", getRowSpan(0));
                                                                tmpObj.set("markerPropLength_cellConfig", getRowSpan(0));
                                                                tmpObj.set("useMarker_cellConfig", getRowSpan(0));
                                                                tmpObj.set("currentStorey_cellConfig", getRowSpan(0));
                                                                tmpObj.set("jobNumber_cellConfig", getRowSpan(0));
                                                                tmpObj.set("flowingId_cellConfig", getRowSpan(0));

                                                                //尺码
//                                                            tmpObj.set("measures_cellConfig", getRowSpan(0));
                                                                //唛架配比
//                                                            tmpObj.set("sizeMarker_cellConfig", getRowSpan(0));
                                                                //用码量yd 合计
                                                                tmpObj.set("ydYard_cellConfig", getRowSpan(0));
                                                            }

                                                        }
                                                        tmpDetailArray.add(tmpObj);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                });
                                returnArray.add(tmpDetailArray);
                            }
                        });

                    }
                });
            });


        }
        return returnArray;
    }

    /**
     * 获取行跨度
     *
     * @param rowSpan 行跨度
     * @return {@link JSONObject}
     */
    private JSONObject getRowSpan(Integer rowSpan) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<ProductCropPlanViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> modelIdList = viewDtoList.stream().map(ProductCropPlanViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();

            List<String> cropIdList = viewDtoList.stream().map(ProductCropPlanViewDto::getId).toList();
            HashMap<String, String> countryMap = queryCountry(cropIdList);

            //获取款式键值对
            Map<String, Model> modelMap = commonLogic.getModelMap(modelIdList);

            for (ProductCropPlanViewDto viewDto : viewDtoList) {
                //写入状态名称
                viewDto.setStatusName(CropPlanStatus.getNameByCode(viewDto.getStatus()));
                if (CollUtil.isNotEmpty(modelMap) && StrUtil.isNotBlank(viewDto.getModelId())) {
                    Model model = modelMap.get(viewDto.getModelId());
                    if (model != null) {
                        viewDto.setModelCode(model.getModelCode());
                        viewDto.setStyleClassifyName(model.getStyleClassifyName());
                        viewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                        viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                    }
                }

                if (CollUtil.isNotEmpty(countryMap)) {
                    String country = countryMap.get(viewDto.getId());
                    viewDto.setCountry(country);
                }

                viewDto.setCropTypeName(viewDto.getCropType() ? "补裁" : "常规裁");
                buttonState(viewDto);

            }
        }
    }

    /**
     *  按钮状态
     *
     * @param viewDto 查看dto
     */
    private static void buttonState(ProductCropPlanViewDto viewDto) {
        if (CropPlanStatus.WAIT.getCode().equals(viewDto.getStatus())) {
            viewDto.setBtnsStatus(CropPlanBtnsStatus.ONE.getCode());
        }
        if (CropPlanStatus.WAIT_DISTRIBUTE.getCode().equals(viewDto.getStatus()) ||
                CropPlanStatus.BACK.getCode().equals(viewDto.getStatus())) {
            viewDto.setBtnsStatus(CropPlanBtnsStatus.TWO.getCode());
        }
        if (CropPlanStatus.DISTRIBUTE.getCode().equals(viewDto.getStatus())) {
            viewDto.setBtnsStatus(CropPlanBtnsStatus.FOUR.getCode());
        }

        if (viewDto.getCropType()) {
            if (CropPlanStatus.WAIT_DISTRIBUTE.getCode().equals(viewDto.getStatus()) ||
                    CropPlanStatus.BACK.getCode().equals(viewDto.getStatus())) {
                viewDto.setBtnsStatus(CropPlanBtnsStatus.FIVE.getCode());
            }
            if (CropPlanStatus.DISTRIBUTE.getCode().equals(viewDto.getStatus())) {
                viewDto.setBtnsStatus(CropPlanBtnsStatus.SIX.getCode());
            }
        }
    }


    /**
     * 获取裁剪单号
     * todo 暂时先写一个私有方法，之后提取到一个专门的主键服务
     *
     * @return {@link String}
     */
    private String getCropNumber() {
        String cropNumberBefore = "CJ";

        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0

        String cropNumber = cropNumberBefore + LocalDateTime.now().getYear() + LocalDateTime.now().getMonthValue() + LocalDateTime.now().getDayOfMonth() + getRealNumber(i);

        List<CropPlan> cropPlans = biz.queryList(ProductCropPlanQueryDto.builder().eqCropCode(cropNumber).build());
        if (CollUtil.isNotEmpty(cropPlans)) {
            getCropNumber();
        }
        return cropNumber;
    }

    /**
     * 获取订单后四位随机数，如果不足四位则补零
     *
     * @param number 我
     * @return {@link String}
     */
    private String getRealNumber(int number) {
        String numberStr = String.valueOf(number);
        if (numberStr.length() == 4) {
            return numberStr;
        }
        if (numberStr.length() < 4) {
            return "0".repeat(4 - numberStr.length()) + numberStr;
        }
        return "";
    }


    /**
     * 获取款式bom  布种+货号对应的bom明细数据
     *
     * @param modelId
     * @return
     */
    private Map<String, List<ModelBom>> getModelBomPartCodeAndArticleNoMap(String modelId) {
        //查询bom的单位
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelBomList)) {
            return null;
        }
        Map<String, List<ModelBom>> paramsMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(modelBomList)) {
//            paramsMap = modelBomList.stream().filter(i->StrUtil.isNotBlank(i.getPartCode())).collect(Collectors.groupingBy(ModelBom::getPartCode));
//        }

        //注：这个是后面 款式bom 和款式bom详情改的接口，然后这边需要转换一下，   布种+货号才是  对应的款式bom明细数据
        if (CollUtil.isNotEmpty(modelBomList)) {
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBomList.stream().map(ModelBom::getId).toList()).build());
            if (CollUtil.isNotEmpty(modelBomItems)) {
                Map<String, List<ModelBomItem>> bomIdGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
                modelBomList.forEach(modelBom -> {
                    List<ModelBomItem> modelBomItemList = bomIdGroup.get(modelBom.getId());
                    if (CollUtil.isNotEmpty(modelBomItemList)) {
                        modelBomItemList.forEach(modelBomItem -> paramsMap.put(modelBom.getPartCode() + "-" + modelBomItem.getColourArticleNo(), Collections.singletonList(modelBom)));
                    }
                });
            }
        }
        return paramsMap;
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



    private void updateUsageBatch(String id, List<CropPlanTimes> timesModifyDtoArrayList) {
        List<ProductCropPlanTimesViewDto> productCropPlanTimesViewDtos = timesService.queryList(ProductCropPlanTimesQueryDto.builder().idList(timesModifyDtoArrayList.stream().map(CropPlanTimes::getId).toList()).build());
        Map<String, ProductCropPlanTimesViewDto> cropPlanTimesViewDtoMap = productCropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));


        List<CropInstructFormViewDto> cropInstructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().productCropPlanId(id).build());
        if (CollUtil.isNotEmpty(cropInstructFormViewDtos)){

            List<CropInstructFormModifyDto> instructFormModifyDtos = new ArrayList<>();
            cropInstructFormViewDtos.forEach(f ->{

                CropInstructFormModifyDto cropInstructForm = CropInstructFormModifyDto.builder().build();
                cropInstructForm.setId(f.getId());
                BigDecimal historyUsedNumber = f.getHistoryUsedNumber() != null ? f.getHistoryUsedNumber() : f.getUsedNumber();
                cropInstructForm.setHistoryUsedNumber(historyUsedNumber);

                ProductCropPlanTimesViewDto cropPlanTimesViewDto = cropPlanTimesViewDtoMap.get(f.getCropPlanTimesId());
                if (ObjectUtil.isNotEmpty(cropPlanTimesViewDto)){
                    cropInstructForm.setUsedNumber(cropPlanTimesViewDto.getUseYard());
                }

                instructFormModifyDtos.add(cropInstructForm);
            });
            cropInstructFormClient.updateUsageBatch(instructFormModifyDtos);
        }

//        cropInstructFormClient.updateUsage(CropInstructFormModifyDto.builder().productCropPlanId(id).build());
    }


    /**
     * 新增补裁裁剪计划
     *
     * @param postVo vo
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addRestockCropPlan(CropPlanRestockPostVo postVo) {
        // 查询裁剪计划
        CropPlan cropPlan = getCropPlan(postVo);

        // 查询款式信息
        Model model = modelBiz.queryById(cropPlan.getModelId());
        if (model == null) {
            throw new ServiceException("款式不存在");
        }

        if (CollUtil.isEmpty(postVo.getRestockDetailsPostVoList())) {
            throw new ServiceException("补裁明细不能为空");
        }

        // 新增补裁计划
        ProductCropPlanAddDto planAddDto = CropPlanMapper.INSTANCE.entity2AddDto(cropPlan);
        planAddDto.setCropType(true);
        planAddDto.setStatus(CropPlanStatus.WAIT_DISTRIBUTE.getCode());
        planAddDto.setOriginPlanId(cropPlan.getId());
        planAddDto.setRestockStatus(postVo.getRestockStatus());
        planAddDto.setCropCode(getCropNumber());
        planAddDto.setCreator(null);
        planAddDto.setCreateTime(null);
        planAddDto.setCreateName(null);
        planAddDto.setUpdater(null);
        planAddDto.setUpdateTime(null);
        planAddDto.setUpdateName(null);
        String newCropPlanId = biz.add(planAddDto);

        List<ProductCropPlanTimesDetailAddDto> detailAddDtoList = getTimesDetailAddDtoList(postVo, cropPlan, newCropPlanId, planAddDto, model);

        return timesDetailBiz.batchAdd(detailAddDtoList);
    }

    /**
     * 获取补裁计划对应工作指令单的顺序号
     *
     * @param postVo        vo
     * @param cropPlan      裁剪计划
     * @param newCropPlanId 新增计划id
     * @param planAddDto    计划
     * @param model         款式信息
     * @return {@link List }<{@link ProductCropPlanTimesDetailAddDto }>
     */
    private List<ProductCropPlanTimesDetailAddDto> getTimesDetailAddDtoList(CropPlanRestockPostVo postVo, CropPlan cropPlan,
                                                                            String newCropPlanId, ProductCropPlanAddDto planAddDto, Model model) {
        // 查询裁剪计划对应的工作指令单对应的所有顺序号
        List<Integer> serialNumberList = getSerialNumberList(cropPlan);

        // 补裁计划生成有两个状态：1,全部补裁 2,部分补裁
        // 全部补裁：这个货号下的BOM布种信息全部新增(唯一标识是：顺序号+布种)。 2：部分补裁：这个货号下的BOM布种信息对应的新增。
        // 部分补裁逻辑
        List<String> errorList = new ArrayList<>();
        List<ProductCropPlanTimesDetailAddDto> detailAddDtoList = new ArrayList<>();
        List<RestockPlanDetailAddDto> restockPlanDetailAddDtoList = new ArrayList<>();
        List<CropPlanRestockDetailsPostVo> restockDetailsPostVoList = postVo.getRestockDetailsPostVoList();

        // 查询货号信息
        Map<String, String> colourGroupsMap = getColourGroupsMap(model);
        // 班组信息
        Map<String, String> deptViewDtoMap = getDeptViewDtoMap(restockDetailsPostVoList);
        if (!postVo.getRestockStatus()) {
            // 编号可以进行分段（1-20，40-50）
            Map<String, List<CropPlanRestockDetailsPostVo>> postVoGroup = getPostVoGroup(restockDetailsPostVoList, errorList, serialNumberList);
            int cropTimes = 0;
            for (Map.Entry<String, List<CropPlanRestockDetailsPostVo>> voEntry : postVoGroup.entrySet()) {
                List<CropPlanRestockDetailsPostVo> postVoList = voEntry.getValue();
                String entryKey = voEntry.getKey();
                // 判断这个列表中开始编号和结束编号是否存在重叠
                if (hasOverlap(postVoList, entryKey, errorList)) {
                    continue;
                }

                for (CropPlanRestockDetailsPostVo detailsPostVo : postVoList) {
                    String partCode = detailsPostVo.getPartCode();
                    // 封装补裁明细
                    String code = detailsPostVo.getStartNum() + "-" + detailsPostVo.getEndNum();
                    detailsPostVo.setCode(code);
                    // 班组信息
                    String deptName = deptViewDtoMap.get(detailsPostVo.getDeptId());
                    detailsPostVo.setDeptName(deptName);
                    // 封装裁剪计划裁次表
                    cropTimes++;
                    String timesId = getTimesId(newCropPlanId, planAddDto, detailsPostVo, partCode, cropTimes, colourGroupsMap);
                    // 封装裁剪计划裁次详情表
                    encapsulateTimesDetailAdd(newCropPlanId, planAddDto, detailsPostVo, partCode, timesId, detailAddDtoList);
                    // 封装补裁明细
                    encapsulateRestockPlan(newCropPlanId, planAddDto, detailsPostVo, partCode, restockPlanDetailAddDtoList);
                }
            }
        } else {
            // 查询原裁剪计划对应的裁次详情
            Map<String, Set<String>> cropPlanTimeGroup = getCropPlanTimeGroup(cropPlan);
            Set<String> serialNumberSet = new HashSet<>();
            int cropTimes = 0;
            int index = 0;
            for (CropPlanRestockDetailsPostVo detailsPostVo : restockDetailsPostVoList) {
                index++;
                // 校验字段数据是否符合要求
                if (checkNullValue(detailsPostVo, errorList, index, serialNumberSet, serialNumberList)) {
                    continue;
                }

                if (CollUtil.isEmpty(cropPlanTimeGroup) ||
                        !cropPlanTimeGroup.containsKey(detailsPostVo.getArticleNo())) {
                    continue;
                }
                // 班组信息
                String deptName = deptViewDtoMap.get(detailsPostVo.getDeptId());
                detailsPostVo.setDeptName(deptName);

                Set<String> partCodeList = cropPlanTimeGroup.get(detailsPostVo.getArticleNo());
                for (String partCode : partCodeList) {
                    cropTimes++;
                    // 封装裁剪计划裁次表
                    String timesId = getTimesId(newCropPlanId, planAddDto, detailsPostVo, partCode, cropTimes, colourGroupsMap);
                    // 封装裁剪计划裁次详情表
                    encapsulateTimesDetailAdd(newCropPlanId, planAddDto, detailsPostVo, partCode, timesId, detailAddDtoList);
                    // 封装补裁明细
                    encapsulateRestockPlan(newCropPlanId, planAddDto, detailsPostVo, partCode, restockPlanDetailAddDtoList);
                }
            }
        }
        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(String.join(",", errorList));
        }

        if (CollUtil.isEmpty(detailAddDtoList)) {
            throw new ServiceException("无裁剪数据可新增");
        }

        if (CollUtil.isNotEmpty(restockPlanDetailAddDtoList)) {
            restockPlanDetailBiz.batchAdd(restockPlanDetailAddDtoList);
        }
        return detailAddDtoList;
    }

    /**
     *  获取班组信息
     *
     * @param restockDetailsPostVoList 列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getDeptViewDtoMap(List<CropPlanRestockDetailsPostVo> restockDetailsPostVoList) {
        List<String> deptIdList = restockDetailsPostVoList.stream().map(CropPlanRestockDetailsPostVo::getDeptId).distinct().toList();
        List<AccountDeptViewDto> deptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        if (CollUtil.isEmpty(deptViewDtoList)) {
            return Collections.emptyMap();
        }
        return deptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
    }

    /**
     *  获取补裁计划对应工作指令单对应所有顺序号
     *
     * @param restockDetailsPostVoList 补裁计划详情
     * @param errorList 错误信息
     * @param serialNumberList 顺序号
     * @return {@link Map }<{@link String }, {@link List }<{@link CropPlanRestockDetailsPostVo }>>
     */
    private Map<String, List<CropPlanRestockDetailsPostVo>> getPostVoGroup(List<CropPlanRestockDetailsPostVo> restockDetailsPostVoList, List<String> errorList,
                                                                            List<Integer> serialNumberList) {
        int index = 1;
        Map<String, List<CropPlanRestockDetailsPostVo>> postVoGroup = new HashMap<>();
        for (CropPlanRestockDetailsPostVo dto : restockDetailsPostVoList) {
            checkPartRestock(dto, errorList, index, serialNumberList);
            String key = String.format("%s-%s-%s-%s",
                    dto.getSerialNumber(),
                    dto.getArticleNo(),
                    dto.getPartCode(),
                    dto.getMeasures());
            postVoGroup.computeIfAbsent(key, k -> new ArrayList<>()).add(dto);
            index++;
        }
        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(String.join(",", errorList));
        }
        return postVoGroup;
    }


    /**
     *  判断编号区间是否重叠
     *
     * @param postVoList 列表
     * @param entryKey 键
     * @param errorList 错误列表
     * @return boolean
     */
    private boolean hasOverlap(List<CropPlanRestockDetailsPostVo> postVoList, String entryKey, List<String> errorList) {
        if (postVoList.size() <= 1) {
            return false;
        }

        // 先按开始编号排序
        postVoList.sort(Comparator.comparing(CropPlanRestockDetailsPostVo::getStartNum));

        // 检查相邻元素是否有重叠
        for (int i = 1; i < postVoList.size(); i++) {
            CropPlanRestockDetailsPostVo prev = postVoList.get(i - 1);
            CropPlanRestockDetailsPostVo curr = postVoList.get(i);

            if (curr.getStartNum().compareTo(prev.getEndNum()) <= 0) {
                errorList.add("顺序号" + curr.getSerialNumber() + " 编号区间存在重叠: [" +
                        prev.getStartNum() + "-" + prev.getEndNum() + "] 与 [" +
                        curr.getStartNum() + "-" + curr.getEndNum() + "]");
                return true;
            }
        }
        return false;
    }

    /**
     *  获取裁剪计划对应工作指令单对应所有顺序号
     *
     * @param cropPlan 裁剪计划
     * @return {@link Map }<{@link String }, {@link Set }<{@link String }>>
     */
    private Map<String, Set<String>> getCropPlanTimeGroup(CropPlan cropPlan) {
        List<CropPlanTimes> cropPlanTimes = timesBiz.queryList(ProductCropPlanTimesQueryDto.builder()
                .cropPlanId(cropPlan.getId()).build());
        if (CollUtil.isEmpty(cropPlanTimes)) {
            throw new ServiceException("原裁剪计划裁次不存在，请检查！");
        }
        return cropPlanTimes.stream().collect(Collectors
                .groupingBy(CropPlanTimes::getArticleNo, Collectors.mapping(CropPlanTimes::getPartCode, Collectors.toSet())));
    }

    private Map<String, String> getColourGroupsMap(Model model) {
        List<ModelColourGroup> colourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(colourGroups)) {
            return new HashMap<>();
        }
        return colourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getIndexPartCode));
    }

    /**
     * 校验部分补裁字段数据是否符合要求
     *
     * @param detailsPostVo    裁剪计划详情
     * @param errorList        错误信息
     * @param index            顺序号
     * @param serialNumberList 顺序号列表
     */
    private void checkPartRestock(CropPlanRestockDetailsPostVo detailsPostVo, List<String> errorList, int index, List<Integer> serialNumberList) {
        // 校验字段数据是否符合要求
        if (checkField(detailsPostVo, errorList, index)) {
            return;
        }
        if (!serialNumberList.contains(detailsPostVo.getSerialNumber())) {
            errorList.add("第" + index + "行顺序号不存在");
        }
    }

    private static void encapsulateRestockPlan(String newCropPlanId, ProductCropPlanAddDto planAddDto, CropPlanRestockDetailsPostVo detailsPostVo, String partCode, List<RestockPlanDetailAddDto> restockPlanDetailAddDtoList) {
        RestockPlanDetailAddDto restockPlanDetailAddDto = RestockPlanDetailAddDto.builder()
                .cropPlanId(newCropPlanId)
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .measures(detailsPostVo.getMeasures())
                .partCode(partCode)
                .sortNumber(detailsPostVo.getSerialNumber())
                .restockNum(detailsPostVo.getRestockNum())
                .code(detailsPostVo.getCode())
                .deptId(detailsPostVo.getDeptId())
                .deptName(detailsPostVo.getDeptName())
                .remark(detailsPostVo.getRemark())
                .responsiblePersonName(detailsPostVo.getResponsiblePersonName())
                .isAddAccessory(detailsPostVo.getIsAddAccessory())
                .build();

        restockPlanDetailAddDtoList.add(restockPlanDetailAddDto);
    }

    /**
     *  获取补裁计划对应工作指令单对应所有顺序号
     *
     * @param newCropPlanId 新增计划id
     * @param planAddDto 裁剪计划
     * @param detailsPostVo 明细
     * @param partCode 部位代码
     * @param timesId    裁次id
     * @param detailAddDtoList 封装裁剪计划裁次详情表
     */
    private void encapsulateTimesDetailAdd(String newCropPlanId, ProductCropPlanAddDto planAddDto, CropPlanRestockDetailsPostVo detailsPostVo,
                                           String partCode, String timesId,List<ProductCropPlanTimesDetailAddDto> detailAddDtoList) {
        ProductCropPlanTimesDetailAddDto timesDetailAddDto = ProductCropPlanTimesDetailAddDto.builder()
                .cropPlanId(newCropPlanId)
                .cropPlanTimesId(timesId)
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .partCode(partCode)
                .instructFormId(planAddDto.getInstructFormId())
                .markerBedNum(1)
                .modelId(planAddDto.getModelId())
                .measures(detailsPostVo.getMeasures())
                .imageNum(1)
                .sizeMarker(1)
                .markerLength(ONE)
                .historyMarkerLength(ONE)
                .currentStorey(detailsPostVo.getRestockNum())
                .yardLength(ONE)
                .historyYardLength(ONE)
                .historyMarkerPropLength(ONE)
                .useMarker(ONE)
                .historyUseMarker(ONE)
                .markerPropLength(ONE)
                .ydYard(ONE)
                .historyYardLength(ONE)
                .sortNumber(String.valueOf(detailsPostVo.getSerialNumber()))
                .sortQuality(detailsPostVo.getSerialNumber() + ":" + detailsPostVo.getRestockNum())
                .code(detailsPostVo.getCode())
                .cropTimes(1)
                .build();
        detailAddDtoList.add(timesDetailAddDto);
    }

    /**
     *  获取裁剪计划裁次表ID
     *
     * @param newCropPlanId  新增裁剪计划ID
     * @param planAddDto  新增裁剪计划
     * @param detailsPostVo 新增列表
     * @param partCode 布种
     * @param cropTimes 裁次
     * @return {@link String }
     */
    private String getTimesId(String newCropPlanId, ProductCropPlanAddDto planAddDto,
                              CropPlanRestockDetailsPostVo detailsPostVo, String partCode, int cropTimes, Map<String, String> colourGroupsMap) {
        ProductCropPlanTimesAddDto timesAddDto = ProductCropPlanTimesAddDto.builder()
                .cropPlanId(newCropPlanId)
                .cropCode(planAddDto.getCropCode())
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .partCode(partCode)
//                .partCodeMemo(partCode)
                .instructFormId(planAddDto.getInstructFormId())
                .markerBedNum(1)
                .cropTimes(cropTimes)
                .historyMarkerLength(ONE)
                .markerLength(ONE)
                .currentStorey(detailsPostVo.getRestockNum())
                .stopUseStatus(Boolean.FALSE).flowingId(cropTimes)
                .build();

        String indexPartCode = colourGroupsMap.get(timesAddDto.getArticleNo());
        timesAddDto.setMainFlag(Objects.equals(indexPartCode, partCode));
        return timesService.createSimpleTimes(timesAddDto);
    }

    /**
     *  校验字段数据是否符合要求
     *
     * @param detailsPostVo 详情
     * @param errorList 错误信息
     * @param index 索引
     * @param serialNumberSet 顺序号Set
     * @param serialNumberList 顺序号
     * @return boolean
     */
    private boolean checkNullValue(CropPlanRestockDetailsPostVo detailsPostVo, List<String> errorList,
                                   int index, Set<String> serialNumberSet, List<Integer> serialNumberList) {
        if (checkField(detailsPostVo, errorList, index)) {
            return true;
        }
        if (!serialNumberSet.add(String.valueOf(detailsPostVo.getSerialNumber()))) {
            errorList.add("第" + index + "行顺序号对应布种重复");
            return true;
        }

        if (serialNumberList.contains(detailsPostVo.getSerialNumber())) {
            errorList.add("第" + index + "行顺序号已存在");
            return true;
        }

        Integer startNum = detailsPostVo.getStartNum();
        // 结束编号
        Integer endNum = detailsPostVo.getEndNum();
        if (startNum > endNum) {
            errorList.add("第" + index + "行编号范围有误：开始编号大于结束编号");
            return true;
        }

        if (endNum - startNum + 1 != detailsPostVo.getRestockNum()) {
            errorList.add("第" + index + "行编号范围有误：编号范围与补裁数量不一致");
            return true;
        }
        detailsPostVo.setCode(startNum + "-" + endNum);
        return false;
    }


    /**
     * 推送补裁裁剪任务单
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean pushRestockInstructForm(String id) {
        // 查询当前的裁剪计划
        CropPlan cropPlan = biz.queryById(id);
        CropPlan originPlan = getOriginPlan(cropPlan);

        // 查询款式信息
        Model model = modelBiz.queryById(cropPlan.getModelId());
        if (model == null) {
            throw new ServiceException("款式不存在");
        }

        // 查询当前的裁剪计划明细
        List<ProductCropPlanTimesViewDto> planTimesViewDtoList = timesService.queryList(ProductCropPlanTimesQueryDto
                .builder().cropPlanId(id).build());
        if (CollUtil.isEmpty(planTimesViewDtoList)) {
            throw new ServiceException("无裁剪明细数据可推送，请检查！");
        }

        // 查询货号信息
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto
                .builder().modelId(cropPlan.getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("货号信息不存在");
        }

        Map<String, String> colourMap = new HashMap<>();
        Map<String, String> indexPartCodeMap = new HashMap<>();
        for (ModelColourGroup colourGroup : modelColourGroups) {
            colourMap.put(colourGroup.getColourArticleNo(), colourGroup.getColourDetails());
            indexPartCodeMap.put(colourGroup.getColourArticleNo(), colourGroup.getIndexPartCode());
        }

        //获取订单下各个颜色的订单数量的键值对
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqStyleId(cropPlan.getModelId()).build());
        Map<String, Long> orderNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderNumMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo, Collectors.summingLong(OrderDetails::getNumber)));
        }

        // 查询对应的裁剪任务分配列表
        Map<String, ClassMeteViewDto> classMeteMap = getClassMeteMap(originPlan);

        //查询 bom对应的物料信息
        HashMap<String, String> materialColorMap = new HashMap<>();
        Map<String, String> modelBomColorMap = getModelBomColorMap(planTimesViewDtoList, cropPlan);
        List<CropInstructFormAddDto> cropInstructFormAddDtoList = new ArrayList<>();
        List<ClassMeteAddDto> classMeteAddDtoList = new ArrayList<>();
        int flowingId = 1;
        //编码时间戳生成
        long l = System.currentTimeMillis();

        // 裁剪计划明细关联尺码根据货号进行分组
        Map<String, List<ProductCropPlanTimesDetailViewDto>> articleNoMap = new HashMap<>();

        for (ProductCropPlanTimesViewDto viewDto : planTimesViewDtoList) {
            List<ProductCropPlanTimesDetailViewDto> timesDetailList = viewDto.getTimesDetailList();
            if (CollUtil.isEmpty(timesDetailList)) {
                continue;
            }

            String articleNo = viewDto.getArticleNo();
            articleNoMap.computeIfAbsent(articleNo, k -> new ArrayList<>()).addAll(timesDetailList);

            ClassMeteViewDto classMeteViewDto = classMeteMap.get(articleNo);
            if (classMeteViewDto == null) {
                throw new ServiceException("无此货号信息对应的分配班组信息：" + articleNo);
            }

            String cropTaskCode = "CJRWD" + (l + flowingId);
            CropInstructFormAddDto instructFormAddDto = getCropInstructFormAddDto(viewDto, cropPlan, model, colourMap,
                    cropTaskCode, materialColorMap, indexPartCodeMap);
            instructFormAddDto.setWorkshopId(classMeteViewDto.getDeptId());
            instructFormAddDto.setWorkshopName(classMeteViewDto.getDeptName());
            instructFormAddDto.setIsClassMete(true);
            instructFormAddDto.setCropType( true);
            // 物料颜色
            String itemColourKey = viewDto.getModelId() + "-" + viewDto.getArticleNo() + "-" + viewDto.getPartCode();
            instructFormAddDto.setItemColour(modelBomColorMap.getOrDefault(itemColourKey, ""));

            flowingId++;
            cropInstructFormAddDtoList.add(instructFormAddDto);

        }

        // 裁剪班组
        Map<String, Long> finalOrderNumMap = orderNumMap;
        classMeteMap.forEach((articleNo, classMeteViewDto) -> {

            // 裁次数量
            List<ProductCropPlanTimesDetailViewDto> detailViewDtos = articleNoMap.get(articleNo);
            if (CollUtil.isEmpty(detailViewDtos)) {
                return;
            }
            int cropNumber = detailViewDtos.stream().mapToInt(detail -> detail.getSizeMarker() *
                    detail.getCurrentStorey() * detail.getImageNum()).sum();
            ClassMeteAddDto meteAddDto = ClassMeteAddDto.builder()
                    .tenantId(classMeteViewDto.getTenantId())
                    .modelId(classMeteViewDto.getModelId())
                    .modelCode(classMeteViewDto.getModelCode())
                    .articleNo(classMeteViewDto.getArticleNo())
                    .itemColour(classMeteViewDto.getItemColour())
                    .number(Math.toIntExact(finalOrderNumMap.getOrDefault(classMeteViewDto.getArticleNo(), 0L)))
                    .cropPlanId(cropPlan.getId())
                    .cropPlanNo(cropPlan.getCropCode())
                    .cropNumber(cropNumber)
                    .deptId(classMeteViewDto.getDeptId())
                    .deptName(classMeteViewDto.getDeptName())
                    .status((byte) 1).build();

            classMeteAddDtoList.add(meteAddDto);

        });

        // 更新裁剪计划
        biz.update(ProductCropPlanModifyDto.builder().id(cropPlan.getId()).status(CropPlanStatus.DISTRIBUTE.getCode()).build());

        if (CollUtil.isEmpty(cropInstructFormAddDtoList)) {
            throw new ServiceException("请检查裁剪任务单无数据新增。");
        }

        if (CollUtil.isNotEmpty(classMeteAddDtoList)) {
            classMeteClient.batchAdd(classMeteAddDtoList);
        }
        // 通知裁剪组长
        List<String> roleList = CollUtil.toList(RoleEnum.PTBJL.getName(), RoleEnum.SGJL.getName(), RoleEnum.CGJL.getName(),
                RoleEnum.PTBKZ.getName(), RoleEnum.CCKZ.getName(),
                RoleEnum.CCZZ.getName(), RoleEnum.MJS.getName(), RoleEnum.PTBSJY.getName(), RoleEnum.FPTYDSY.getName(),
                RoleEnum.SCBSJY.getName(), RoleEnum.CPCSZZ.getName(), RoleEnum.YXHZZ.getName(), RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName(), RoleEnum.CGS.getName());
        List<AccountUserViewDto> roleViewDtoList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.
                builder().roleNameList(roleList).build());
        if (CollUtil.isNotEmpty(roleViewDtoList)) {
            List<String> noticeUserIdList = roleViewDtoList.stream().map(AccountUserViewDto::getId).distinct().toList();
            String content = "款号：" + model.getModelCode() + "补裁裁剪任务单已生成，请及时处理！";
            // 邮件和站内信
            this.noticeMessage(cropPlan.getTenantId(), "生成补裁裁剪任务单", content, noticeUserIdList);
            // 邮件通知
            String emailContent = getEmailContent(cropPlan);
            if (StrUtil.isNotBlank(emailContent)) {
                this.emailNoticeMessage(cropPlan.getTenantId(), "补裁任务单生成通知-款号" + model.getModelCode() + "补裁计划",
                        emailContent, noticeUserIdList);
            }
        }
        return CollUtil.isNotEmpty(cropInstructFormClient.addBatch(cropInstructFormAddDtoList));
    }

    /**
     *  获取邮件内容
     *
     * @param cropPlan 补裁裁剪计划id
     * @return {@link String }
     */
    private String getEmailContent(CropPlan cropPlan) {
        // 获取补裁裁剪计划信息
        RestockPlanDetailQueryDto detailQueryDto = RestockPlanDetailQueryDto.builder()
                .cropPlanId(cropPlan.getId()).build();
        detailQueryDto.setSortColumn("+sort_number,+code");
        List<RestockPlanDetail> restockPlanDetails = restockPlanDetailBiz.queryList(detailQueryDto);
        if (CollUtil.isEmpty(restockPlanDetails)) {
            return null;
        }
        Boolean restockStatus = cropPlan.getRestockStatus();
        if (restockStatus == null) {
            return null;
        }

        // 获取裁剪计划信息用于获取款号
        Model model = modelBiz.queryById(cropPlan.getModelId());
        // 构建邮件内容
        StringBuilder content = new StringBuilder();
        content.append("您好！<br>");
        content.append("系统已生成款号为 ").append(model.getModelCode()).append(" 的补裁任务单，具体补裁信息如下：<br>");

        // 判断当前是否为部分补裁还是全部补裁
        if (!restockStatus) {
            for (RestockPlanDetail detail : restockPlanDetails) {
                content.append("顺序号: ").append(detail.getSortNumber())
                        .append("，组别: ").append(StrUtil.isNotBlank(detail.getDeptName()) ? detail.getDeptName() : "")
                        .append("，尺码: ").append(detail.getMeasures())
                        .append("，布种: ").append(detail.getPartCode())
                        .append("，补裁数量: ").append(detail.getRestockNum())
                        .append("，编号区间为: ").append(detail.getCode())
                        .append("；是否新增辅料：").append(detail.getIsAddAccessory() ? "是" : "否")
                        .append("， 责任人: ").append(StrUtil.isNotBlank(detail.getResponsiblePersonName()) ? detail.getResponsiblePersonName() : "")
                        .append("， 备注: ").append(StrUtil.isNotBlank(detail.getRemark()) ? detail.getRemark() : "")
                        .append("。<br>");
            }

        } else {
            // 按照顺序号 + 货号+ 尺码+ 编号，进行分组
            Map<GroupingKey, List<RestockPlanDetail>> restockPlanDetailGroup = restockPlanDetails.stream().collect(Collectors
                    .groupingBy(rest -> new GroupingKey(rest.getSortNumber(), rest.getArticleNo(), rest.getMeasures(), rest.getCode())));
            for (Map.Entry<GroupingKey, List<RestockPlanDetail>> entry : restockPlanDetailGroup.entrySet()) {
                RestockPlanDetail detail = entry.getValue().get(0);
                content.append("顺序号: ").append(detail.getSortNumber())
                        .append("，组别: ").append(StrUtil.isNotBlank(detail.getDeptName()) ? detail.getDeptName() : "")
                        .append("，尺码: ").append(detail.getMeasures())
                        .append("，布种: ").append("全部布种")
                        .append("，补裁数量: ").append(detail.getRestockNum())
                        .append("，编号区间为: ").append(detail.getCode())
                        .append("；是否新增辅料：").append(detail.getIsAddAccessory() ? "是" : "否")
                        .append("， 责任人: ").append(StrUtil.isNotBlank(detail.getResponsiblePersonName()) ? detail.getResponsiblePersonName() : "")
                        .append("， 备注: ").append(StrUtil.isNotBlank(detail.getRemark()) ? detail.getRemark() : "")
                        .append("。<br>");
            }

        }
        content.append("请裁剪组长根据上述补裁信息统筹安排生产工作，确保按要求完成补裁任务；采购员仓库员请做好物料的收发管理。<br>");
        content.append("特此通知。");
        return content.toString();
    }

    private record GroupingKey(Integer sortNumber, String articleNo, String measures, String code) {

    }

    /**
     * 邮件通知
     *
     * @param tenantId 租户id
     * @param topic 话题
     * @param content  内容
     * @param noticeUserIdList 通知用户id列表
     */
    private void emailNoticeMessage(String tenantId, String topic, String content, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(tenantId);
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic(topic);
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.MAIL.getCode()));
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        messageClient.addMessage(tmpAdd);
    }


    /**
     * 通知消息
     *
     * @param topic            话题
     * @param content          内容
     * @param noticeUserIdList 注意用户id列表
     */
    private void noticeMessage(String tenantId, String topic, String content, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(tenantId);
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic(topic);
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.STATION_MAIL.getCode()));
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        messageClient.addMessage(tmpAdd);
    }


    private Map<String, String> getModelBomColorMap(List<ProductCropPlanTimesViewDto> planTimesViewDtoList, CropPlan cropPlan) {
        // 提取布种
        List<String> partCodeList = planTimesViewDtoList.stream().map(ProductCropPlanTimesViewDto::getPartCode).distinct().toList();
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder()
                .partCodeList(partCodeList).modelId(cropPlan.getModelId()).build());
        if (CollUtil.isEmpty(modelBomList)) {
            return Collections.emptyMap();
        }
        // 提取款式BOM主键查询明细
        List<String> modelBomIdList = new ArrayList<>();
        Map<String, String> modelBomMap = new HashMap<>();
        // 循环映射
        modelBomList.forEach(modelBom -> {
            modelBomIdList.add(modelBom.getId());
            modelBomMap.put(modelBom.getId(), modelBom.getPartCode());
        });

        List<ModelBomItem> modelBomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder()
                .modelBomIdList(modelBomIdList).build());
        if (CollUtil.isEmpty(modelBomItemList)) {
            return Collections.emptyMap();
        }

        Map<String, String> materialColorMap = new HashMap<>();
        for (ModelBomItem modelBomItem : modelBomItemList) {
            String partCode = modelBomMap.get(modelBomItem.getModelBomId());
            if (StrUtil.isBlank(partCode)) {
                continue;
            }
            String key = modelBomItem.getModelId() + "-" + modelBomItem.getColourArticleNo() + "-" + partCode;
            materialColorMap.put(key, modelBomItem.getItemColour());
        }
        return materialColorMap;
    }





    /**
     *  编辑补裁裁剪计划
     *
     * @param postVo 添加裁剪任务单
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateRestockCropPlan(CropPlanRestockPostVo postVo) {
        // 查询补裁计划
        CropPlan cropPlan = biz.queryById(postVo.getId());
        if (cropPlan == null) {
            throw new ServiceException("补裁对应的裁剪计划不存在");
        }

        if (CropPlanStatus.DISTRIBUTE.getCode().equals(cropPlan.getStatus())) {
            throw new ServiceException("补裁对应的裁剪计划已下发");
        }

        // 查询原裁剪计划
        CropPlan originPlan = biz.queryById(cropPlan.getOriginPlanId());
        if (originPlan == null) {
            throw new ServiceException("补裁对应的原裁剪计划不存在");
        }

        // 查询款式信息
        Model model = modelBiz.queryById(cropPlan.getModelId());

        // 删除对应的裁剪计划裁次表和裁剪计划裁次明细表以及对应的补裁明细
        timesBiz.remove(new LambdaQueryWrapper<CropPlanTimes>()
                .eq(CropPlanTimes::getCropPlanId, cropPlan.getId()));
        // 删除裁次明细
        timesDetailBiz.remove(new LambdaQueryWrapper<CropPlanTimesDetail>()
                .eq(CropPlanTimesDetail::getCropPlanId, cropPlan.getId()));
        // 删除补裁明细
        restockPlanDetailBiz.remove(new LambdaQueryWrapper<RestockPlanDetail>()
                .eq(RestockPlanDetail::getCropPlanId, cropPlan.getId()));

        ProductCropPlanAddDto cropPlanAddDto = CropPlanMapper.INSTANCE.entity2AddDto(cropPlan);
        List<ProductCropPlanTimesDetailAddDto> detailAddDtoList = getTimesDetailAddDtoList(postVo, originPlan, cropPlan.getId()
                , cropPlanAddDto, model);

        // 更新裁剪计划对用的补裁状态
        biz.update(ProductCropPlanModifyDto.builder().id(cropPlan.getId()).restockStatus(postVo.getRestockStatus()).build());

        return timesDetailBiz.batchAdd(detailAddDtoList);
    }

    /**
     *  查询常规裁剪计划
     *
     * @param cropPlan 裁剪计划
     * @return {@link CropPlan }
     */
    private CropPlan getOriginPlan(CropPlan cropPlan) {
        if (cropPlan == null) {
            throw new ServiceException("裁剪计划不存在");
        }

        if (!cropPlan.getCropType()) {
            throw new ServiceException("当前裁剪计划非补裁,请检查！");
        }

        // 查询原裁剪计划
        CropPlan originPlan = biz.queryById(cropPlan.getOriginPlanId());
        if (originPlan == null) {
            throw new ServiceException("常规裁剪计划不存在");
        }
        return originPlan;
    }

    /**
     * 获取裁剪任务单
     *
     * @param originPlan 裁剪计划
     * @return {@link Map }<{@link String }, {@link ClassMeteViewDto }>
     */
    private Map<String, ClassMeteViewDto> getClassMeteMap(CropPlan originPlan) {
        List<ClassMeteViewDto> classMeteViewDtoList = classMeteClient.queryList(ClassMeteQueryDto.builder()
                .cropPlanId(originPlan.getId()).status((byte) 1).build());
        if (CollUtil.isEmpty(classMeteViewDtoList)) {
            throw new ServiceException("常规裁剪计划无裁剪分配数据，请检查！");
        }
        return classMeteViewDtoList.stream().collect(Collectors
                .toMap(ClassMeteViewDto::getArticleNo, Function.identity(), (k, v) -> v));
    }

    /**
     * 获取模型BOM布种信息
     *
     * @param model 款式
     * @return {@link Map }<{@link String }, {@link List }<{@link String }>>
     */
    private Map<String, List<String>> getModelBomPartMap(Model model) {
        // 查询BOM布种信息
        List<ModelBom> modelBomList = modelBomBiz.queryBomPartCode(ModelBomQueryDto.builder()
                .modelId(model.getId()).partCodeFlag(true).build());
        if (CollUtil.isEmpty(modelBomList)) {
            throw new ServiceException("没有对应的BOM布种信息");
        }

        // 查询部位代码字典
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.BOM_PART_CODE.getCode()).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            return null;
        }

        // 获取有效的部位代码列表
        List<String> validPartCodes = detailViewDtoList.stream().map(DataDictionaryDetailViewDto::getDictCode).toList();
        Map<String, String> modelBomMap = modelBomList.stream().filter(modelBom -> validPartCodes.contains(modelBom.getPartCode()))
                .collect(Collectors.toMap(ModelBom::getId, ModelBom::getPartCode));

        // 查询BOM明细
        List<String> modelBomIdList = new ArrayList<>(modelBomMap.keySet());
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBomIdList).build());
        if (CollUtil.isEmpty(modelBomItems)) {
            throw new ServiceException("没有对应的BOM明细信息");
        }

        // 按货号分组，收集对应的PartCode列表
        return modelBomItems.stream()
                .filter(item -> modelBomMap.containsKey(item.getModelBomId()))
                .collect(Collectors.groupingBy(ModelBomItem::getColourArticleNo, Collectors.mapping(item -> modelBomMap.get(item.getModelBomId()),
                        Collectors.toList())));
    }

    /**
     *  获取裁剪计划对应工作指令单的顺序号
     *
     * @param postVo 添加补裁计划参数
     * @return {@link CropPlan }
     */
    private CropPlan getCropPlan(CropPlanRestockPostVo postVo) {
        CropPlan cropPlan = biz.queryById(postVo.getId());
        if (cropPlan == null) {
            throw new ServiceException("裁剪计划不存在");
        }

        // 校验当前裁剪计划是否常规裁剪
        if (cropPlan.getCropType()) {
            throw new ServiceException("当前裁剪计划不是常规裁剪,无法新增补裁计划！");
        }
        return cropPlan;
    }

    /**
     *  获取裁剪计划对应工作指令单的顺序号
     *
     * @param cropPlan 裁剪计划
     * @return {@link List }<{@link Integer }>
     */
    private List<Integer> getSerialNumberList(CropPlan cropPlan) {
        List<InstructFormCropSort> formCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder()
                .instructFormId(cropPlan.getInstructFormId()).build());
        if (CollUtil.isEmpty(formCropSortList)) {
            throw new ServiceException("裁剪计划对应的工作指令单不存在");
        }
        // 提取顺序号
        return formCropSortList.stream().map(InstructFormCropSort::getSerialNumber).distinct().toList();
    }

    /**
     *  封装裁剪明细
     *
     * @param detailsPostVo 详情
     * @param newCropPlanId 新裁剪计划id
     * @param planAddDto 添加裁剪计划
     * @param one 1
     * @param detailAddDtoList 添加裁剪计划明细
     */
    private void handleCropPlanTimesDetail(CropPlanRestockDetailsPostVo detailsPostVo,String newCropPlanId, ProductCropPlanAddDto planAddDto,
                                           BigDecimal one, List<ProductCropPlanTimesDetailAddDto> detailAddDtoList, String partCode,
                                           List<RestockPlanDetailAddDto> restockPlanDetailAddDtoList, int cropTimes) {

        // 封装裁剪计划裁次表
        ProductCropPlanTimesAddDto timesAddDto = ProductCropPlanTimesAddDto.builder()
                .cropPlanId(newCropPlanId)
                .cropCode(planAddDto.getCropCode())
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .partCode(partCode)
                .partCodeMemo(partCode)
                .instructFormId(planAddDto.getInstructFormId())
                .markerBedNum(1)
                .cropTimes(cropTimes)
                .historyMarkerLength(one)
                .markerLength(one)
                .currentStorey(detailsPostVo.getRestockNum())
                .stopUseStatus(Boolean.FALSE)
                .build();
        if ("A".equals(detailsPostVo.getPartCode())) {
            timesAddDto.setMainFlag(true);
        }
        String timesId = timesService.createSimpleTimes(timesAddDto);

        // 封装裁剪计划裁次详情表
        ProductCropPlanTimesDetailAddDto timesDetailAddDto = ProductCropPlanTimesDetailAddDto.builder()
                .cropPlanId(newCropPlanId)
                .cropPlanTimesId(timesId)
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .partCode(partCode)
                .instructFormId(planAddDto.getInstructFormId())
                .markerBedNum(1)
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .measures(detailsPostVo.getMeasures())
                .imageNum(1)
                .sizeMarker(1)
                .markerLength(one)
                .historyMarkerLength(one)
                .currentStorey(detailsPostVo.getRestockNum())
                .yardLength(one)
                .historyYardLength(one)
                .historyMarkerPropLength(one)
                .useMarker(one)
                .historyUseMarker(one)
                .markerPropLength(one)
                .ydYard(one)
                .historyYardLength(one)
                .sortNumber(String.valueOf(detailsPostVo.getSerialNumber()))
                .sortQuality(detailsPostVo.getSerialNumber() + ":" + detailsPostVo.getRestockNum())
                .code(detailsPostVo.getCode())
                .cropTimes(1)
                .build();
        detailAddDtoList.add(timesDetailAddDto);

        // 封装补裁明细
        RestockPlanDetailAddDto restockPlanDetailAddDto = RestockPlanDetailAddDto.builder()
                .cropPlanId(newCropPlanId)
                .modelId(planAddDto.getModelId())
                .articleNo(detailsPostVo.getArticleNo())
                .measures(detailsPostVo.getMeasures())
                .partCode(partCode)
                .sortNumber(detailsPostVo.getSerialNumber())
                .restockNum(detailsPostVo.getRestockNum()).build();

        restockPlanDetailAddDtoList.add(restockPlanDetailAddDto);
    }

    /**
     *  校验字段数据是否符合要求
     *
     * @param detailsPostVo 详情
     * @param errorList 错误信息
     * @param index 索引
     * @return boolean 错误信息
     */
    private boolean checkField(CropPlanRestockDetailsPostVo detailsPostVo, List<String> errorList, int index) {
        if (detailsPostVo.getSerialNumber() == null) {
            errorList.add("第" + index + "行顺序号不能为空");
            return true;
        }
        if (StrUtil.isBlank(detailsPostVo.getArticleNo())) {
            errorList.add("第" + index + "行货号不能为空");
            return true;
        }
        if (detailsPostVo.getRestockNum() == null) {
            errorList.add("第" + index + "行补裁数量不能为空");

        }

        if (detailsPostVo.getRestockNum() <= 0) {
            errorList.add("第" + index + "行补裁数量不能小于0");
            return true;
        }
        return false;
    }

}
