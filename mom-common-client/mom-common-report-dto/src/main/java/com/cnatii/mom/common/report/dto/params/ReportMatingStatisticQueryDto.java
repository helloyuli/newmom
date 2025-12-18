package com.cnatii.mom.common.report.dto.params;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 配套统计参数DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportMatingStatisticQueryDto implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
