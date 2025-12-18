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
 * 库区维护表VO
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
@Schema(description = "库区维护表VO")
public class WarehouseAreaGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    /**
     * 仓库名称
     */
    @Schema(description = "仓库名称")
    @ExcelProperty(value = "所属仓库", order = 3)
    private String warehouseName;

    @Schema(description = "库区编码")
    @ExcelProperty(value = "库区编号", order = 1)
    private String areaCode;

    @Schema(description = "库区名称")
    @ExcelProperty(value = "库区名称", order = 2)
    private String areaName;

    @Schema(description = "库区类型(0-拣货区,1-备料区)")
    private Byte areaType;
    private String areaTypeName;

    @Schema(description = "状态(0-禁用,1-启用)")
    private Boolean status;

    @Schema(description = "状态(0-禁用,1-启用)")
    @ExcelProperty(value = "状态", order = 4)
    private String statusName;

    @Schema(description = "备注")
    @ExcelProperty(value = "备注", order = 5)
    private String memo;

    @Schema(description = "二维码图片地址")
    private String imgUrl;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty(value = "创建人", order = 6)
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "创建日期", order = 7)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    @ExcelProperty(value = "更新人", order = 8)
    private String updateName;

    @Schema(description = "修改时间")
    @ExcelProperty(value = "更新日期", order = 9)
    private LocalDateTime updateTime;

    @Schema(description = "二维码Code")
    private String qrCode;

}
