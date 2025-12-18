package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 人机排位工序流批量提交对象
 *
 * @author WangY
 * @date 2024/04/10
 */
@Data
@Schema(description = "更新人机排位工序流VO")
public class RankProcessFlowBatchPutVo {

    @Schema(description = "人机排位主键")
    @NotBlank(message = "人机排位主键不能为空")
    private String rankId;

    @Schema(description = "工序流列表")
    @NotEmpty(message = "工序流列表不能为空")
    private List<RankProcessFlowPutVo> lineList;
}
