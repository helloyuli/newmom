package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 人员应用关系_查询
 */
@Data
public class GetAppUserAcctResult {
    /**
     * 主数据id
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 外部负责人
     */
    @JSONField(name = "SUBADMINNO")
    private String subAdminNo;

    /**
     * 账号状态
     */
    @JSONField(name = "STATUSFLAG")
    private String statusFlag;

    /**
     * 账号类型
     */
    @JSONField(name = "USERTYPEFLAG")
    private String userTypeFlag;

    /**
     * 合作方编码
     */
    @JSONField(name = "PARTNERCODE")
    private String partnerCode;

    /**
     * 账号有效期
     */
    @JSONField(name = "TERMVALIDITY")
    private String termValidity;

    /**
     * 组织账号
     */
    @JSONField(name = "ORGACCFLAG")
    private String orgAccFlag;

    /**
     * 账号/员工编码
     */
    @JSONField(name = "STAFFNO")
    private String staffNo;

    /**
     * 归属组织
     */
    @JSONField(name = "ORGCODE")
    private String orgCode;

    /**
     * 内部组织
     */
    @JSONField(name = "INTERNALORGCODE")
    private String internalOrgCode;

    /**
     * 岗位信息
     */
    @JSONField(name = "TITLE")
    private String title;

    /**
     * 内部负责人
     */
    @JSONField(name = "LEADERNO")
    private String leaderNo;

    /**
     * 姓名
     */
    @JSONField(name = "FULLNAME")
    private String fullName;
}
