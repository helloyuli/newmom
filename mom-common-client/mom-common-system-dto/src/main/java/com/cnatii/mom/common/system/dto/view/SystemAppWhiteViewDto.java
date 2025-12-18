package com.cnatii.mom.common.system.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 应用接口白名单DTO
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemAppWhiteViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 白名单主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 应用授权ID
     */
    private String authorizeId;

    /**
     * 接口名称
     */
    private String interName;

    /**
     * 接口URL
     */
    private String interUrl;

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
     * 删除标识(默认0:未删除|1:已删除)
     */
    private Boolean delFlag;

}
