package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
 * 季度数据分析中间表VO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "季度数据分析中间表VO")
public class StatQuarterAnalysisQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "季度编码（如：25Q4）")
    private String quarterCode;

    @Schema(description = "季度列表")
    private List<String> quarters;

    @Schema(description = "阶段列表")
    private List<String> stages;

    @Schema(description = "年份")
    private String year;

}
