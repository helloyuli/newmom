package com.cnatii.mom.hanger.vo.output;

import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流回显对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ProcessFlowShowGetVo {

    @Schema(title = "头部对象-部件")
    private ProcessFlowComponentGetVo componentVo;

    @Schema(title = "工序节点列表")
    private List<ProcessFlowGetVo> processLibList;
}
