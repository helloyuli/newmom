package com.cnatii.mom.common.third.dto.hr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class getHrParam {
    /**
     * 产前款号
     */
    private Integer dayNum;
    /**
     * 租户号
     */
    private String tenantId;
}
