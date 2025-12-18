package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * WMS松布管理明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RelaxClothDetailModifyDto implements Serializable {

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
     * 松布管理明细id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 松布管理id
     */
    private String relaxClothId;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 码长
     */
    private BigDecimal codeLength;

    /**
     * 松布开始时间
     */
    private LocalDateTime relaxClothStartTime;

    /**
     * 松布结束时间
     */
    private LocalDateTime relaxClothEndTime;

    /**
     * 松布静置完成日期
     */
    private LocalDateTime relaxClothQuietTime;

    /**
     * 备注
     */
    private String remarks;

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

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
