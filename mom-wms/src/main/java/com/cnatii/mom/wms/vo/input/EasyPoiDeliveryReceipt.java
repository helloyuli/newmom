package com.cnatii.mom.wms.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * WMS收货单主表导入
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
public class EasyPoiDeliveryReceipt implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "关联采购订单编号")
    @NotBlank(message = "关联采购订单编号不能为空")
    private String procureCode;

    @Excel(name = "关联采购订单批次号")
    @NotBlank(message = "关联采购订单批次号不能为空")
    private String procureBatchCode;

    @Excel(name = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

    @Excel(name = "收货数量")
    @NotBlank(message = "收货数量不能为空")
    private BigDecimal deliverySum;

    @Excel(name = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Excel(name = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Excel(name = "门幅")
    @NotBlank(message = "门幅不能为空")
    private String width;

    @Excel(name = "克重")
    @NotBlank(message = "克重不能为空")
    private String gram;

    @Excel(name = "包装信息")
    @NotBlank(message = "包装信息不能为空")
    private String packaging;

    @Excel(name = "等级")
    @NotBlank(message = "等级不能为空")
    private String grade;

    @Excel(name = "价格")
    @NotBlank(message = "价格不能为空")
    private BigDecimal price;

    @Excel(name = "单位")
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Excel(name = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Excel(name = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Excel(name = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Excel(name = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Excel(name = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Excel(name = "供应商名称")
    @NotBlank(message = "供应商名称不能为空")
    private String customer;

    @Excel(name = "收货人")
    private String deliveryUser;

    @Excel(name = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String remarks;

}
