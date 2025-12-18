package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.cnatii.mom.product.biz.MasterPlanDailyBiz;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemBiz;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyGanttViewDto;
import com.cnatii.mom.product.mapper.MasterPlanDailyMapper;
import com.cnatii.mom.product.service.MasterPlanDailyService;
import com.cnatii.mom.product.vo.output.MasterPlanDailyGanttGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanDailyGanttQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 主计划-日计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanDailyServiceImpl implements MasterPlanDailyService {
    @Resource
    private MasterPlanDailyBiz biz;
    @Resource
    private MasterPlanMonthlyItemBiz masterPlanMonthlyItemBiz;

    @Override
    public PageInfo<MasterPlanDailyGanttGetVo> queryMasterPlanGanttDailyPage(MasterPlanDailyGanttQueryVo planDailyGanttQueryVo) {

        MasterPlanDailyQueryDto planDailyQueryDto = MasterPlanDailyQueryDto.builder()
                .index(planDailyGanttQueryVo.getIndex() == null ? 1 : planDailyGanttQueryVo.getIndex())
                .size(planDailyGanttQueryVo.getSize() == null ? 300 : planDailyGanttQueryVo.getSize())
                .likeModelCode(planDailyGanttQueryVo.getModelCode())
                .teamId(planDailyGanttQueryVo.getTeamId())
                .build();

        LocalDate now = LocalDate.now();
        List<String> queryDateList = planDailyGanttQueryVo.getQueryCreateTime();
        if (CollectionUtil.isNotEmpty(queryDateList) && queryDateList.size() == 2) {
            planDailyQueryDto.setStartPlanLaunchDate(LocalDate.parse(queryDateList.get(0)));
            planDailyQueryDto.setEndPlanLaunchDate(LocalDate.parse(queryDateList.get(1)));
        } else {
            planDailyQueryDto.setStartPlanLaunchDate(now.plusMonths(-1));
            planDailyQueryDto.setEndPlanLaunchDate(now.plusMonths(2));
        }

        PageInfo<MasterPlanDailyGanttViewDto> pageInfo = biz.queryMasterPlanGanttDailyPage(planDailyQueryDto);
        if (pageInfo == null || pageInfo.getList() == null || pageInfo.getList().isEmpty()) {
            return null;
        }

        List<MasterPlanDailyGanttViewDto> res = pageInfo.getList();

        PageInfo<MasterPlanDailyGanttGetVo> resPage = MasterPlanDailyMapper.INSTANCE.entityPage2GattViewPage(pageInfo);
        resPage.setList(res.stream().map(m -> {
            double progress = getProgress(m);
            return MasterPlanDailyGanttGetVo.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .deptId(m.getTeamId())
                    .deptName(m.getTeamName())
                    .modelCode(m.getModelCode())
                    .articleNo(m.getArticleNo())
                    .colour(m.getColour())
                    .totalQuantity(m.getTotalQuantity())
                    .actualOutput(m.getActualOutput())
                    .deliveryTime(m.getDeliveryTime())
                    .planLaunchDate(m.getPlanLaunchDate())
                    .planOfflineDate(m.getPlanOfflineDate())
                    .progress(progress)
                    .build();
        }).toList());

        return resPage;
    }

    private static double getProgress(MasterPlanDailyGanttViewDto m) {
        int totalQuantity = Optional.ofNullable(m.getTotalQuantity()).orElse(0);
        int actualOutput = Optional.ofNullable(m.getActualOutput()).orElse(0);
        double progress = 0.0;
        if (totalQuantity > 0) {
            // 进度 = 已完成数量 / 总数量 * 100
            progress = BigDecimal.valueOf(actualOutput)
                    .divide(BigDecimal.valueOf(totalQuantity), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();
        }
        return progress;
    }
}
