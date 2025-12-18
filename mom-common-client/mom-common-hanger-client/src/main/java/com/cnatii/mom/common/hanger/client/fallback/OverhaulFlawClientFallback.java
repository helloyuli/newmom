package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.OverhaulFlawClient;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 检修疵点记录表
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Component
public class OverhaulFlawClientFallback implements OverhaulFlawClient {

    @Override
    public Object queryFlawAnalysisByToday() {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Object queryFlawAnalysisByClassRoom(Integer classRoomCode, LocalDate day) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Object queryFlawAnalysisByClassRoomV2(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 当天所有组的合格率
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowByDayViewDto }>
     */
    @Override
    public List<OverhaulFlowByDayViewDto> queryFlowAnalysisByDay(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Object queryFlawAnalysisByLine(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Object queryAllFlawAnalysisByToday() {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Object queryAllFlawAnalysisByTodayV2(OverhaulFlawAssistQueryDto queryVo) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Object queryFlawRank(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException();
    }


    @Override
    public Object queryNearlySevenDaysFlawAnalysisV2(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Object queryAllFlawAnalysisV2(OverhaulFlawAssistQueryDto queryVo) {
        throw new RuntimeException();
    }

    @Override
    public Object queryWorstFlawAnalysisV2(LocalDate day) {
        throw new RuntimeException();
    }

    /**
     * 按日查询工序返修次数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowProcessViewDto }>
     */
    @Override
    public List<OverhaulFlowProcessViewDto> queryFlawAnalysisProcessByDay(OverhaulFlawAssistQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlawViewDto }>
     */
    @Override
    public List<OverhaulFlawViewDto> queryList(OverhaulFlawQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Map<String, Integer> queryDayFlawTestRate(OverhaulFlawQueryDto queryDto) {
        return new HashMap<>();
    }
}
