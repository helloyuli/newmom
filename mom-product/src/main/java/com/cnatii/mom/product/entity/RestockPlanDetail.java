package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 补裁计划明细表
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RestockPlanDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 补裁计划明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 裁剪计划主键
     */
    private String cropPlanId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 班组主键
     */
    private String deptId;

    /**
     * 班组名称
     */
    private String deptName;

    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 顺序号
     */
    private Integer sortNumber;


    /**
     * 编号
     */
    private String code;

    /**
     * 补裁数量
     */
    private Integer restockNum;

    /**
     * 是否新增辅料(0否|是)
     */
    private Boolean isAddAccessory;

    /**
     * 责任人名称
     */
    private String responsiblePersonName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 删除标志
     */
    @TableLogic
    private Boolean delFlag;


}
