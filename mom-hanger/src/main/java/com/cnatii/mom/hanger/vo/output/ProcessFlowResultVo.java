package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author sxm
 * @describe
 * @date 2023/12/26 14:45
 */
@Data
@Builder
public class ProcessFlowResultVo {
    @Schema(title = "部件及工序信息")
    private List<ProcessFlowShowGetVo> processFlowShowGetVoList;
    @Schema(title = "日志对象信息")
    ProcessFlowLogGetVo flowLogGetVo;
}
