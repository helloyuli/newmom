package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流删除连线对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ModelProcessSortDeleteLinePostVo {


    @Schema(title = "连线关联的节点列表")
    private List<ProcessFlowGetVo> lineConnectPointList;

    @Schema(title = "款式工序流模型")
    private List<ProcessFlowShowGetVo> allLineList;

    @Schema(title = "款式工序流日志")
    private ProcessFlowLogGetVo flowLogGetVo;
}
