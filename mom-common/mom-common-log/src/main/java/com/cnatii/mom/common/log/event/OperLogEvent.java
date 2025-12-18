package com.cnatii.mom.common.log.event;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 操作日志事件
 *
 * @author Lion Li
 */

@Data
public class OperLogEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 操作人id
     */
    private String operId;
    /**
     * 用户类型
     */
    private String userType;

    /**
     * 用户类型名称
     */
    private String userTypeName;

    /**
     * 用户客户端类型
     */
    private String userClientType;

    private String username;

    /**
     * 客户端主键
     */
    private String clientId;

    /**
     * 客户端名称
     */
    private String clientName;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 方法路径
     */
    private String functionPath;

    /**
     * 操作模块
     */
    private String moduleName;
    /**
     * 操作模块
     */
    private String title;

    /**
     * 请求方法
     */
    private String method;

    /**
     * 请求方式
     */
    private String requestMethod;

    /**
     * 操作人员
     */
    private String operName;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 请求url
     */
    private String operUrl;

    /**
     * 操作地址
     */
    private String operIp;

    /**
     * 操作地点
     */
    private String operLocation;

    /**
     * 请求参数
     */
    private String operParam;

    /**
     * 返回参数
     */
    private String jsonResult;

    /**
     * 操作状态（0正常 1异常）
     */
    private Integer status;

    /**
     * 错误消息
     */
    private String errorMsg;

    /**
     * 操作时间
     */
    private LocalDateTime operTime;
    /**
     * 操作时间
     */
    private String operatorTime;

    /**
     * 工号及名称
     */
    private String workNoName;
}
