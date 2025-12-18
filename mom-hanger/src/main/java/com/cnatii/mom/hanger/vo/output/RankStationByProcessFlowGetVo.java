package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author sxm
 * @describe 人机排位按工序流查看
 * @date 2024/1/29 16:11
 **/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位站位表VO")
public class RankStationByProcessFlowGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private String id;

    @Schema(description = "站位编码")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "工序对应的工序流的顺序号(站位下多工序取最小值)")
    private Integer sortNum;

    @Schema(description = "工序名称，逗号分割")
    private String processName;

    @Schema(description = "站位列表")
    private List<RankStationByProcessFlowGetVo> substationList;

    @Schema(description = "站位状态(默认1:正常|2:满站|0:停用)(字典表数据)")
    private String stationStatus;

    @Schema(description = "站位状态")
    private String stationStatusName;

    @Schema(description = "逻辑满站数")
    private Integer maxVolume;

    @Schema(description = "在途衣架数")
    private Integer onTransitVolume;

    @Schema(description = "在轨衣架数")
    private Integer onTrackVolume;

    @Schema(description = "总衣架数")
    private Integer currentVolume;

    @Schema(description = "站位回显状态")
    private Boolean displayStatus;
}
