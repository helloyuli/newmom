package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 唛架配比主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增唛架配比主表VO")
public class MarkerPropPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
//    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
//    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部位")
//    @NotBlank(message = "部位不能为空")
    private String partCode;

    @Schema(description = "批次主键")
//    @NotBlank(message = "批次主键不能为空")
    private String batchId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;


    @Schema(description = "部位")
    private String component;

    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;

    @Schema(description = "裁剪下发明细状态(1-待唛架 2-待下发 4-已下发)")
    private Integer cropDetailStatus;


    @Schema(description = "裁剪损耗")
    private BigDecimal cropLoss;


    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "材料商-name")
    private String customerName;

    @Schema(description = "颜色信息")
    private String itemColour;


    @Schema(description = "新增布种按照批量新增")
    private List<MarkerPropPostVo> markerPropList;
}
