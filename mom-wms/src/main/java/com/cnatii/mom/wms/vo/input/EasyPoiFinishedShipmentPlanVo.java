package com.cnatii.mom.wms.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 成品仓出货计划表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新成品仓出货计划表VO")
public class EasyPoiFinishedShipmentPlanVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "主键")
    @ExcelIgnore
    private String escmId;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String modelCode;

    @Excel(name = "货号")
    @ExcelProperty(value = "货号")
    private String articleNo;

    @Excel(name = "色域信息")
    @ExcelProperty(value = "颜色")
    private String colourDetails;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季节")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "采购订单号")
    @ExcelProperty(value = "采购订单号")
    private String poNum;

    @Excel(name = "采购订单行号")
    @ExcelProperty(value = "采购订单行号")
    private String rowNo;

    @Excel(name = "应季属性")
    @ExcelProperty(value = "应季属性")
    private String quarterlyAttribute;

    @Excel(name = "仓库描述")
    @ExcelProperty(value = "仓库")
    private String warehouseName;

    @Excel(name = "订单数量")
    @ExcelProperty(value = "订单数量")
    private Integer orderQuantity;

    @Excel(name = "计划入库期")
    @ExcelProperty(value = "计划入库期")
    private LocalDate plannedReceiptDate;

    @Excel(name = "计划入库量")
    @ExcelProperty(value = "计划入库量")
    private Integer plannedReceiptQuantity;

    @ExcelProperty(value = "计划出库期")
    private LocalDate plannedDeliveryDate;

    @Excel(name = "物料确认状态")
    @ExcelProperty(value = "物料确认状态")
    private String materialPersonStatusName;

    @Excel(name = "生产备注")
    @ExcelProperty(value = "生产备注")
    private String productionRemark;
}
