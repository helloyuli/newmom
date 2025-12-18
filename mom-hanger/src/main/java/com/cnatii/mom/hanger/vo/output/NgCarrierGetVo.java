package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 鸟勾吊挂衣架库存管理信息VO
 * </p>
 *
 * @author lfh
 * @since 2023-11-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "鸟勾吊挂衣架库存管理信息VO")
public class NgCarrierGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    private String id;

    @Schema(description = "站位编号")
    @ExcelProperty(value = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    @ExcelProperty(value = "站位名称")
    private String stationName;

    @Schema(description = "入库数量")
    @ExcelProperty(value = "入库数量")
    private String carrierSum;

    @Schema(description = "产线名称")
    @ExcelProperty(value = "产线名称")
    private String lineName;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号")
    private String style;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色")
    private String color;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "国家")
    @ExcelProperty(value = "国家")
    private String countryName;

    @Schema(description = "所属订单编号")
    @ExcelProperty(value = "所属订单编号")
    private String orderNumber;

}
