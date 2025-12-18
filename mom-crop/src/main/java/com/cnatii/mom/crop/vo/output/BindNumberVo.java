package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName BindNumber
 * @Description
 * @Author fyname
 * @Date 2024-01-11 17:07
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布绑定总件数")
public class BindNumberVo {

    @Schema(description = "可绑定总件数")
    private Integer bindNumber;

    @Schema(description = "已绑定总件数")
    private Integer usedBindNumber;
}
