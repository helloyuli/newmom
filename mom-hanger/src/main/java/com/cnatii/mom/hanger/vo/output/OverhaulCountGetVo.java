package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂检修统计VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂检修统计VO")
public class OverhaulCountGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂检修合格数")
    private Integer overhaulQualifiedNum;

    @Schema(description = "吊挂检修疵点数")
    private Integer overhaulFlawNum;

    @Schema(description = "吊挂检修合格率")
    private String overhaulQualifiedRate;

    @Schema(description = "目标数量")
    private Integer objectiveNum;

    @Schema(description = "已完成数量")
    private Integer finishNum;

    @Schema(description = "站位状态名称")
    private String stationStatusName;

    @Schema(description = "衣架总量")
    private Integer currentVolume;

    @Schema(description = "在途数量")
    private Integer onTransitVolume;

    @Schema(description = "在轨数量")
    private Integer onTrackVolume;
}
