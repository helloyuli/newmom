package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * 人员应用关系_查询
 */
@Data
public class GetAppUserResult {
    /**
     * 主数据id
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 状态
     */
    @JSONField(name = "APPSTATUS")
    private String appstatus;

    /**
     * 员工编码
     */
    @JSONField(name = "STAFFNO")
    private String staffno;

    /**
     * 应用编码
     */
    @JSONField(name = "APPCODE")
    private String appcode;

    /**
     * 账号信息
     */
    @JSONField(name = "ACCOUNT_INFO")
    private List<GetAppUserAcctResult> mdmModelAcct;
}
