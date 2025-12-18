package com.cnatii.mom.wms.vo.input;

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
 * WMS松布管理明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增WMS松布管理明细VO")
public class RelaxClothDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "松布管理id")
    @NotBlank(message = "松布管理id不能为空")
    private String relaxClothId;

    @Schema(description = "卷号")
    @NotBlank(message = "卷号不能为空")
    private String volumeNumber;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

    @Schema(description = "码长")
    @NotNull(message = "码长不能为空")
    private BigDecimal codeLength;

    @Schema(description = "松布开始时间")
    @NotNull(message = "松布开始时间不能为空")
    private LocalDateTime relaxClothStartTime;

    @Schema(description = "松布结束时间")
    @NotNull(message = "松布结束时间不能为空")
    private LocalDateTime relaxClothEndTime;

    @Schema(description = "松布静置完成日期")
    private LocalDateTime relaxClothQuietTime;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
