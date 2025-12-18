package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description: 移动端车间产量管理今日产量总计
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldAnalysisTotalViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * @Description: 目标数
     * @Author: sxm
     * @Date: 2024/7/18 16:53
     */
    private Integer dailyTargetQuantity;

    /**
     * @Description: 实际产量
     * @Author: sxm
     * @Date: 2024/7/18 16:53
     */
    private Integer yieldQuantity;

    /**
     * @Description: 达成率
     * @Author: sxm
     * @Date: 2024/7/18 16:53
     */
    private BigDecimal finishRate;
}
