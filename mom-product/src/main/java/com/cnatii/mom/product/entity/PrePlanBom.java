package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 产前计划-bom
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanBom extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * bom主键
     */
    private String bomId;


    /**
     * 使用部位
     */
    private String usedPart;


    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;


    /**
     * 单耗
     */
    private BigDecimal singleConsump;


    /**
     * 单位
     */
    private String unit;


    /**
     * 数量
     */
    private Integer quantity;


    /**
     * 实际领料
     */
    private BigDecimal actureMaterialConsump;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 成衣色
     */
    private String readyToWearColor;

    /**
     * 类别
     */
    private String category;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 幅宽
     */
    private String width;

    /**
     * 克重
     */
    private String weight;

    /**
     * 布料颜色
     */
    private String colourDetails;

    /**
     * 规格
     */
    private String specs;


}
