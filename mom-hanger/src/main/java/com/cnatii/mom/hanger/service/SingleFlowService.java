package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.hanger.entity.SingleFlow;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片上架单件流表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
public interface SingleFlowService {
    /**
     * 根据日期和产线统计挂片数量
     *
     * @param dayTime
     * @param lineId
     * @return
     */
    Integer sumSingleFlowByDateLine(LocalDateTime dayTime, String lineId);

    /**
     * 根据条件查询裁片上架单件流表 信息
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表 信息
     */
    SingleFlow queryByModel(HangerSingleFlowQueryDto querySingleFlowDto);
}
