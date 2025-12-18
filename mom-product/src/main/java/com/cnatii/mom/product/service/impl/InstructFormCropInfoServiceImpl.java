package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.product.CropPlanStatus;
import com.cnatii.mom.common.enums.product.InstructStatus;
import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.common.enums.product.UsedStatus;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.InstructFormAddDto;
import com.cnatii.mom.common.product.dto.add.InstructFormCropInfoAddDto;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.InstructFormCropInfoMapper;
import com.cnatii.mom.product.service.InstructFormCropInfoService;
import com.cnatii.mom.product.service.InstructFormCropSortService;
import com.cnatii.mom.product.service.MessagePushServce;
import com.cnatii.mom.product.utils.InstructFormCropInfoQueryUtil;
import com.cnatii.mom.product.vo.output.ArticleNoDataSource;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoGetReportMergerVo;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 工作指令单裁剪信息设置表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class InstructFormCropInfoServiceImpl implements InstructFormCropInfoService {

    @Resource
    private InstructFormCropInfoBiz instructFormCropInfoBiz;
    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private InstructFormCropSortService instructFormCropSortService;

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private InstructFormCropInfoQueryUtil instructFormCropInfoQueryUtil;
    @Resource
    private ModelPartBiz modelPartBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    @Resource
    private MessagePushServce messagePushServce;

    @Override
    public String instructFormCropbatchadd(UpdateStatus updateStatus, List<InstructFormCropInfoVo> instructFormCropInfoVoList) {

        if (CollectionUtil.isEmpty(instructFormCropInfoVoList)) {
            throw new ServiceException("保存数据不能为空");
        }

        InstructFormCropInfoVo instructFormCropInfoVo = instructFormCropInfoVoList.stream().findFirst().orElse(null);
        if (instructFormCropInfoVo == null) {
            return null;
        }
        String instructSettingSortId = instructFormCropInfoVo.getInstructSettingSortId();
        ArticleNoDataSource ards = instructFormCropInfoVo.getArticleNoDataSources().stream().findFirst().orElse(null);
        if (ards == null) {
            return null;
        }
        String styleId = ards.getStyleId();
        String finalInstructFormId = null;
        String code = String.valueOf(System.currentTimeMillis());

        List<InstructFormCropInfoAddDto> finalInstructFormCropInfoAddDtoList = new ArrayList<>();
        instructFormCropInfoVoList.forEach(instructFormCropInfoVo1 ->
                instructFormCropInfoVo1.getArticleNoDataSources().forEach(articleNoDataSource -> {

                    Integer sort = articleNoDataSource.getNum();
                    articleNoDataSource.getDataSource().forEach(instructFormCropInfoGetReportMergerVo -> {
                        instructFormCropInfoGetReportMergerVo.setSort(sort);
                        instructFormCropInfoGetReportMergerVo.setInstructSettingSortId(instructSettingSortId);
                    });
                    List<InstructFormCropInfoAddDto> instructFormCropInfoAddDto = InstructFormCropInfoMapper.INSTANCE.postVoMereger2Dto(articleNoDataSource.getDataSource());
                    finalInstructFormCropInfoAddDtoList.addAll(instructFormCropInfoAddDto);

                }));


        if (UpdateStatus.ADD.getValue().equals(updateStatus.getValue())) {
            String zld = instructFormBiz.add(InstructFormAddDto.builder().cropPlantStatus(CropPlanStatus.WAIT_DISTRIBUTE.getCode()).instructFormCode(code).styleId(ards.getStyleId()).status(InstructStatus.ON.getValue()).build());
            if (zld == null) {
                throw new ServiceException("保存工作指令单异常");
            }
            finalInstructFormId = zld;
        }

        if (UpdateStatus.UPDATE.getValue().equals(updateStatus.getValue())) {
            finalInstructFormId = handleUpdate(ards);
        }

        String finalInstructFormId1 = finalInstructFormId;
        finalInstructFormCropInfoAddDtoList.forEach(instructFormCropInfoAddDto -> {
            instructFormCropInfoAddDto.setInstructFormId(finalInstructFormId1);
            instructFormCropInfoAddDto.setId(null);
        });


        LinkedHashMap<String, List<InstructFormCropInfoAddDto>> linkedHashMap = finalInstructFormCropInfoAddDtoList
                .stream()
                .collect(Collectors.groupingBy(InstructFormCropInfoAddDto::getArticleNo, LinkedHashMap::new, Collectors.toList()));
        //按照货号
        for (Map.Entry<String, List<InstructFormCropInfoAddDto>> listEntry : linkedHashMap.entrySet()) {
            handleArticleNoData(listEntry);
        }


        //修改设置顺序表工作指令单主键
        log.warn("InstructSettingSort id:{},instructFormId:{}", instructSettingSortId, finalInstructFormId1);
        instructSettingSortBiz.updateById(InstructSettingSort.builder().id(instructSettingSortId).instructFormId(finalInstructFormId1).build());
        //删除工作指令单的脏数据
//        styleId
        List<InstructSettingSort> settingSortList = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().neId(instructSettingSortId).eqModelId(styleId).build());
        if (CollUtil.isNotEmpty(settingSortList)) {
            handleDeleteInstructSettingOrder(settingSortList, instructSettingSortId);
        }

        //设置顺序号
        saveCropSort(updateStatus, styleId, finalInstructFormId1, finalInstructFormCropInfoAddDtoList);

        //款工作指令单生成时，系统查询对应款裁片信息是否导入，当检查到裁片信息未导入，系统自动发送邮件/智行安踏给到角色为版师/研发经理进行提示
        if (UpdateStatus.ADD.getValue().equals(updateStatus.getValue())) {
            Model model = modelBiz.queryById(styleId);
            List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(styleId).build());
            if (CollUtil.isEmpty(modelPartList)) {
                messagePushServce.pushMessage(model.getModelCode() + "款裁片信息未生成，加工方案无法制作，请及时完成裁片信息。", List.of(RoleEnum.BS.getName(), RoleEnum.JSBJL.getName()), "工作指令单生成", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
            }
        }

        return finalInstructFormId1;

    }

    private void handleDeleteInstructSettingOrder(List<InstructSettingSort> settingSortList, String instructSettingSortId) {
        List<InstructSettingSort> instructSettingSorts = settingSortList.stream().filter(f -> StrUtil.isBlank(f.getInstructFormId()) && !f.getId().equals(instructSettingSortId)).toList();
        if (CollUtil.isNotEmpty(instructSettingSorts)) {
            List<String> instructSettingSortIdList = instructSettingSorts.stream().map(InstructSettingSort::getId).toList();
            //删除工作指令单裁款式设置
            instructSettingSortBiz.removeByIds(instructSettingSortIdList);
            //删除工作指令单裁款式国家订单
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().instructSettingSortIdList(instructSettingSortIdList).build());
            if (CollUtil.isNotEmpty(instructSettingOrders)) {
                instructSettingOrderBiz.removeBatchByIds(instructSettingOrders);
            }

        }
    }

    private void handleArticleNoData(Map.Entry<String, List<InstructFormCropInfoAddDto>> listEntry) {
        LinkedHashMap<Integer, List<InstructFormCropInfoAddDto>> sequentialGroupingGroup = listEntry.getValue().stream().collect(Collectors.groupingBy(InstructFormCropInfoAddDto::getSequentialGrouping, LinkedHashMap::new, Collectors.toList()));
        //按照任务
        for (Map.Entry<Integer, List<InstructFormCropInfoAddDto>> integerListEntry : sequentialGroupingGroup.entrySet()) {

            LinkedHashMap<String, List<InstructFormCropInfoAddDto>> listLinkedHashMap = integerListEntry.getValue().stream().collect(Collectors.groupingBy(InstructFormCropInfoAddDto::getMeasures, LinkedHashMap::new, Collectors.toList()));
            //按照尺码分
            for (Map.Entry<String, List<InstructFormCropInfoAddDto>> stringListEntry : listLinkedHashMap.entrySet()) {
//                    InstructFormCropInfoAddDto cropInfoAddDto = InstructFormCropInfoAddDto.builder().build();

                List<InstructFormCropInfoAddDto> listEntryValue = stringListEntry.getValue();

                InstructFormCropInfoAddDto instructFormCropInfoAddDto = listEntryValue.get(0);
                InstructFormCropInfoAddDto addDto = InstructFormCropInfoMapper.INSTANCE.addDtoList2addDto(instructFormCropInfoAddDto);
                //统计一下任务数量
                int sum = listEntryValue.stream().mapToInt(InstructFormCropInfoAddDto::getRealityNum).sum();
                addDto.setRealityNum(sum);

                String infoId = instructFormCropInfoBiz.add(addDto);
                if (infoId == null) {
                    throw new ServiceException("保存裁剪设置异常!");
                }
                listEntryValue.forEach(f -> f.setId(infoId));
            }
        }
    }

    private String handleUpdate(ArticleNoDataSource ards) {
        String finalInstructFormId;
        InstructFormCropInfoGetReportMergerVo getReportMergerVo = ards.getDataSource().stream().findFirst().orElse(null);
        if (getReportMergerVo == null) {
            throw new ServiceException("指令单不能为空");
        }
        finalInstructFormId = getReportMergerVo.getInstructFormId();
        if (ObjectUtil.isEmpty(finalInstructFormId)) {
            throw new ServiceException("指令单不能为空");
        }

        InstructForm instructForm = instructFormBiz.queryById(finalInstructFormId);
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("指令单不存在");
        }

        if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
            throw new ServiceException("顺序号已生成");
        }
        boolean delInfo = instructFormCropInfoBiz.updateInstructFormCropInfoById(finalInstructFormId);
        if (!delInfo) {
            throw new ServiceException("删除设置失败");
        }

        boolean delSort = instructFormCropSortBiz.updateInstructFormCropSortById(finalInstructFormId);
        if (!delSort) {
            throw new ServiceException("删除序号失败");
        }
        return finalInstructFormId;
    }

    @Override
    public List<InstructFormCropInfoVo> queryUpdate(List<InstructFormCropInfoVo> instructFormCropInfoVoList) {

        InstructFormCropInfoVo instructFormCropInfoVo = instructFormCropInfoVoList.stream().findFirst().orElse(null);
        ArticleNoDataSource ards = instructFormCropInfoVo.getArticleNoDataSources().stream().findFirst().orElse(null);
        if (ards == null) {
            return null;
        }
        String modelId = ards.getStyleId();
        String instructSettingSortId = instructFormCropInfoVo.getInstructSettingSortId();

        InstructFormCropInfoGetReportMergerVo getReportMergerVo = ards.getDataSource().stream().findFirst().orElse(null);
        if (getReportMergerVo == null) {
            return null;
        }
        String instructFormId = getReportMergerVo.getInstructFormId();
        if (ObjectUtil.isNotEmpty(instructFormId)) {
            InstructForm instructForm = instructFormBiz.queryById(instructFormId);
            if (ObjectUtil.isEmpty(instructForm)) {
                throw new ServiceException("工作指令单不存在");
            }
            if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
                throw new ServiceException("工作指令单已被使用");
            }
        }

        List<InstructFormCropInfoVo> instructFormCropInfoVos = new ArrayList<>();

        List<String> size = instructFormCropInfoQueryUtil.getSizeSort(modelId);

        List<InstructFormCropInfoAddDto> finalInstructFormCropInfoAddDtoList = new ArrayList<>();
        instructFormCropInfoVoList.forEach(instructFormCropInfoVo1 -> {
            instructFormCropInfoVo1.getArticleNoDataSources().forEach(articleNoDataSource -> {
                Integer sort = articleNoDataSource.getNum();
                articleNoDataSource.getDataSource().forEach(instructFormCropInfoGetReportMergerVo -> {
                    instructFormCropInfoGetReportMergerVo.setSort(sort);
                });

                List<InstructFormCropInfoAddDto> instructFormCropInfoAddDto = InstructFormCropInfoMapper.INSTANCE.postVoMereger2Dto(articleNoDataSource.getDataSource());
                finalInstructFormCropInfoAddDtoList.addAll(instructFormCropInfoAddDto);

            });
        });

        List<InstructFormCropInfo> instructFormCropInfoList = InstructFormCropInfoMapper.INSTANCE.addDtoList2Entity(finalInstructFormCropInfoAddDtoList);

        Map<String, List<InstructFormCropInfo>> artMap = instructFormCropInfoList.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getArticleNo));

        Map<String, List<InstructFormCropInfo>> sortedMap = new TreeMap<>(artMap);
        //顺序号生成新
        instructFormCropInfoVos = instructFormCropInfoQueryUtil.querySortNew(UpdateStatus.UPDATE, size, modelId, instructSettingSortId, sortedMap);
