package com.cnatii.mom.hanger.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawCombPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
public interface OverhaulFlawService {
    /**
     * 批量保存检修对应的工序疵点内容
     *
     * @param combPostVos
     * @param l           检修表info
     * @param carrier     衣架信息
     * @return
     */
    List<OverhaulFlawAddDto> batchAddByOverhaul(List<OverhaulFlawCombPostVo> combPostVos, Overhaul l,
                                                Carrier carrier, Station station, String rankId);

    /**
     * 根据id集合查询对应的质检项数据
     *
     * @param queryOverhaulFlawDto
     * @return
     */
    List<OverhaulFlaw> queryList(OverhaulFlawQueryDto queryOverhaulFlawDto);

    /**
     * 根据ID更新检修项状态
     *
     * @param overhaulFlaw
     * @return
     */
    Boolean updateById(OverhaulFlaw overhaulFlaw);

    /**
     * 根据产线查询当日线内4大疵点率信息
     *
     * @return
     */
    Map<String, Integer> queryDayFlawTestRate(String lineId, LocalDateTime startDateTime, LocalDateTime endDateTime);


    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryAllFlawAnalysisByToday();

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryAllFlawAnalysisByTodayV2(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端品质排名
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryFlawRank(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端今日生产一课-生产三课平均合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    JSONArray queryOverhaulFlawByToDay();

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    JSONArray queryFlawAnalysisByClassRoom(Integer classRoomCode, LocalDate day);


    /**
     * 当天所有组的合格率
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowByDayViewDto }>
     */
    List<OverhaulFlowByDayViewDto> queryFlowAnalysisByDay(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    JSONArray queryFlawAnalysisByClassRoomV2(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 获取产线合格率
     * @Author: lfh
     * @Date: 2024/04/26 19:50
     */
    Map<String, Integer> queryFlawAnalysisMapByLineIdList(List<String> lineIdList, LocalDate day);


    /**
     * @Description: 移动端今日某课室下某组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    JSONObject queryFlawAnalysisByLine(OverhaulFlawAssistQueryDto queryDto);


    /**
     * 按日查询工序返修次数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowProcessViewDto }>
     */
    List<OverhaulFlowProcessViewDto> queryFlawAnalysisProcessByDay(OverhaulFlawAssistQueryDto queryDto);


    /**
     * 检修疵点记录表分页查询
     *
     * @param queryOverhaulFlawDto
     * @return
     */
    PageInfo<OverhaulFlawViewDto> queryOverhaulFlawPage(OverhaulFlawQueryDto queryOverhaulFlawDto);


    /**
     * 导出检修疵点记录表
     *
     * @param queryVo2Dto
     * @param response
     */
    void export(OverhaulFlawQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 根据款式查询当日线内4大疵点率信息
     *
     * @return
     */
    Map<String, Integer> queryModelCodeDayFlawTestRate(List<String> modelcode, LocalDateTime startDateTime, LocalDateTime endDateTime);

    /**
     * 根据衣架ID查询单件流已做和未做的质检工序信息
     *
     * @param carrierId 衣架ID
     * @return 衣架号对应单件流工序信息
     */
    List<OverhaulFlaw> queryOverhaulFlawsByCarrierId(String carrierId);

    /**
     * 移动端近7日各组合格率报表V2
     *
     * @param queryDto
     * @return
     */
    Object queryNearlySevenDaysFlawAnalysisV2(OverhaulFlawAssistQueryDto queryDto);

    /**
     * 移动端工厂品质率分析报表V2
     *
     * @param queryDto
     * @return
     */
    Object queryAllFlawAnalysisV2(OverhaulFlawAssistQueryDto queryDto);

    /**
     * @Description: 移动端某日合格率最差的五个组的报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    Object queryWorstFlawAnalysisV2(LocalDate day);
}
