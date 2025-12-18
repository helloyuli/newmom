package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import com.cnatii.mom.hanger.biz.OverhaulFlawBiz;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.mapper.OverhaulFlawMapper;
import com.cnatii.mom.hanger.service.OverhaulFlawService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


/**
 * @Description: 质检
 * @Author: sxm
 * @Date: 2024/4/8 10:05
 */
@RestController
@Slf4j
@RequestMapping("/remote/overhaulFlaw")
public class OverhaulFlawRemote {

    @Resource
    OverhaulFlawService service;

    @Resource
    private OverhaulFlawBiz overhaulFlawBiz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlawViewDto }>
     */
    @PostMapping("/queryList")
    public List<OverhaulFlawViewDto> queryList(@RequestBody OverhaulFlawQueryDto queryDto){
        List<OverhaulFlaw> overhaulFlaws = overhaulFlawBiz.queryList(queryDto);
        return OverhaulFlawMapper.INSTANCE.entityList2ViewDtoList(overhaulFlaws);
    }

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping("/queryAllFlawAnalysisByToday")
    Object queryAllFlawAnalysisByToday() {
        return service.queryAllFlawAnalysisByToday();
    }

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisByTodayV2"})
    Object queryAllFlawAnalysisByTodayV2(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryAllFlawAnalysisByTodayV2(queryDto);
    }

    /**
     * @Description: 移动端品质排名
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryFlawRank"})
    Object queryFlawRank(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryFlawRank(queryDto);
    }

    /**
     * @Description: 移动端工厂近七天品质率分析V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryNearlySevenDaysFlawAnalysisV2"})
    Object queryNearlySevenDaysFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryNearlySevenDaysFlawAnalysisV2(queryDto);
    }


    /**
     * @Description: 移动端合格率报表总览
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisV2"})
    Object queryAllFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryAllFlawAnalysisV2(queryDto);
    }


    /**
     * @Description: 移动端某日合格率最差的五个组的报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryWorstFlawAnalysisV2"})
    Object queryWorstFlawAnalysisV2(@RequestParam("day") LocalDate day) {
        return service.queryWorstFlawAnalysisV2(day);
    }

    @GetMapping("/queryFlawAnalysisByToday")
    Object queryFlawAnalysisByToday() {
        return service.queryOverhaulFlawByToDay();
    }

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping("/queryFlawAnalysisByClassRoom")
    Object queryFlawAnalysisByClassRoom(@RequestParam("classRoomCode") Integer classRoomCode, @RequestParam("day") LocalDate day) {
        return service.queryFlawAnalysisByClassRoom(classRoomCode, day);
    }


    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/queryFlawAnalysisByClassRoomV2")
    Object queryFlawAnalysisByClassRoomV2(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryFlawAnalysisByClassRoomV2(queryDto);
    }


    /**
     * 当天所有组的合格率
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowByDayViewDto }>
     */
    @PostMapping("/queryFlowAnalysisByDay")
    List<OverhaulFlowByDayViewDto> queryFlowAnalysisByDay(@RequestBody OverhaulFlawAssistQueryDto queryDto){
        return service.queryFlowAnalysisByDay(queryDto);
    }

    /**
     * @Description: 移动端今日某课室下某组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping("/queryFlawAnalysisByLine")
    Object queryFlawAnalysisByLine(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryFlawAnalysisByLine(queryDto);
    }


    /**
     * 按日查询工序返修次数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowProcessViewDto }>
     */
    @PostMapping("/queryFlawAnalysisProcessByDay")
    List<OverhaulFlowProcessViewDto> queryFlawAnalysisProcessByDay(@RequestBody OverhaulFlawAssistQueryDto queryDto) {
        return service.queryFlawAnalysisProcessByDay(queryDto);
    }

    /**
     * 根据产线查询当日线内4大疵点率信息
     *
     * @return
     */
    @PostMapping("/queryLineFlawTestRate")
    Map<String, Integer> queryDayFlawTestRate(@RequestBody OverhaulFlawQueryDto queryDto){
        return service.queryDayFlawTestRate(queryDto.getLineId(), queryDto.getStartCreateTime(), queryDto.getEndCreateTime());
    }



}
