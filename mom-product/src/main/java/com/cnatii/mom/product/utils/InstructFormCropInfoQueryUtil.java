package com.cnatii.mom.product.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.MarkerPropService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.vo.output.ArticleNoDataSource;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoGetReportMergerVo;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoVo;
import com.cnatii.mom.product.vo.output.RowSpanVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Slf4j
@Service
public class InstructFormCropInfoQueryUtil {
    @Resource
    private InstructFormCropInfoBiz instructFormCropInfoBiz;

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private MarkerPropService markerPropService;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelColourGroupService modelColourGroupService;

    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;
    @Resource
    private InstructSettingCropMergeBiz instructSettingCropMergeBiz;

    public List<InstructFormCropInfoVo> instructFormCropQueryAuto(UpdateStatus updateStatus, String id) {
        InstructSettingSort instructSettingSort = new InstructSettingSort();

        if (UpdateStatus.ADD.getValue().equals(updateStatus.getValue())) {
            instructSettingSort = instructSettingSortBiz.queryById(id);
            if (ObjectUtil.isEmpty(instructSettingSort)) {
                log.error("不存在instructFormId:{}", id);
                throw new ServiceException("数据不存在");
            }
        }

        if (UpdateStatus.UPDATE.getValue().equals(updateStatus.getValue())) {
            instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(id).build());
        }

        if (ObjectUtil.isEmpty(instructSettingSort)) {
            throw new ServiceException("设置信息不存在");
        }

        List<InstructFormCropInfoVo> instructFormCropInfoVos = new ArrayList<>();

        String modelId = instructSettingSort.getModelId();

        String settingId = instructSettingSort.getId();

        Integer maxNum = instructSettingSort.getMaxNum();
        Integer minNum = instructSettingSort.getMinNum();


