package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.YieldDayClientFallback;
import com.cnatii.mom.common.hanger.dto.query.SalaryManagementQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SalaryManagementViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayDetailDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 日产量汇总表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/yieldDay", contextId = "YieldDayClient", fallback = YieldDayClientFallback.class)
public interface YieldDayClient {
    /**
     * 跟据日期查询产量汇总
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryYieldDayByDayDate")
    List<YieldDayDetailDto> queryYieldDayByDayDate(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 查询日产量汇总表
     * 会默认初始化查询时间
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<YieldDayViewDto> queryList(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 只生效产线和日期
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryLineListAudit")
    List<YieldDayViewDto> queryLineListAudit(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 按月查询收益率分析
     *
     * @param month 月
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @GetMapping("/queryYieldAnalysisByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisByMonth(@RequestParam(name = "month", required = false) LocalDate month);

    /**
     * 标准趋势
     *
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @GetMapping("/standardTendency")
    List<YieldAnalysisViewDto> standardTendency();

    /**
     * 按天查询收益率分析
     *
     * @param day 白天
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @GetMapping("/queryYieldAnalysisByDay")
    List<YieldAnalysisViewDto> queryYieldAnalysisByDay(@RequestParam(name = "day") LocalDate day);

    /**
     * 按年度查询收益率分析
     *
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @PostMapping({"/queryYieldAnalysisByDayV2"})
    List<YieldAnalysisViewDto> queryYieldAnalysisByDayV2(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * 按年度查询收益率分析
     *
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @PostMapping({"/queryYieldAnalysisByDayV3"})
    Object queryYieldAnalysisByDayV3(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * 按年度查询收益率分析
     *
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @GetMapping("/queryYieldAnalysisByYear")
    List<YieldAnalysisViewDto> queryYieldAnalysisByYear();
    /**
     * 按年度查询收益率分析
     *
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    @PostMapping("/queryYieldAnalysisByYearV2")
    Object queryYieldAnalysisByYearV2(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按课室维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByClassRoomByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByClassRoomByMonth(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按组别维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     * @return List<YieldAnalysisViewDto>
     */
    @PostMapping("/queryYieldAnalysisGroupByLineByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByLineByMonth(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     * @return List<YieldAnalysisViewDto>
     */
    @PostMapping("/queryYieldAnalysisGroupByDay")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByDay(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)-新
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByDayV2")
    Object queryYieldAnalysisGroupByDayV2(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端件资管理报表查询条件
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     * @return Object
     */
    @GetMapping("/querySalarySearchTree")
    Object querySalarySearchTree();

    /**
     * @Description: 移动端件资管理报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     * @return Object
     */
    @PostMapping("/querySalaryByDate")
    SalaryManagementViewDto querySalaryByDate(@RequestBody SalaryManagementQueryDto queryDto);

    /**
     * @Description: 移动端件资管理报表明细
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     * @return Object
     */
    @PostMapping("/querySalaryInfoByDate")
    SalaryManagementViewDto querySalaryInfoByDate(@RequestBody SalaryManagementQueryDto queryDto);

    /**
     * 查询组列表
     *
     * @param date 日期
     * @return Object
     */
    @PostMapping("/group/{date}")
    List<YieldDayViewDto> queryGroupList(@PathVariable("date") String date);

    /**
     * @Description: 移动端车间产量管理今日或或本月产量总计
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisTotal"})
    Object queryYieldAnalysisTotal();


    /**
     * @Description: 移动端车间生产排名
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldRank"})
    List<YieldAnalysisViewDto> queryYieldRank(@RequestBody YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端在产款式分页查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryProductionModelPage"})
    PageInfo<YieldDayViewDto> queryProductionModelPage(@RequestBody YieldDayQueryDto yieldDayQueryDto);


    /**
     * 日产量统计报表查询累计产量
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping({"/queryAllDayNumList"})
    List<YieldDayViewDto> queryAllDayNumList(@RequestBody YieldDayQueryDto yieldDayQueryDto);


    /**
     * 日产量统计报表查询累计参数
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping({"/queryAvgDayNumHasUser"})
    List<YieldDayViewDto> queryAvgDayNumHasUser(@RequestBody YieldDayQueryDto yieldDayQueryDto);

    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryUploadDayList")
    List<YieldDayViewDto> queryUploadDayList(@RequestBody YieldDayQueryDto queryDto);


    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    List<YieldDayViewDto> querySumCountByModelId(@RequestBody YieldDayQueryDto queryDto);


    /**
     * 按日查询天数
     *
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumByDay")
    List<YieldDayViewDto> queryDayNumByDay(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryMonthPushAndProduct")
    YieldDayViewDto queryMonthPushAndProduct(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 通过用户维度查询各工序的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByUserId")
    List<YieldDayViewDto> querySumCountByUserId(@RequestBody YieldDayQueryDto queryDto);


    /**
     * 通过款号和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelCodeAndLineId")
    List<YieldDayViewDto> querySumCountByModelCodeAndLineId(@RequestBody YieldDayQueryDto queryDto);


    /**
     * 通过款式id和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndLineId")
    List<YieldDayViewDto> querySumCountByModelIdAndLineId(@RequestBody YieldDayQueryDto queryDto);



    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumAndModelByDay")
    List<YieldDayViewDto> queryDayNumAndModelByDay(@RequestBody YieldDayQueryDto queryDto);


    /**
     * 按照尺码查询产量及挂片数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumBySize")
    List<YieldDayViewDto> queryDayNumBySize(@RequestBody YieldDayQueryDto queryDto);

    /**
     * 获取吊挂平衡率预警通知
     *
     * @param dayDate 日期
     * @return {@link String }
     */
    @PostMapping("/yieldBalanceRatingWarning")
    String yieldBalanceRatingWarning(@RequestBody LocalDate dayDate);


    /**
     * 查询每日生产  （日产量报表页面使用)
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2025/05/22 11:31:47
     */
    @PostMapping("/queryDailyProductionList")
    List<YieldDayViewDto> queryDailyProductionList(@RequestBody YieldDayQueryDto queryDto);
}
