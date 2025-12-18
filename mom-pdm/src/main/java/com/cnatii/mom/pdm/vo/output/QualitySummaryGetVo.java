package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 研发机构薪资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "品质问题汇总报表VO")
public class QualitySummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度")
    private String quarterName;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段")
    private String stageName;

    @Schema(description = "问题分类")
    @ExcelProperty(value = "问题分类")
    private String problemReasonName;

    @Schema(description = "分类数量")
    @ExcelProperty(value = "分类数量")
    private Integer problemCount;
}
