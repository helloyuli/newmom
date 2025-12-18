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
 * 裁剪指令单主表
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructCrop extends TenantEntity implements Serializable {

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
     * 款式code
     */
    private String modelCode;


    /**
     * 裁剪指令单号
     */
    private String instructCropCode;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;


    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;


    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private Integer instructCropType;


    /**
     * 国家主键
     * */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 订单批次中文
     */
    private String orderBatchName;


    /**
     * 指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)
     */
    private Integer cropStatus;


    /**
     * 生产单主键
     */
    private String productionOrderId;
    /**
     * 生产单编码
     */
    private String productionNumber;


    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
