package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 线外工序单价维护表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线外工序单价维护表VO")
public class OutsidePriceMaintainPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailCode;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "自动机工价")
    private BigDecimal automatedMachineLaborPrice;

    @Schema(description = "工段备注")
    private String workshopMemo;

}
