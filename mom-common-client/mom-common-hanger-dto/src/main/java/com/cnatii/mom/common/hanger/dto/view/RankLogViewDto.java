package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人机排位日志表DTO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankLogViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 人机排位日志主键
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
     * 人机排位主键
     */
    private String rankId;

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
     * 修改类型中文
     * */
    private String changeTypeName;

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
