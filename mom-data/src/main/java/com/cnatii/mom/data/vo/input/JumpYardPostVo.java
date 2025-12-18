package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置主表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增跳码配置主表VO")
public class JumpYardPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "品牌-name")
    @NotBlank(message = "品牌-name不能为空")
    private String brandName;

    @Schema(description = "性别-字典表详情-name")
    @NotBlank(message = "性别-字典表详情-name不能为空")
    private String sexDictionaryDetailName;

    @Schema(description = "性别-字典表详情-code")
    @NotBlank(message = "性别-字典表详情-code不能为空")
    private String sexDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    @NotBlank(message = "上下装-字典表详情-name不能为空")
    private String udClothingDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code")
    @NotBlank(message = "上下装-字典表详情-code不能为空")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "基础尺码类型-字典表id")
    @NotBlank(message = "基础尺码类型-字典表id不能为空")
    private String baseSizeTypeDictionaryCode;

    @Schema(description = "基础尺码类型-字典name")
    @NotBlank(message = "基础尺码类型-字典name不能为空")
    private String baseSizeTypeDictionaryName;

    @Schema(description = "基础尺码ID")
    @NotBlank(message = "基础尺码ID不能为空")
    private String baseSizeId;

    @Schema(description = "基础尺码label")
    @NotBlank(message = "基础尺码label不能为空")
    private String baseSizeLabel;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    private String memo;


}
