package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 采购订单邮件记录表
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class EmailRecord extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 采购订单邮件记录表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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

}
