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
import java.time.LocalDateTime;

/**
 * <p>
 * WMS仓储库区表导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class WarehouseAreaExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "库区编号")
    private String areaCode;

    @ExcelProperty(value = "库区名称")
    private String areaName;

    @ExcelProperty(value = "库区类型")
    private String areaTypeName;

    @ExcelProperty(value = "库区状态")
    private String areaStatusName;

    @ExcelProperty(value = "所属仓库")
    private String warehouseName;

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
