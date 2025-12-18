package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: WageBpPersonSalaryEntity
 * @description: 人员工资
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@Data
@TableName("wage_bp_person_salary")
public class WageBpPersonSalary {

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 日期
     */
    @TableField("output_date")
    private Long outputDate;

    /**
     * 小组名称
     */
    @TableField("group_nm")
    private String groupNm;

    /**
     * 小组代码
     */
    @TableField("group_no")
    private String groupNo;

    /**
     * 工号
     */
    @TableField("emp_no")
    private String empNo;

    /**
     * 姓名
     */
    @TableField("emp_nm")
    private String empNm;

    /**
     * 工资
     */
    @TableField("salary")
    private BigDecimal salary;

    /**
     * key
     */
    @TableField("data_key")
    private String dataKey;

    @TableField(value = "disabled")
    private String disabled = "0";

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_datetime")
    private Long createDatetime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_datetime")
    private Long updateDatetime;

}