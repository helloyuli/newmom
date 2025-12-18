package com.cnatii.mom.hanger.remote;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.hanger.dto.query.SalaryManagementQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SalaryManagementViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayDetailDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.hanger.biz.YieldDayBiz;
import com.cnatii.mom.hanger.dao.YieldDayDao;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.mapper.YieldDayMapper;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 吊挂产量上报数据
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/yieldDay")
public class YieldDayRemote {
    @Resource
    private YieldDayDao dao;
    @Resource
    private YieldDayBiz yieldDayBiz;

    @Resource
    private YieldDayService service;


    @PostMapping("/queryYieldDayByDayDate")
    List<YieldDayDetailDto> queryYieldDayByDayDate(@RequestBody YieldDayQueryDto queryDto) {
        return dao.queryYieldDayByDayDate(queryDto.getDayDate());
    }

    @PostMapping("/queryList")
    List<YieldDayViewDto> queryList(@RequestBody YieldDayQueryDto queryDto) {
        List<YieldDay> yieldDays = yieldDayBiz.queryList(queryDto);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }


    /**
     * 查询每日生产  （日产量报表页面使用)
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2025/05/22 11:31:47
     */
    @PostMapping("/queryDailyProductionList")
    List<YieldDayViewDto> queryDailyProductionList(@RequestBody YieldDayQueryDto queryDto) {
        return yieldDayBiz.queryDailyProductionList(queryDto);
    }


    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryUploadDayList")
    public List<YieldDayViewDto> queryUploadDayList(@RequestBody YieldDayQueryDto queryDto) {
        return yieldDayBiz.queryUploadDayList(queryDto);
    }


    @PostMapping("/queryLineListAudit")
    List<YieldDayViewDto> queryLineListAudit(@RequestBody YieldDayQueryDto queryDto) {
        List<YieldDay> yieldDays = yieldDayBiz.queryLineListAudit(queryDto);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }


    @GetMapping("/queryYieldAnalysisByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisByMonth(@RequestParam(name = "month", required = false) LocalDate month) {
        return service.queryYieldAnalysisByMonth(month);
    }


    @GetMapping("/standardTendency")
    List<YieldAnalysisViewDto> standardTendency() {
        return service.standardTendency();
    }

    @GetMapping("/queryYieldAnalysisByDay")
    List<YieldAnalysisViewDto> queryYieldAnalysisByDay(@RequestParam(name = "day") LocalDate day) {
        return service.queryYieldAnalysisByDay(day);
    }

    @PostMapping({"/queryYieldAnalysisByDayV2"})
    List<YieldAnalysisViewDto> queryYieldAnalysisByDayV2(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisByDayV2(queryDto);
    }

    @PostMapping({"/queryYieldAnalysisByDayV3"})
    Object queryYieldAnalysisByDayV3(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisByDayV3(queryDto);
    }

    @GetMapping("/queryYieldAnalysisByYear")
    List<YieldAnalysisViewDto> queryYieldAnalysisByYear() {
        return service.queryYieldAnalysisByYear();
    }

