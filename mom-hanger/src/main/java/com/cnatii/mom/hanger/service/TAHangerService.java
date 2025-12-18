package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.vo.output.TAHangerDetailAggregateVo;
import com.cnatii.mom.hanger.vo.output.TAHangerLineOutputSummaryVo;
import com.cnatii.mom.hanger.vo.query.TAHangerDetailAggregateQueryVo;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public interface TAHangerService {
    /**
     * 查询同安产量线别聚合数据
     */
    List<TAHangerLineOutputSummaryVo> queryLineAggregateData(String startTime, String endTime) throws IOException;
    /**
     * 同安吊挂产量数据批量汇总
     */
    Integer batchSummarizeWorkDetail(int preLastId) throws IOException;

    /**
     * 查询同安产量明细聚合数据
     *
     * @return 产量明细聚合结果列表
     * @throws IOException IO异常
     */
    List<TAHangerDetailAggregateVo> queryDetailAggregateData(TAHangerDetailAggregateQueryVo param) throws IOException;

    /**
     * 导出同安产量明细聚合数据
     */
    void exportDetailAggregateData( TAHangerDetailAggregateQueryVo param, HttpServletResponse response)throws IOException;
}
