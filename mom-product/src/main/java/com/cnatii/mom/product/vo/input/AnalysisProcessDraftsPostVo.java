package com.cnatii.mom.product.vo.input;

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
 * <p>
 * 工序分析草稿箱表VO
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序分析草稿箱表VO")
public class AnalysisProcessDraftsPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序代码")
    private List<String> processIdList;

    @Schema(description = "拷贝的参数传递")
    private String param;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "临时工序库工序主键")
    private String processId;

    @Schema(description = "针布类别")
    private String clothingType;

    @Schema(description = "款号")
    private String modelCode;
}
