package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description: 季度订单生产进度报表
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "季度订单生产进度报表VO")
public class QuarterOrderProductionScheduleReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "季度")
    private String quarter;
    @Schema(description = "品牌")
    private String brandName;
    @Schema(description = "订单数")
    private Long orderNum;
    @Schema(description = "车缝完成数")
    private Integer j01FinishNum;
    @Schema(description = "车缝完成比例")
    private BigDecimal j01FinishRate;
    @Schema(description = "总检完成数")
    private Integer j02FinishNum;
    @Schema(description = "总检完成比例")
    private BigDecimal j02FinishRate;
    @Schema(description = "包装完成数")
    private Integer packFinishNum;
    @Schema(description = "包装完成比例")
    private BigDecimal packFinishRate;
    @Schema(description = "验箱完成数")
    private Integer verifyPackFinishNum;
    @Schema(description = "验箱完成比例")
    private BigDecimal verifyPackFinishRate;
    @Schema(description = "后道库存")
    private Integer hdJ02FinishNum;
    @Schema(description = "后道库存完成比例")
    private BigDecimal hdJ02FinishRate;


    @Schema(description = "接单款数")
    private Integer modelCount;
    @Schema(description = "已上线款数")
    private Integer onLineModelCount;
    @Schema(description = "待上线款数")
    private Integer unLineModelCount;
}