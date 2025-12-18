package com.cnatii.mom.common.log.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @className: GatewayLogEntity
 * @description: 业务日志类
 * @author: laiweifeng
 * @date: 2021/11/10
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class BusinessLogEntity extends DocumentBase {

    public BusinessLogEntity(String type) {
        this.setType(type);
    }

    /**
     * 应用AppId
     */
    private String appName;

    /**
     * 类名
     */
    private String className;

    /**
     * 方法名
     */
    private String method;

    /**
     * 日志级别
     */
    private String level;

    /**
     * 日志消息
     */
    private String message;

    /**
     * 备注
     */
    private String remark;

    /**
     * 响应IP
     */
    private String responseIp;

    /**
     * 用户
     */
    private Long createUserId;

}