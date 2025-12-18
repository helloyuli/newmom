package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 季度数据回写对象
 *
 * @author WangY
 * @date 2024/09/09
 */
@Data
public class QuarterDataGetVo {

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "订单数")
    private Long orderNumber;

    @Schema(description = "组检数量(等同于车缝数量)")
    private Integer groupCheckNum;

    @Schema(description = "组检完成率(等同于车缝完成率)")
    private BigDecimal groupCheckRate;

    @Schema(description = "总检数量")
    private Integer finishCheckNum;

    @Schema(description = "总检完成率")
    private BigDecimal finishCheckRate;
}
