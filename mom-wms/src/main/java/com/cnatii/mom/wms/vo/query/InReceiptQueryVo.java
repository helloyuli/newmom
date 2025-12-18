package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS入库单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS入库单主表VO")
public class InReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "入库单id")
    private String id;

    @Schema(description = "入库单id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "收货单主键")
    private String deliveryId;

    @Schema(description = "收货单主键集合")
    private List<String> deliveryIdList;

    @Schema(description = "关联采购订单编号")
    private String procureCode;

    @Schema(description = "关联采购订单批次号")
    private String procureBatchCode;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "收货数量")
    private BigDecimal deliverySum;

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

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "入库单编号")
    private String inReceiptCode;

    @Schema(description = "入库类型")
    private String inReceiptType;

    @Schema(description = "入库数量")
    private BigDecimal inQuantity;

    @Schema(description = "免费入库数量")
    private BigDecimal freeInQuantity;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "库位主键")
    private String locationId;

    @Schema(description = "入库状态")
    private Integer inStatus;

    @Schema(description = "入库时间")
    private LocalDateTime inTime;

    @Schema(description = "入库人")
    private String inUserName;

    @Schema(description = "入库人id")
    private String inUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间区间集合")
    private List<String> createDateList;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "入库时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startInTime;

    @Schema(description = "入库时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endInTime;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "收货单号")
    private String deliveryNo;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "入库时间集合")
    private List<String> inTimeList;

}
