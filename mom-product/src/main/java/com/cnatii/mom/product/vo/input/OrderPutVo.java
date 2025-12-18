package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新销售订单表VO")
public class OrderPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单表主键")
    @NotBlank(message = "销售订单表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "销售订单号")
    private String orderNumber;

    @Schema(description = "来源订单号")
    private String sourceNumber;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "订单属性")
    private String orderAttribute;

    @Schema(description = "销售类型")
    private String saleType;

    @Schema(description = "入库仓库")
    private String warehouseId;

    @Schema(description = "客户名称")
    private String customerId;

    @Schema(description = "送达方名称")
    private String serviceCustomerId;

    @Schema(description = "需求合同交期")
    private LocalDate deliveryTime;

    @Schema(description = "工厂交付日期")
    private LocalDate factoryDeliveryTime;

    @Schema(description = "下单时间")
    private LocalDate orderTime;

    @Schema(description = "是否免费")
    private Boolean freeFlag;

    @Schema(description = "客户参考")
    private String customerExample;

    @Schema(description = "计件单位")
    private String orderUnit;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;


    @Schema(description = "订单属性中文")
    private String orderAttributeName;

    @Schema(description = "销售类型中文")
    private String saleTypeName;

    @Schema(description = "入库仓库中文")
    private String warehouseName;

    @Schema(description = "客户名称中文")
    private String customerName;

    @Schema(description = "送达方中文")
    private String serviceCustomerName;

    @Schema(description = "动态尺码表格")
    private transient Object trendsTable;

    @Schema(description = "单位名称")
    private String orderUnitName;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "订单批次")
    private String orderBatch;

    @Schema(description = "订单批次中文")
    private String orderBatchName;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "采购订单行项目号")
    private String poPackage;

    @Schema(description = "销售需求号")
    private String saleNum;

    @Schema(description = "销售需求行项目号")
    private String salePackage;

    @Schema(description = "大货款号")
    private String larStyleNo;

    @Schema(description = "大货成衣厂")
    private String larFactory;

    @Schema(description = "下单数量")
    private Integer totalQuantity;

    @Schema(description = "模糊数量")
    private Integer prospectQuantity;

    @Schema(description = "预下单数量")
    private Integer preQty;

    @Schema(description = "合同号")
    private String contractNo;

    @Schema(description = "确认合同状态")
    private Boolean checkContract;

    @Schema(description = "确认合同人")
    private String checkContractUser;

    @Schema(description = "确认合同日期")
    private LocalDateTime checkContractDate;

    @Schema(description = "确认合同期")
    private LocalDateTime confirmContractDate;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "订单名称")
    private String orderName;
}
