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
 * 工厂数据看板规则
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
public class RuleFactoryDataKanban extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 规则名称
     */
    private String name;


    /**
     * 规则code
     */
    private String code;


    /**
     * 区域类型(1-本年度数据 2-季度数据  3-数据监控 4-今日概览)
     */
    private Integer regionType;


    /**
     * 展示类型 0-真实数据  1-添加前置数量  2-固定数量
     */
    private Integer showType;


    /**
     * 显示使用状态(0:未启用|默认1:已启用)
     */
    private Boolean showStatus;


    /**
     * 展示类型配置,使用 , 拼接(0,1,2),同展示类型
     */
    private String typeConfigure;


    /**
     * 自定义数量
     */
    private BigDecimal customNumber;

    /**
     * 季度
     */
    private String quarterCode;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;


}
