package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * @className: WageEmpDailyOutputVO
 * @description: 员工日产量
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@Data
@TableName("wage_emp_daily_output")
public class WageEmpDailyOutput {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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
     * 日期
     */
    @TableField("output_date")
    private Long outputDate;

    /**
     * 工号
     */
    @TableField("job_no")
    private String jobNo;

    /**
     * 姓名
     */
    @TableField("emp_nm")
    private String empNm;

    /**
     * 货号
     */
    @TableField("article_no")
    private String articleNo;

    /**
     * 工序类别代码
     */
    @TableField("route_type")
    private String routeType;

    /**
     * 工序类别名称
     */
    @TableField("route_type_nm")
    private String routeTypeNm;

    /**
     * 工序名称
     */
    @TableField("route_explain")
    private String routeExplain;

    /**
     * 工序代码
     */
    @TableField("route_no")
    private String routeNo;

    /**
     * 数量
     */
    @TableField("qty")
    private Integer qty;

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