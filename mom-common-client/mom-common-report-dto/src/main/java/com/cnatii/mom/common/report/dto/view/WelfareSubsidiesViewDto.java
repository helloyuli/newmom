package com.cnatii.mom.common.report.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 固定薪及非福利性补贴DTO
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WelfareSubsidiesViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 固定薪及非福利性补贴
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 月份
     */
    private String month;

    /**
     * 项目
     */
    private String project;

    /**
     * 金额
     */
    private BigDecimal amountOfMoney;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
