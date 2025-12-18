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

/**
 * <p>
 * 款式-加工方案-裁片流向状态表VO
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
@Schema(description = "新增款式-加工方案-裁片流向状态表VO")
public class ModelWorkshopCoursePostVo implements Serializable {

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

    @Schema(description = "布种名称(布种)")
    @NotBlank(message = "布种名称(布种)不能为空")
    private String partCode;

    @Schema(description = "裁剪名称(裁片明细)")
    @NotBlank(message = "裁剪名称(裁片明细)不能为空")
    private String partName;

    @Schema(description = "包装备注")
    @NotBlank(message = "包装备注不能为空")
    private String packageMemo;

    @Schema(description = "状态(1-是, 0-否)")
    @NotNull(message = "状态(1-是, 0-否)不能为空")
    private Boolean status;

    @Schema(description = "基础数据工段主键")
    @NotBlank(message = "基础数据工段主键不能为空")
    private String dataWorkshopId;

    @Schema(description = "基础数据工段名称")
    @NotBlank(message = "基础数据工段名称不能为空")
    private String dataWorkshopName;

    @Schema(description = "基础数据工段-简称(缩写)")
    @NotBlank(message = "基础数据工段-简称(缩写)不能为空")
    private String dataWorkshopAbbreviation;

    @Schema(description = "展示打菲状态")
    @NotNull(message = "展示打菲状态不能为空")
    private Boolean showStatus;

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
