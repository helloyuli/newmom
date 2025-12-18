package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.core.validate.Split;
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
 * 工作指令单裁剪顺序信息表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工作指令单裁剪顺序信息表VO")
public class InstructFormCropSortPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工作指令单裁剪顺序信息表")
    private String id;

    @Schema(description = "裁剪任务序号")
    private Integer sort;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "工作指令单设置主键")
//    @NotBlank(message = "工作指令单设置主键不能为空")
    private String instructFormCropInfoId;

    @Schema(description = "顺序序号")
    @NotNull(message = "顺序序号不能为空")
    private Integer serialNumber;

    @Schema(description = "序号")
    //@NotBlank(message = "序号不能为空")
    private Integer sequenceNumber;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

    @Schema(description = "尺码")
//    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "马克配比")
    @NotBlank(message = "马克配比不能为空")
    private String markerProp;

    @Schema(description = "数量")
    @Split(message = "只能输入非0正整数")
    private Integer quality;

    @Schema(description = "1 启用， 0禁用")
    //@NotNull(message = "数量不能为空")
    private Integer status;

    @Schema(description = "层数")
    @NotNull(message = "层数不能为空")
    private Integer storey;

}
