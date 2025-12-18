package com.cnatii.mom.product.vo.input;


import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * <p>
 * 款式基础信息-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式基础信息-关联尺码VO")
public class ModelSizePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "基础数据-尺码id")
    @NotBlank(message = "基础数据-尺码id不能为空")
    private String dataSizeId;

}
