package com.cnatii.mom.common.product.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 获取AISC订单数据
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZZMesSyncParam implements Serializable {
    /**
     * 审核时间
     */
    private LocalDate auditDate;
}
