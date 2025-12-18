package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
public interface YieldApproveSummaryBiz extends IService<YieldApproveSummary> {


    /**
     * 根据吊挂产量上报汇总表ID查询吊挂产量上报汇总表信息
     *
     * @param id 吊挂产量上报汇总表ID
     * @return 根据吊挂产量上报汇总表ID查询吊挂产量上报汇总表信息
     */
    YieldApproveSummary queryById(String id);

    /**
     * 查询吊挂产量上报汇总表列表（不分页）
     *
     * @param queryYieldApproveSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    List<YieldApproveSummary> queryList(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto);

    /**
     * 分页查询吊挂产量上报汇总表列表
     *
     * @param queryYieldApproveSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    PageInfo<YieldApproveSummaryViewDto> queryYieldApproveSummaryPage(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto);

}
