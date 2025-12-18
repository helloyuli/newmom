package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 款式工序流删除同步接口
 *
 * @author WangY
 * @date 2023/11/26
 */
@Data
public class ProcessFlowDeleteSyncVo {

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序主键")
    private String processId;
}
