package com.cnatii.mom.product.vo.input;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;


/**
 * <p>
 * 款式BOM-关联明细VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式BOM-关联明细VO")
public class ModelBomItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "款式色域主键")
    @NotBlank(message = "款式色域主键不能为空")
    private String modelColourGroupId;

//    @Schema(description = "色组号")
//    private String colourDictionaryDetailCode;
//
//    @Schema(description = "色组名称")
//    private String colourDictionaryDetailName;

//    @Schema(description = "色组值")
//    private String colourDictionaryDetailValue;

    @Schema(description = "颜色信息(bom手动填写)")
    @NotBlank(message = "颜色信息(bom手动填写)不能为空")
    private String itemColour;

}
