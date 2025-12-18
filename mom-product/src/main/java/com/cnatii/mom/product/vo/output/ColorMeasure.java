package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * @ClassName Column
 * @Description
 * @Author fyname
 * @Date 2023-09-25 15:09
 * @Version 1.0
 */

@Data
@Builder
@Accessors(chain = true)
@Schema(description = "颜色尺码集合")
public class ColorMeasure {

    private String code;

    private String name;
}
