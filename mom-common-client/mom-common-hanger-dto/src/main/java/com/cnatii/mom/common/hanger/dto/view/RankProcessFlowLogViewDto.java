package com.cnatii.mom.common.hanger.dto.view;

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
 * 款式工序流日志表DTO
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankProcessFlowLogViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式工序流日志主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 日志序号
     */
    private String logNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 变更时间
     */
    private LocalDateTime chengeTime;

    /**
     * 修改人主键
     */
    private String chengePersonId;

    /**
     * 修改人名称
     */
    private String changePersonName;

    /**
     * 修改类型
     */
    private Byte changeType;

    /**
     * 变更字段
     */
    private String changeField;

    /**
     * 变更前
     */
    private String changeBefore;

    /**
     * 变更后
     */
    private String changeAfter;

    /**
     * 人机排位主键
     */
    private String rankId;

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
