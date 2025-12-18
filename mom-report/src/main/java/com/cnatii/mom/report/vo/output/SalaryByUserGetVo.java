package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/** 
* @Description: 员工件资管理报表
* @Author: sxm
* @Date: 2024/4/12 13:35
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "员工件资管理报表")
public class SalaryByUserGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "课室")
    private String className;
    private String lineId;
    @Schema(description = "组别")
    private String lineName;
    private String userId;
    @Schema(description = "员工")
    private String userName;
    @Schema(description = "产量")
    private Integer quantity;
    @Schema(description = "件资")
    private BigDecimal salary;
    @Schema(description = "平均件资")
    private BigDecimal salaryAvg;
}
