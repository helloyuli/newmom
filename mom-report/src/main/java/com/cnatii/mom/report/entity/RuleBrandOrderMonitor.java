package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 品牌在线监控
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RuleBrandOrderMonitor extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 工厂数据看板规则id
     */
    private String ruleFactoryDataKanbanId;


    /**
     * 品牌id
     */
    private String brandId;


    /**
     * 品牌name
     */
    private String brandName;


    /**
     * 汇总类型 1-季度 2-年度
     */
    private Integer summaryType;


    /**
     * 工厂类型 1-老厂 2-新厂
     */
    private Integer factoryType;


    /**
     * 接单数量
     */
    private Integer continueNumber;


    /**
     * 投入数量
     */
    private Integer inputNumber;


    /**
     * 产出数量
     */
    private Integer outputNumber;



    /**
     * 自定义选择颜色
     */
    private String color;


    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;


}
