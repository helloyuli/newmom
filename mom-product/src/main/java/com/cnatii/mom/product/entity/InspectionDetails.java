package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 巡检管理明细表
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InspectionDetails extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 巡检管理明细表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 巡检管理主表id
     */
    private String productInspectionId;


    /**
     * 部位名称
     */
    private String partName;


    /**
     * 客供尺寸
     */
    private String customerSuppliedSize;


    /**
     * 首件尺寸
     */
    private String firstPieceSize;


    /**
     * 首件公差
     */
    private String firstPieceTolerance;


    /**
     * 品质描述
     */
    private String qualityDescription;


    /**
     * 备注
     */
    private String remark;


}
