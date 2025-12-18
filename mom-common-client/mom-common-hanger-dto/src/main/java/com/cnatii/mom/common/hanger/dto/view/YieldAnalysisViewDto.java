package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 人机排位站位表-历史表DTO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldAnalysisViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课室名称
     */
    private String classRoomName;

    /**
     * 课室编码
     */
    private Integer classRoomCode;
    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 用于展示的时间(日期/月份)
     */
    private String dateFormatter;

    /**
     * 用于超链接查询的时间(日期/月份)
     */
    private LocalDate date;

    /**
     * 目标数
     */
    private Integer dailyTargetQuantity;

    /**
     * 当前目标数
     */
    private Integer dailyTargetQuantityByNow;

    /**
     * 投入
     */
    private Integer inputQuantity;

    /**
     * 日产量(产出)
     */
    private Integer yieldQuantity;

    /**
     * 效率
     */
    private BigDecimal efficiency;

    /**
     * 达成率
     */
    private BigDecimal finishRate;

    private Integer peopleCount;

    /**
     * 工作时间
     * */
    private String workHours;

    /**
     * 工作时间维护标志
     * */
    private Integer workHoursMaintenanceFlag;
}
