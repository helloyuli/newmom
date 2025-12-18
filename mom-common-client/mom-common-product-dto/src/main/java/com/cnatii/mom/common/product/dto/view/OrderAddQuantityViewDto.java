package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单加数表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderAddQuantityViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 销售订单加数表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单号
     */
    private String productionOrderNumber;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 型号代码
     */
    private String modelCode;

    /**
     * 开发款号
     * */
    private String developmentStyleNo;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 数量
     */
    private Long number;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;


    /**
     * 国家
     * */
    private String countryName;

    /**
     * 合同交期
     * */
    private LocalDate deliveryDate;

}
