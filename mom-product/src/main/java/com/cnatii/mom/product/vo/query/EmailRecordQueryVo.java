package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 采购订单邮件记录表VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "采购订单邮件记录表VO")
public class EmailRecordQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "采购订单邮件记录表主键")
    private String id;

    @Schema(description = "采购订单邮件记录表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "收件人姓名")
    private String recipientName;

    @Schema(description = "收件人邮箱")
    private String email;

    @Schema(description = "抄送人姓名")
    private String ccRecipientName;

    @Schema(description = "抄送人邮箱")
    private String ccEmail;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "发送人")
    private String sender;

    @Schema(description = "发送时间")
    private LocalDateTime sendingTime;

    @Schema(description = "名称邮箱拼接")
    private String nameEmail;

    @Schema(description = "发送时间集合")
    private List<String> sendingTimeList;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "发送时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startSendingTime;

    @Schema(description = "发送时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endSendingTime;



}
