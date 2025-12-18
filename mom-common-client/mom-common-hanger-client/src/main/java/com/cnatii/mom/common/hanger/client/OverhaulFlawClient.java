package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.OverhaulFlawClientFallback;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 检修疵点记录表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/overhaulFlaw", contextId = "OverhaulFlawClient", fallback = OverhaulFlawClientFallback.class)
public interface OverhaulFlawClient {

    /**
     * 截至今日查询缺陷分析
     *
     * @return {@link Object }
     */
    @GetMapping("/queryFlawAnalysisByToday")
    Object queryFlawAnalysisByToday();


    /**
     * @return {@link Object }
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping("/queryFlawAnalysisByClassRoom")
    Object queryFlawAnalysisByClassRoom(@RequestParam("classRoomCode") Integer classRoomCode, @RequestParam("day") LocalDate day);


    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/queryFlawAnalysisByLine")
    Object queryFlawAnalysisByLine(@RequestBody OverhaulFlawAssistQueryDto queryDto);

    /**
     * @return {@link Object }
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping("/queryAllFlawAnalysisByToday")
    Object queryAllFlawAnalysisByToday();

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/queryFlawAnalysisByClassRoomV2")
    Object queryFlawAnalysisByClassRoomV2(@RequestBody OverhaulFlawAssistQueryDto queryDto);

    /**
     * 当天所有组的合格率
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowByDayViewDto }>
     */
    @PostMapping("/queryFlowAnalysisByDay")
    List<OverhaulFlowByDayViewDto> queryFlowAnalysisByDay(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisByTodayV2"})
    Object queryAllFlawAnalysisByTodayV2(@RequestBody OverhaulFlawAssistQueryDto queryVo);


    /**
     * @Description: 移动端品质排名
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryFlawRank"})
    Object queryFlawRank(@RequestBody OverhaulFlawAssistQueryDto queryDto);


    /**
     * @Description: 移动端工厂近七天品质率分析V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryNearlySevenDaysFlawAnalysisV2"})
    Object queryNearlySevenDaysFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端合格率报表总览
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisV2"})
    Object queryAllFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端某日合格率最差的五个组的报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryWorstFlawAnalysisV2"})
    Object queryWorstFlawAnalysisV2(@RequestParam("day") LocalDate day);

    /**
     * 按日查询工序返修次数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowProcessViewDto }>
     */
    @PostMapping("/queryFlawAnalysisProcessByDay")
    List<OverhaulFlowProcessViewDto> queryFlawAnalysisProcessByDay(@RequestBody OverhaulFlawAssistQueryDto queryDto);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlawViewDto }>
     */
    @PostMapping("/queryList")
    List<OverhaulFlawViewDto> queryList(@RequestBody OverhaulFlawQueryDto queryDto);


    /**
     * 根据产线查询当日线内4大疵点率信息
     *
     * @return
     */
    @PostMapping("/queryLineFlawTestRate")
    Map<String, Integer> queryDayFlawTestRate(@RequestBody OverhaulFlawQueryDto queryDto);
}
