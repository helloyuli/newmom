package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 员工产线级别日产量汇总表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldDayLineSumViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工姓名
     */
    private String userName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 当日产量汇总日期年月日
     */
    private LocalDate dayDate;

}
