package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置基础码表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增跳码配置基础码表VO")
public class ModelJumpYardSizePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "跳码配置主表ID")
    @NotBlank(message = "跳码配置主表ID不能为空")
    private String jumpYardId;

    @Schema(description = "度量方法")
    @NotBlank(message = "度量方法不能为空")
    private String measurementMethhod;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "部位代码说明")
    @NotBlank(message = "部位代码说明不能为空")
    private String partCodeMemo;

    @Schema(description = "上下装-字典表详情-code")
    @NotBlank(message = "上下装-字典表详情-code不能为空")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "排序号")
    @NotNull(message = "排序号不能为空")
    private Integer sortNum;

}
