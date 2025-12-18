package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
public class EmailRecordQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 采购订单邮件记录表主键
     */
    private String id;

    /**
     * 采购订单邮件记录表主键列表
     */
    private List<String> idList;
    /**
     * 收件人姓名
     */
    private String recipientName;
    /**
     * 精准匹配
     */
    private String eqRecipientName;

    /**
     * 收件人邮箱
     */
    private String email;
    /**
     * 精准匹配
     */
    private String eqEmail;

    /**
     * 抄送人姓名
     */
    private String ccRecipientName;
    /**
     * 精准匹配
     */
    private String eqCcRecipientName;

    /**
     * 抄送人邮箱
     */
    private String ccEmail;
    /**
     * 精准匹配
     */
    private String eqCcEmail;

    /**
     * 名称邮箱拼接
     */
    private String nameEmail;
    /**
     * 精准匹配
     */
    private String eqNameEmail;

    /**
     * 供应商名称
     */
    private String customer;
    /**
     * 精准匹配
     */
    private String eqCustomer;

    /**
     * 发送人
     */
    private String sender;
    /**
     * 精准匹配
     */
    private String eqSender;

    /**
     * 发送时间
     */
    private LocalDateTime sendingTime;

    /**
     * 采购订单编号
     */
    private String purchaseOrderNumber;
    /**
     * 精准匹配
     */
    private String eqPurchaseOrderNumber;
    /**
     * 采购订单编号集合
     */
    private List<String> purchaseOrderNumberList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
    /**
     * 发送时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> sendingTimeList;

    /**
     * 发送时间起
     */
    private LocalDateTime startSendingTime;

    /**
     * 发送时间止
     */
    private LocalDateTime endSendingTime;

}
