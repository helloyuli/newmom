package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS出库单VO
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
public class OutReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "出库单id")
    private String id;

    @Schema(description = "出库单id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "出库单编号")
    private String outReceiptCode;

    @Schema(description = "出库类型")
    private String outReceiptType;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "库位主键")
    private String locationId;

    @Schema(description = "松布状态(0:未松布 1:已松布 2:未完成)")
    private Integer relaxClothResultStatus;

    @Schema(description = "出库状态")
    private Boolean outStatus;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    private BigDecimal outQuantity;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "出库人")
    private String outUser;

    @Schema(description = "出库时间")
    private LocalDateTime outTime;

    @Schema(description = "出库时间列表")
    private List<String> outTimeList;

    @Schema(description = "出库人id")
    private String outUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "出库时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startOutTime;

    @Schema(description = "出库时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endOutTime;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "面料领料单id")
    private String fabricPickingId;

    @Schema(description = "裁剪指令单id")
    private String instructFormId;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "领料单汇总主表主键")
    private String fabricPickingHeaderId;

    @Schema(description = "卷号")
    private String volumeNumber;
}
