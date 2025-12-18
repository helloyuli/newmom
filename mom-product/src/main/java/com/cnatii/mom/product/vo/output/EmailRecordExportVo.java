package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 采购订单邮件记录表VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class EmailRecordExportVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @ExcelProperty(value = "收件人姓名")
    private String recipientName;

    @ExcelProperty(value = "收件人邮箱")
    private String email;

    @ExcelProperty(value = "抄送人姓名")
    private String ccRecipientName;

    @ExcelProperty(value = "抄送人邮箱")
    private String ccEmail;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "发送人")
    private String sender;

    @ExcelProperty(value = "发送时间")
    private LocalDateTime sendingTime;

    @Schema(description = "名称邮箱拼接")
    private String nameEmail;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

}
