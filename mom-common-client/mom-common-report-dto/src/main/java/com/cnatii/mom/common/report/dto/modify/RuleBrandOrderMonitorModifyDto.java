package com.cnatii.mom.common.report.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 品牌在线监控DTO
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RuleBrandOrderMonitorModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
