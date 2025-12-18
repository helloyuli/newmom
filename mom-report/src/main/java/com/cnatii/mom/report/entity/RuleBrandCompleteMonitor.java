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
 * 品牌完成情况总览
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
public class RuleBrandCompleteMonitor extends TenantEntity implements Serializable {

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
     * 汇总类型(0-材料配套  1-裁剪完成  2-车缝完成)
     */
    private Integer summaryCompleteType;


    /**
     * 汇总时间类型 1-季度 2-年度
     */
    private Integer summaryDateType;


    /**
     * 工厂类型 1-老厂 2-新厂
     */
    private Integer factoryType;


    /**
     * 展示类型 0-真实数据  1-添加前置数量  2-固定数量
     */
    private Integer type;


    /**
     * 自定义数量
     */
    private Integer customNumber;


    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
