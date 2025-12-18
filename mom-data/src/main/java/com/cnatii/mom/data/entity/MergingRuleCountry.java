package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 合并规则(品牌国家)表
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MergingRuleCountry extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 品牌国家关联合并主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 合并规则品牌表主键
     */
    private String mergingRuleBrandId;

    /**
     * 国家id
     */
    private String countryId;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 排序
     */
    private Integer sort;

}
