package com.cnatii.mom.common.account.dto.query;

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
 * 系统授权表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountSysClientQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 客户端id
     */
    private String clientId;
    /**
     * 精准匹配
     */
    private String eqClientId;

    /**
     * 客户端key
     */
    private String clientKey;
    /**
     * 精准匹配
     */
    private String eqClientKey;

    /**
     * 客户端秘钥
     */
    private String clientSecret;
    /**
     * 精准匹配
     */
    private String eqClientSecret;

    /**
     * 授权类型
     */
    private String grantType;
    /**
     * 精准匹配
     */
    private String eqGrantType;

    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * 精准匹配
     */
    private String eqDeviceType;

    /**
     * token活跃超时时间
     */
    private Integer activeTimeout;

    /**
     * token固定超时
     */
    private Integer timeout;

    /**
     * 状态（0正常 1停用）
     */
    private String status;
    /**
     * 精准匹配
     */
    private String eqStatus;

}
