package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.product.vo.output.ModelProcessLibGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流删除连线请求对象
 *
 * @author WangY
 * @date 2023/11/23
 */
@Data
public class ModelProcessLibDeleteLinePostVo {

    @Schema(title = "连线关联的节点列表")
    private List<ModelProcessLibGetVo> lineConnectPointList;

    @Schema(title = "款式工序流模型")
    private List<ModelProcessLibShowGetVo> allLineList;
}
