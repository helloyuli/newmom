package com.cnatii.mom.common.account.dto.add;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class getHrParam {
    /**
     * 同步X天前的数据
     */
    private Integer dayNum;
    /**
     * 租户号
     */
    private String tenantId;
}
