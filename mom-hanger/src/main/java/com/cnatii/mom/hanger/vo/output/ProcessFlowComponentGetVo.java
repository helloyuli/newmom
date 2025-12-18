package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 款式工序流部件展现对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ProcessFlowComponentGetVo {


    @Schema(title = "部件主键")
    private String componentId;

    @Schema(title = "部件代码")
    private String componentCode;

    @Schema(title = "部件名称")
    private String componentName;
}
