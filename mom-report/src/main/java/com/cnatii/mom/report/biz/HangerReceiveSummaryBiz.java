package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
public interface HangerReceiveSummaryBiz extends IService<HangerReceiveSummary> {

    PageInfo<HangerReceiveSummaryViewDto> queryPage(HangerReceiveSummaryQueryDto queryDto);


    List<HangerReceiveSummaryViewDto> queryList(HangerReceiveSummaryQueryDto queryDto);
}
