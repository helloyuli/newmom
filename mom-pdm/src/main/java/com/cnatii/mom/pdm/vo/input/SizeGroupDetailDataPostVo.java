package com.cnatii.mom.pdm.vo.input;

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
 * 款式尺寸库尺寸详情数据表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式尺寸库尺寸详情数据表VO")
public class SizeGroupDetailDataPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式尺寸库主键")
    @NotBlank(message = "款式尺寸库主键不能为空")
    private String sizeGroupId;

    @Schema(description = "款式尺寸库详情主键")
    @NotBlank(message = "款式尺寸库详情主键不能为空")
    private String sizeGroupDetailId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measure;

    @Schema(description = "尺寸数据")
    @NotNull(message = "尺寸数据不能为空")
    private BigDecimal measureData;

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

}
