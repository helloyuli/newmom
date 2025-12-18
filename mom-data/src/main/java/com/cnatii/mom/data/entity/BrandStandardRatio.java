package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 品牌订单标准比例表
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BrandStandardRatio extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 标准比例表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品牌代码
     */
    private String brandCode;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 工段代码
     */
    private String workshopCode;


    /**
     * 品牌大类
     */
    private String brandCategories;


    /**
     * 订单数大于等于
     */
    private BigDecimal minOrderNum;


    /**
     * 订单数小于
     */
    private BigDecimal maxOrderNum;


    /**
     * 标准比例值
     */
    private BigDecimal standardRatio;


    /**
     * 订单类别
     */
    private String orderCategory;


    /**
     * 备注
     */
    private String remark;


}
