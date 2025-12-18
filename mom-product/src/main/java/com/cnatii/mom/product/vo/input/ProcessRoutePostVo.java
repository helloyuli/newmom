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
 * 工艺路线表VO
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工艺路线表VO")
public class ProcessRoutePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "工厂")
    @NotBlank(message = "工厂code不能为空")
    private String factoryCode;

    @Schema(description = "工序")
    private String processes;

    @Schema(description = "控制码")
    @NotBlank(message = "控制码不能为空")
    private String controlCode;

    @Schema(description = "工作中心")
    @NotBlank(message = "工作中心不能为空")
    private String workCenter;

    @Schema(description = "标准文本码")
    @NotBlank(message = "标准文本码不能为空")
    private String standardText;

    @Schema(description = "工序描述")
    @NotBlank(message = "工序描述不能为空")
    private String processDes;

    @Schema(description = "外发净价")
    private BigDecimal priceOut;

    @Schema(description = "基本数量")
    private BigDecimal basicNumber;

    @Schema(description = "标准工时")
    private BigDecimal standTime;

    @Schema(description = "单位(分钟)")
    private String unitMin;

    @Schema(description = "评估工时")
    private BigDecimal evaluateTime;

    @Schema(description = "评估工时单位/分钟")
    private String evaluateTimeUnit;

    @Schema(description = "计件工价")
    private BigDecimal pieceRate;

    @Schema(description = "单位(块)")
    private String unitPiece;

    @Schema(description = "制造费用")
    private BigDecimal manufactureCost;

    @Schema(description = "制造费用单位/块")
    private String costUnit;

    @Schema(description = "外发物料组")
    private String materialsOut;

    @Schema(description = "外发成本要素")
    private String costElementsOut;

    @Schema(description = "供应商简称")
    private String simpleName;

    @Schema(description = "外发供应商")
    private String suppliersOut;

    @Schema(description = "sap同步状态(0=未同步,1=已同步)")
    private Boolean sapSyncStatus;

    @Schema(description = "sap同步返回消息")
    private String sapSyncReturnMessage;

}
