package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "更新款式BOM-关联明细VO")
public class ModelBomItemPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式bom主键")
    private String modelBomId;

    @Schema(description = "款式色域主键")
    private String modelColourGroupId;

//    @Schema(description = "色组号")
//    private String colourDictionaryDetailCode;
//
//    @Schema(description = "色组名称")
//    private String colourDictionaryDetailName;

//    @Schema(description = "色组值")
//    private String colourDictionaryDetailValue;

    @Schema(description = "颜色信息(bom手动填写)")
    private String itemColour;


}
