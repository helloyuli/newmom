package com.cnatii.mom.pdm.vo.output;

import com.fasterxml.jackson.databind.node.ObjectNode;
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
 * 领料缝制表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "缝制领料任务详情VO")
public class SewingPickTaskGetVo implements Serializable {

    @Schema(name = "款条码码表VO")
    private ModelBarcodeGetVo modelBarcode;

    @Schema(name = "款条码码表VO")
    private List<ModelSamplingTaskAllocationGetVo> taskAllocationList;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;
    @Schema(description = "打样任务id")
    private String samplingTaskId;


    @Schema(description = "历史领取数量")
    private Integer historyPickNum;
}
