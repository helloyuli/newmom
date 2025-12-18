package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 生产产能表
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProductionCapacity extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;


    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;


    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;


    /**
     * 订单总数
     */
    private Integer totalOrderNum;


    /**
     * 车缝工时
     */
    private BigDecimal sewingHours;


    /**
     * IE产能
     */
    private BigDecimal ieCapacity;

    /**
     * 生产产能
     */
    private BigDecimal productionCapacity;
}
