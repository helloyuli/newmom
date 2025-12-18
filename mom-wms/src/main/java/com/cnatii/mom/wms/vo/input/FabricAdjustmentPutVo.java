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
 * 面料调整单VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新面料调整单VO")
public class FabricAdjustmentPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料调整单id")
    @NotBlank(message = "面料调整单id不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "调整单号")
    private String adjustNumber;

    @Schema(description = "商品编号")
    private String productCode;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "原款号")
    private String oldModelCode;

    @Schema(description = "现款号")
    private String newModelCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
