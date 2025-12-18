package com.cnatii.mom.wms.vo.output;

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
 * WMS出库单导出VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS出库单VO")
public class OutReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "出库单编号")
    private String outReceiptCode;

    @ExcelProperty(value = "裁剪任务单号")
    private String cropTaskCode;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "出库类型")
    private String outReceiptType;

    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "松布状态")
    private String relaxClothResultStatus;

    @ExcelProperty(value = "是否松布")
    private String isRelaxClothStatus;

    @ExcelProperty(value = "出库状态")
    private String outStatus;

    @ExcelProperty(value = "库存数量")
    private BigDecimal stockQuantity;

    @ExcelProperty(value = "未出库数量")
    private BigDecimal spareQuantity;

    @ExcelProperty(value = "出库数量")
    private BigDecimal outQuantity;

    @ExcelProperty(value = "出库人")
    private String outUser;

    @ExcelProperty(value = "出库时间")
    private LocalDateTime outTime;

    @ExcelProperty(value = "备注")
    private String remarks;

    @ExcelProperty(value = "创建人")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "更新人")
    private String updateName;

    @ExcelProperty(value = "更新时间")
    private LocalDateTime updateTime;
}
