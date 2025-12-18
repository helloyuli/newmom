package com.cnatii.mom.wms.vo.output;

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
@Schema(description = "出入库明细VO")
public class OutInDetailsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "出入库明细id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "仓库id")
    private String warehouseId;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "库区id")
    private String warehouseAreaId;

    @Schema(description = "库区名称")
    private String warehouseAreaName;

    @Schema(description = "库位id")
    private String warehouseLocationId;

    @Schema(description = "库位名称")
    private String warehouseLocationName;

    @Schema(description = "操作数量")
    private BigDecimal operationsQuantity;

    @Schema(description = "出入库标识(0:入库 1:出库)")
    private Integer inoutStatus;

    @Schema(description = "出入库标识Name")
    private String inoutStatusName;

    @Schema(description = "出入库类型(数据字典)")
    private String inoutReceiptType;

    @Schema(description = "出入库类型(数据字典)Name")
    private String inoutReceiptTypeName;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "缸号")
    private String dyelot;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "包装信息")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    private String grade;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "库存详细id")
    private String stockDetailsReceiptId;


}
