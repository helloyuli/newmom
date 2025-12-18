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
 * 退货任务明细(退货单)
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReturnTaskDetailsReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 退货任务明细id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 退货明细单号
     */
    private String returnDetailNumber;


    /**
     * 退货数量
     */
    private BigDecimal returnQuantity;


    /**
     * 退货是否完成(0:未完成,1:已完成)
     */
    private Integer returnDetailStatus;


    /**
     * 库存明细主键
     */
    private String stockDetailsReceiptId;


    /**
     * 发货明细id(物料二维码)
     */
    private String shippingOrderDetailsId;


    /**
     * 备注
     */
    private String remark;

    /**
     * 退货任务id
     */
    private String returnTaskReceiptId;


}
