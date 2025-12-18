package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName ColorMeasureList
 * @Description
 * @Author fyname
 * @Date 2023-10-10 10:49
 * @Version 1.0
 */
@Data
@Builder
@Accessors(chain = true)
@Schema(description = "颜色尺码集合")
public class ColorMeasureList {

    private List<ColorMeasure> colorList;

    private List<ColorMeasure> measureList;

    private List<ColorMeasure> suitList;
}
