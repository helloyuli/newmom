package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单变更记录DTO
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SalesOrderHisViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 销售订单主键
     */
    private String salesOrderId;

    /**
     * 变更类型
     */
    private Integer changeType;

    /**
     * 更改类型名称
     */
    private String changeTypeName;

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

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Integer delFlag;

}
