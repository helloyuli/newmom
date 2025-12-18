package com.cnatii.mom.common.third.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 三方API密钥表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdXXLJobRunParam  {

    /**
     * 页码
     */
    private Integer JobId;

    /**
     * ExecutorParams
     */
    private String executorParams;
    /**
     * ExecutorParams
     */
    private String executorHandler;

}
