package com.cnatii.mom.hanger.vo.output;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TAHangerLineOutputSummaryVo {
    private String lineCode;
    private String timeRange;
    private Integer qty;
}
