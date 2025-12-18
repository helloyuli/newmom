package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂衣架信息VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂衣架信息VO")
public class StationCarrierGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    private String id;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "衣架数量")
    private Integer carrierNum;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "品名")
    private String styleName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String sizeNo;

    @Schema(description = "组别id")
    private String lineId;

    @Schema(description = "组别名称")
    private String lineName;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "组别名称")
    private String singleFlowLineName;

    @Schema(description = "衣架信息集合")
    private List<CarrierGetVo> carrierList;

}
