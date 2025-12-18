package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单颜色金额表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "销售订单颜色金额表VO")
@AllArgsConstructor
@NoArgsConstructor
public class OrderColorPriceGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单颜色金额表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "订单主键")
    private String orderId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "金额")
    private BigDecimal price;

    @Schema(description = "货号下的数量合计")
    private Long sumNumber;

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

    @Schema(description = "开发货号")
    private String styleNum;

    @Schema(description = "上传文件ID")
    private String uplid;

    @Schema(description = "行号")
    private String lineId;

    @Schema(description = "销售和分销凭证号")
    private String vbeln;

    @Schema(description = "销售和分销凭证的项目号")
    private String posnr;

    @Schema(description = "确认合同日期")
    private LocalDateTime confirmContractDate;

    @Schema(description = "订单下发颜色")
    private String orderAssignedColor;

    @Schema(description = "要求交期")
    private LocalDateTime requiredDeliveryDate;

    @Schema(description = "合同号")
    private String contractNo;

    @Schema(description = "SCM要求合同日期")
    private LocalDateTime scmRequiredContractDate;

    @Schema(description = "FOB价格")
    private BigDecimal fobPrice;

    @Schema(description = "税率")
    private BigDecimal taxRate;

    @Schema(description = "大概数量")
    private Integer approximateQuantity;

    @Schema(description = "责任方")
    private String responsibleParty;

    @Schema(description = "原因分类")
    private String reasonCategory;

    @Schema(description = "二级供应商")
    private String secondarySupplier;

    @Schema(description = "二选备料数量")
    private Integer secondOptionMaterialQuantity;

    @Schema(description = "销售需求编号")
    private String salesRequirementId;

    @Schema(description = "销售需求行号")
    private String salesRequirementLineNum;

    @Schema(description = "采购单号")
    private String poNumber;

    @Schema(description = "行项目")
    private String lineItem;

    @Schema(description = "面料")
    private String material;

    @Schema(description = "面料确认配套期")
    private String fabricConfirmation;

    @Schema(description = "物料确认配套期")
    private String materialConfirmation;

    @Schema(description = "瓶颈")
    private String bottleneck;

    @Schema(description = "供应商采购主体编码")
    private String supplierProcurementCode;

    @Schema(description = "供应商采购实体")
    private String supplierProcurementEntity;

    @Schema(description = "采购主体代码")
    private String procurementEntityCode;

    @Schema(description = "采购主体")
    private String procurementEntity;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "预估数量")
    private Long estimatedQuantity;

    @Schema(description = "预下单数量")
    private Long preOrderQuantity;

    @Schema(description = "精准数量")
    private Long accurateQuantity;

    @Schema(description = "模糊数量")
    private Integer prospectQuantity;

    @Schema(description = "材料要求配套期")
    private LocalDate materialRequirementMatchingPeriod;

    @Schema(description = "材料配套交货期")
    private LocalDate materialDeliveryPeriod;

    @Schema(description = "成衣厂复材料期")
    private LocalDate garmentFactoryMaterialConfirmationPeriod;

    @Schema(description = "成衣厂复期")
    private LocalDate garmentFactoryConfirmationPeriod;

    @Schema(description = "要求最晚材料配套期")
    private LocalDate latestMaterialMatchingPeriod;

    @Schema(description = "要求需求合同期")
    private LocalDate requiredContractPeriod;

    @Schema(description = "FILASAM")
    private String filasam;

    @Schema(description = "FILA成衣生产周期")
    private String filaGarmentProductionCycle;

    @Schema(description = "FILA生产周期")
    private String filaProductionCycle;

    @Schema(description = "导入主键")
    private String importPrimaryKey;

    @Schema(description = "escm 主键")
    private String escmId;

    @Schema(description = "交货日期")
    private LocalDate deliveryTime;

    @Schema(description = "特殊工艺")
    private String specialProcess;

    @Schema(description = "合计数量")
    private Long sumQuantity;
}
