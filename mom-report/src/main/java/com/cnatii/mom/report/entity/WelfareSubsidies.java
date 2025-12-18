package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 固定薪及非福利性补贴
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WelfareSubsidies extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 固定薪及非福利性补贴
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 月份
     */
    private String month;


    /**
     * 项目
     */
    private String project;


    /**
     * 金额
     */
    private BigDecimal amountOfMoney;


    /**
     * 备注
     */
    private String remark;


}
