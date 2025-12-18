package com.cnatii.mom.common.system.dto.query;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 操作日志记录表 oper_log
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
public class SystemRemoteOperLogDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 操作人id
     */
    private String operId;

    private String username;
    /**
     * 用户类型
     */
    private String userType;
    /**
     * 用户客户端类型
     */
    private String userClientType;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 模块标题
     */
    private String title;
    /**
     * 操作模块
     */
    private String moduleName;

    /**
     * 方法路径
     */
    private String functionPath;

    /**
     * 业务类型（0其它 1新增 2修改 3删除）
     */
    private Integer businessType;

    /**
     * 方法名称
     */
    private String method;

    /**
     * 请求方式
     */
    private String requestMethod;

    /**
     * 操作类别（0其它 1后台用户 2手机端用户）
     */
    private Integer operatorType;

    /**
     * 操作人员
     */
    private String operName;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 请求URL
     */
    private String operUrl;

    /**
     * 主机地址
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
     * 消耗时间
     */
    private Long costTime;

    /**
     * 请求参数
     */
    private transient Map<String, Object> params = new HashMap<>();


    /**
     * 客户端主键
     * */
    private String clientId;

    /**
     * 客户端名称
     * */
    private String clientName;

    /**
     * 工号及名称
     * */
    private String workNoName;

    /**
     * 用户类型名称
     * */
    private String userTypeName;
}