//        instructFormCropInfoVos = querySort(UpdateStatus.Update, size, modelId, instructSettingSortId, sortedMap);
        return instructFormCropInfoVos;
    }

    @Override
    public List<InstructFormCropInfoVo> instructFormCropQueryAuto(UpdateStatus updateStatus, String id) {
        return instructFormCropInfoQueryUtil.instructFormCropQueryAuto(updateStatus, id);
    }


    @Override
    public List<InstructFormCropInfoVo> queryInstructFormCropInfoGetReportMergerVoByInstructFormId(String instructFormId) {
        return instructFormCropInfoQueryUtil.queryInstructFormCropInfoGetReportMergerVoByInstructFormId(instructFormId);
    }

    @Override
    public List<InstructFormCropInfoVo> instructFormCropMergeQuery(String id) {
        return instructFormCropInfoQueryUtil.instructFormCropMergeQuery(id);
    }


    private boolean saveCropSort(UpdateStatus updateStatus, String modeId, String instructFormId, List<InstructFormCropInfoAddDto> instructFormCropInfoAddDtoList) {

        //获取历史该款式下最大序列号
        Long maxOldNumber = instructFormCropSortService.queryModelMaxNexNumber(modeId);

        AtomicInteger nextId = new AtomicInteger();

        final boolean[] init = {false};

        List<InstructFormCropSortAddDto> instructFormCropSortAddDtoList = new ArrayList<>();

        List<String> size = instructFormCropInfoQueryUtil.getSizeSort(modeId);

//        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modeId).build());
        //按照货号排序
//        List<InstructFormCropInfoAddDto> instructFormCropInfoAddDtos = instructFormCropInfoAddDtoList.stream().sorted(Comparator.comparing(InstructFormCropInfoAddDto::getArticleNo)).toList();

        //按照尺码排序
        Map<String, List<InstructFormCropInfoAddDto>> stringListMap = instructFormCropInfoAddDtoList.stream().collect(Collectors.groupingBy(InstructFormCropInfoAddDto::getArticleNo, LinkedHashMap::new, Collectors.toList()));

        //分组排序
        for (Map.Entry<String, List<InstructFormCropInfoAddDto>> stringListEntry : stringListMap.entrySet()) {
            setListCronInfo(size, stringListEntry.getValue());
        }

        List<InstructFormCropInfoAddDto> formCropInfoAddDtos = new ArrayList<>();

        //重新组织
        for (Map.Entry<String, List<InstructFormCropInfoAddDto>> stringListEntry : stringListMap.entrySet()) {
            formCropInfoAddDtos.addAll(stringListEntry.getValue());
        }

        //最大顺序号
        AtomicInteger maxSerialNumber = new AtomicInteger(0);
        AtomicInteger maxSort = new AtomicInteger(0);
        formCropInfoAddDtos.forEach(instructFormCropInfoAddDto -> {

            if (!init[0]) {
                nextId.set(nextId.get() + maxOldNumber.intValue());
                init[0] = true;
            }
            nextId.set(nextId.get() + 1);
            Integer count = nextId.get();
            //裁剪数量
            Integer quality = instructFormCropInfoAddDto.getRealityNum();
            log.info("count=>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>:{}", count);
            instructFormCropSortAddDtoList.add(InstructFormCropSortAddDto.builder()
                    .instructFormCropInfoId(instructFormCropInfoAddDto.getId())
                    .sort(instructFormCropInfoAddDto.getSort())
                    .serialNumber(count).status(InstructStatus.ON.getValue())
                    .trainNextStatus(Boolean.FALSE)
                    .instructFormId(instructFormId)
                    .modelId(modeId)
                    .articleNo(instructFormCropInfoAddDto.getArticleNo())
                    .colour(instructFormCropInfoAddDto.getColour())
                    .measures(instructFormCropInfoAddDto.getMeasures())
                    .markerProp(instructFormCropInfoAddDto.getMarkerProp())
                    .quality(quality)
                    .sequenceNumber(instructFormCropInfoAddDto.getBedCode())
                    .sequentialGrouping(instructFormCropInfoAddDto.getSequentialGrouping())
                    .storey(instructFormCropInfoAddDto.getStorey()).build());


            //最大顺序号
            maxSerialNumber.set(count);

            maxSort.compareAndSet(maxSort.get(), instructFormCropInfoAddDto.getSort());
        });

        //培训样顺序号生成
        InstructSettingSort instructSettingSort1 = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormId).build());
        List<InstructSettingOrder> trainNextList = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().instructSettingSortId(instructSettingSort1.getId()).build());
        List<InstructSettingOrder> trainNextSettingOrderList = trainNextList.stream().filter(f -> f.getTrainNum() != null && f.getTrainNum() > 0).sorted(Comparator.comparing(InstructSettingOrder::getArticleNo)).toList();


        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modeId).build());
        Map<String, String> articleNoAndDetailsMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails, (o1, o2) -> o1));

        Boolean trainNextStatus = Boolean.FALSE;
        //生成培训样顺序号
        if (CollUtil.isNotEmpty(trainNextSettingOrderList)) {

            trainNextSettingOrderList.forEach(instructSettingOrder -> {
                instructFormCropSortAddDtoList.add(InstructFormCropSortAddDto.builder()
                        .instructFormCropInfoId("")
                        .sort(maxSort.get() + 1)
                        .serialNumber(maxSerialNumber.getAndIncrement() + 1)
                        .status(InstructStatus.ON.getValue())
                        .trainNextStatus(Boolean.TRUE)
                        .instructFormId(instructFormId)
                        .modelId(modeId)
                        .articleNo(instructSettingOrder.getArticleNo())
                        .colour(articleNoAndDetailsMap.get(instructSettingOrder.getArticleNo()))
                        .measures(instructSettingOrder.getMeasures())
                        .markerProp(1)
                        .quality(instructSettingOrder.getTrainNum())
                        .sequenceNumber(maxSort.get() + 1)
                        .sequentialGrouping(maxSort.get() + 1)
                        .storey(1).build());
            });
            trainNextStatus = Boolean.TRUE;
        }
        InstructFormCropSortAddDto max = instructFormCropSortAddDtoList.stream().max(Comparator.comparing(InstructFormCropSortAddDto::getSerialNumber)).get();
        InstructFormCropSortAddDto min = instructFormCropSortAddDtoList.stream().min(Comparator.comparing(InstructFormCropSortAddDto::getSerialNumber)).get();

        instructFormCropSortAddDtoList.forEach(instructFormCropSortAddDto -> {
            instructFormCropSortAddDto.setBeginNumber(min.getSerialNumber());
            instructFormCropSortAddDto.setEndNumber(max.getSerialNumber());
        });


        save(instructFormCropSortAddDtoList, trainNextStatus);

        InstructForm instructForm = instructFormBiz.queryById(instructFormId);
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("裁剪指令单获取失败:" + instructFormId);
        }
