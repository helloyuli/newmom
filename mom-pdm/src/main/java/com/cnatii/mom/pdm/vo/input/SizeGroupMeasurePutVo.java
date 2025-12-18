package com.cnatii.mom.pdm.vo.input;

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
 * 款式尺寸库-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式尺寸库-关联尺码VO")
public class SizeGroupMeasurePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式尺码Id")
    @NotBlank(message = "款式尺码Id不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式尺寸库主键")
    private String sizeGroupId;

    @Schema(description = "尺码类型-字典表详情-name")
    private String sizeDetailName;

    @Schema(description = "尺码类型-字典表详情-code")
    private String sizeDetailCode;

    @Schema(description = "基础数据-尺码id")
    private String dataSizeId;

    @Schema(description = "基础数据-尺码name")
    private String dataSizeName;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
