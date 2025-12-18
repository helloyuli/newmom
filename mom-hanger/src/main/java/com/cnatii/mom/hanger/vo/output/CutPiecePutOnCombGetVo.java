package com.cnatii.mom.hanger.vo.output;

import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 吊挂上裁信息组合VO
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂上裁信息组合VO")
public class CutPiecePutOnCombGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "当日目标数量")
    private Integer todayTargetNum;

    @Schema(description = "当日已完成数量")
    private Integer todayFinishedNum;

    @Schema(description = "当前包剩余未上架数量")
    private Integer leaveNum;

    @Schema(description = "当前包已上架数量")
    private Integer alreadyNum;

    @Schema(description = "当前包总数量")
    private Integer totalNum;

    @Schema(description = "下一站是否满站(true:未满站|false:已满站)")
    private Boolean fullStationStatus;

    @Schema(description = "下一站是否满站名称")
    private String fullStationStatusName;

    @Schema(description = "当前包单件流集合")
    private List<SingleFlowGetVo> singleFlowViewDtoList;
}