/*
        if (UpdateStatus.ADD.getValue().equals(updateStatus.getValue())) {

            ProductCropPlanAddDto productCropPlanAddDto = ProductCropPlanAddDto.builder()
                    .modelId(modeId).instructFormId(instructForm.getId()).build();
            log.info("调用新增裁剪入参:{}", JSONUtil.toJsonStr(productCropPlanAddDto));
            boolean fs = cropPlanService.createEmptyCropPlan(productCropPlanAddDto);
            if (!fs) {
                throw new ServiceException("生成裁剪计划失败");
            }
            log.info("监听新增下发裁剪计划完成");
        }

        if (UpdateStatus.Update.getValue().equals(updateStatus.getValue())) {

            ProductCropPlanModifyDto productCropPlanModifyDto = ProductCropPlanModifyDto.builder().modelId(modeId).instructFormId(instructForm.getId()).build();
            log.info("调用修改裁剪入参:{}", JSONUtil.toJsonStr(productCropPlanModifyDto));
            boolean fs = cropPlanService.updateAutoCropPlan(productCropPlanModifyDto);
            if (!fs) {
                throw new ServiceException("生成裁剪计划失败");
            }
            log.info("监听修改下发裁剪计划完成");
        }
*/

        //保存生成完顺序号，更新工作指令单订单的已排数据、差异数量  ----> 需要反查更新加裁数量和已排数量

        HashMap<String, Integer> settingOrderMap = new HashMap<>();
        instructFormCropSortAddDtoList.forEach(f -> {

            String settingOrderMapKey = f.getArticleNo() + f.getMeasures();
            Integer orderNum = settingOrderMap.get(settingOrderMapKey);
            if (orderNum == null) {
                orderNum = f.getQuality();
                settingOrderMap.put(settingOrderMapKey, orderNum);
            } else {
                orderNum = orderNum + f.getQuality();
                settingOrderMap.put(settingOrderMapKey, orderNum);
            }
        });
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormId).build());
        if (ObjectUtil.isNotEmpty(instructSettingSort)) {
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());

            instructSettingOrders.forEach(f -> {
                String settingOrderMapKey = f.getArticleNo() + f.getMeasures();

                Integer orderNum = settingOrderMap.get(settingOrderMapKey);

                if (orderNum != null) {


                    f.setCropNum(orderNum);
                    //现排数量+历史差异数量 - 合计数量= 差异数量
                    int diffNum = (orderNum + f.getDiffNum()) - f.getSumNum();

                    f.setDiffNum(Math.abs(diffNum));
                }

            });
            instructSettingOrderBiz.updateBatchById(instructSettingOrders);
        }
        return true;
    }


    private void save(List<InstructFormCropSortAddDto> instructFormCropSortAddDtoListFirst, Boolean trainNextStatus) {

        List<String> ids = instructFormCropSortAddDtoListFirst.stream().map(InstructFormCropSortAddDto::getId).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(ids)) {
            throw new ServiceException("删除数据不能为空");
        }

        //保存序号
        boolean next = instructFormCropSortBiz.batchAdd(instructFormCropSortAddDtoListFirst);
        if (!next) {
            throw new ServiceException("保存裁剪顺序号异常");
        }

        // 培训样菲票生成
        if (trainNextStatus) {
            ObjectNode objectNode = JsonUtils.createJson();
            objectNode.put("instructFormId", instructFormCropSortAddDtoListFirst.get(0).getInstructFormId());
            instructFormCropSortService.asyncGenerateTrainPrint(objectNode.toString());
        }

    }


    /**
     * 根据map中的value小到大进行排序
     */
    public static <K extends Comparable, V extends Comparable> Map<K, V> sortMapByValues(Map<K, V> map) {
        //需要用LinkedHashMap排序
        HashMap<K, V> finalMap = new LinkedHashMap<K, V>();
        //取出map键值对Entry<K,V>，然后按照值排序，最后组成一个新的列表集合
        List<Map.Entry<K, V>> list = map.entrySet()
                .stream()
                //sorted((p2,p1)   表示由大到小排序   ||  sorted((p1,p2)   表示由小到大排序
//                .sorted((p1, p2) -> p1.getValue().compareTo(p2.getValue()))

                .sorted((p2, p1) -> p1.getValue().compareTo(p2.getValue()))
                .collect(Collectors.toList());
        //遍历集合，将排好序的键值对Entry<K,V>放入新的map并返回。
        list.forEach(ele -> finalMap.put(ele.getKey(), ele.getValue()));
        return finalMap;
    }


    /**
     * 按照尺码顺序 排序右侧设置顺序
     *
     * @param measures
     * @param targetList
     */
    private static void setListOrder(List<String> measures, List<InstructFormCropInfo> targetList) {
        if (CollUtil.isEmpty(targetList) || CollUtil.isEmpty(measures)) {
            return;
        }
        // 按照 list 里的 name 来排序 targetList
        Collections.sort(targetList, ((o1, o2) -> {
            int io1 = measures.indexOf(o1.getMeasures());
            int io2 = measures.indexOf(o2.getMeasures());
            if (io1 != -1) {
                io1 = targetList.size() - io1;
            }
            if (io2 != -1) {
                io2 = targetList.size() - io2;
            }
            return io2 - io1;
        }));
    }


    /**
     * 按照尺码顺序 排序右侧设置顺序
     *
     * @param measures
     * @param targetList
     */
    private static void setListCronInfo(List<String> measures, List<InstructFormCropInfoAddDto> targetList) {
        // 按照 list 里的 name 来排序 targetList
        Collections.sort(targetList, ((o1, o2) -> {
            int io1 = measures.indexOf(o1.getMeasures());
            int io2 = measures.indexOf(o2.getMeasures());
            if (io1 != -1) {
                io1 = targetList.size() - io1;
            }
            if (io2 != -1) {
                io2 = targetList.size() - io2;
            }
            return io2 - io1;
        }));
    }


    /**
     * 除不尽向下取整
     *
     * @param a
     * @param b
     * @return
     */
    private static Integer diviceMin(Integer a, Integer b) {
        BigDecimal ax = new BigDecimal(a);
        BigDecimal bx = new BigDecimal(b);
        BigDecimal ab = ax.divide(bx, 2, BigDecimal.ROUND_HALF_EVEN).setScale(0, RoundingMode.DOWN);
        return ab.intValue();
    }


    /**
     * @param finalSort                            顺序号
     * @param instructFormCropInfoListMinLastInner 当前床次集合
     * @param infoListSortLast                     超过最大层数集合
     * @param cropNum                              计划数
     * @param realityNumList                       历史拆分集合
     * @param info                                 当前尺码对象
     * @return
     */
    public List<InstructFormCropInfo> autopoff(Boolean type, Integer finalSort, List<InstructFormCropInfo> instructFormCropInfoListMinLastInner, List<InstructFormCropInfo> infoListSortLast, Integer cropNum, List<Integer> realityNumList, InstructFormCropInfo info) {


        Integer storeyNext = 0;

        //最大层数
        Integer storeyDefault = info.getMaxNum();
        //Integer storeyDefault = 300;

        if (info.getStorey() < storeyDefault) {

            Integer diffNum = null;
            if (realityNumList.size() > 1) {
                diffNum = cropNum - realityNumList.stream().mapToInt(Integer::intValue).sum();
            } else {
                diffNum = cropNum - (info.getStorey() * info.getMarkerProp());
            }

            storeyNext = instructFormCropInfoQueryUtil.divideHalfUp((diffNum), info.getMarkerProp());

            Integer num = info.getStorey() * info.getMarkerProp();
            Integer cpNum = 0;

            if (cropNum < num) {
                cpNum = cropNum;
            } else {
                cpNum = num;
            }

            InstructFormCropInfo info2 = InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId()).sort(finalSort)
                    .bedCode(info.getBedCode()).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                    .cropNum(cpNum).realityNum(num).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(info.getStorey())
                    .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build();
            if (type) {
                infoListSortLast.add(info2);
            } else {
                instructFormCropInfoListMinLastInner.add(info2);
            }

            realityNumList.add(num);
            //剩余层数
            diffNum = cropNum - realityNumList.stream().mapToInt(Integer::intValue).sum();

            //存在继续
            if (diffNum > 1) {
                finalSort++;
                InstructFormCropInfo info1 = InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId()).sort(finalSort)
                        .bedCode(info.getBedCode()).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                        .cropNum(diffNum).realityNum(diffNum).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(storeyNext)
                        .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build();

                autopoff(false, finalSort, instructFormCropInfoListMinLastInner, infoListSortLast, cropNum, realityNumList, info1);
            }
        } else {

            Integer storeyNum = instructFormCropInfoQueryUtil.divideHalfUp(info.getStorey(), storeyDefault);

            storeyNext = info.getStorey();

            Integer storey = 0;

            //计算几个300层
            for (int i = 1; i < storeyNum + 1; i++) {

                //超过300层加裁
                if (i == 1) {
                    Integer realityNum = info.getMarkerProp() * storeyDefault;
                    storey = storeyDefault;
                    infoListSortLast.add(InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId())
                            .bedCode(info.getBedCode()).sort(finalSort).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                            .cropNum(realityNum).realityNum(realityNum).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(storey)
                            .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build());
                    realityNumList.add(realityNum);

                } else {
                    finalSort++;
                    if (i == storeyNum) {
                        storey = storeyNext - (storeyDefault * (i - 1));
                        Integer realityNum = info.getMarkerProp() * storey;
                        infoListSortLast.add(InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId())
                                .bedCode(info.getBedCode()).sort(finalSort).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                                .cropNum(realityNum).realityNum(realityNum).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(storey)
                                .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build());
                        realityNumList.add(realityNum);
                    } else {
                        storey = storeyDefault;
                        Integer realityNum = info.getMarkerProp() * storeyDefault;
                        infoListSortLast.add(InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId())
                                .bedCode(info.getBedCode()).sort(finalSort).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                                .cropNum(realityNum).realityNum(realityNum).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(storey)
                                .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build());
                        realityNumList.add(realityNum);
                    }
                }

            }

            Integer realityNumSum = realityNumList.stream().mapToInt(Integer::intValue).sum();

            Integer diffNum = cropNum - realityNumSum;
            //存在继续
            if (diffNum > 1) {
                finalSort++;
                storey = InstructFormCropInfoQueryUtil.divideHalfUp(diffNum, info.getMarkerProp());
                InstructFormCropInfo info1 = InstructFormCropInfo.builder().id(info.getId()).instructFormId(info.getInstructFormId())
                        .bedCode(info.getBedCode()).sort(finalSort).colour(info.getColour()).measures(info.getMeasures()).articleNo(info.getArticleNo())
                        .cropNum(diffNum).realityNum(diffNum).markerProp(info.getMarkerProp()).markerLength(info.getMarkerLength()).storey(storey)
                        .maxNum(info.getMaxNum()).minNum(info.getMinNum()).status(info.getStatus()).produceStatus(info.getProduceStatus()).delFlag(info.getDelFlag()).build();

                autopoff(true, finalSort, instructFormCropInfoListMinLastInner, infoListSortLast, cropNum, realityNumList, info1);
            }

        }

        return instructFormCropInfoListMinLastInner;
    }

}
