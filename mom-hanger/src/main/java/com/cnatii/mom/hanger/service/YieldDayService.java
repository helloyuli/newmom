package com.cnatii.mom.hanger.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.hanger.dto.query.SalaryManagementQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.vo.input.YieldDaySumVo;
import com.cnatii.mom.hanger.vo.query.PeriodYieldQueryVo;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 日产量汇总表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldDayService {
    /**
     * @Description: 移动端车间产量管理今日或或本月产量总计
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryYieldAnalysisTotal();

    /**
     * 分页查询日产量汇总表列表
     *
     * @param queryDto 查询日产量汇总表vo
     * @return 日产量汇总表列表
     */
    PageInfo<YieldDayViewDto> queryYieldDayPage(YieldDayQueryDto queryDto);

    /**
     * 异步汇总当日产量(吊挂out时进行累加)
     *
     * @param yieldDaySumVo 汇总当日产量vo
     * @return
     */
    void gatherDayYield(YieldDaySumVo yieldDaySumVo, Line line, Station station);

    /**
     * 导出产量汇总
     *
     * @param queryYieldDayDto
     * @param response
     */
    void exportYieldDay(YieldDayQueryDto queryYieldDayDto, HttpServletResponse response);


    /**
     * 根据用户ID汇总员工当日产量信息
     *
     * @param userId
     * @return
     */
    int sumYieldDayByUserId(String userId);

    /**
     * 实际产量(根据产线和时间统计产量)
     *
     * @param startDate
     * @param endDate
     * @param lineId
     * @return
     */
    Integer sumYieldDayByDateLine(LocalDate startDate, LocalDate endDate, String lineId, String processLibCode);

    /**
     * 实际产量(根据产线和时间统计产量)  批量产线
     *
     * @param startDate
     * @param endDate
     * @param lineIdList
     * @return
     */
    List<YieldDay> sumYieldDayByDateLineIn(LocalDate startDate, LocalDate endDate, List<String> lineIdList, String processLibCode);

    /**
     * 每天实际产量(根据产线和时间统计产量(以组检完成为准))
     *
     * @param startDate
     * @param endDate
     * @param lineId
     * @return
     */
    Map<LocalDate, Integer> sumYieldDayMapByDateLine(LocalDate startDate, LocalDate endDate, String lineId);


    /**
     * @describe 最近有组检产量的7天，包含今日 多条产线 按区
     * @author lfh
     * @date 2024/04/26 10:29
     **/
    List<LocalDate> queryLineIdsLastYieldDay(List<String> lineIdList);

    /**
     * 根据日期产线分组查询用户信息
     *
     * @param date
     * @param lineId
     * @return
     */
    Map<String, Integer> groupByDateLineUser(LocalDate date, String lineId);

    /**
     * 完成数以组检完成为准根据款式汇总
     *
     * @param lineId
     * @param modelCode
     * @return
     */
    Integer sumYieldDayByLineModelCode(String lineId, String modelCode, LocalDate startDate, LocalDate endDate);

    /**
     * 根据站位和时间统计产量
     *
     * @param startDate
     * @param endDate
     * @param stationId
     * @return
     */
    Integer sumYieldDayByDateStation(LocalDate startDate, LocalDate endDate, String stationId);

    /**
     * 根据员工信息查询产线日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    PageInfo<YieldDayLineSumViewDto> queryYieldDayLinePage(YieldDayQueryDto queryYieldDayDto);

    /**
     * 根据员工的产线信息查询站位日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    PageInfo<YieldDayStationSumViewDto> queryYieldDayStationPage(YieldDayQueryDto queryYieldDayDto);

    /**
     * 根据员工信息查询产线日产量(不带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDayLineSumViewDto> queryYieldDayLineList(YieldDayQueryDto queryYieldDayDto);

    /**
     * 根据员工的产线信息查询站位日产量(不带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDayStationSumViewDto> queryYieldDayStationList(YieldDayQueryDto queryYieldDayDto);

    /**
     * 查询日产量汇总表列表（不分页）
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    List<YieldDay> queryList(YieldDayQueryDto queryYieldDayDto);

    /**
     * @describe 渲染时段产量报表
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    List<List<Object>> initPeriodYield(PeriodYieldQueryVo queryVo);

    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    List<LocalDate> queryLastYieldDay(String lineId);

    /**
     * @Description:导出时段产量报表
     * @Author: sxm
     * @Date: 2024/3/19 9:54
     */
    void exportPeriodYield(PeriodYieldQueryVo queryVo, HttpServletResponse response);

    /**
     * @Description: 移动端车间产量分析本月报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisByMonth(LocalDate month);

    /**
     * @Description: 移动端车间产量七日产量分析柱状图
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    List<YieldAnalysisViewDto> standardTendency();

    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisByDay(LocalDate day);

    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisByDayV2(YieldAnalysisInfoQueryDto queryDto);

    /**
     *  移动端车间产量分析某日报表
     *
     * @param queryDto 查询参数
     * @return {@link Object }
     */
    Object queryYieldAnalysisByDayV3(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析本年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisByYear();


    /**
     * @Description: 移动端车间产量分析本年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryYieldAnalysisByYearV2(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按课室维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByClassRoomByMonth(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按组别维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByLineByMonth(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByDay(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    Object queryYieldAnalysisGroupByDayV2(YieldAnalysisInfoQueryDto queryDto);

    /**
     * @Description: 移动端车间生产排名
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    List<YieldAnalysisViewDto> queryYieldRank(YieldAnalysisInfoQueryDto queryDto);

    /**        ------------------------------------------以下是件资接口    ------------------------------------------------------*/

    /**
     * @Description: 移动端件资管理报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    SalaryManagementViewDto querySalaryByDate(SalaryManagementQueryDto queryDto);

    /**
     * @Description: 移动端件资管理报表查询条件
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object querySalarySearchTree();

    /**
     * @Description: 移动端件资管理报表明细
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    SalaryManagementViewDto querySalaryInfoByDate(SalaryManagementQueryDto queryDto);

    /**
     * @Description: 移动端在产款式分页查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    PageInfo<YieldDayViewDto> queryProductionModelPage(YieldDayQueryDto yieldDayQueryDto);

    /**
     * 查询转款效率报表
     *
     * @param queryYieldDayDto 查询转款效率报表
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/08/19 14:56:41
     */
    ArrayNode queryModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto);

    /**
     * 转款效率报表导出功能
     *
     * @param queryYieldDayDto 转款效率报表导出查询dto
     * @param response         响应
     * @author lifuhao
     * @date 2025/04/09 09:33:29
     */
    void exportModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto, HttpServletResponse response);

    /**
     * 车缝-吊挂产量平衡率报表
     *
     * @param queryYieldDayVo 查询参数
     * @return {@link List<JSONObject>}
     * @author lifuhao
     * @date 2025/04/09 09:33:29
     */
    List<JSONObject> queryYieldBalanceRating(YieldDayQueryVo queryYieldDayVo);

    List<JSONObject> queryYieldBalanceRatingDetail( YieldDayQueryVo queryYieldDayVo);

    /**
     * 车缝-吊挂产量平衡率报表导出功能
     *
     * @param queryYieldDayVo 查询参数
     * @param response        响应
     * @author lifuhao
     * @date 2025/04/09 09:33:29
     */
    void yieldBalanceRatingDetailExport(YieldDayQueryVo queryYieldDayVo, HttpServletResponse response);

}
