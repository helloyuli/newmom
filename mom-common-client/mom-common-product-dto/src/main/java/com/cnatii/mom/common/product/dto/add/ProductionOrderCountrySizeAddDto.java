package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单关联国家尺码DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderCountrySizeAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 生产订单国家主键
     */
    private String productionOrderCountryId;

    /**
     * 销售订单ID
     */
    private String orderId;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 数量
     */
    private Long number;


    /**
     * 需求合同交期
     */
    private LocalDate deliveryTime;

    /**
     * 需求批次
     */
    private String orderBatch;

    /**
     * SAP尺码行号
     */
    private String vbelp;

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
     * 删除标识
     */
    private Boolean delFlag;

}