package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 应用版本更新表
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AppVersionReplace extends TenantEntity {

    /**
     * 应用授主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 客户端类型
     */
    private String client;

    /**
     * 客户端Id
     */
    private String clientId;
    /**
     * 客户端名称
     */
    private String clientName;

    /**
     * 版本
     */
    private String version;
    /**
     * 版本号
     */
    private Integer versionNum;

    /**
     * 描述
     */
    private String description;

    /**
     * 下载地址
     */
    private String downloadUrl;

    /**
     * 是否强制更新  1-是  0-否
     */
    private Boolean updateSwitch;


    /**
     * 删除标识(默认0:未删除|1:已删除)
     */
    @TableLogic
    private Boolean delFlag;

}
