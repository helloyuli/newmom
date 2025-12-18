package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 系统运行报表
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName("system_work")
public class SystemWork extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 使用年月
     */
    private String usedDate;
    /**
     * 菜单总数
     */
    private Integer menuTotal;
    /**
     * 有效菜单
     */
    private Integer effectiveMenuTotal;
    /**
     * 菜单有效率
     */
    private String menuUsageRate;
    /**
     * 功能总数
     */
    private Integer functionTotal;
    /**
     * 有效功能数量
     */
    private Integer effectiveFunctionTotal;
    /**
     * 功能有效率
     */
    private String functionUsageRate;
    /**
     * 活跃有效内部用户
     */
    private Integer effectiveInternalUser;
    /**
     * 活跃有效外部用户
     */
    private Integer effectiveExternalUser;
    /**
     * 活跃有效用户
     */
    private Integer effectiveUserTotal;
    /**
     * 系统用户总数
     */
    private Integer systemUserTotal;
    /**
     * 系统用户统计
     */
    private String userTotal;
    /**
     * 组织用户总数（编制）
     */
    private Integer orgUserTotal;
    /**
     * 组织用户覆盖率
     */
    private String orgUserRate;
    /**
     * 活跃用户占比
     */
    private String userActiveRate;
    /**
     * 活跃天数
     */
    private Integer activeDay;
    /**
     * 活跃人天总数
     */
    private Integer activeDayTotal;
    /**
     * 使用功能总数
     */
    private Integer usageFunctionTotal;
    /**
     * 每日使用频率
     */
    private Integer dailyUsageFrequency;
}
