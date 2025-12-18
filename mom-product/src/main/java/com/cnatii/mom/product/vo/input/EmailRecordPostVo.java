package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.product.vo.output.PurchaseOrderDetailFileVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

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
@Schema(description = "新增采购订单邮件记录表VO")
public class EmailRecordPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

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

    @Schema(description = "收件人邮箱集合")
    private List<String> osemailList;

    @Schema(description = "抄送人邮箱集合")
    private List<String> ccemailList;

    @Schema(description = "主题")
    private String theme;

    @Schema(description = "上传文件集合")
    private List<String> uploadFiles;

    @Schema(description = "正文")
    private String text;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "采购订单id集合")
    private List<String> purchaseOrderIdList;
}
