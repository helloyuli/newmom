package com.cnatii.mom.common.product.dto.add;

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
public class ProductionOrderDetailAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 备料数
     */
    private Integer prepareMaterialCount;

    /**
     * 删除标识
     */
    private Boolean delFlag;
}
