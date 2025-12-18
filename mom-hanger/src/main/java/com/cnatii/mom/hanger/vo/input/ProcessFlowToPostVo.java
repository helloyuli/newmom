package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流连线请求对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ProcessFlowToPostVo {


    @Schema(title = "连线起点")
    private ProcessFlowGetVo beginPointVo;

    @Schema(title = "连线终点")
    private ProcessFlowGetVo endPointVo;

    @Schema(title = "修改的节点")
    private ProcessFlowGetVo changePointVo;

    @Schema(title = "款式工序流模型")
    private List<ProcessFlowShowGetVo> allLineList;

    @Schema(title = "款式工序流日志")
    private ProcessFlowLogGetVo flowLogGetVo;
}
