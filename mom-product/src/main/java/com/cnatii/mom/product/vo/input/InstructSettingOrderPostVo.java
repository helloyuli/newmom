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
 * 工作指令单裁款式国家订单VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工作指令单裁款式国家订单VO")
public class InstructSettingOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "工作指令单款式设置主键")
    @NotBlank(message = "工作指令单款式设置主键不能为空")
    private String instructSettingSortId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderNum;

    @Schema(description = "加裁数量")
    @NotNull(message = "加裁数量不能为空")
    private Integer cutNum;

    @Schema(description = "合计数量")
    @NotNull(message = "合计数量不能为空")
    private Integer sumNum;

    @Schema(description = "裁剪数量")
    @NotNull(message = "裁剪数量不能为空")
    private Integer cropNum;

    @Schema(description = "差异数量")
    @NotNull(message = "差异数量不能为空")
    private Integer diffNum;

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
