package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.modify.RankProcessModifyDto;

/**
 * <p>
 * 人机排位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankProcessService {


    /**
     * 修改人机排位工序线内线外类型
     *
     * @param rankProcessModifyDto 排序过程修改dto
     * @return {@link Boolean}
     */
    Boolean changeLineType(RankProcessModifyDto rankProcessModifyDto);

}
