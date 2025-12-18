package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 款式工序分析批量更新对象
 *
 * @author WangY
 * @date 2024/07/27
 */
@Data
public class ModelAnalysisProcessBatchPutVo {

    @Schema(description = "款式工序分析工序主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序更新对象列表")
    @NotEmpty(message = "请选择提交记录")
    private List<ModelAnalysisProcessPutVo> putVoList;

}
