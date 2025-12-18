package com.cnatii.mom.system.entity;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import com.cnatii.mom.system.config.JsonObjectTypeHandler;
import com.cnatii.mom.system.config.ListTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 消息预警规则表
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class WarningRole extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 规则代码
     */
    private String roleCode;


    /**
     * 规则名称
     */
    private String roleName;


    /**
     * 规则内容
     */
    @TableField(typeHandler = JsonObjectTypeHandler.class)
    private JSONObject roleItem;


    /**
     * 通知岗位
     */
    @TableField(typeHandler = ListTypeHandler.class)
    private List<String> noticePost;


    /**
     * 指定用户
     */
    @TableField(typeHandler = ListTypeHandler.class)
    private List<String> noticeUser;


    /**
     * 是否通知目标班组长(0-否,1-是)
     */
    private Integer noticeTeamLeaderFlag;


    /**
     * 规则开关(0-关闭,1-开启)
     */
    private Integer openFlag;

    /**
     * 预警周期
     * */
    private Integer warningCycle;

    /**
     * 预警周期单位
     * */
    private String warningCycleUnit;

    /**
     * 删除字段
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 最后警告时间
     */
    private LocalDateTime lastWarningTime;
}
