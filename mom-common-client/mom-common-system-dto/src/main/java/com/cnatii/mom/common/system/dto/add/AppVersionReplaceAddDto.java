package com.cnatii.mom.common.system.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 应用版本更新表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AppVersionReplaceAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 删除标识(默认0:未删除|1:已删除)
     */
    private Boolean delFlag;

}
