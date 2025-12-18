package com.cnatii.mom.third.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 公共接口平台-采购订单明细查询对象
 *
 * @author WangY
 * @date 2025/01/13
 */
@Data
public class PubApiPurchaseOrderDetailQueryVo {

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "采购订单行号")
    private Integer rowNo;

    @Schema(description = "材料名称")
    private String materialName;

    @Schema(description = "材料名称精准匹配")
    private String eqMaterialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "供应商")
    private String materialsFactory;

    @Schema(description = "供应商精准匹配")
    private String eqMaterialsFactory;

}
