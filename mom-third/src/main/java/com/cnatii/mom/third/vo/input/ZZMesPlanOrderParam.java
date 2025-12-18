package com.cnatii.mom.third.vo.input;

import lombok.Builder;
import lombok.Data;

/**
 *
 *
 * @author zhuangwj
 * @date 2025/06/13
 */
@Data
@Builder
public class ZZMesPlanOrderParam {

    private Long startDate;

    private Long endDate;
    /**
     * 款号
     */
    private String modelCode;
    /**
     * 系列
     */
    private String seriesName;

    /**
     * 阶段
     */
    private String stageName;
}
