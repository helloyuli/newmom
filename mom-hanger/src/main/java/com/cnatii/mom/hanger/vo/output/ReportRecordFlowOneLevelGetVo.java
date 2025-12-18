package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "报工记录表VO")
@ExcelIgnoreUnannotated
public class ReportRecordFlowOneLevelGetVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "报工日期")
    private LocalDate reportDate;

    @Schema(description = "二级汇总的数据")
    private List<ReportRecordFlowGetVo> reportRecordFlowList;

}
