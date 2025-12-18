package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流连线请求对象
 *
 * @author WangY
 * @date 2023/11/21
 */
@Data
public class ModelProcessLibLineToPostVo {

    @Schema(title = "连线起点")
    private ModelProcessLibGetVo beginPointVo;

    @Schema(title = "连线终点")
    private ModelProcessLibGetVo endPointVo;

    @Schema(title = "款式工序流模型")
    private List<ModelProcessLibShowGetVo> allLineList;
}
