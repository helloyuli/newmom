package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "销售订单表VO")
@AllArgsConstructor
@NoArgsConstructor
public class OrderGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "销售订单号")
    private String orderNumber;

    @Schema(description = "待采购订单主键")
    private String procurementOrderId;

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
    
    @Schema(description = "工厂交期")
    private LocalDate factoryDeliveryTime;

    @Schema(description = "下单时间")
    private LocalDate orderTime;

    @Schema(description = "是否免费")
    private Boolean freeFlag;

    @Schema(description = "是否免费名称")
    private String freeFlagName;

    @Schema(description = "客户参考")
    private String customerExample;

    @Schema(description = "计件单位")
    private String orderUnit;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)")
    private String approvalStatus;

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

    @Schema(description = "单位名称")
    private String orderUnitName;

    @Schema(description = "动态尺码表格")
    private transient Object trendsTable;

    @Schema(description = "动态尺码表格")
    private transient Object trendsDetailTable;

    @Schema(description = "订单数量")
    private Long orderQuality;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

//    @Schema(description = "图片")
//    private String image;

    @Schema(description = "图片列表")
    private List<String> imgUrlList;

    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "系列")
    private String seriesName;

    @Schema(description = "业务板块")
    private String businessPieceName;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "选择的款式详情")
    private List<ModelGetVo> modelList;

    @Schema(description = "货号明细")
    private List<OrderColorPriceGetVo> priceList;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "主题")
    private String topicName;

    @Schema(description = "故事包")
    private String storyPack;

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


    @Schema(description = "国家编码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "该订单是否展示编辑 1:可以；0:不可以")
    private Integer btnsStatus;

    @Schema(description = "开放日期")
    private LocalDateTime openDate;

    @Schema(description = "审核状态")
    private Boolean auditStatus;

    @Schema(description = "审核状态名称")
    private String auditStatusName;

    @Schema(description = "订单审核人")
    private String auditor;

    @Schema(description = "订单审核人名称")
    private String auditName;

    @Schema(description = "订单审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "生产订单号")
    private String productNumber;

    @Schema(description = "开发款号")
    private String developmentStyleNo;

    @Schema(description = "吊牌品名")
    private String itemName;

    @Schema(description = "开发成品供应商")
    private String finishedProductSupplier;

    @Schema(description = "快反类型")
    private String quickResponseType;

    @Schema(description = "sap业务类型")
    private String sapBusinessType;

    @Schema(description = "赛事")
    private String game;

    @Schema(description = "计划业务类型")
    private String planBusinessCategory;

    @Schema(description = "应季类型")
    private String seasonalType;

    @Schema(description = "上市波段")
    private String launchWave;

    @Schema(description = "子系列")
    private String subSeries;

    @Schema(description = "ESCM ID")
    private String escmId;

    @Schema(description = "短出数")
    private Integer shortage;

    @Schema(description = "订单名称")
    private String orderName;
}
