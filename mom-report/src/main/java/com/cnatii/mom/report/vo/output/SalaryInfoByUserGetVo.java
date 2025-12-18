package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/** 
* @Description: 员工件资明细管理报表
* @Author: sxm
* @Date: 2024/4/12 13:35
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "员工件资明细管理报表")
public class SalaryInfoByUserGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "格式化日期")
    private String dateFormat;
    @Schema(description = "日期")
    private LocalDate date;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "工序")
    private String processName;
    @Schema(description = "产量")
    private Integer quantity;
    @Schema(description = "件资")
    private BigDecimal salary;
}
