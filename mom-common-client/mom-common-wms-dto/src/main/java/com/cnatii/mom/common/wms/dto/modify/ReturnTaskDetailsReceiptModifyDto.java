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
 * 退货任务明细(退货单)DTO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReturnTaskDetailsReceiptModifyDto implements Serializable {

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
     * 退货任务明细id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 退货明细单号
     */
    private String returnDetailNumber;

    /**
     * 退货数量
     */
    private BigDecimal returnQuantity;

    /**
     * 退货是否完成(0:未完成,1:已完成)
     */
    private Integer returnDetailStatus;

    /**
     * 库存明细主键
     */
    private String stockDetailsReceiptId;

    /**
     * 发货明细id(物料二维码)
     */
    private String shippingOrderDetailsId;

    /**
     * 备注
     */
    private String remark;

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
     * 退货任务id
     */
    private String returnTaskReceiptId;

}
