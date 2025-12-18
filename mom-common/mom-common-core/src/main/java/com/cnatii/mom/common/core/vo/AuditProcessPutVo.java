package com.cnatii.mom.common.core.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 类名称：AuditProcessPutVo
 * <p>
 * 创建人: zhuangwj
 * 创建时间: 2025/08/18 09:32:58
 */
@Data
public class AuditProcessPutVo implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 审核结果,枚举:AuditEnum
     * */
    private Boolean auditResult;

    /**
     * 返回设置,枚举:BackConfEnum
     * */
    private Integer backConf;
    /**
     * 确认备注
     * */
    private String confirmMemo;

    /**
     * 审核备注
     * */
    private String auditMemo;
}