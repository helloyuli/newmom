package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/** 
* @Description: 员工件资管理报表外层
* @Author: sxm
* @Date: 2024/4/12 13:35
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "员工件资管理报表外层")
public class SalaryManagementGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产量合计")
    private Integer quantitySum;
    @Schema(description = "产量合计平均")
    private Integer quantitySumAvg;
    @Schema(description = "件资合计")
    private BigDecimal salarySum;
    @Schema(description = "件资合计平均")
    private BigDecimal salarySumAvg;
    @Schema(description = "平均件资合计")
    private BigDecimal salaryAvgSum;
    @Schema(description = "平均件资合计的平均值")
    private BigDecimal salaryAvgSumAvg;
    @Schema(description = "件资管理")
    private List<SalaryByUserGetVo> salaryByUserList;
    @Schema(description = "件资明细")
    private List<SalaryInfoByUserGetVo> salaryInfoByUserList;
}
