package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableLogic;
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
 * 核定效率维护表
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AssessedEfficiency extends TenantEntity implements Serializable {

    @Serial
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
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类名称
     */
    private String styleClassifyName;


    /**
     * 季度代码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 核定效率
     * */
    private BigDecimal rate;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
