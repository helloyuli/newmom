package com.cnatii.mom.common.system.dto.query;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 系统访问记录表 sys_logininfor
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
public class SystemRemoteLogininforDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 访问ID
     */
    private String id;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 用户账号id
     */
    private String userId;

    private String userName;

    private String nickname;

    /**
     * 工号及名称
     */
    private String workNoName;

    /**
     * 客户端主键
     * */
    private String clientId;

    /**
     * 客户端名称
     * */
    private String clientName;
    /**
     * 登录状态
     */
    private String accessToken;

    /**
     * 登录状态（0成功 1失败）
     */
    private String status;

    /**
     * 提示消息
     */
    private String msg;

    /**
     * 访问时间
     */
    private LocalDateTime loginTime;
    /**
     * 访问时间
     */
    private String loginStatus;

    /**
     * 操作时间
     */
    private String operatorTime;

    /**
     * 请求参数
     */
    private transient Map<String, Object> params = new HashMap<>();

    /**
     * 用户类型
     * */
    private Integer userType;

    /**
     * 用户类型名称
     * */
    private String userTypeName;
}
