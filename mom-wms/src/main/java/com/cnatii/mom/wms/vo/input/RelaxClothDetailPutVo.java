package com.cnatii.mom.wms.vo.input;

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
@Schema(description = "更新WMS松布管理明细VO")
public class RelaxClothDetailPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "松布管理明细id")
    @NotBlank(message = "松布管理明细id不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "松布管理id")
    private String relaxClothId;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "码长")
    private BigDecimal codeLength;

    @Schema(description = "松布开始时间")
    private LocalDateTime relaxClothStartTime;

    @Schema(description = "松布结束时间")
    private LocalDateTime relaxClothEndTime;

    @Schema(description = "松布静置完成日期")
    private LocalDateTime relaxClothQuietTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
