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
 * WMS仓库表导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class WarehouseExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "仓库编码")
    private String warehouseCode;

    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "仓库类型")
    private String warehouseTypeName;

    @ExcelProperty(value = "仓库容量")
    private BigDecimal warehouseSum;

    @ExcelProperty(value = "可用容量")
    private BigDecimal warehouseUsesum;

    @ExcelProperty(value = "计量单位")
    private String warehouseUnit;

    @ExcelProperty(value = "仓库状态")
    private String warehouseStatus;

    @ExcelProperty(value = "仓库地址")
    private String warehouseAddres;

    @ExcelProperty(value = "联系人")
    private String contacter;

    @ExcelProperty(value = "联系人电话")
    private String contacterPhone;

    @ExcelProperty(value = "备注")
    private String remarks;

    @ExcelProperty(value = "创建人名称")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人名称")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;


}
