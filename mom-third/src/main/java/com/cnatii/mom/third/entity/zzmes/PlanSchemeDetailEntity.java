package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.core.constant.CommonConstant;
import lombok.Data;

/**
 * @className: PlanSchemeDetailEntity
 * @description: plan_scheme_detail[赞助策划表明细]
 * @author: wang-msh
 * @date: 2021/10/08
 **/
@Data
@TableName("plan_scheme_detail")
public class PlanSchemeDetailEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外键，策划表ID
     */
    @TableField("scheme_id")
    private Long schemeId;

    /**
     * 季节
     */
    @TableField("season")
    private String season;

    /**
     * 赞助项目
     */
    @TableField("series_nm")
    private String seriesNm;

    /**
     * 装备类型
     */
    @TableField("equ_type")
    private String equType;

    /**
     * 品名
     */
    @TableField("style_nm")
    private String styleNm;

    /**
     * 款号
     */
    @TableField("style_no")
    private String styleNo;

    /**
     * 色组
     */
    @TableField("color_system_no")
    private String colorSystemNo;

    /**
     * 颜色编码
     */
    @TableField("color_no")
    private String colorNo;

    /**
     * 颜色
     */
    @TableField("color_nm")
    private String colorNm;

    /**
     * 款号属性
     */
    @TableField("style_prop")
    private String styleProp;

    /**
     * 男女款：1男，2女
     */
    @TableField("gender")
    private String gender;

    /**
     * 年份
     */
    @TableField("yearth")
    private String yearth;

    /**
     * 尺码范围
     */
    @TableField("size_range")
    private String sizeRange;

    /**
     * 预估数量
     */
    @TableField("forecast_num")
    private Integer forecastNum;

    /**
     * 预估数量
     */
    @TableField("forecast_num_real")
    private Integer forecastNumReal;

    /**
     * 单位编码
     */
    @TableField("unit_no")
    private String unitNo;

    /**
     * 单位
     */
    @TableField("unit_nm")
    private String unitNm;

    /**
     * 确认样数量
     */
    @TableField("confirm_num")
    private Integer confirmNum;

    /**
     * 穿着人员
     */
    @TableField("in_person")
    private String inPerson;

    /**
     * 穿着环境
     */
    @TableField("in_environ")
    private String inEnviron;

    /**
     * 检测
     */
    @TableField("inspect")
    private String inspect;

    /**
     * 包装要求
     */
    @TableField("package_demand")
    private String packageDemand;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
    @TableField(value = "disabled")
    private String disabled = CommonConstant.DISABLED_NORMAL;
}