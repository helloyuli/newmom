package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainDetailClient;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanClient;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanDateClient;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanItemClient;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author sxm
 * @describe 看板数据维护定时任务
 * @date 2023/12/29 16:34
 */
@Component
@Slf4j
public class KanbanMaintainJob {

    @Resource
    HangerLineClient hangerLineClient;

    @Resource
    KanbanMaintainClient maintainClient;

    @Resource
    KanbanMaintainDetailClient maintainDetailClient;

    @Resource
    ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Resource
    RankClient rankClient;

    /**
     * 每日零点初始化本日看板数据
     * 样例：{"date":"2024-01-03","lineCode":"15","modelCode":"152427505"}
     *
     * @author sxm
     * @date 2023/12/29 16:36
     **/
    @XxlJob("initKanBanDataJobHandler")
    public void initKanBanDataJobHandler() {
        // 任务执行日期
        LocalDate date = LocalDate.now();

        // 任务执行产线
        List<HangerLineViewDto> hangerLineViewDtoList = new ArrayList<>();

        // 款式编码
        String modelCode = null;

        // xxlJob条件参数
        String param = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(param)) {
            JSONObject paramJb = JSON.parseObject(param);
            if (paramJb.containsKey("date")) {
                date = LocalDate.parse(paramJb.getString("date"), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }

            if (paramJb.containsKey("lineCode")) {
                hangerLineViewDtoList = hangerLineClient.queryList(HangerLineQueryDto.builder()
                        .eqLineCode(paramJb.getString("lineCode"))
                        .lineStatus(Boolean.TRUE).build()
                );
            }

            if (paramJb.containsKey("modelCode")) {
                modelCode = paramJb.getString("modelCode");
            }
        } else {
            hangerLineViewDtoList = hangerLineClient.queryList(HangerLineQueryDto.builder().lineStatus(Boolean.TRUE).build());
        }

        // 查询开启的产线
        if (CollUtil.isEmpty(hangerLineViewDtoList)) {
            log.info("{}无开启的产线", date);
            return;
        }

        // 根据需要生成的看板时间查询信息
        List<KanbanMaintainViewDto> maintainViewDtoList = maintainClient.queryList(KanbanMaintainQueryDto.builder()
                .maintainDate(date).build());

        // 已经生成过数据
        List<HangerLineViewDto> needCreateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(maintainViewDtoList)) {
            needCreateList = hangerLineViewDtoList.stream().filter(item -> !maintainViewDtoList.stream()
                    .map(KanbanMaintainViewDto::getLineId)
                    .collect(Collectors.toList()).contains(item.getId())).collect(Collectors.toList());
        } else {
            needCreateList.addAll(hangerLineViewDtoList);
        }

        // 组装需要处理的看板主表数据
        List<KanbanMaintainAddDto> addDtoList = new ArrayList<>();
        for (HangerLineViewDto item : needCreateList) {
            addDtoList.add(KanbanMaintainAddDto.builder()
                    .lineId(item.getId())
                    .lineName(item.getLineName())
                    .maintainDate(date)
                    .attendance(30)
                    .build()
            );
        }

        // 保存看板主表数据
        maintainClient.save(addDtoList);

