package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class YieldAutoCommitLog extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 提交状态(默认0:未处理|已处理:99)YieldApproveStatus
     */
    private Integer approveStatus;
    /**
     * 状态(默认0:未处理|已处理:99)StatusEnum
     */
    private Integer logStatus;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;


    /**
     * 备注
     */
    private String remark;


}