        Map<String, List<InstructFormCropInfo>> artMap = new HashMap<>();
        //查询唛架批次  --->一个批次多个唛架配比
        List<MarkerPropViewDto> markerPropViewDtos = markerPropService.queryList(MarkerPropQueryDto.builder().eqBatchId(instructSettingSort.getMarkerPropBatchId()).build());
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(modelId).colourArticleNoList(markerPropViewDtos.stream().map(MarkerPropViewDto::getArticleNo).distinct().toList()).build());
        List<MarkerPropViewDto> markerPropViewDtoList = markerPropViewDtos.stream().filter(markerPropViewDto -> articleNoIndexPartCode.getOrDefault(markerPropViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(markerPropViewDto.getPartCode())).toList();

        List<String> size = getSizeSort(modelId);
        if (CollectionUtil.isNotEmpty(markerPropViewDtoList)) {

            //工作指令单订单
            List<InstructSettingOrder> instructSettingOrderList = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());

            if (CollectionUtil.isEmpty(instructSettingOrderList)) {
                throw new ServiceException("对应的订单信息不存在");
            }

            //遍历唛架数据 --- >  A布种唛架数据
            InstructSettingSort finalInstructSettingSort = instructSettingSort;
            markerPropViewDtoList.forEach(markerPropViewDto -> {

                addFormCropCheckMarkerProp(markerPropViewDto, finalInstructSettingSort);

                //查询对应货号和色域颜色
                String articleNo = markerPropViewDto.getArticleNo();
                String colourDetails = markerPropViewDto.getColourDetails() == null ? "" : markerPropViewDto.getColourDetails();
                String articleNoNadColor = markerPropViewDto.getArticleNo() + "(" + colourDetails + ")";

                List<InstructFormCropInfo> instructFormCropInfoList = new ArrayList<>();

                //唛架床次
                markerPropViewDto.getBedList().forEach(markerPropBedViewDto -> {

                    //床次尺码配比
                    markerPropBedViewDto.getBedNumList().forEach(markerPropBedNumViewDto -> {
                        //设置工作指令单裁剪信息设置表
                        InstructFormCropInfo instructFormCropInfo = InstructFormCropInfo.builder()
                                .colour(markerPropViewDto.getColourDetails())
                                .articleNo(markerPropViewDto.getArticleNo())
                                .bedCode(markerPropBedViewDto.getBedCode())
                                //尺码
                                .measures(markerPropBedNumViewDto.getMeasures())
                                //马克配比
                                .markerProp(markerPropBedNumViewDto.getSizeMaker())
                                //唛架床次 -->层数(层数应该有问题)
                                .storey(markerPropBedViewDto.getStorey())
                                //唛架床次-->唛架长
                                .markerLength(markerPropBedViewDto.getMarkerLength())
                                //设置最大件数最小件数
                                .maxNum(maxNum)
                                .minNum(minNum).build();
                        log.info("instructFormCropInfo:{}", JSONUtil.toJsonStr(instructFormCropInfo));
                        instructFormCropInfoList.add(instructFormCropInfo);
                    });
                });

//                log.info("instructFormCropInfoList:{}", JSONUtil.toJsonStr(instructFormCropInfoList));

                //设置数量
                handleSetInstructFormCropInfoNum(instructSettingOrderList, instructFormCropInfoList, articleNoNadColor, finalInstructSettingSort);

                //过滤待裁为空数据
                List<InstructFormCropInfo> instructFormCropInfoListLast = instructFormCropInfoList.stream()
                        .filter(info -> info.getCropNum() != null).collect(Collectors.toList());

                if (CollectionUtil.isNotEmpty(instructFormCropInfoListLast)) {
                    artMap.put(articleNo, instructFormCropInfoListLast);
                }

            });
        } else {
            throw new ServiceException("唛架信息不能为空:" + instructSettingSort.getBatchNo());
        }


        //生成根据唛架重新排顺序号 ---> 最新规则在这里面计算  ---------> 排序计算返回
        if (CollectionUtil.isNotEmpty(artMap)) {
            Map<String, List<InstructFormCropInfo>> sortedMap = new TreeMap<>(artMap);
//            instructFormCropInfoVos = querySort(UpdateStatus.ADD, size, modelId, settingId, sortedMap);
            //顺序号生成新
            instructFormCropInfoVos = querySortNew(UpdateStatus.ADD, size, modelId, settingId, sortedMap);
        } else {
            throw new ServiceException("对应货号订单数量没有唛架相关数据");
        }

        //todo ---> 记录一下数据,防止异常需要加数据 ---> 稳定一下再删
        log.info("查询顺序号日志,工作指令单裁款式设置product_instruct_setting_sort_id:{},查询的数据:{}", id, instructFormCropInfoVos);

        return instructFormCropInfoVos;
    }

    public List<InstructFormCropInfoVo> queryInstructFormCropInfoGetReportMergerVoByInstructFormId(String instructFormId) {

        List<InstructFormCropInfoVo> instructFormCropInfoVos = new ArrayList<>();

        List<InstructFormCropInfo> instructFormCropInfoList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(instructFormId).build());
        if (CollectionUtil.isEmpty(instructFormCropInfoList)) {
            return null;
        }

        InstructForm instructForm = instructFormBiz.queryById(instructFormId);
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("工作指令单不存在");
        }

        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormId).build());
        if (ObjectUtil.isEmpty(instructSettingSort)) {
            throw new ServiceException("工作指令单对应的设置主键不存在" + instructFormId);
        }

        Map<String, List<InstructFormCropInfo>> ms = instructFormCropInfoList.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getArticleNo));

        Map<String, List<InstructFormCropInfo>> sortedMap = new TreeMap<>(ms);

        for (Map.Entry<String, List<InstructFormCropInfo>> stringListEntry : sortedMap.entrySet()) {
            InstructFormCropInfo formCropInfo = stringListEntry.getValue().stream().findFirst().orElse(null);
            String color = "";
            if (formCropInfo != null) {
                color = formCropInfo.getColour();
            }
            String arNo = stringListEntry.getKey() + "(" + color + ")";

            //按照序号分组，显示裁剪设置
            List<String> size = getSizeSort(instructForm.getStyleId());

            setListOrder(size, stringListEntry.getValue());

            //分组保证list顺序
            Map<Integer, Map<Integer, List<InstructFormCropInfo>>> integerListMap = stringListEntry.getValue().stream().collect(Collectors.groupingBy(InstructFormCropInfo::getSequentialGrouping, Collectors.groupingBy(InstructFormCropInfo::getBedCode, LinkedHashMap::new, Collectors.toList())));

            List<InstructFormCropInfoVo> instructFormCropInfoVoList = new ArrayList<>();
            List<ArticleNoDataSource> articleNoDataSources = new ArrayList<>();
            for (Map.Entry<Integer, Map<Integer, List<InstructFormCropInfo>>> entry : integerListMap.entrySet()) {

                List<InstructFormCropInfoGetReportMergerVo> listList = new ArrayList<>();

                Integer num = entry.getKey();

                AtomicReference<Integer> status = new AtomicReference<>();
                AtomicReference<Integer> procesStatus = new AtomicReference<>();

                for (Map.Entry<Integer, List<InstructFormCropInfo>> integerListEntry : entry.getValue().entrySet()) {

                    //按照计划件数最小排序
                    List<InstructFormCropInfo> infoSorts = integerListEntry.getValue().stream()
                            .sorted(Comparator.comparing(InstructFormCropInfo::getCropNum)).toList();

                    List<InstructFormCropInfoGetReportMergerVo> instructFormCropInfoGetReportMergerVoList = new ArrayList<>();

                    infoSorts.forEach(instructFormCropInfo -> {
                        int count = integerListEntry.getValue().size();
                        instructFormCropInfoGetReportMergerVoList.add(InstructFormCropInfoGetReportMergerVo.builder()
                                .id(instructFormCropInfo.getId())
                                .bedCode(instructFormCropInfo.getBedCode())
                                .cropNum(instructFormCropInfo.getCropNum())
                                .instructSettingSortId(instructFormCropInfo.getInstructSettingSortId())
                                .realityNum(instructFormCropInfo.getRealityNum())
                                .colour(instructFormCropInfo.getColour())
                                .measures(instructFormCropInfo.getMeasures())
                                .colouNmeasures(instructFormCropInfo.getColour() + "/" + instructFormCropInfo.getMeasures())
                                .instructFormId(instructFormCropInfo.getInstructFormId())
                                .articleNo(instructFormCropInfo.getArticleNo())
                                .markerProp(instructFormCropInfo.getMarkerProp())
                                .markerLength(instructFormCropInfo.getMarkerLength())
                                .markerLength_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                                .storey(instructFormCropInfo.getStorey())
                                .sequentialGrouping(instructFormCropInfo.getSequentialGrouping())
                                .storey_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                                .maxNum(instructFormCropInfo.getMaxNum()).maxNum_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                                .minNum(instructFormCropInfo.getMinNum()).minNum_cellConfig(RowSpanVo.builder().rowSpan(count).build()).build());
                    });

                    //尺码合并
                    LinkedHashMap<String, List<InstructFormCropInfoGetReportMergerVo>> linkedHashMap = instructFormCropInfoGetReportMergerVoList
                            .stream()
                            .collect(Collectors.groupingBy(InstructFormCropInfoGetReportMergerVo::getColouNmeasures, LinkedHashMap::new, Collectors.toList()));

                    for (Map.Entry<String, List<InstructFormCropInfoGetReportMergerVo>> listEntry : linkedHashMap.entrySet()) {

                        List<InstructFormCropInfoGetReportMergerVo> listEntryValue = listEntry.getValue();
                        if (listEntryValue.size() == 1) {
                            InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                            reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        } else {

                            listEntryValue.forEach(f -> {
                                f.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            });
                            //多处理一遍，直接第一条给对应的合并值
                            InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                            reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                        }
                    }


                    if (instructFormCropInfoGetReportMergerVoList.size() == 1) {
                        instructFormCropInfoGetReportMergerVoList.stream().forEach(instructFormCropInfoGetReportMergerVo -> {
                            instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        });
                    } else {

                        instructFormCropInfoGetReportMergerVoList.stream().skip(1).collect(Collectors.toList()).stream().forEach(instructFormCropInfoGetReportMergerVo -> {
                            instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        });
                    }
                    listList.addAll(instructFormCropInfoGetReportMergerVoList);

                }

                articleNoDataSources.add(ArticleNoDataSource.builder().num(num).styleId(instructForm.getStyleId()).dataSource(listList).build());
            }
            instructFormCropInfoVos.add(InstructFormCropInfoVo.builder().instructSettingSortId(instructSettingSort.getId()).articleNo(arNo).articleNoDataSources(articleNoDataSources).build());
        }

        return instructFormCropInfoVos;
    }

    public List<InstructFormCropInfoVo> instructFormCropMergeQuery(String id) {
        List<InstructSettingCropMerge> instructSettingCropMerges = instructSettingCropMergeBiz.queryList(InstructSettingCropMergeQueryDto.builder().instructSettingSortId(id).delFlag(Boolean.FALSE).build());
        List<InstructFormCropInfoVo> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructSettingCropMerges)) {
            List<String> size = getSizeSort(instructSettingCropMerges.get(0).getModelId());
            Map<String, List<InstructSettingCropMerge>> instructSettingCropMergeMap = instructSettingCropMerges.stream().collect(Collectors.groupingBy(InstructSettingCropMerge::getArticleNo));

            instructSettingCropMergeMap.forEach((k, v) -> {
                InstructFormCropInfoVo instructFormCropInfoVo = new InstructFormCropInfoVo();
                instructFormCropInfoVo.setArticleNo(k + "(" + v.get(0).getColour() + ")");
                instructFormCropInfoVo.setInstructSettingSortId(id);

                List<ArticleNoDataSource> articleNoDataSources = new ArrayList<>();
                // 根据顺序号的任务数分组
                Map<Integer, List<InstructSettingCropMerge>> integerListMap = v.stream().collect(Collectors.groupingBy(InstructSettingCropMerge::getNum, Collectors.toList()));
                integerListMap.forEach((k2, v2) -> {

                    // 按照 list 里的 name 来排序 targetList
                    Collections.sort(v2, ((o1, o2) -> {
                        int io1 = size.indexOf(o1.getMeasures());
                        int io2 = size.indexOf(o2.getMeasures());
                        if (io1 != -1) {
                            io1 = v2.size() - io1;
                        }
                        if (io2 != -1) {
                            io2 = v2.size() - io2;
                        }
                        return io2 - io1;
                    }));

                    int count = v2.size();
                    ArticleNoDataSource articleNoDataSource = new ArticleNoDataSource();
                    articleNoDataSource.setNum(k2);
                    articleNoDataSource.setStyleId(v2.get(0).getModelId());
                    List<InstructFormCropInfoGetReportMergerVo> infoGetReportMergerVos = new ArrayList<>();
                    for (InstructSettingCropMerge instructSettingCropMerge : v2) {
                        InstructFormCropInfoGetReportMergerVo instructFormCropInfoGetReportMergerVo = new InstructFormCropInfoGetReportMergerVo();
                        BeanUtils.copyProperties(instructSettingCropMerge, instructFormCropInfoGetReportMergerVo);
                        instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(count).build());
                        instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(count).build());
                        instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(count).build());
                        instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(count).build());
                        instructFormCropInfoGetReportMergerVo.setInstructFormCropInfo(instructSettingCropMerge.getInstructFormCropInfoId());
                        instructFormCropInfoGetReportMergerVo.setIdList(v2.stream().map(InstructSettingCropMerge::getId).toList());
                        instructFormCropInfoGetReportMergerVo.setBtnsStatus(0);
                        instructFormCropInfoGetReportMergerVo.setCropNum(instructSettingCropMerge.getCropNum());
                        infoGetReportMergerVos.add(instructFormCropInfoGetReportMergerVo);
                    }

                    //尺码合并
                    LinkedHashMap<String, List<InstructFormCropInfoGetReportMergerVo>> linkedHashMap = infoGetReportMergerVos
                            .stream()
                            .collect(Collectors.groupingBy(InstructFormCropInfoGetReportMergerVo::getColouNmeasures, LinkedHashMap::new, Collectors.toList()));

                    for (Map.Entry<String, List<InstructFormCropInfoGetReportMergerVo>> listEntry : linkedHashMap.entrySet()) {

                        List<InstructFormCropInfoGetReportMergerVo> listEntryValue = listEntry.getValue();
                        if (listEntryValue.size() == 1) {
                            InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                            reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        } else {

                            listEntryValue.forEach(f -> {
                                f.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                                f.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            });
                            //多处理一遍，直接第一条给对应的合并值
                            InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                            reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                            reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                        }
                    }

                    if (infoGetReportMergerVos.size() == 1) {
                        infoGetReportMergerVos.forEach(instructFormCropInfoGetReportMergerVo -> {
                            instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                            instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        });
                    } else {

                        infoGetReportMergerVos.stream().skip(1).toList().forEach(instructFormCropInfoGetReportMergerVo -> {
                            instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        });
                    }

                    // 尺码排序
                    if (CollUtil.isEmpty(infoGetReportMergerVos) || CollUtil.isEmpty(size)) {
                        return;
                    }
                    // 按照 list 里的 name 来排序 targetList
                    Collections.sort(infoGetReportMergerVos, ((o1, o2) -> {
                        int io1 = size.indexOf(o1.getMeasures());
                        int io2 = size.indexOf(o2.getMeasures());
                        if (io1 != -1) {
                            io1 = infoGetReportMergerVos.size() - io1;
                        }
                        if (io2 != -1) {
                            io2 = infoGetReportMergerVos.size() - io2;
                        }
                        return io2 - io1;
                    }));

                    articleNoDataSource.setDataSource(infoGetReportMergerVos);
                    articleNoDataSources.add(articleNoDataSource);
                });
                instructFormCropInfoVo.setArticleNoDataSources(articleNoDataSources);
                result.add(instructFormCropInfoVo);
            });
        }
        List<InstructFormCropInfoVo> sortResult = result.stream().sorted(Comparator.comparing(InstructFormCropInfoVo::getArticleNo)).toList();
        return sortResult;
    }


    /**
     * 根据款式主键获取尺码正序排序
     *
     * @param modelId
     */
    public List<String> getSizeSort(String modelId) {
        ModelSize modelSize = modelSizeBiz.queryByModel(ModelSizeQueryDto.builder().eqModelId(modelId).build());
        if (ObjectUtil.isEmpty(modelSize)) {
            throw new ServiceException("未找到款式对应的尺码类型信息");
        }

        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);

        if (CollectionUtil.isEmpty(dataSizeViewDtoList)) {
            throw new ServiceException("未找到尺码类型下的尺码信息");
        }

        List<String> size = dataSizeViewDtoList.stream().map(DataSizeViewDto::getName).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(size)) {
            throw new ServiceException("尺码排序不能为空");
        }
        return size.stream().distinct().collect(Collectors.toList());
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
     * 顺序号排序新方法
     *
     * @param add
     * @param size
     * @param modelId
     * @param instructSettingSortId
     * @param articleNoMap
     * @return
     */
    public List<InstructFormCropInfoVo> querySortNew(UpdateStatus add, List<String> size, String modelId, String instructSettingSortId, Map<String, List<InstructFormCropInfo>> articleNoMap) {

        //返回数据
        List<InstructFormCropInfoVo> instructFormCropInfoVos = new ArrayList<>();

        //artMap  --> {"货号": "工作指令单裁剪信息设置列表"}    Map<String, List<InstructFormCropInfo>>
        //尺码排序  ----> 按照基础数据排序排 size
/*        for (Map.Entry<String, List<InstructFormCropInfo>> articleNoEntry : articleNoMap.entrySet()) {
            setListOrder(size, articleNoEntry.getValue());
        }*/

        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        List<String> articleNoList = modelColourGroups.stream().map(m -> m.setSuit(StrUtil.isBlank(m.getSuit()) ? "0" : m.getSuit())).sorted(Comparator.comparing(ModelColourGroup::getSuit).thenComparing(ModelColourGroup::getColourArticleNo)).map(ModelColourGroup::getColourArticleNo).toList();

        Map<String, List<InstructFormCropInfo>> mapSort = new HashMap<>();
        for (String articleNo : articleNoList) {
            List<InstructFormCropInfo> instructFormCropInfos = articleNoMap.get(articleNo);
            //部分货号没有不需要处理
            if (CollUtil.isEmpty(instructFormCropInfos)) {
                continue;
            }
            //尺码排序  ----> 按照基础数据排序排 size
            setListOrder(size, instructFormCropInfos);
            List<InstructFormCropInfo> infoListSort = sort(false, instructFormCropInfos);
            mapSort.put(articleNo, infoListSort);

        }
        //遍历不同货号数据
        for (String articleNo : articleNoList) {
            //混排优先进行排序  --->  过滤出混排到前面来  ----->新增逻辑  会出现多个床次混排

            List<InstructFormCropInfo> instructFormCropInfos = articleNoMap.get(articleNo);
            //部分货号没有不需要处理
            if (CollUtil.isEmpty(instructFormCropInfos)) {
                continue;
            }
            //尺码排序  ----> 按照基础数据排序排 size
            setListOrder(size, instructFormCropInfos);
            List<InstructFormCropInfo> infoListSort = sort(false, instructFormCropInfos);
            String colourDetails = "";
            InstructFormCropInfo instructFormCropInfo = infoListSort.stream().findFirst().orElse(null);
            if (instructFormCropInfo != null) {
                colourDetails = instructFormCropInfo.getColour();
            }
            String arNo = articleNo + "(" + colourDetails + ")";

            //一床（x、s多个尺码就是混排） 全部 是x  就是单排  --->按床次分组 {“床次”: "裁剪列表"}
            Map<Integer, List<InstructFormCropInfo>> bedCodeMap = infoListSort.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getBedCode, LinkedHashMap::new, Collectors.toList()));


            //裁剪尺码订单数量  ---> 计算出来是给 混排和单排 做处理，因为混排可能存在单排数据
            HashMap<String, Integer> measuresAndCropNumMap = new HashMap<>();
            infoListSort.forEach(f -> {
                measuresAndCropNumMap.put(f.getMeasures(), f.getCropNum());
            });

            //处理数据 --->  按照床次进行处理
            //总顺序号默认顺序号是1
            //分层列表
            List<InstructFormCropInfo> stratifyFormCropInfos = new ArrayList<>();
            AtomicInteger totalSort = new AtomicInteger(1);
            AtomicInteger sequentialGrouping = new AtomicInteger(0);
            //按照床次分组循环
            for (Map.Entry<Integer, List<InstructFormCropInfo>> bedCodeEntry : bedCodeMap.entrySet()) {
                //排序
                //床次下面 如果多个数据则是混排,反之是单排
                if (bedCodeEntry.getValue().size() > 1) {
                    //混合排序
                    mixedSorting(measuresAndCropNumMap, stratifyFormCropInfos, totalSort, bedCodeEntry, sequentialGrouping);
                } else {
                    //单独排序
                    separateSorting(measuresAndCropNumMap, stratifyFormCropInfos, totalSort, bedCodeEntry, sequentialGrouping);
                }
            }

            //返回数据处理
            returnDataHandle(size, modelId, instructSettingSortId, instructFormCropInfoVos, arNo, stratifyFormCropInfos);
        }

        return instructFormCropInfoVos;
    }

    /**
     * 混排优先，
     *
     * @param instructFormCropInfoList
     */
    private static List<InstructFormCropInfo> sort(Boolean sort, List<InstructFormCropInfo> instructFormCropInfoList) {
        //按照订单数量多的先排序
        List<InstructFormCropInfo> instructFormCropInfoListSort = instructFormCropInfoList.stream().sorted(Comparator.comparing(InstructFormCropInfo::getCropNum)).collect(Collectors.toList());
        //按照床次分组？
        Map<Integer, List<InstructFormCropInfo>> bedCodeMap = instructFormCropInfoListSort.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getBedCode));

        List<InstructFormCropInfo> infoListOne = new ArrayList<>();
        List<InstructFormCropInfo> infoListTwo = new ArrayList<>();

        Integer count = 0;

        //过滤出混排床次
        Map<Integer, Integer> bedCodeAndSizeMap = new HashMap<>();
        for (Map.Entry<Integer, List<InstructFormCropInfo>> bedCodeListEntry : bedCodeMap.entrySet()) {

            if (bedCodeListEntry.getValue().size() > 1) {
                //将床次和床次下面的唛架尺码数量摘出来进行排序
                bedCodeAndSizeMap.put(bedCodeListEntry.getKey(), bedCodeListEntry.getValue().size());
                infoListTwo.addAll(bedCodeListEntry.getValue());
            } else {
                infoListOne.addAll(bedCodeListEntry.getValue());
            }
        }

