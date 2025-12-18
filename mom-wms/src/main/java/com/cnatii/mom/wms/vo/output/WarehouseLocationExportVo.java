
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
 * WMS仓储库位表导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class WarehouseLocationExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "库位编号")
    private String locationCode;

    @ExcelProperty(value = "库位名称")
    private String locationName;

    @ExcelProperty(value = "所属库区")
    private String areaName;

    @ExcelProperty(value = "所属仓库")
    private String warehouseName;

    @ExcelProperty(value = "最低库存")
    private BigDecimal minStock;

    @ExcelProperty(value = "最高库存")
    private BigDecimal maxStock;

    @ExcelProperty(value = "计量单位")
    private String locationUnit;

    @ExcelProperty(value = "库位状态")
    private String locationStatus;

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
