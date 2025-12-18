package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author hhm
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "当日报工记录表VO")
@ExcelIgnoreUnannotated
public class ReportRecordQueryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "该货号报工总数量")
    private Integer totalReportNum;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "二级汇总的数据")
    private List<ReportRecordFlowGetVo> reportRecordGetVoList;

}
