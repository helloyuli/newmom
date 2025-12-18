package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @Description: 款式工序法分析工序按货号分组
 * @Author: sxm
 * @Date: 2024/3/22 15:38
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisProcessByArticleNoGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析表主键")
    private String articleNo;

    @Schema(description = "货号颜色")
    private String color;

    @Schema(description = "货号对应的工序集合")
    private List<ModelAnalysisProcessGetVo> processList;
}
