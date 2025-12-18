package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS松布管理明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS松布管理明细VO")
public class RelaxClothDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "松布管理明细id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "松布管理id")
    private String relaxClothId;

    @Schema(description = "松布单号")
    private String relaxClothCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;


    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "码长")
    private BigDecimal codeLength;

    @Schema(description = "松布开始时间")
    private LocalDateTime relaxClothStartTime;

    @Schema(description = "松布结束时间")
    private LocalDateTime relaxClothEndTime;

    @Schema(description = "松布结果")
    private String relaxClothResult;

    @Schema(description = "松布静置完成日期")
    private LocalDateTime relaxClothQuietTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "裁剪计划单号")
    private String cropCode;

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "松布日期")
    private LocalDate relaxClothTime;

    @Schema(description = "幅宽")
    private Integer fabricWidth;

    @Schema(description = "克重")
    private Integer grammage;

    @Schema(description = "采购数量")
    private BigDecimal purchaseQuantity;

    @Schema(description = "采购行号")
    private String orderDetailRowNo;

}
