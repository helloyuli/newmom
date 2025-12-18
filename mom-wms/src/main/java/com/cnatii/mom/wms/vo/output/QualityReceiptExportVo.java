package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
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
 * WMS 检验单导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class QualityReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "质检单编号")
    private String qualityCode;

    @ExcelProperty(value = "关联采购订单编号")
    private String procureCode;

    @ExcelProperty(value = "关联采购行号")
    private String procureBatchCode;

    @ExcelProperty(value = "缸号")
    private String deliveryDyelot;

    @ExcelProperty(value = "收货数量")
    private BigDecimal deliverySum;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "门幅")
    private String width;

    @ExcelProperty(value = "克重")
    private String gram;

//    @ExcelProperty(value = "包装信息")
//    private String packaging;
//
//    @ExcelProperty(value = "等级")
//    private String grade;

//    @ExcelProperty(value = "价格")
//    private BigDecimal price;

    @ExcelProperty(value = "单位")
    private String unit;

//    @Schema(description = "面料类型")
//    private String fabricType;

//    @Schema(description = "面料类型Name")
//    private String fabricTypeName;

//    @ExcelProperty(value = "物料名称")
//    private String materialName;
//
//    @ExcelProperty(value = "物料编号")
//    private String materialCode;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "检验状态")
    private String qualityStatus;

    @ExcelProperty(value = "检验结果")
    private String qualityResult;

    @ExcelProperty(value = "预估损耗比例%")
    private BigDecimal estimatedLossRatio;

    @ExcelProperty(value = "预估补损数量")
    private BigDecimal estimatedLossQuantity;

    @ExcelProperty(value = "异常分类(来源:数据字典)")
    private String abnormalClassification;

    @ExcelProperty(value = "异常描述")
    private String abnormalDescription;

    @ExcelProperty(value = "处理方式")
    private String qualityDispose;

    @ExcelProperty(value = "是否松布")
    private String relaxClothStatus;

    @ExcelProperty(value = "松布天数")
    private Integer relaxClothDays;

    @ExcelProperty(value = "备注")
    private String remarks;

    @ExcelProperty(value = "检验人")
    private String qualityUser;

    @ExcelProperty(value = "检验时间")
    private LocalDateTime qualityTime;

    @ExcelProperty(value = "更新人")
    private String updateUser;

    @ExcelProperty(value = "更新时间")
    private LocalDateTime updateTime;


}
