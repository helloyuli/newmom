package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName PickingDetailViewVo
 * @Description
 * @Author fyname
 * @Date 2023-10-13 20:23
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "领料单详情VO")
public class PickingDetailViewVo {

    @Schema(description = "领料单详情底部")
    private List<FabricPickingDetailGetVo> fabricPickingDetailGetVoList;

    @Schema(description = "领料单详情头部")
    private CropPlanTimesGetVo cropPlanTimesGetVo;
}
