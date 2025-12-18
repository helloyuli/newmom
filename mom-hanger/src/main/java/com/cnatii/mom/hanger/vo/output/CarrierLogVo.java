package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂衣架流水表信息VO
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂衣架流水表信息VO")
public class CarrierLogVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线表主键")
    private String id;

    @Schema(description = "hanger_carrier主键")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "当前产线名称")
    private String currentLine;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "当前站位")
    private String currentStation;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "上一站名称")
    private String prevStation;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "下一站名称")
    private String nextStation;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
