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
 * WMS收货单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS收货单主表VO")
public class DeliveryReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "收货单id")
    private String id;

    @Schema(description = "收货单id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "收货单号")
    private String deliveryNo;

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

    @Schema(description = "收货状态(1:已收货|0:待收货)")
    private Boolean deliveryStatus;

    @Schema(description = "检验状态(1:合格2:不合格3:让步接收)")
    private Integer qualityStatus;

    @Schema(description = "处理方式")
    private String qualityDispose;

    @Schema(description = "是否松布(1:是 0:否)")
    private Boolean relaxClothStatus;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;

    @Schema(description = "收货人")
    private String deliveryUser;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "确认收货按钮状态(1:可用 0:不可用)")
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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "发货人")
    private String deliveryShipper;

    @Schema(description = "发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "发货单id集合")
    private List<String> shippingOrderIdList;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    @Schema(description = "栈板管理收货状态(0-待收货 1-已收货 2-部分收货)")
    private Integer palletStatus;

    @Schema(description = "栈板管理分配状态(0-待分配 1-已分配 )")
    private Integer allocationStatus;

    @Schema(description = "栈板编号")
    private String palletNumber;

    @Schema(description = "栈板分配人")
    private String allocationPersonnel;

    @Schema(description = "栈板分配时间")
    private LocalDateTime allocationTime;

    @Schema(description = "是否为栈板分配查询(1-是,0-否)")
    private String palletFlag;

    @Schema(description = "到货日期集合")
    private List<String> arrivalDateList;
}
