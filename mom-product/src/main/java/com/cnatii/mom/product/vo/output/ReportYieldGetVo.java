package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "报工上报汇总表VO")
@ExcelIgnoreUnannotated
public class ReportYieldGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "工段编码")
    private String workshopCode;

    @Schema(description = "工段")
    private String workshopName;

    @Schema(description = "组长已审顺序号")
    private String leaderApprovalOrder;

    @Schema(description = "财务已上报顺序号")
    private String financeReportOrder;

    @Schema(description = "未上报财务顺序号")
    private String unFinanceReportOrder;

    @Schema(description = "未报工顺序号")
    private String unReportOrder;

}
