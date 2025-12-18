package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
public interface MatingStatisticDetailService {
    /**
     * 收集配套统计明细
     *
     * @param addMatingStatisticDetailDtoList
     * @return
     */
    Boolean addOrUpdate(List<MatingStatisticDetailAddDto> addMatingStatisticDetailDtoList);
}
