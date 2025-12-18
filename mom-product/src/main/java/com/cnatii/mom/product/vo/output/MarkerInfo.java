package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * @ClassName marker
 * @Description
 * @Author fyname
 * @Date 2023-11-03 9:52
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架信息")
public class MarkerInfo {

    private Integer bedCode;
    private Integer marker;
    private BigDecimal markerLength;
    private Integer storey;
    private String articleNo;
    private String color;

    private List<MeasuresInfo> measuresInfoList;
}
