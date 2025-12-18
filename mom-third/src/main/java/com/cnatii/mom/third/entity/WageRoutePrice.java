package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: WageRoutePriceEntity
 * @description: 工序单价
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@Data
@TableName("wage_route_price")
public class WageRoutePrice {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 部门名称
     */
    @TableField("dept_nm")
    private String deptNm;

    /**
     * 货号
     */
    @TableField("article_no")
    private String articleNo;

    /**
     * 部门代码
     */
    @TableField("dept_no")
    private String deptNo;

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
     * 工价
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 工序名称
     */
    @TableField("route_explain")
    private String routeExplain;

    /**
     * 工序说明
     */
    @TableField("route_nm")
    private String routeNm;

    /**
     * 工序代码
     */
    @TableField("route_no")
    private String routeNo;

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