package com.cnatii.mom.common.system.dto.view;

import com.cnatii.mom.common.entity.vo.BasicVO;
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
public class SystemWorkViewDto extends BasicVO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    /**
     * 租户编号
     */
    private String tenantId;
    /**
     * 使用年月
     */
    private String usedDate;
    /**
     * 菜单总数
     */
    private Integer menuTotal;
    /**
     * 功能总数
     */
    private Integer functionTotal;
    /**
     * 有效功能数量
     */
    private Integer effectiveFunctionTotal;
    /**
     * 有效菜单数量
     */
    private Integer effectiveMenuTotal;
    /**
     * 菜单有效率
     */
    private String menuUsageRate;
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
