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
 * 销售订单变更记录
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SalesOrderHis extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 销售订单主键
     */
    private String salesOrderId;


    /**
     * 变更类型
     */
    private Integer changeType;


    /**
     * 变更时间
     */
    private String changeDate;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 货号(款号+色组)
     */
    private String articeleNo;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 交货日期
     */
    private String deliveryDate;


    /**
     * 单价
     */
    private BigDecimal price;


    /**
     * 尺码明细
     */
    private String sizeDetail;


    /**
     * 总数量
     */
    private Integer sumQuantity;


}
