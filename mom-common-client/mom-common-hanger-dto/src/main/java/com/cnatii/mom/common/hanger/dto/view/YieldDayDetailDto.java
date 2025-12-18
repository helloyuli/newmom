package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 日产量表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldDayDetailDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 工号
     */
    private String workNo;


    /**
     * 员工姓名
     */
    private String userName;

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
     * 颜色
     */
    private String color;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 当日产量汇总日期年月日
     */
    private LocalDate dayDate;



    /**
     * 产线ID
     */
    private String productionLineId;

    /**
     * 产线编号
     */
    private String productionLineCode;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 结算小组
     */
    private String productionDeptId;
    /**
     * 结算小组
     */
    private String productionDeptCode;
    /**
     * 结算小组
     */
    private String productionDeptName;
}