        // 初始化需要组装的数据
        initKanBanMaintain(date, hangerLineViewDtoList, modelCode);
    }

    /**
     * @describe 生成初始化看板维护数据
     * @author sxm
     * @date 2023/12/29 17:42
     **/
    private void initKanBanMaintain(LocalDate date, List<HangerLineViewDto> hangerLineViewDtoList, String modelCode) {
        // 查询线体对应的人机信息
        List<RankViewDto> rankList;

        Map<String, String> lineMap = hangerLineViewDtoList.stream().collect(Collectors.toMap(
                HangerLineViewDto::getId, HangerLineViewDto::getLineName)
        );

        if (StrUtil.isNotBlank(modelCode)) {
            RankQueryDto rankQueryDto = RankQueryDto.builder().eqModelCode(modelCode).status(RankStatus.IN_PRODUCTION.getCode()).build();
            rankList = rankClient.queryList(rankQueryDto);
            if (CollUtil.isEmpty(rankList)) {
                log.info("{}当前款式:{}人机排位任务非生产中，不生成维护数据", date, modelCode);
                return;
            }
        } else {
            RankQueryDto rankQueryDto = RankQueryDto.builder().lineIdList(new ArrayList<>(lineMap.keySet())).status(RankStatus.IN_PRODUCTION.getCode()).build();
            rankList = rankClient.queryList(rankQueryDto);
            if (CollUtil.isEmpty(rankList)) {
                log.info("{}人机排位未找到当前产线对应的款式", date);
                return;
            }
        }

        //查询看板同步-双周计划排产  (按照产线、款式分组)
        Map<String,  List<BiweeklyPlanItemViewDto>> planItemLineIdAndModelIdGroup = new HashMap<>();
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtoList = productBiweeklyPlanItemClient.queryKanBanSyncList(BiweeklyPlanItemQueryDto.builder().hangerLineIdList(new ArrayList<>(lineMap.keySet())).plantTime(date).modelCode(modelCode).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtoList)){
            planItemLineIdAndModelIdGroup = biweeklyPlanItemViewDtoList.stream().collect(Collectors.groupingBy(g -> g.getHangerLineId()+"-"+g.getModelId(), Collectors.toList()));
        }


        // 查询当日的前一天日看板数据
        List<KanbanMaintainDetailViewDto> yesterdayMaintainDetailViewList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().maintainDate(date.plusDays(-1)).build());
        // 查询当日看板数据
        List<KanbanMaintainDetailViewDto> todayMaintainDetailViewList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().maintainDate(date).build());
        List<String> todayMaintainDetailList = new ArrayList<>();
        if (CollUtil.isNotEmpty(todayMaintainDetailViewList)) {
            todayMaintainDetailList = todayMaintainDetailViewList.stream().map(item -> item.getLineId() + item.getModelId()).collect(Collectors.toList());
        }

        // 需要初始化的维护数据
        List<KanbanMaintainDetailAddDto> detailAddDtoList = new ArrayList<>();
        // 根据产线分组，产线下的每个款式都需要初始化看板数据
        Map<String, List<RankViewDto>> rankGroupByLineMap = rankList.stream().collect(Collectors.groupingBy(RankViewDto::getLineId));
        // 根据产线循环
        for (String lineId : rankGroupByLineMap.keySet()) {
            /// 根据款式循环
            Map<String, RankViewDto> modelMap = rankGroupByLineMap.get(lineId).stream().collect(Collectors.toMap(RankViewDto::getModelId, RankViewDto -> RankViewDto, (k1, k2) -> k2));
            for (Map.Entry<String, RankViewDto> entry : modelMap.entrySet()) {
                // 已经生成过这个产线的这款维护数据
                if (todayMaintainDetailList.contains(lineId + entry.getKey())) {
                    continue;
                }
                KanbanMaintainDetailAddDto addDto = new KanbanMaintainDetailAddDto();
                addDto.setLineId(lineId);
                addDto.setLineName(lineMap.get(lineId));
                addDto.setModelId(entry.getKey());
                addDto.setModelCode(entry.getValue().getModelCode());
                addDto.setMaintainDate(date);
                addDto.setStyleClassifyName(entry.getValue().getStyleClassifyName());
                addDto.setStyleClassifyId(entry.getValue().getStyleClassifyId());

                //查询双周产线+款式的排产数据
                List<BiweeklyPlanItemViewDto> itemViewDtos = planItemLineIdAndModelIdGroup.get(lineId + "-" + entry.getKey());
                addDto.setPlannedQuantity(CollUtil.isNotEmpty(itemViewDtos) ? itemViewDtos.stream().mapToInt(BiweeklyPlanItemViewDto::getNumber).sum() : 0);

                // 默认取昨日数据填充
                if (CollUtil.isNotEmpty(yesterdayMaintainDetailViewList)) {
                    KanbanMaintainDetailViewDto detailViewDto = yesterdayMaintainDetailViewList.stream().filter(item ->
                            lineId.equals(item.getLineId()) && entry.getKey().equals(item.getModelId())).findFirst().orElse(null);
                    if (detailViewDto != null) {
                        addDto.setAllotmentQuantity(detailViewDto.getAllotmentQuantity());
//                        addDto.setPlannedQuantity(detailViewDto.getPlannedQuantity());
                        addDto.setDailyTargetQuantity(detailViewDto.getDailyTargetQuantity());
                        addDto.setAfterStorageQuantity(detailViewDto.getAfterStorageQuantity());
                        addDto.setPackingQuantity(detailViewDto.getPackingQuantity());
                        addDto.setRepairQuantity(detailViewDto.getRepairQuantity());
                        addDto.setRepairRateQuantity(detailViewDto.getRepairRateQuantity());
                        // SAH
                        addDto.setPieceMinute(detailViewDto.getPieceMinute());
                    }
                }
                detailAddDtoList.add(addDto);
            }
        }

        if (CollUtil.isNotEmpty(detailAddDtoList)) {
            maintainDetailClient.save(detailAddDtoList);
        }
        log.info("{}初始化看板数据任务执行完毕", date);
    }


}
