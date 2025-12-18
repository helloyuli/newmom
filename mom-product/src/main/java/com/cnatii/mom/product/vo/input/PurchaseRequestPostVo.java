package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 采购申请VO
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
@Schema(description = "新增采购申请VO")
public class PurchaseRequestPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "采购申请单号")
    @NotBlank(message = "采购申请单号不能为空")
    private String requestNumber;

    @Schema(description = "待采购订单主键")
    @NotBlank(message = "待采购订单主键不能为空")
    private String procurementOrderId;

    @Schema(description = "采购订单编号")
    @NotBlank(message = "采购订单编号不能为空")
    private String purchaseNumber;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编号")
    @NotBlank(message = "款式编号不能为空")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    @NotBlank(message = "季度-字典表详情-name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "材料厂")
    @NotBlank(message = "材料厂不能为空")
    private String materialsFactory;

    @Schema(description = "申请人")
    @NotBlank(message = "申请人不能为空")
    private String applicantName;

    @Schema(description = "申请时间")
    @NotNull(message = "申请时间不能为空")
    private LocalDateTime applicationTime;

    @Schema(description = "状态(1:待审批 2:通过 3:已取消 4:驳回)")
    @NotBlank(message = "状态(1:待审批 2:通过 3:已取消 4:驳回)不能为空")
    private Integer requestStatus;

    @Schema(description = "驳回原因")
    private String rejectRemark;

    @Schema(description = "审批流按钮是否可用(0:显示取消按钮 1:显示通过，驳回按钮 2:不显示通过，驳回按钮)")
    private Integer btnsStatus;

    @Schema(description = "联查条件")
    private String selectParam;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "申请类型(0:普通 1:让步接收)")
    private Integer requestType;

    @Schema(description = "让步接收检验id")
    private String qualityId;

}
