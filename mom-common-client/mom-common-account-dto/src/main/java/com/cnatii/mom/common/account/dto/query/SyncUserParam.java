package com.cnatii.mom.common.account.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 同步用户参数
 *
 * @author WangY
 * @date 2025/01/10
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SyncUserParam {

    /**
     * 租户编号
     */
    private String tenantId;
    /**
     * 开始时间
     * */
    private LocalDateTime startTime;

    /**
     * 结束时间
     * */
    private LocalDateTime endTime;
}
