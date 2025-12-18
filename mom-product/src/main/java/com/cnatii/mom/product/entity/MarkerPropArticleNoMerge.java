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
 * 唛架配比货号合并裁剪主表
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MarkerPropArticleNoMerge extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比主表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String styleId;


    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 车间类型(1-户外车间  2-大货车间)
     */
    private Integer workshopType;

}
