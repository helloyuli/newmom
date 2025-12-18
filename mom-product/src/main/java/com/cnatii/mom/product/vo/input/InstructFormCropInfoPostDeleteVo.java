package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName InstructFormCropInfoPostDeleteVo
 * @Description
 * @Author fyname
 * @Date 2023-10-25 13:06
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "删除裁剪计划裁次表VO")
public class InstructFormCropInfoPostDeleteVo {

    @Schema(description = "设置主键")
    @NotBlank(message = "设置主键不能为空")
    private String id;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedCode;


    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

}
