package com.cnatii.mom.common.system.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 系统运行报表
 * </p>
 *
 * @author zhuangwj
 * @since 2024-07-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemWorkAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户
     */
    private String tenantId;

    /**
     * 时间
     */
    private LocalDate date;
}
