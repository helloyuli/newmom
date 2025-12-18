package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购申请VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "采购申请VO")
public class PurchaseRequestGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "采购申请主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "采购申请单号")
    private String requestNumber;

    @Schema(description = "待采购订单主键")
    private String procurementOrderId;

    @Schema(description = "采购订单编号")
    private String purchaseNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "材料厂")
    private String materialsFactory;

    @Schema(description = "申请人")
    private String applicantName;

    @Schema(description = "申请时间")
    private LocalDateTime applicationTime;

    @Schema(description = "状态(1:待审批 2:通过 3:已取消 4:驳回)")
    private Integer requestStatus;

    @Schema(description = "状态中文名(1:待审批 2:通过 3:已取消 4:驳回)")
    private String requestStatusName;

    @Schema(description = "驳回原因")
    private String rejectRemark;

    @Schema(description = "审批流按钮是否可用(0:显示取消按钮 1:显示通过，驳回按钮 2:不显示通过，驳回按钮)")
    private Integer btnsStatus;

    @Schema(description = "联查条件")
    private String selectParam;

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

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "申请类型(0:普通 1:让步接收)")
    private Integer requestType;

    @Schema(description = "让步接收检验id")
    private String qualityId;

    @Schema(description = "申请类型(0:普通 1:让步接收)")
    private String requestTypeName;

    @Schema(description = "旧的采购订单信息")
    private List<PurchaseOrderDetailViewDto> oldPurchaseOrderDetailViewDtos;

    @Schema(description = "收货数量")
    private BigDecimal deliverySum;

    @Schema(description = "外观检验结果Name(1:合格2:不合格3:让步接收)")
    private String appearanceQualityResultName;

    @Schema(description = "预估损耗比例%")
    private BigDecimal estimatedLossRatio;

    @Schema(description = "预估补损数量")
    private BigDecimal estimatedLossQuantity;

    @Schema(description = "异常描述")
    private String abnormalDescription;

    @Schema(description = "外观检验处理方式")
    private String appearanceQualityDispose;

    @Schema(description = "实际补损数量")
    private BigDecimal actualLossQuantity;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "商品编号")
    private String productCode;

    @Schema(description = "物料编号")
    private String materialNo;

    @Schema(description = "材料名称")
    private String materialName;

    @Schema(description = "下单数")
    private BigDecimal orderConverNumber;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "备注")
    private String memo;
}
