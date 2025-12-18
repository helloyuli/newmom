package com.cnatii.mom.crop.vo.input;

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
 * 拉布记录详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增拉布记录详情VO")
public class InstructSpreaderDetailPostSpreaderVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "裁次")
    @NotNull(message = "裁次不能为空")
    private Integer cropTimes;

    @Schema(description = "颜色")
    @NotNull(message = "颜色不能为空")
    private String color;

    @Schema(description = "面料编码")
    @NotNull(message = "面料编码不能为空")
    private String materialCode;

    @Schema(description = "面料名称")
    @NotNull(message = "面料名称不能为空")
    private String materialName;

}
