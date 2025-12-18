package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * WMS 检验单导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@ExcelIgnoreUnannotated
public class QualityReceiptNumberGetVo implements Serializable {
    @ExcelProperty(value = "预估补损数量")
    private BigDecimal estimatedLossQuantity;
}
