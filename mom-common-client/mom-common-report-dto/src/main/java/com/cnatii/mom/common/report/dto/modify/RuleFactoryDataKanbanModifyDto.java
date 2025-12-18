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
 * 工厂数据看板规则DTO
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
public class RuleFactoryDataKanbanModifyDto implements Serializable {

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
