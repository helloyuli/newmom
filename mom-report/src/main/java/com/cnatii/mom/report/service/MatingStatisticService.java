package com.cnatii.mom.report.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.report.vo.output.MatingStatisticDetailTitleVo;
import com.cnatii.mom.report.vo.output.MatingStatisticGetVo;
import com.cnatii.mom.report.vo.query.MatingStatisticDetailQueryVo;
import com.cnatii.mom.report.vo.query.MatingStatisticQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
public interface MatingStatisticService {
    /**
     * *
     *
     * @return
     */
    List<MatingStatisticGetVo> query(MatingStatisticQueryVo queryProductModelWorkshopCourseVo);

    /**
     * *
     *
     * @return
     */
    List<Object> queryDetail(String modelId);
    /**
     * *
     * 详情标题
     * @param queryVo
     * @return
     */
    MatingStatisticDetailTitleVo queryDetailTitle(MatingStatisticDetailQueryVo queryVo);
    /**
     * *
     * 工序
     * @param queryVo
     * @return
     */
    List<Object> queryDetailTableData(MatingStatisticDetailQueryVo queryVo);

    /**
     * *
     * 工序列表
     * @param queryVo
     * @return
     */
    DynamicTableTitleVo queryDetailByProcessTitle(MatingStatisticDetailQueryVo queryVo);


    /**
     * 返回表格标题:
     * <p>
     * 按照加工方案查询详情
     *
     * @param queryVo
     * @return
     */
    DynamicTableTitleVo queryWorkSchemeTitleById(MatingStatisticDetailQueryVo queryVo);

    /**
     * 配套统计报表-新接口
     * @param queryVo
     * @return
     */
    RestResult<ObjectNode> statistics(MatingStatisticQueryVo queryVo);

    /**
     * 配套统计报表表头
     * @return
     */
    RestResult<ObjectNode> statisticsTitle();

    /**
     * 导出配套统计
     * @param queryVo
     * @param response
     */
    void exportStatistics(MatingStatisticQueryVo queryVo, HttpServletResponse response);
}
