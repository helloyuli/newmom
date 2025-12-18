package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class SalaryManagementViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer quantitySum;
    private BigDecimal salarySum;
    private BigDecimal salaryAvgSum;

    private BigDecimal quantitySumAvg;
    private BigDecimal salarySumAvg;
    private BigDecimal salaryAvgSumAvg;

    private List<SalaryByUserViewDto> salaryByUserList;
    private List<SalaryInfoByUserViewDto> salaryInfoByUserList;
}
