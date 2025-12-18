package com.cnatii.mom.hanger.service;


import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowOneLevelGetVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordQueryGetVo;
import com.github.pagehelper.PageInfo;


import java.util.List;

/**
 * <p>
 * 线外单件流报工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
public interface ReportRecordFlowService {

    PageInfo<ReportRecordFlowOneLevelGetVo> reportPage(ReportRecordFlowQueryDto reportRecordFlowQueryDto);
    /**
     * 根据工序名称查询当天报工明细
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordQueryGetVo }>
     */
    List<ReportRecordQueryGetVo> queryTodayOutLineReportRecord(ReportRecordFlowQueryDto queryDto);

    /**
     * 删除当日报工
     *
     * @param id 查询dto
     * @return {@link boolean }
     */
    boolean deleteByArticleNo(String id);

}
