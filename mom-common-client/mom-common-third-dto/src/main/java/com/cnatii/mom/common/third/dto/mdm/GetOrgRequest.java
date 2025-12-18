package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 组织_查询
 */
@Data
public class GetOrgRequest {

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
     *
     */
    @JSONField(name = "MDM_CODE")
    private String mdmCode;
}
