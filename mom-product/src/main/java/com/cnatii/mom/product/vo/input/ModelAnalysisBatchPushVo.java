package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 工价创建批量上传工价请求对象
 *
 * @author WangY
 * @date 2024/11/21
 */
@Data
public class ModelAnalysisBatchPushVo {

    @Schema(description = "批量提交")
    private List<ModelAnalysisPushVo> batchList;

     @Schema(description = "生产货号")
    private String productArticleNo;
}
