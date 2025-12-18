package com.cnatii.mom.common.report.dto.modify;

import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志同步生产日期
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReceiveLogSyncProductionDate implements Serializable {
    private String tenantId;
    /**
     * 生产日期
     */
    private LocalDate productionDate;
}
