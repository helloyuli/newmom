package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * <p>
 * 款式-加工方案
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelWorkScheme extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类name
     */
    private String styleClassifyName;

    /**
     * 订单数量(件)
     */
    private Integer orderNum;

    /**
     * 上线时间
     */
    private LocalDate releaseTime;

    /**
     * 裁剪注意事项
     */
    private String corpNote;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态(1-完善中,2-已完善待审核 3-已审核)
     */
    private Integer status;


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
