package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelProcessLibComponentViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 模型流程库显示获取vo
 *
 * @author WangY
 * @date 2023/11/20
 */
@Data
public class ModelProcessLibShowGetVo {


    /**
     * 头部对象-部件
     */
    @Schema(title = "头部对象-部件")
    private ModelProcessLibComponentGetVo componentVo;


    /**
     * 工序节点列表
     */
    @Schema(title = "工序节点列表")
    private List<ModelProcessLibGetVo> processLibList;

}
