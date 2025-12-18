package com.cnatii.mom.common.hanger.dto.view;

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
public class SalaryInfoByUserViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String dateFormat;
    private LocalDate date;
    private String modelCode;
    private String processName;
    private Integer quantity;
    private BigDecimal salary;
}
