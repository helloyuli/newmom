package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName PartCodeVo
 * @Description 款式，主身面料
 * @Author fyname
 * @Date 2023-10-11 9:42
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式，主身面料VO")
public class PartCodeVo {

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "主身面料编码")
    private String mainFabricId;
}
