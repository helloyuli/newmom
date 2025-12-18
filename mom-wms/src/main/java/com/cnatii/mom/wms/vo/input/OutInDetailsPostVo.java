package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 出入库明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增出入库明细VO")
public class OutInDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "仓库id")
    @NotBlank(message = "仓库id不能为空")
    private String warehouseId;

    @Schema(description = "库区id")
    @NotBlank(message = "库区id不能为空")
    private String warehouseAreaId;

    @Schema(description = "库位id")
    @NotBlank(message = "库位id不能为空")
    private String warehouseLocationId;

    @Schema(description = "操作数量")
    @NotNull(message = "操作数量不能为空")
    private BigDecimal operationsQuantity;

    @Schema(description = "出入库标识(0:入库 1:出库)")
    @NotNull(message = "出入库标识(0:入库 1:出库)不能为空")
    private Integer inoutStatus;

    @Schema(description = "出入库类型(数据字典)")
    @NotBlank(message = "出入库类型(数据字典)不能为空")
    private String inoutReceiptType;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String dyelot;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "门幅")
    @NotBlank(message = "门幅不能为空")
    private String width;

    @Schema(description = "克重")
    @NotNull(message = "克重不能为空")
    private String gram;

    @Schema(description = "包装信息")
    @NotBlank(message = "包装信息不能为空")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    @NotBlank(message = "等级(ABCD)不能为空")
    private String grade;

    @Schema(description = "单位")
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    @NotBlank(message = "供应商名称不能为空")
    private String customer;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "库存详细id")
    private String stockDetailsReceiptId;


}
