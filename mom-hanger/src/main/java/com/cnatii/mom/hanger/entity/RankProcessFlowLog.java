package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式工序流日志表
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankProcessFlowLog extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式工序流日志主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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

}
