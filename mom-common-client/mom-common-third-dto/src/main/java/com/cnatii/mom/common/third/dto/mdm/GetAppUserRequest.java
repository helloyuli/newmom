package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 账号与应用关系_查询
 */
@Data
public class GetAppUserRequest {

    /**
     * 开始时间
     */
    @JSONField(name = "LAST_UPDATE_DATE_START")
    private String lastUpdateDateStart;

    /**
     * 结束时间
     */
    @JSONField(name = "LAST_UPDATE_DATE_END")
    private String lastUpdateDateEnd;

    /**
     * 应用编码
     */
    @JSONField(name = "APPCODE")
    private String appcode;

    /**
     * 员工编码
     */
    @JSONField(name = "STAFFNO")
    private String staffno;
}
