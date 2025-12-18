package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 应用授权
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class AppAuthorize extends TenantEntity {

    /**
     * 应用授权主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 应用系统
     */
    private String appSoftware;

    /**
     * 应用名称
     */
    private String appId;

    /**
     * 应用编码(唯一)
     */
    private String appKey;

    /**
     * 加密密钥
     */
    private String secretKey;

    /**
     * 授权开始时间
     */
    private LocalDateTime startTime;

    /**
     * 授权结束时间
     */
    private LocalDateTime endTime;

    /**
     * 禁用状态(默认0:未禁用|1:已禁用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean disableStatus;

    /**
     * 审核状态(默认0:未授权|1:已授权)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean auditStatus;

    /**
     * 备注
     */
    private String memo;

    /**
     * 授权用户id
     */
    private String authorizedUser;

    /**
     * 授权接口id组合字段1,2,3
     */
    private String interfaceTabulationIds;
}
