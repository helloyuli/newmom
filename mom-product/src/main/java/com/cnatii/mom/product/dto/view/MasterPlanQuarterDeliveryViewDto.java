package com.cnatii.mom.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-季度计划DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterDeliveryViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 交期
     */
    private LocalDate deliveryTime;

    /**
     * 总数量
     */
    private Integer totalNum;

    /**
     * 生产周期
     */
    private Integer productionCycle;

    /**
     * 计划下线日期
     */
    private LocalDate planOfflineDate;
}
