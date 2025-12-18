package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 研发机构薪资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "订单中单率报表VO")
public class OrderSingleRateGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度")
    private String quarterName;

    @Schema(description = "品牌")
    @ExcelProperty(value = "品牌")
    private String brandName;

    @Schema(description = "一选阶段数")
    @ExcelProperty(value = "一选阶段数")
    private Integer oneChoiceNum;

    @Schema(description = "一选淘汰率")
    @ExcelProperty(value = "一选淘汰率")
    private String oneChoiceEliminateRate;

    @Schema(description = "二选阶段数")
    @ExcelProperty(value = "二选阶段数")
    private Integer twoChoiceNum;

    @Schema(description = "二选淘汰率")
    @ExcelProperty(value = "二选淘汰率")
    private String twoChoiceEliminateRate;

    @Schema(description = "销样阶段数")
    @ExcelProperty(value = "销样阶段数")
    private Integer saleNum;

    @Schema(description = "销样淘汰率")
    @ExcelProperty(value = "销样淘汰率")
    private String saleEliminateRate;

    @Schema(description = "大货阶段")
    @ExcelProperty(value = "大货阶段")
    private Integer bigNum;

    @Schema(description = "中单率")
    @ExcelProperty(value = "中单率")
    private String singleRate;
}
