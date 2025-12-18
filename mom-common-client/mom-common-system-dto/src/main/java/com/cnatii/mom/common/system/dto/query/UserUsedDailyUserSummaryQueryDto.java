package com.cnatii.mom.common.system.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 用户使用情况查询参数
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserUsedDailyUserSummaryQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 创建时间起
     */
    private LocalDate startTime;

    /**
     * 创建时间止
     */
    private LocalDate endTime;
    /**
     * 租户编号
     */
    private String tenantId;
}
