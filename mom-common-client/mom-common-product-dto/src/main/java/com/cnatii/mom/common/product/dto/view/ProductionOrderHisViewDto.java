package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单变更记录DTO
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
public class ProductionOrderHisViewDto implements Serializable {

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
     * 生产订单主键
     */
    private String productionOrdderId;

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
     * 最后订单批次
     */
    private String lastOrderBatch;

    /**
     * 最后订单批次名称
     */
    private String lastOrderBatchName;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 交货日期
     */
    private String deliveryDate;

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


}
