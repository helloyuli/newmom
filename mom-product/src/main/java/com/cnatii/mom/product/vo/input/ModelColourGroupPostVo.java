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
 * 款式基础信息-关联色域VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式基础信息-关联色域VO")
public class ModelColourGroupPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

//    @Schema(description = "色域信息排序")
//    private Integer sort;


    @Schema(description = "色域-字典表详情-code")
    private String colourDictionaryDetailCode;

    /**
     * 货号别名
     */
    @Schema(description = "货号别名")
    private String articleNoAlias;

//    @Schema(description = "色域-字典表详情-name")
//    private String colourDictionaryDetailName;

    @Schema(description = "备注")
    private String remark;
}
