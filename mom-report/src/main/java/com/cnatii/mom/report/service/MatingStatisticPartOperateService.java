package com.cnatii.mom.report.service;


import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.cnatii.mom.report.entity.MatingStatisticPartOperate;

import java.util.List;

/**
 * <p>
 * 报工记录配套裁片参与表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
public interface MatingStatisticPartOperateService {

    /**
     * 查询数据
     * @param queryMatingStatisticPartOperateDto
     * @return
     */
    List<MatingStatisticPartOperateViewDto> queryPartOperateStatusList(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto);

    /**
     * 批量操作数据
     * @param addDto
     * @return
     */
    Boolean savePartOperate(MatingStatisticPartOperateAddDto addDto);
}
