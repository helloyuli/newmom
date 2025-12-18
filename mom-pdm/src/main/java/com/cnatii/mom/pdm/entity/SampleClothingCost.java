package com.cnatii.mom.pdm.entity;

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
 * 样衣核算成本
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingCost extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 品牌id
     */
    private String brandId;


    /**
     * 品牌name
     */
    private String brandName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 季度-name
     */
    private String quarterName;


    /**
     * 季度-code
     */
    private String quarterCode;


    /**
     * 阶段-name
     */
    private String stageName;


    /**
     * 阶段-code
     */
    private String stageCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String colourDetails;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 面辅料成本
     */
    private BigDecimal materialCost;


    /**
     * 印绣花
     */
    private BigDecimal printEmbroideryCost;


    /**
     * 生产成本
     */
    private BigDecimal produceCost;


    /**
     * 其他成本
     */
    private BigDecimal otherCost;


    /**
     * 总成本
     */
    private BigDecimal totalCost;


}
