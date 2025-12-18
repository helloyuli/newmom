package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 产前会议记录-生产信息DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreMeetingProductionDataModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前会议主键
     */
    private String prePlanMeetingId;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 计划生产组别
     */
    private String plannedProductionDept;

    /**
     * 计划生产周期
     */
    private String plannedProductionCycle;

    /**
     * 计划外发工序
     */
    private String plannedOutsourcingProcess;

    /**
     * 计划外发工厂
     */
    private String plannedOutsourcingFactory;

    /**
     * 合同交期
     */
    private LocalDate contractDeliveryDate;

    /**
     * 计划开裁日期
     */
    private LocalDate plannedCuttingDate;

    /**
     * 大货头批/TOP版
     */
    private String bulkFirstBatchTopVersion;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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

}
