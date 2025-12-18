package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.SalaryManagementQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SalaryManagementViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayDetailDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 日产量汇总表
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Component
public class YieldDayClientFallback implements YieldDayClient {

    @Override
    public List<YieldDayDetailDto> queryYieldDayByDayDate(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldDayViewDto> queryList(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }


    @Override
    public List<YieldDayViewDto> queryLineListAudit(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByMonth(LocalDate month) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> standardTendency() {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByDay(LocalDate day) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByDayV2(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Object queryYieldAnalysisByDayV3(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByYear() {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByYearV2(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Object querySalarySearchTree() {
        throw new RuntimeException();
    }

    @Override
    public SalaryManagementViewDto querySalaryByDate(SalaryManagementQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public SalaryManagementViewDto querySalaryInfoByDate(SalaryManagementQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldDayViewDto> queryGroupList(String date) {
        throw new RuntimeException();
    }

    @Override
    public Object queryYieldAnalysisTotal() {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldRank(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public PageInfo<YieldDayViewDto> queryProductionModelPage(YieldDayQueryDto yieldDayQueryDto) {
        throw new RuntimeException();
    }

    /**
     * 日产量统计报表查询累计产量
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryAllDayNumList(YieldDayQueryDto yieldDayQueryDto) {
        throw new RuntimeException();
    }

    /**
     * 日产量统计报表查询累计参数
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryAvgDayNumHasUser(YieldDayQueryDto yieldDayQueryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryUploadDayList(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> querySumCountByModelId(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 按日查询天数
     *
     * @param queryDto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumByDay(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public YieldDayViewDto queryMonthPushAndProduct(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过用户维度查询各工序的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> querySumCountByUserId(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过款号和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> querySumCountByModelCodeAndLineId(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }


    /**
     * 通过款式id和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> querySumCountByModelIdAndLineId(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }


    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumAndModelByDay(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 按照尺码查询产量及挂片数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @Override
    public List<YieldDayViewDto> queryDayNumBySize(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 获取吊挂平衡率预警通知
     *
     * @param dayDate 日期
     * @return
     */
    @Override
    public String yieldBalanceRatingWarning(LocalDate dayDate) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldDayViewDto> queryDailyProductionList(YieldDayQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByLineByMonth(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByDay(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Object queryYieldAnalysisGroupByDayV2(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }


    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByClassRoomByMonth(YieldAnalysisInfoQueryDto queryDto) {
        throw new RuntimeException();
    }
}
