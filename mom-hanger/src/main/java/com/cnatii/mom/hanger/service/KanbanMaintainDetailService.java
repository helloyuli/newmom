package com.cnatii.mom.hanger.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
public interface KanbanMaintainDetailService {
    /**
     * 查询看板数据维护明细集合
     *
     * @param dto
     * @return
     */
    List<KanbanMaintainDetailViewDto> queryList(KanbanMaintainDetailQueryDto dto);

    /**
     * 保存看板数据维护明细
     *
     * @param addDtoList
     * @return
     */
    Boolean save(List<KanbanMaintainDetailAddDto> addDtoList);

    /**
     * @describe 七日内生产任务执行情况
     * @author csy
     * @date 2024/1/2 13:40
     **/
    JSONArray taskPerformance(String lineId);

    /**
     * @describe 数据概要
     * @author csy
     * @date 2024/1/2 13:40
     **/
    JSONObject dataSummary(String lineId);

    /**
     * 当日员工产量统计
     *
     * @param lineId
     * @return
     */
    JSONArray employeeOutputStatistics(String lineId);

    /**
     * @describe 在产款式信息
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    JSONArray inProductionModelInfo(String lineId);

    /**
     * @describe 人机排位图
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    JSONObject hangerRank(String lineId);

    /**
     * @describe 不良指标分布
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    JSONArray badIndicator(String lineId);

    /**
     * @describe 近7天良品率趋势
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    JSONArray standardTendency(String lineId);

    /**
     * @describe 车间近七天生产情况
     * @param worktype 车间类型
     * @author lfh
     * @date 2024/4/25 14:13
     **/
    JSONArray sevenDayProduction(Integer worktype);

    /**
     * @describe 车间月度汇总
     * @param worktype  车间类型
     * @return
     */
    JSONArray workMonthSummary(Integer worktype);

    /**
     * @describe 订单进度
     * @param worktype
     * @return
     */
    JSONArray orderProgress(Integer worktype);

    /**
     * 当日班组生产情况
     * @param worktype
     * @return
     */
    JSONArray teamWorkProduction(Integer worktype);

    /**
     * 异常信息
     * @param worktype
     * @return
     */
    JSONArray abnormalInformation(Integer worktype);

    /**
     * 工序产量平衡图
     *
     * @param lineId
     * @return
     */
    Object yieldProcessLibBalance(String lineId, String modelCode);

    /**
     * 获取维护的对应款式
     *
     * @param queryKanbanMaintainDto 获取维护的对应款式
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     * @author lifuhao
     * @date 2024/10/28 09:33:39
     */
    List<KanbanMaintainDetailViewDto> queryModelList(KanbanMaintainDetailQueryDto queryKanbanMaintainDto);


    /**
     * 月度达成情况
     *
     * @param lineId 产线id
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2025/03/20 11:20:06
     */
    JSONObject monthlyAchievement(String lineId);

    /**
     * 当月度达成情况
     *
     * @param lineId 产线id
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2025/03/20 11:19:45
     */
    JSONObject thisMonthlyAchievement(String lineId);
}
