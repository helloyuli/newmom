package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 在产订单报表前端回显对象
 *
 * @author WangY
 * @date 2024/04/25
 */
@Data
public class AppProductOrderGetVo{

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "订单数")
    private Integer orderNum;

    @Schema(description = "配套完成数量")
    private Integer matchingFinishNum;

    @Schema(description = "裁剪配套数量")
    private Integer cropNum;

    @Schema(description = "编号配套数量")
    private Integer codeNum;

    @Schema(description = "印绣花发出数量")
    private Integer printOutNum;

    @Schema(description = "印绣花回收数量")
    private Integer printInNum;

    @Schema(description = "配套线外数量")
    private Integer matchingOutLineNum;

    @Schema(description = "模板数量")
    private Integer templateNum;

    @Schema(description = "充绒数量")
    private Integer fillDownNum;

    @Schema(description = "发车间数量")
    private Integer sendWorkShopNum;

    @Schema(description = "款式图列表")
    private List<String> imageList;
}
