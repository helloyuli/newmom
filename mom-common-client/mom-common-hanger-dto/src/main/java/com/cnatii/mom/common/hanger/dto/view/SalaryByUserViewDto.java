package com.cnatii.mom.common.hanger.dto.view;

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
public class SalaryByUserViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String className;
    private String lineId;
    private String lineName;
    private String userId;
    private String userName;
    private Integer quantity;
    private BigDecimal salary;
    private BigDecimal salaryAvg;
}
