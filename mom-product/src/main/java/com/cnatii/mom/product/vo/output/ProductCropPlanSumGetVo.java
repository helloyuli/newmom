package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 裁剪计划用量合计渲染对象
 *
 * @author WangY
 * @date 2023/10/12
 */
@Data
public class ProductCropPlanSumGetVo {

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "数量")
    private BigDecimal quality;

    @Schema(description = "单位:BOM表中物料对应单位信息")
    private String unit;

    @Schema(description = "单件用量:裁剪应用码数/裁剪数（裁剪数=工作指令单合计数量）")
    private BigDecimal calculateOneAmountUsed;

    @Schema(description = "BOM单件用量:BOM表中字段单件用量数据值")
    private BigDecimal oneAmountUsed;

    @Schema(description = "单件差异数=BOM表单件用量-单件用量")
    private BigDecimal differenceOneAmountUsed;

    @Schema(description = "BOM总用量=单件用量*订单数（采购用量）")
    private BigDecimal amountUsedSum;

    @Schema(description = "总用量差异数=BOM总用量-裁剪应用码数")
    private BigDecimal differenceAmountUsedSum;

    @Schema(description = "是否整行标红")
    private Boolean redRemark;

    @Schema(description = "历史应用数量")
    private BigDecimal historyQuality;


}
