package com.cnatii.mom.third.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 公共接口平台-发货明细物料二维码查询对象
 *
 * @author WangY
 * @date 2025/01/13
 */
@Data
public class PubApiShippingOrderDetailQueryVo {

    @Schema(description = "采购订单编号")
    private String orderNumber;

    @Schema(description = "采购订单编号集合")
    private List<String> orderNumberList;

    @Schema(description = "采购订单行号")
    private Integer orderDetailRowNo;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "大货款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "卷号")
    private String volumeNumber;
}
