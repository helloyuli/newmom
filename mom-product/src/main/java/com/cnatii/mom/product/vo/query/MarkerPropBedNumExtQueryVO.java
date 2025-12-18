package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName MarkerPropBedNumExtVO
 * @Description
 * @Author fyname
 * @Date 2023-09-25 13:00
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@Schema(description = "唛架床次表扩展列表VO")
public class MarkerPropBedNumExtQueryVO {

    @Schema(description = "唛架配比床次尺码数量表主键")
    private String id;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "床次")
    private Integer bedCode;


    @Schema(description = "尺码的马克配比")
    private Integer sizeMaker;

    @Schema(description = "层数")
    private Integer storey;


    @Schema(description = "总件数")
    private Integer number;

}
