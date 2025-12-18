package com.cnatii.mom.hanger.vo.input;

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
 * 鸟勾存储站位库存VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增鸟勾存储站位库存VO")
public class BirdStoragePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "站位编号")
    @NotBlank(message = "站位编号不能为空")
    private String stationCode;

    @Schema(description = "站位名称")
    @NotBlank(message = "站位名称不能为空")
    private String stationName;

    @Schema(description = "站位id")
    @NotBlank(message = "站位id不能为空")
    private String stationId;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "产线id")
    @NotBlank(message = "产线id不能为空")
    private String lineId;

    @Schema(description = "产线编号")
    @NotBlank(message = "产线编号不能为空")
    private String lineCode;

    @Schema(description = "衣架数量")
    @NotNull(message = "衣架数量不能为空")
    private Integer bridStorageSum;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String style;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "国家编号")
    private String countryCode;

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

}
