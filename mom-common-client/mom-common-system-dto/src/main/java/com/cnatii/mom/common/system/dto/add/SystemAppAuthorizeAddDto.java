package com.cnatii.mom.common.system.dto.add;

import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 应用授权DTO
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemAppAuthorizeAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 授权时间
     */
    private List<String> authTime;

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
    private Boolean disableStatus;

    /**
     * 审核状态(默认0:未授权|1:已授权)
     */
    private Boolean auditStatus;

    /**
     * 备注
     */
    private String memo;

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

    /**
     * 授权用户id
     */
    private String authorizedUser;

    /**
     * 授权接口id组合字段1,2,3
     */
    private String interfaceTabulationIds;

    /**
     * 接口集合
     */
    private List<InterfaceTabulationModifyDto> interfaceTabulationList;

}
