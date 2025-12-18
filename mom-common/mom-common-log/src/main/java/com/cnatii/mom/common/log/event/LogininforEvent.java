package com.cnatii.mom.common.log.event;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 登录事件
 *
 * @author Lion Li
 */

@Data
public class LogininforEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     */
    private String tenantId;

    private String userId;

    private String nickname;

    /**
     * 用户账号
     */
    private String userName;

    /**
     * 用户类型
     * */
    private Integer userType;

    /**
     * 工号及名称
     */
    private String workNoName;
    /**
     * 登录状态
     */
    private String status;

    /**
     * 登录状态
     */
    private String accessToken;

    /**
     * 提示消息
     */
    private String message;



    /**
     * 登录IP地址
     */
    private String ipaddr;

    /**
     * 登录地点
     */
    private String loginLocation;

    /**
     * 浏览器类型
     */
    private String browser;

    /**
     * 操作系统
     */
    private String os;

    /**
     * 端ID
     * */
    private String clientId;

    /**
     * 端名称
     * */
    private String clientName;


    /**
     * 访问时间
     */
    private LocalDateTime loginTime;

    /**
     * 操作时间
     */
    private String operatorTime;

}
