package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;

/**
 * <p>
 * 人机排位站位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankStationProcessService {


    /**
     * 修改站位工序状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyProcessStatus(RankStationProcessModifyDto modifyDto);

    /**
     * 检查是否为最后一道工序
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean checkFinalProcess(RankStationProcessQueryDto queryDto);


    /**
     * 检查是否为最后一道工序停用
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean checkFinalStopProcess(RankStationProcessQueryDto queryDto);

    /**
     * 站位工序删除接口
     *
     * @param removeDto 删除dto
     * @return {@link Boolean}
     */
    Boolean removeProcess(RankStationProcessModifyDto removeDto);


    /**
     * 站位工序清空
     *
     * @param removeDto 删除dto
     * @return {@link Boolean}
     */
    Boolean clearProcess(RankStationProcessModifyDto removeDto);
}
