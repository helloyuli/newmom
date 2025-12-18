package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/** 
* @Description: 产量生产汇总返回VO
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "产量生产汇总返回VO")
public class YieldProduceSummaryReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "品类")
    private String styleClassifyName;
    @Schema(description = "订单总数")
    private String orderNumTotal;
    @Schema(description = "裁剪配套数")
    private String cropNumTotal;
    @Schema(description = "车缝数")
    private String sewingNumTotal;
    @Schema(description = "订单达成率")
    private String orderCompleteEfficiency;


    @Schema(description = "车缝生产人数")
    private String sewingWorkerNum;
    @Schema(description = "计划产量")
    private String planYield;
    @Schema(description = "完成率")
    private String completeEfficiency;
    @Schema(description = "平均效率")
    private String averageEfficiency;
    @Schema(description = "台产")
    private String yieldAverage;
    @Schema(description = "人均件资")
    private String singleItemPrice;
    @Schema(description = "科室name")
    private String departmentName;
    @Schema(description = "科室")
    private String departmentCode;

}
