package com.cnatii.mom.common.product.dto.modify;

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
 * 采购订单邮件记录表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class EmailRecordModifyDto implements Serializable {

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
     * 采购订单邮件记录表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 收件人姓名
     */
    private String recipientName;

    /**
     * 收件人邮箱
     */
    private String email;

    /**
     * 抄送人姓名
     */
    private String ccRecipientName;

    /**
     * 抄送人邮箱
     */
    private String ccEmail;

    /**
     * 供应商名称
     */
    private String customer;

    /**
     * 发送人
     */
    private String sender;

    /**
     * 发送时间
     */
    private LocalDateTime sendingTime;

    /**
     * 名称邮箱拼接
     */
    private String nameEmail;

    /**
     * 采购订单编号
     */
    private String purchaseOrderNumber;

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
