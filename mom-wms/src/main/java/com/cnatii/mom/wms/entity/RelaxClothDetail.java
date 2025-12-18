package com.cnatii.mom.wms.entity;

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
 * WMS松布管理明细
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RelaxClothDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 松布管理明细id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 松布管理id
     */
    private String relaxClothId;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 码长
     */
    private BigDecimal codeLength;

    /**
     * 松布开始时间
     */
    private LocalDateTime relaxClothStartTime;

    /**
     * 松布结束时间
     */
    private LocalDateTime relaxClothEndTime;

    /**
     * 松布静置完成日期
     */
    private LocalDateTime relaxClothQuietTime;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;
}
