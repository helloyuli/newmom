package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * @author sxm
 * @describe 人机工序流连线请求对象
 * @date 2024/1/9 14:24
 **/
@Data
public class RankProcessFlowToPostVo {

    @Schema(title = "款式工序流模型")
    private List<ProcessFlowShowGetVo> allLineList;

    @Schema(title = "款式工序流日志")
    private ProcessFlowLogGetVo flowLogGetVo;

    @Schema(title = "人机排位主键")
    //@NotBlank(message = "人机排位主键不能为空")
    private String rankId;
}
