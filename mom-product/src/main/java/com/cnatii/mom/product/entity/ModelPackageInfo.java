package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 款式包装表
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelPackageInfo extends TenantEntity implements Serializable {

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
     * 款号
     */
    private String modelCode;


    /**
     * 包装方案
     */
    private String packageDesign;


    /**
     * 物料分类
     */
    private String packageType;


    /**
     * 辅料编号
     */
    private String packageNo;


    /**
     * 辅料名称
     */
    private String packageName;


    /**
     * 使用说明
     */
    private String packageMemo;


    /**
     * 单耗
     */
    private BigDecimal unitConsumption;


    /**
     * 供应商
     */
    private String customer;


    /**
     * 初步报价
     */
    private BigDecimal preliminaryPrice;


}
