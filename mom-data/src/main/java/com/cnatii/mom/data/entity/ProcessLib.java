package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 工序库
 * </p>
 *
 * @author fyname
 * @since 2023-12-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProcessLib extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工序库主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序类别
     */
    private String categoryCode;

    /**
     * 工序类别
     */
    private String categoryName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 机种名
     */
    private String machineName;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段代码
     * */
    private String workshopNo;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 针梭织代码
     */
    private String knittingCode;

    /**
     * 针梭织名称
     */
    private String knittingName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 款式类型
     */
    private String styleType;

    /**
     * 款式类型名
     */
    private String styleName;

    /**
     * 部件
     */
    private String component;

    /**
     * 部件名
     */
    private String componentName;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 梭织代码+款式品类代码+部件代码+针步类别代码
     */
    private String code;

    /**
     * 初始值0001
     */
    private Long number;


    /**
     * 宽放
     * */
    private BigDecimal timeAllowance;

    /**
     * 订单系数
     * */
    private BigDecimal orderCoefficient;

    /**
     * 异常时间
     * */
    private Integer abnormalTime;

    /**
     * 测定时间
     * */
    private Integer measureTime;

    /**
     * 测定件资
     * */
    private BigDecimal measurePrice;

    /**
     * 异常单价
     * */
    private BigDecimal abnormalPrice;

    /**
     * 秒标准工价
     * */
    private BigDecimal secondStandPrice;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
