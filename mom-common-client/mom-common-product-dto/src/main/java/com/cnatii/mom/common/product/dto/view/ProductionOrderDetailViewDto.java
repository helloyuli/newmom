package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单详情表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderDetailViewDto implements Serializable {

    @Serial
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
     * 生产订单号
     */
    private String productionNumber;

    /**
     * 生产订单主键
     */
    private String productionOrderId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 预订单数量
     */
    private Integer preOrderQuantity;

    /**
     * 初订单数量
     */
    private Integer firstOrderQuantity;

    /**
     * 最终订单数量
     */
    private Integer finalOrderQuantity;

    /**
     * 正式订单数量
     */
    private Integer confirmOrderQuantity;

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
     * 可生产数量
     */
    private Integer allowProductionQuantity;


    /**
     * 已生产数量
     */
    private Integer alreadyProductionQuantity;


    /**
     * 加数
     */
    private Integer addQuantity;

    /**
     * 备料数
     */
    private Integer prepareMaterialCount;
}
