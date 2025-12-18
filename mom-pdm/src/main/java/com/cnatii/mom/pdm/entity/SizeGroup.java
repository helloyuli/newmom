package com.cnatii.mom.pdm.entity;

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
 * 款式尺寸库
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SizeGroup extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类名称
     */
    private String styleClassifyName;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 性别代码
     */
    private String sexCode;


    /**
     * 性别名称
     */
    private String sexName;


    /**
     * 上下装名称
     */
    private String udClothingName;


    /**
     * 上下装代码
     */
    private String udClothingCode;


    /**
     * 针梭织名称
     */
    private String knitWovenName;


    /**
     * 针梭织代码
     */
    private String knitWovenCode;


    /**
     * 版本名称
     */
    private String versonName;


    /**
     * 尺码列表
     */
    private String measureList;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
