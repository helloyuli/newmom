package com.cnatii.mom.crop.entity;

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
 * 配套交接尺码配套明细
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatingDeliverMeasuresDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 交接表主键
     */
    private String matingDeliverId;


    /**
     * 交接单号
     */
    private String matingDeliverCode;


    /**
     * 交接尺码主键
     */
    private String matingDeliverMeasuresId;


    /**
     * 顺序号
     */
    private Integer nextId;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 尺码排序
     */
    private String measuresSort;


    /**
     * 款式裁片主键
     */
    private String modelPartId;


    /**
     * 裁片布种
     */
    private String modelPartCode;


    /**
     * 裁片名称
     */
    private String modelPartName;


    /**
     * 裁片车id
     */
    private String carId;


    /**
     * 裁片车
     */
    private String carCode;


}
