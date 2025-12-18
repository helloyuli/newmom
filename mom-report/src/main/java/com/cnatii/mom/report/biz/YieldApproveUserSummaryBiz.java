package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveUserSummaryViewDto;
import com.cnatii.mom.report.entity.YieldApproveUserSummary;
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
public interface YieldApproveUserSummaryBiz extends IService<YieldApproveUserSummary> {


    /**
     * 查询吊挂产量上报汇总表列表（不分页）
     *
     * @param queryYieldApproveUserSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    List<YieldApproveUserSummary> queryList(YieldApproveUserSummaryQueryDto queryYieldApproveUserSummaryDto);


    /**
     * 分页查询吊挂产量上报汇总表列表
     *
     * @param queryYieldApproveUserSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    PageInfo<YieldApproveUserSummaryViewDto> queryYieldApproveUserSummaryPage(YieldApproveUserSummaryQueryDto queryYieldApproveUserSummaryDto);

}