    @PostMapping("/queryYieldAnalysisByYearV2")
    Object queryYieldAnalysisByYearV2(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisByYearV2(queryDto);
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按课室维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByClassRoomByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByClassRoomByMonth(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisGroupByClassRoomByMonth(queryDto);
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按组别维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByLineByMonth")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByLineByMonth(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisGroupByLineByMonth(queryDto);
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByDay")
    List<YieldAnalysisViewDto> queryYieldAnalysisGroupByDay(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisGroupByDay(queryDto);
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping("/queryYieldAnalysisGroupByDayV2")
    Object queryYieldAnalysisGroupByDayV2(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldAnalysisGroupByDayV2(queryDto);
    }

    /**
     * @Description: 移动端件资管理报表查询条件
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping("/querySalarySearchTree")
    Object querySalarySearchTree() {
        return service.querySalarySearchTree();
    }


    /**
     * @Description: 移动端件资管理报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/querySalaryByDate")
    SalaryManagementViewDto querySalaryByDate(@RequestBody SalaryManagementQueryDto queryDto) {
        return service.querySalaryByDate(queryDto);
    }

    /**
     * @Description: 移动端件资管理报表明细
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/querySalaryInfoByDate")
    SalaryManagementViewDto querySalaryInfoByDate(@RequestBody SalaryManagementQueryDto queryDto) {
        return service.querySalaryInfoByDate(queryDto);
    }

    @PostMapping("/group/{date}")
    List<YieldDayViewDto> queryGroupList(@PathVariable("date") String date) {
        List<YieldDay> yieldDays = yieldDayBiz.queryGroupList(date);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * @Description: 移动端车间产量管理今日或或本月产量总计
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisTotal"})
    Object queryYieldAnalysisTotal() {
        return service.queryYieldAnalysisTotal();
    }

    /**
     * @Description: 移动端车间生产排名
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldRank"})
    List<YieldAnalysisViewDto> queryYieldRank(@RequestBody YieldAnalysisInfoQueryDto queryDto) {
        return service.queryYieldRank(queryDto);
    }

    /**
     * @Description: 移动端在产款式分页查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryProductionModelPage"})
    PageInfo<YieldDayViewDto> queryProductionModelPage(@RequestBody YieldDayQueryDto yieldDayQueryDto) {
        return service.queryProductionModelPage(yieldDayQueryDto);
    }


    /**
     * 日产量统计报表查询累计产量
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping({"/queryAllDayNumList"})
    public List<YieldDayViewDto> queryAllDayNumList(@RequestBody YieldDayQueryDto yieldDayQueryDto) {
        return yieldDayBiz.queryAllDayNumList(yieldDayQueryDto);
    }


    /**
     * 日产量统计报表查询平均工资累计
     *
     * @param yieldDayQueryDto 收益日查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping({"/queryAvgDayNumHasUser"})
    public List<YieldDayViewDto> queryAvgDayNumHasUser(@RequestBody YieldDayQueryDto yieldDayQueryDto) {
        return yieldDayBiz.queryAvgDayNumHasUser(yieldDayQueryDto);
    }


    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    public List<YieldDayViewDto> querySumCountByModelId(@RequestBody YieldDayQueryDto queryDto) {
        return yieldDayBiz.querySumCountByModelId(queryDto);
    }

    /**
     * 按日查询天数
     *
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumByDay")
    public List<YieldDayViewDto> queryDayNumByDay(@RequestBody YieldDayQueryDto queryDto) {
        return yieldDayBiz.queryDayNumByDay(queryDto);
    }

    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryMonthPushAndProduct")
    public YieldDayViewDto queryMonthPushAndProduct(@RequestBody YieldDayQueryDto queryDto) {
        return yieldDayBiz.queryMonthPushAndProduct(queryDto);
    }

    /**
     * 通过用户维度查询各工序的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByUserId")
    public List<YieldDayViewDto> querySumCountByUserId(@RequestBody YieldDayQueryDto queryDto) {
        List<YieldDay> yieldDays = yieldDayBiz.querySumCountByUserId(queryDto);
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }


    /**
     * 通过款号和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelCodeAndLineId")
    public List<YieldDayViewDto> querySumCountByModelCodeAndLineId(@RequestBody YieldDayQueryDto queryDto) {
        List<YieldDay> yieldDays = yieldDayBiz.querySumCountByModelCodeAndLineId(queryDto);
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }


    /**
     * 通过款式id和产线分组获取指定日期的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndLineId")
    public List<YieldDayViewDto> querySumCountByModelIdAndLineId(@RequestBody YieldDayQueryDto queryDto) {
        List<YieldDay> yieldDays = yieldDayBiz.querySumCountByModelIdAndLineId(queryDto);
        return YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDays);
    }

    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumAndModelByDay")
    List<YieldDayViewDto> queryDayNumAndModelByDay(@RequestBody YieldDayQueryDto queryDto){
        return yieldDayBiz.queryDayNumAndModelByDay(queryDto);
    }


    /**
     * 按照尺码查询产量及挂片数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    @PostMapping("/queryDayNumBySize")
    List<YieldDayViewDto> queryDayNumBySize(@RequestBody YieldDayQueryDto queryDto){
        return yieldDayBiz.queryDayNumBySize(queryDto);
    }


    /**
     * 获取吊挂平衡率预警通知
     *
     * @param dayDate 日期
     * @return {@link String }
     */
    @PostMapping("/yieldBalanceRatingWarning")
    String yieldBalanceRatingWarning(@RequestBody LocalDate dayDate){
        // 查询产量数据
        List<JSONObject> balanceRatingList = service.queryYieldBalanceRating(YieldDayQueryVo.builder().dayDates(List.of(dayDate.toString(), dayDate.toString())).build());

        String returnStr = "";
        //推送内容：组别、平衡率、瓶颈工序名称（产量最少，剔除挂片、组检、中检和组检）
        List<JSONObject> ratingIntList = balanceRatingList.stream().filter(f ->f.getInteger("yieldSum") > 0 &&  f.getInteger("balanceRatingInt") < 90).toList();
        if (CollUtil.isNotEmpty(ratingIntList)){
            returnStr = ratingIntList.stream()
                    .map(m -> m.getString("lineName") + "组,平衡率为:" + m.getString("balanceRating") + ",瓶颈工序名称:" + m.getOrDefault("processName", ""))
                    .collect(Collectors.joining(System.lineSeparator()));
//            returnStr = JSON.toJSONString(strings);
        }

        return returnStr;
    }
}
