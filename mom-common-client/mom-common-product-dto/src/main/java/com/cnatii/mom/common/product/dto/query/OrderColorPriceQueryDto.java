package com.cnatii.mom.common.product.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 销售订单颜色金额表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderColorPriceQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 销售订单颜色金额表主键
     */
    private String id;

    /**
     * 销售订单颜色金额表主键列表
     */
    private List<String> idList;

    /**
     * 订单主键
     */
    private String orderId;
    /**
     * 订单主键
     */
    private String eqOrderId;
    private List<String> orderIdList;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 款式主键列表
     */
    private List<String> styleIdList;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 金额
     */
    private BigDecimal price;

    /**
     * 采购单号
     */
    private String poNumber;

    /**
     * 采购单号列表
     */
    private List<String> poNumberList;

    /**
     * 行项目列表
     */
    private List<String> lineItemList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * escmIdList
     * */
    private List<String> escmIdList;
}
