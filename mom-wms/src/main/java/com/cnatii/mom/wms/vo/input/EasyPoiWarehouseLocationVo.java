package com.cnatii.mom.wms.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 库位导入对象
 *
 * @author leon
 * @date 2024/04/12
 */
@Data
public class EasyPoiWarehouseLocationVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "库位名称")
    @NotBlank(message = "库位名称不能为空")
    private String locationName;

    @Excel(name = "库位名称")
    @NotBlank(message = "所属库区不能为空")
    private String areaId;

    @Excel(name = "所属仓库")
    @NotBlank(message = "所属仓库")
    private String warehouseId;

    @Excel(name = "最低库存")
    private BigDecimal minStock;

    @Excel(name = "最高库存")
    private BigDecimal maxStock;

    @Excel(name =  "计量单位")
    private String locationUnit;

    @Excel(name = "库位状态(1:启用 0:禁用)")
    @NotNull(message = "库位状态(1:启用 0:禁用)不能为空")
    private Boolean locationStatus;

    @Excel(name = "备注")
    private String remarks;

    @Excel(name = "创建人")
    private String creator;

    @Excel(name = "创建人名称")
    private String createName;

    @Excel(name = "修改人")
    private String updater;

    @Excel(name = "修改人名称")
    private String updateName;

}
