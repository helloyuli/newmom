package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 款式-加工方案-工段时间VO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式-加工方案-工段时间VO")
public class ModelWorkshopTimePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "款式加工方案主键")
    @NotBlank(message = "款式加工方案主键不能为空")
    private String workSchemeId;

    @Schema(description = "选择时间")
    @NotNull(message = "选择时间不能为空")
    private LocalDate selectTime;

    @Schema(description = "基础数据工段主键")
    @NotBlank(message = "基础数据工段主键不能为空")
    private String dataWorkshopId;

    @Schema(description = "基础数据工段名称")
    @NotBlank(message = "基础数据工段名称不能为空")
    private String dataWorkshopName;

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
