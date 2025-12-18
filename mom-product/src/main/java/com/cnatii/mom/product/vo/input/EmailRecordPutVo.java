package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
@Schema(description = "更新采购订单邮件记录表VO")
public class EmailRecordPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "采购订单邮件记录表主键")
    @NotBlank(message = "采购订单邮件记录表主键不能为空")
    private String id;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

}