//        Map<Integer, Integer> sortMap = sortMapByValues(ms);
        //将床次多的数据进行排序在前
//        Map<Integer, Integer> bedCodeSortMap = sortMapByValues(bedCodeAndSizeMap);
//        Map<Integer, Integer> bedCodeSortMap = new LinkedHashMap<>();
//        bedCodeAndSizeMap.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()).forEachOrdered(m -> bedCodeSortMap.put(m.getKey(),m.getValue()));

        //将床次多的数据进行排序在前(如果一样则床次升序排序)
        Map<Integer, Integer> bedCodeSortMap = bedCodeAndSizeMap.entrySet().stream().sorted(((m1, m2) -> {
            int compare = m2.getValue().compareTo(m1.getValue());
            if (compare == 0) {
                compare = m1.getKey().compareTo(m2.getKey());
            }
            return compare;
        })).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

        List<InstructFormCropInfo> infoListSort = new ArrayList<>();

        //多排数据处理  循环排序过后的床次，尺码多的混排在前
        for (Map.Entry<Integer, Integer> bedCodeSortEntry : bedCodeSortMap.entrySet()) {
            Map<Integer, List<InstructFormCropInfo>> mapTwo = infoListTwo.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getBedCode));
            for (Map.Entry<Integer, List<InstructFormCropInfo>> integerListEntry : mapTwo.entrySet()) {
                if (bedCodeSortEntry.getKey().equals(integerListEntry.getKey())) {
                    if (sort) {
                        count++;
                    }
                    List<InstructFormCropInfo> bedSort = integerListEntry.getValue().stream().sorted(Comparator.comparing(InstructFormCropInfo::getCropNum)).collect(Collectors.toList());
                    if (sort) {
                        Integer finalCount = count;
                        integerListEntry.getValue().stream().forEach(instructFormCropInfo -> {
                            instructFormCropInfo.setSort(finalCount);
                        });
                    }
                    infoListSort.addAll(bedSort);
                }
            }

        }

        //单排的数据往后排即可
        List<InstructFormCropInfo> infoListOneLast = infoListOne.stream().sorted(Comparator.comparing(InstructFormCropInfo::getCropNum)).collect(Collectors.toList());
        if (sort) {
            AtomicReference<Integer> finalCount1 = new AtomicReference<>(count);
            infoListOneLast.stream().forEach(instructFormCropInfo -> {
                finalCount1.getAndSet(finalCount1.get() + 1);
                instructFormCropInfo.setSort(finalCount1.get());
            });
        }
        infoListSort.addAll(infoListOneLast);

        log.info("map:{}", JSONUtil.toJsonStr(infoListSort));
        return infoListSort;
    }


    /**
     * 返回数据处理
     *
     * @param size                    尺码列表
     * @param modelId                 款式id
     * @param instructSettingSortId   工作指令单裁款式id
     * @param instructFormCropInfoVos 返回列表
     * @param arNo                    货号
     * @param stratifyFormCropInfos   当前货号已排顺序号数据
     */
    private void returnDataHandle(List<String> size, String modelId, String instructSettingSortId, List<InstructFormCropInfoVo> instructFormCropInfoVos, String arNo, List<InstructFormCropInfo> stratifyFormCropInfos) {
        //数据处理
//        stratifyFormCropInfos.forEach(info -> {
//            info.setBedCode(info.getSort());
//        });

        //按照序号分组，显示裁剪设置  ---->  按照尺码进行排序裁剪设置
        setListOrder(size, stratifyFormCropInfos);

        //按照任务号分组 ---> 再按照床次分组
        Map<Integer, Map<Integer, List<InstructFormCropInfo>>> integerListMapLast = stratifyFormCropInfos.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getSequentialGrouping, LinkedHashMap::new, Collectors.groupingBy(InstructFormCropInfo::getBedCode, LinkedHashMap::new, Collectors.toList())));

        List<ArticleNoDataSource> articleNoDataSources = new ArrayList<>();

        for (Map.Entry<Integer, Map<Integer, List<InstructFormCropInfo>>> entry : integerListMapLast.entrySet()) {

            //任务数量
            Integer sequentialGrouping = entry.getKey();

            List<InstructFormCropInfoGetReportMergerVo> dataSource = new ArrayList<>();
            for (Map.Entry<Integer, List<InstructFormCropInfo>> integerListEntry : entry.getValue().entrySet()) {

                List<InstructFormCropInfoGetReportMergerVo> instructFormCropInfoGetReportMergerVoList = new ArrayList<>();
                integerListEntry.getValue().forEach(instructFormCropInfo -> {
                    int count = integerListEntry.getValue().size();
                    instructFormCropInfoGetReportMergerVoList.add(InstructFormCropInfoGetReportMergerVo.builder()
                            .id(instructFormCropInfo.getId())
                            .sort(instructFormCropInfo.getSequentialGrouping())
                            .bedCode(instructFormCropInfo.getBedCode())
                            .cropNum(instructFormCropInfo.getCropNum())
                            .instructSettingSortId(instructSettingSortId)
                            .realityNum(instructFormCropInfo.getRealityNum())
                            .colour(instructFormCropInfo.getColour())
                            .measures(instructFormCropInfo.getMeasures())
                            .colouNmeasures(instructFormCropInfo.getColour() + "/" + instructFormCropInfo.getMeasures())
                            .instructFormId(instructFormCropInfo.getInstructFormId())
                            .articleNo(instructFormCropInfo.getArticleNo())
                            .markerProp(instructFormCropInfo.getMarkerProp())
                            .markerLength(instructFormCropInfo.getMarkerLength())
                            .storey(instructFormCropInfo.getStorey())
                            .sequentialGrouping(instructFormCropInfo.getSequentialGrouping())
                            .markerLength_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                            .storey_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                            .maxNum(instructFormCropInfo.getMaxNum()).maxNum_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                            .minNum(instructFormCropInfo.getMinNum()).minNum_cellConfig(RowSpanVo.builder().rowSpan(count).build())
                            .build());
                });

                //尺码合并
                LinkedHashMap<String, List<InstructFormCropInfoGetReportMergerVo>> linkedHashMap = instructFormCropInfoGetReportMergerVoList
                        .stream()
                        .collect(Collectors.groupingBy(InstructFormCropInfoGetReportMergerVo::getColouNmeasures, LinkedHashMap::new, Collectors.toList()));

                for (Map.Entry<String, List<InstructFormCropInfoGetReportMergerVo>> listEntry : linkedHashMap.entrySet()) {

                    List<InstructFormCropInfoGetReportMergerVo> listEntryValue = listEntry.getValue();
                    if (listEntryValue.size() == 1) {
                        InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                        reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                    } else {

                        listEntryValue.forEach(f -> {
                            f.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            f.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            f.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                            f.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        });
                        //多处理一遍，直接第一条给对应的合并值
                        InstructFormCropInfoGetReportMergerVo reportMergerVo = listEntryValue.get(0);
                        reportMergerVo.setColouNmeasures_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                        reportMergerVo.setArticleNo_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                        reportMergerVo.setCropNum_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                        reportMergerVo.setMarkerProp_cellConfig(RowSpanVo.builder().rowSpan(listEntryValue.size()).build());
                    }
                }


                if (instructFormCropInfoGetReportMergerVoList.size() == 1) {
                    instructFormCropInfoGetReportMergerVoList.forEach(instructFormCropInfoGetReportMergerVo -> {
                        instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                        instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(1).build());
                    });
                } else {

                    instructFormCropInfoGetReportMergerVoList.stream().skip(1).toList().forEach(instructFormCropInfoGetReportMergerVo -> {
                        instructFormCropInfoGetReportMergerVo.setStorey_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        instructFormCropInfoGetReportMergerVo.setMaxNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        instructFormCropInfoGetReportMergerVo.setMinNum_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                        instructFormCropInfoGetReportMergerVo.setMarkerLength_cellConfig(RowSpanVo.builder().rowSpan(0).build());
                    });
                }
                dataSource.addAll(instructFormCropInfoGetReportMergerVoList);
            }
            articleNoDataSources.add(ArticleNoDataSource.builder().dataSource(dataSource).num(sequentialGrouping).styleId(modelId).build());
        }
        instructFormCropInfoVos.add(InstructFormCropInfoVo.builder().instructSettingSortId(instructSettingSortId).articleNo(arNo).articleNoDataSources(articleNoDataSources).build());
    }

    /**
     * 单排数据新增处理
     *
     * @param stratifyFormCropInfos
     * @param totalSort
     * @param instructFormCropInfo
     * @param storey
     * @param realityNum
     * @param sequenceNumber
     * @param sequentialGrouping
     */
    private void separateSortingDataHandle(List<InstructFormCropInfo> stratifyFormCropInfos, AtomicInteger totalSort, InstructFormCropInfo instructFormCropInfo, Integer storey, Integer realityNum, int sequenceNumber, AtomicInteger sequentialGrouping) {
        for (int i = 0; i < sequenceNumber; i++) {

            //任务数递增
            sequentialGrouping.getAndIncrement();

            for (int integer = 0; integer < instructFormCropInfo.getMarkerProp(); integer++) {

                InstructFormCropInfo info1 = InstructFormCropInfo.builder()
                        .id(instructFormCropInfo.getId())
                        .instructFormId(instructFormCropInfo.getInstructFormId())
                        .sort(totalSort.getAndIncrement())
                        .bedCode(instructFormCropInfo.getBedCode())
                        .colour(instructFormCropInfo.getColour())
                        .measures(instructFormCropInfo.getMeasures())
                        .articleNo(instructFormCropInfo.getArticleNo())
                        .cropNum(instructFormCropInfo.getCropNum())
                        .realityNum(realityNum)
                        .markerProp(instructFormCropInfo.getMarkerProp())
                        .markerLength(instructFormCropInfo.getMarkerLength())
                        .storey(storey)
                        .maxNum(instructFormCropInfo.getMaxNum())
                        .minNum(instructFormCropInfo.getMinNum())
                        .status(instructFormCropInfo.getStatus())
                        .produceStatus(instructFormCropInfo.getProduceStatus())
                        .sequentialGrouping(sequentialGrouping.get())
                        .build();
                stratifyFormCropInfos.add(info1);

            }


        }
    }


    /**
     * 混合排序数据处理
     *
     * @param measuresAndCropNumMap
     * @param stratifyFormCropInfos
     * @param totalSort
     * @param instructFormCropInfos
     * @param residueStorey
     * @param cropRealityNum
     * @param sequentialGrouping
     * @param minNumber             任务数
     */
    private void mixedSortingDataHandle(HashMap<String, Integer> measuresAndCropNumMap, List<InstructFormCropInfo> stratifyFormCropInfos, AtomicInteger totalSort, List<InstructFormCropInfo> instructFormCropInfos, int residueStorey, int cropRealityNum, AtomicInteger sequentialGrouping, int minNumber) {
        for (int i = 0; i < minNumber; i++) {

            //任务数递增
            sequentialGrouping.getAndIncrement();

            instructFormCropInfos.forEach(instructFormCropInfo -> {

                //没有订单数据的尺码不参与计算
                Integer measuresNum = measuresAndCropNumMap.get(instructFormCropInfo.getMeasures());
                if (measuresNum == null) {
                    return;
                }

                //马克配比
                Integer infoMarkerProp = instructFormCropInfo.getMarkerProp();

//                if (instructFormCropInfos.size() > 1){
//
//                    for (InstructFormCropInfo formCropInfo : instructFormCropInfos) {
//                        //如果 当前混排有数据已被排完，则不排序了
//                        if (measuresAndCropNumMap.get(formCropInfo.getMeasures()) == null){
//                            return;
//                        }
//                    }
//
//                }


                for (int integer = 0; integer < infoMarkerProp; integer++) {
                    InstructFormCropInfo info1 = InstructFormCropInfo
                            .builder()
                            .id(instructFormCropInfo.getId())
                            .instructFormId(instructFormCropInfo.getInstructFormId())
                            .sort(totalSort.getAndIncrement())
                            .bedCode(instructFormCropInfo.getBedCode())
                            .colour(instructFormCropInfo.getColour())
                            .measures(instructFormCropInfo.getMeasures())
                            .articleNo(instructFormCropInfo.getArticleNo())
                            .cropNum(instructFormCropInfo.getCropNum())
                            .realityNum(cropRealityNum).markerProp(instructFormCropInfo.getMarkerProp())
                            .markerLength(instructFormCropInfo.getMarkerLength())
                            .storey(residueStorey)
                            .maxNum(instructFormCropInfo.getMaxNum())
                            .minNum(instructFormCropInfo.getMinNum())
                            .status(instructFormCropInfo.getStatus())
                            .produceStatus(instructFormCropInfo.getProduceStatus())
                            .sequentialGrouping(sequentialGrouping.get())
                            .build();

                    //剩余数量 --->  这个地方是为了后面给单排通知还剩多少件未排
                    Integer remainingQuantity = measuresAndCropNumMap.get(info1.getMeasures());
                    if (remainingQuantity != null) {
                        int residue = remainingQuantity - info1.getRealityNum();
                        if (residue > 0) {
                            measuresAndCropNumMap.put(info1.getMeasures(), residue);
                        } else {
                            measuresAndCropNumMap.remove(info1.getMeasures());
                        }
                    }

                    stratifyFormCropInfos.add(info1);

                }
            });

        }
    }


    /**
     * 单独排序
     *
     * @param measuresAndCropNumMap 尺码订单映射关系
     * @param stratifyFormCropInfos 组合数据列表
     * @param totalSort             排序
     * @param integerListEntry      按照床次分组数据
     */
    private void separateSorting(HashMap<String, Integer> measuresAndCropNumMap, List<InstructFormCropInfo> stratifyFormCropInfos, AtomicInteger totalSort, Map.Entry<Integer, List<InstructFormCropInfo>> integerListEntry, AtomicInteger sequentialGrouping) {
        //单排
        InstructFormCropInfo instructFormCropInfo = integerListEntry.getValue().get(0);


        //最大层数
        Integer maxNum = instructFormCropInfo.getMaxNum();
        //尺码唛架的板数  ---> 马克配比数
        Integer markerProp = instructFormCropInfo.getMarkerProp();

        BigDecimal bx = new BigDecimal(maxNum);
        BigDecimal cx = new BigDecimal(markerProp);

        //剩余数量 --->  这个地方是为了后面给单排通知还剩多少件未排
        Integer remainingQuantity = measuresAndCropNumMap.get(instructFormCropInfo.getMeasures());

        //单排只有在混排完成之后 --->  有未排才计算
        if (remainingQuantity != null && remainingQuantity > 0) {
            BigDecimal ax = new BigDecimal(remainingQuantity);

            //最小计算数量  注:   唛架层数不一定等顺序号内的件数
            //单排要排多少数量
            BigDecimal number = BigDecimal.ONE;
            //实际层数
            Integer storey = maxNum;
            //实际件数
            Integer realityNum = maxNum;
            if (ax.compareTo(bx.multiply(cx)) < 0) {
                //如果自身计算未达到最大层数还是要换成自己的，不然就是默认最大层数
                //计算层数 --> 最小裁剪件数 / 马克配比 = 层数
                storey = divideHalfUp(remainingQuantity, instructFormCropInfo.getMarkerProp());
                //其实就是一层多少件，多个唛架多个顺序号
                realityNum = storey;
            } else {
                number = ax.divide(bx.multiply(cx), 0, RoundingMode.DOWN);
            }


            //计算顺序号有多少个  ---> 顺序号 任务数 * 单排唛架数
            int sequenceNumber = number.intValue() * instructFormCropInfo.getMarkerProp();

            //单排数据新增处理
            separateSortingDataHandle(stratifyFormCropInfos, totalSort, instructFormCropInfo, storey, realityNum, number.intValue(), sequentialGrouping);


            //剩余已排实际件数  --------------->  实际顺序号 * 实际层数
            int totalQuantity = sequenceNumber * storey;
            //计算 剩余件数 - 已排实际件数 还可不可以排序剩下的
            int residueNum = remainingQuantity - totalQuantity;
            if (residueNum > 0) {

                //剩余层数 也就是剩余件数
                int residueStorey = new BigDecimal(residueNum).divide(new BigDecimal(markerProp), 0, RoundingMode.UP).intValue();

                //马克配比 --> 剩余马克配比几个就是几个顺序号
                //剩余只有一个任务号直接循环一次
                separateSortingDataHandle(stratifyFormCropInfos, totalSort, instructFormCropInfo, residueStorey, residueStorey, 1, sequentialGrouping);
            }


        }
    }

    /**
     * 除不尽向上取整
     *
     * @param a
     * @param b
     * @return
     */
    public static Integer divideHalfUp(Integer a, Integer b) {
        BigDecimal ax = new BigDecimal(a);
        BigDecimal bx = new BigDecimal(b);
        BigDecimal ab = ax.divide(bx, 2, RoundingMode.HALF_UP).setScale(0, RoundingMode.CEILING);
        return ab.intValue();
    }

    /**
     * 处理混合排序数据
     *
     * @param measuresAndCropNumMap 尺码订单映射关系
     * @param stratifyFormCropInfos 组合数据列表
     * @param totalSort             排序
     * @param integerListEntry      按照床次分组数据
     */
    private void mixedSorting(HashMap<String, Integer> measuresAndCropNumMap, List<InstructFormCropInfo> stratifyFormCropInfos, AtomicInteger totalSort, Map.Entry<Integer, List<InstructFormCropInfo>> integerListEntry, AtomicInteger sequentialGrouping) {
        //混排 排序
        List<InstructFormCropInfo> instructFormCropInfos = integerListEntry.getValue().stream().sorted(Comparator.comparing(InstructFormCropInfo::getCropNum)).toList();


        //过滤最层数计算
        Optional<InstructFormCropInfo> optionalInstructFormCropInfoMin = instructFormCropInfos.stream().filter(m -> measuresAndCropNumMap.get(m.getMeasures()) != null).min(Comparator.comparing(m -> {
            //剩余裁剪数量
            Integer residueCropNum = measuresAndCropNumMap.get(m.getMeasures());
            int intValue = 0;
            if (residueCropNum != null) {
                //计算层数
                intValue = new BigDecimal(residueCropNum).divide(new BigDecimal(m.getMarkerProp()), 0, RoundingMode.UP).intValue();
            }
            return intValue;
        }));
        if (optionalInstructFormCropInfoMin.isEmpty()) {
            return;
        }
        InstructFormCropInfo instructFormCropInfoMin = optionalInstructFormCropInfoMin.get();

        //最小尺码数据剩余裁剪数量
        Integer residueCropNum = measuresAndCropNumMap.get(instructFormCropInfoMin.getMeasures());
        if (residueCropNum == null) {
            return;
        }


//        待裁件数
        Integer cropNum = residueCropNum;


        //最大层数
        Integer maxNum = instructFormCropInfoMin.getMaxNum();
        //尺码唛架的板数  ---> 马克配比数
        Integer markerProp = instructFormCropInfoMin.getMarkerProp();

        //待裁剪件数
        BigDecimal ax = new BigDecimal(cropNum);
        //最大件数
        BigDecimal bx = new BigDecimal(maxNum);
        //唛架数
        BigDecimal cx = new BigDecimal(markerProp);

        //最小计算数量  注:   唛架层数不一定等顺序号内的件数
        BigDecimal minNumber = BigDecimal.ONE;
        //正常标准层数
        Integer storey = maxNum;
        //裁剪实际件数
        Integer cropRealityNum = maxNum;
        if (ax.compareTo(bx.multiply(cx)) < 0) {
            //如果自身计算未达到最大层数还是要换成自己的，不然就是默认最大层数
            //计算层数 --> 最小裁剪件数 / 马克配比 = 层数
            storey = divideHalfUp(cropNum, instructFormCropInfoMin.getMarkerProp());
            //其实就是一层多少件，多个唛架多个顺序号
            cropRealityNum = storey;
        } else {
            minNumber = ax.divide(bx.multiply(cx), 0, RoundingMode.DOWN);
        }

        //当前床次的顺序号为 统计所有尺码的马克配比的总和
//        int markerPropSum = instructFormCropInfos.stream().mapToInt(InstructFormCropInfo::getMarkerProp).sum();

        //顺序号以及裁剪赋值
        //任务分组为 分组+ 历史分组
        //混合排序数据处理
        mixedSortingDataHandle(measuresAndCropNumMap, stratifyFormCropInfos, totalSort, instructFormCropInfos, storey, cropRealityNum, sequentialGrouping, minNumber.intValue());


        //实际总件数  ---> 当前尺码尺码的唛架数 * 实际件数
        int totalQuantity = markerProp * cropRealityNum * minNumber.intValue();
        //剩余件数  计划件数  --> 实际件数
        int residueNum = cropNum - totalQuantity;
        //有剩余的才处理
        if (residueNum > 0) {
            //剩余层数  也就是剩余件数
            int residueStorey = new BigDecimal(residueNum).divide(new BigDecimal(markerProp), 0, RoundingMode.UP).intValue();
            //混合排序数据处理  --> 按照最新规则算出来的，件数=层数 虽然意义不一样，多一个字段好区分
            //剩余的只有一个任务数 只用循坏一次就行
            mixedSortingDataHandle(measuresAndCropNumMap, stratifyFormCropInfos, totalSort, instructFormCropInfos, residueStorey, residueStorey, sequentialGrouping, 1);
        }
    }

    /**
     * 获取主身布种代码
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }

    private static void addFormCropCheckMarkerProp(MarkerPropViewDto markerPropViewDto, InstructSettingSort finalInstructSettingSort) {
        //没有床次不能报
        if (CollectionUtil.isEmpty(markerPropViewDto.getBedList())) {
            throw new ServiceException("唛架床信息不能为空:" + markerPropViewDto.getId() + "批次主键:" + finalInstructSettingSort.getMarkerPropBatchId());
        }

        //校验唛架是否有重复
        HashSet<String> measuresSet = new HashSet<>();
        markerPropViewDto.getBedList().forEach(f -> {
            List<MarkerPropBedNumViewDto> bedNumList = f.getBedNumList();
            String measuresKey = bedNumList.stream().map(MarkerPropBedNumViewDto::getMeasures).collect(Collectors.joining("_"));
            measuresSet.add(measuresKey);
        });
        if (measuresSet.size() != markerPropViewDto.getBedList().size()) {
            throw new ServiceException("唛架货号:" + markerPropViewDto.getArticleNo() + ",有重复数据,请查询唛架A布种对应的床次是否有重复数据");
        }
    }

    private static void handleSetInstructFormCropInfoNum(List<InstructSettingOrder> instructSettingOrderList, List<InstructFormCropInfo> instructFormCropInfoList, String articleNoNadColor, InstructSettingSort finalInstructSettingSort) {
        //工作指令单订单
        instructSettingOrderList.forEach(instructSettingOrder -> {
            //每个尺码对应 工作指令单裁剪信息进行设置
            instructFormCropInfoList.forEach(instructFormCropInfo -> {
                //
                if (ObjectUtil.isNotEmpty(instructSettingOrder.getArticleNo()) && ObjectUtil.isNotEmpty(instructSettingOrder.getMeasures())) {
                    //校验待裁剪数量
                    if (instructSettingOrder.getArticleNo().equals(instructFormCropInfo.getArticleNo()) && instructSettingOrder.getMeasures().equals(instructFormCropInfo.getMeasures())) {
                        //合计数量- 已排数量
                        Integer countNum = instructSettingOrder.getSumNum() - instructSettingOrder.getCropNum();
                        if (countNum <= 0) {
//                                    log.info("待裁剪裁剪数量为不能小于等于0, 对应的货号:{},裁剪数:{},尺码:{}", articleNoNadColor, countNum, instructSettingOrder.getMeasures());
                            throw new ServiceException("待裁剪数量需大于零, 对应的货号:" + articleNoNadColor + ",合计数量减去已裁剪数:" + countNum + ",尺码:" + instructSettingOrder.getMeasures());
//                                    return;
                            //throw new ServiceException("待裁剪裁剪数量为不能小于等于0"+"对应的尺码:"+instructSettingOrder.getMeasures());

                        } else {
                            instructFormCropInfo.setCropNum(countNum);
                        }

                        //层数是否需要重新设置

                        instructFormCropInfo.setMaxNum(finalInstructSettingSort.getMaxNum());
                        instructFormCropInfo.setMinNum(finalInstructSettingSort.getMinNum());
                    }
                } else {
                    log.warn("订单里面无唛架对应的尺码:{}", JSONUtil.toJsonStr(instructSettingOrder.getMeasures()));
                }
            });
        });
    }
}
