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
import java.util.List;

/**
 * <p>
 * 款式尺寸库VO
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
@Schema(description = "新增款式尺寸库VO")
public class SizeGroupPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "性别代码")
    @NotBlank(message = "性别代码不能为空")
    private String sexCode;

    @Schema(description = "性别名称")
    private String sexName;

    @Schema(description = "上下装名称")
    private String udClothingName;

    @Schema(description = "上下装代码")
    @NotBlank(message = "上下装代码不能为空")
    private String udClothingCode;

    @Schema(description = "针梭织名称")
    private String knitWovenName;

    @Schema(description = "针梭织代码")
    @NotBlank(message = "针梭织代码不能为空")
    private String knitWovenCode;

    @Schema(description = "版本名称")
    @NotBlank(message = "版本名称不能为空")
    private String versonName;

    @Schema(description = "尺码列表（使用尺码 , 拼接）")
//    @NotBlank(message = "尺码列表不能为空")
    private String measureList;

    @Schema(description = "尺码列表")
    private List<SizeGroupMeasurePostVo> sizeGroupMeasureList;


}
