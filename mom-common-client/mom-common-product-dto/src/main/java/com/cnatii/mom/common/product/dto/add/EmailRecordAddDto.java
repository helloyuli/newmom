package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
public class EmailRecordAddDto implements Serializable {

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
     * 收件人邮箱集合
     */
    private List<String> osemailList;

    /**
     * 抄送人邮箱集合
     */
    private List<String> ccemailList;

    /**
     * 名称邮箱拼接
     */
    private String nameEmail;

    /**
     * 主题
     */
    private String theme;

    /**
     * 上传文件集合
     */
    private List<String> uploadFiles;

    /**
     * 正文
     */
    private String text;

    /**
     * 采购订单编号
     */
    private String purchaseOrderNumber;

    /**
     * 采购订单id集合
     */
    private List<String> purchaseOrderIdList;

}
