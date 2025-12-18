package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式详情充绒明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式详情充绒明细表VO")
public class ModelPlushFillingDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式详情充绒主键")
    private String plushFillingId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "尺码数据")
    private String measureData;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "尺码总面积")
    private BigDecimal sizeTotalArea;

    @Schema(description = "尺码充绒量")
    private BigDecimal sizeFillingAmount;

    @Schema(description = "尺码充绒用量")
    private BigDecimal sizeFillingAmountUsage;

}
