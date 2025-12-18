package com.cnatii.mom.system.vo.sysvbo.bo;

import com.cnatii.mom.common.log.event.OperLogEvent;
import com.cnatii.mom.system.entity.OperLog;
import io.github.linpeilie.annotations.AutoMapper;
import io.github.linpeilie.annotations.AutoMappers;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 操作日志记录业务对象 system_oper_log
 *
 * @author Michelle.Chung
 * @date 2023-02-07
 */

@Data
@AutoMappers({
        @AutoMapper(target = OperLog.class, reverseConvertGenerate = false),
        @AutoMapper(target = OperLogEvent.class)
})
public class SysOperLogBo {

    private Integer index;

    private Integer size;

    /**
     * 操作人
     */
    private String operId;

    /**
     * 操作人名称
     */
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
     * 方法路径
     */
    private String functionPath;
    /**
     * 操作模块
     */
    private String moduleName;

    /**
     * 业务类型（0其它 1新增 2修改 3删除）
     */
    private Integer businessType;

    /**
     * 业务类型数组
     */
    private Integer[] businessTypes;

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
     * 消耗时间
     */
    private Long costTime;

    /**
     * 请求参数
     */
    private Map<String, Object> params = new HashMap<>();

    private List<String> dateParam;

}
