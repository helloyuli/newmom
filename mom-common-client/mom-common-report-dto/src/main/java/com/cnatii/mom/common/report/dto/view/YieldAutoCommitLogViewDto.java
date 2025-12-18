package com.cnatii.mom.common.report.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldAutoCommitLogViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号(仅线外类型有当前字段)
     */
    private Integer printNextId;

    /**
     * 报工日期(年月日)
     */
    private LocalDate presentDate;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 状态(默认0:未处理|已处理:99)
     */
    private Integer approveStatus;

    /**
     * 状态(默认0:未处理|已处理:99)StatusEnum
     */
    private Integer logStatus;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;

    /**
     * 备注
     */
    private String remark;

}
