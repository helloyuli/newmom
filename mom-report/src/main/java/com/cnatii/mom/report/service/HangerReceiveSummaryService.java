package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 领裁汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-04-10
 */
public interface HangerReceiveSummaryService {
    /**
     * 同步
     *
     * @param id
     * @return
     */
    HangerReceiveSummary syncReceiveSummary(String id);

    /**
     * 填充数据
     *
     * @param data
     * @return
     */
    void fillData(HangerReceiveSummary data);

    /**
     * 修改领裁数
     *
     * @param lineId
     * @param articleNo
     */
    void updateReceiveCount(String lineId, String lineCode, String lineName, String articleNo);

    /**
     * 修改
     *
     * @param vo
     * @return
     */
    Boolean modify(HangerReceiveSummaryViewDto vo);

    /**
     * 分页查询列表
     *
     * @param queryDto
     * @return
     */
    PageInfo<HangerReceiveSummaryViewDto> queryHangerReceiveSummaryPage(HangerReceiveSummaryQueryDto queryDto);
}
