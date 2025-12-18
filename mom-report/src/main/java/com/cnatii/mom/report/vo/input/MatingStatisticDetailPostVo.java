package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工记录表VO")
public class MatingStatisticDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "工段id")
    @NotBlank(message = "工段id不能为空")
    private String workshopId;

    @Schema(description = "工段code")
    @NotBlank(message = "工段code不能为空")
    private String workshopCode;

    @Schema(description = "工段name")
    @NotBlank(message = "工段name不能为空")
    private String workshopName;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Integer number;

    @Schema(description = "包次id")
    @NotBlank(message = "包次id不能为空")
    private String printId;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "报工日期")
    @NotBlank(message = "报工日期不能为空")
    private String reportDate;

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
