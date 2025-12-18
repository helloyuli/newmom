package com.cnatii.mom.wms.vo.input;

import com.cnatii.mom.wms.vo.output.StockDetailsReceiptGetVo;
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
import java.util.List;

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
@Schema(description = "新增面料调整单VO")
public class FabricAdjustmentPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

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

    @Schema(description = "物料库存信息")
    private List<StockDetailsReceiptPostVo> stockDetailsReceiptGetVos;

    @Schema(description = "款式id")
    private String transferModelCode;

}
