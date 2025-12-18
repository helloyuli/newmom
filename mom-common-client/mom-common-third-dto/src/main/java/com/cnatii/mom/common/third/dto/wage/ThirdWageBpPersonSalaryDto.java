package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @className: WageGroupDailyOutputVO
 * @description: 员工件资
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdWageBpPersonSalaryDto {
    /**
     * id
     */
    private Long id;

    /**
     * 日期
     */
    private Long outputDate;

    /**
     * 小组名称
     */
    private String groupNm;

    /**
     * 小组代码
     */
    private String groupNo;

    /**
     * 工号
     */
    private String empNo;

    /**
     * 姓名
     */
    private String empNm;

    /**
     * 工资
     */
    private BigDecimal salary;

    /**
     * key
     */
    private String dataKey;

    private String disabled = "0";
    private Long createDatetime;
    private Long updateDatetime;
}