package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流同步对象
 *
 * @author WangY
 * @date 2023/11/26
 */
@Data
public class ProcessFlowSyncVo {

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序列表")
    private List<ProcessFlowPostVo> processList;
}
