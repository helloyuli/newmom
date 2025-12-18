package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.report.dto.query.YieldApproveProcessSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.vo.output.YieldApproveGetUndoneVo;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryReportVo;
import com.cnatii.mom.report.vo.output.YieldApproveUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@Mapper
public interface YieldApproveDao extends BaseMapper<YieldApprove> {
    /**
     * 查询吊挂产量上报表汇总报表
     *
     */
    List<YieldApproveSummaryReportVo> querySummaryReport(@Param("queryParam") YieldApproveSummaryReportQueryVo queryParam);

    /**
     * 获取未报工的数据
     *
     */

    List<YieldApproveGetUndoneVo> getUndoneList(@Param("tenantId") String tenantId,@Param("lineId") String lineId);

    /**
     * 获取线外未报工的数据
     *
     */

    List<YieldApproveOutLineUndoneDto> getOutLineUndoneList(@Param("tenantId") String tenantId,@Param("lineId") String lineId);

    /**
     * 获取线外已上报但又有未提交的顺序号
     *
     */

    List<YieldApproveOutLineUndoneDto> getOffLineSubmitPrintNextId(@Param("tenantId") String tenantId);


    /**
     * 获取待审核的数据
     *
     */
    List<YieldApproveGetUndoneVo> getAuditList(@Param("tenantId") String tenantId);

    /**
     * 获取未审核的工序数据
     *
     */

    List<YieldApproveUndoneVo> getUndoneListGroupByProcessCode(@Param("tenantId") String tenantId, @Param("lineId") String lineId, @Param("articleNo") String articleNo);

    /**
     * 跟据状态获取工序汇总数量
     *
     */
    List<YieldApproveUndoneVo> getProcessCodeGroup(@Param("queryParam") YieldApproveProcessSummaryQueryDto queryDto);

}
