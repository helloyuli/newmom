package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 仓库维护表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "仓库维护表VO")
public class WarehouseGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "仓库编码")
    @ExcelProperty(value = "仓库编码", order = 1)
    private String warehouseCode;

    @Schema(description = "仓库名称")
    @ExcelProperty(value = "仓库编码", order = 2)
    private String warehouseName;

    @Schema(description = "仓库容量")
    @ExcelProperty(value = "仓库容量", order = 3)
    private String warehouseCapacity;

    @Schema(description = "可用容量")
    @ExcelProperty(value = "可用容量", order = 4)
    private String availableCapacity;

    @Schema(description = "单位编码")
    private String unitCode;

    @Schema(description = "单位名称")
    @ExcelProperty(value = "计量单位", order = 5)
    private String unitName;

    @Schema(description = "状态(1-启用,0-禁用)")
    private Boolean status;

    @Schema(description = "状态(1-启用,0-禁用)")
    @ExcelProperty(value = "状态", order = 5)
    private String statusName;

    @Schema(description = "仓库地址")
    @ExcelProperty(value = "仓库地址", order = 6)
    private String warehouseAddress;

    @Schema(description = "联系人")
    @ExcelProperty(value = "联系人", order = 7)
    private String contactPerson;

    @Schema(description = "联系电话")
    @ExcelProperty(value = "联系电话", order = 8)
    private String tel;

    @Schema(description = "备注")
    @ExcelProperty(value = "备注", order = 9)
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty(value = "创建人", order = 10)
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "创建日期", order = 11)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    @ExcelProperty(value = "更新人", order = 12)
    private String updateName;

    @Schema(description = "修改时间")
    @ExcelProperty(value = "更新日期", order = 13)
    private LocalDateTime updateTime;


}
