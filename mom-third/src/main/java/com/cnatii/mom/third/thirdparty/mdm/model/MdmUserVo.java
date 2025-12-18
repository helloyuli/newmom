package com.cnatii.mom.third.thirdparty.mdm.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * The type Mdm user vo.
 *
 * @className: MdmUser
 * @description:
 * @author: zhuangwj
 * @date: 2024 -02-20
 */
@Data
public class MdmUserVo implements IMdmPushData {

    /**
     * 员工工号
     */
    @JsonProperty("EMPID")
    private String empid;
    /**
     * 员工状态
     * 3-活动，0-不活动
     * 8-预入职，9-预入职取消
     */
    @JsonProperty("STAT2")
    private String stat2;

    /**
     * 员工姓名
     */
    @JsonProperty("ENAME")
    private String ename;

    /**
     * 入职日期
     */
    @JsonProperty("HIREDATE")
    private String hiredate;

    /**
     * 离职日期
     */
    @JsonProperty("RSV06")
    private String rsv06;

    @JsonProperty("UUID")
    private String uuid;

    /**
     * 主编码
     */
    @JsonProperty("CODE")
    private String code;

}
