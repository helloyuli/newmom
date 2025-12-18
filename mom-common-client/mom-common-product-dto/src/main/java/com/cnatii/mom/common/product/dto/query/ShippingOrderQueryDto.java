package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 发货单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ShippingOrderQueryDto extends CommonQueryDto implements Serializable {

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
     * 发货单主表主键
     */
    private String id;

    /**
     * 发货单主表主键列表
     */
    private List<String> idList;

    /**
     * 发货单编号
     */
    private String shippingOrderNumber;
    /**
     * 精准匹配
     */
    private String eqShippingOrderNumber;

    /**
     * 数量
     */
    private BigDecimal materialQuantity;

    /**
     * 订单状态(0:待发货 1:已发货 2:发货中)
     */
    private Integer shippingOrderStatus;

    /**
     * 供应商名称
     */
    private String customer;
    /**
     * 精准匹配
     */
    private String eqCustomer;

    /**
     * 供应商主键
     */
    private String customerId;
    /**
     * 精准匹配
     */
    private String eqCustomerId;

    /**
     * 供应商主键集合
     */
    private List<String> customerIdList;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 创建时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;


}
