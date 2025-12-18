package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式基础信息-BOM表VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelBomPdmGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "应用授权主键")
    private String key;

    private String modelBomId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "物料中类名称-name")
    private String midCategoryName;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "物料颜色")
    private String materialColor;

    @Schema(description = "物料计量单位")
    private String unit;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "物料门幅")
    private String width;

    @Schema(description = "物料克重")
    private String weight;

    @Schema(description = "物料规格型号")
    private String specsType;

    @Schema(description = "escm部位代码")
    private String escmPartCode;

    @Schema(description = "部位代码(字典数据)")
    private String partCode;

    @Schema(description = "使用部位")
    private String usedPart;

    @Schema(description = "材料商(基础数据-客商-主键)")
    private String customerId;

    @Schema(description = "材料商(基础数据-客商-name)")
    private String customerName;

    @Schema(description = "单件用量")
    private BigDecimal oneAmountUsed;

    @Schema(description = "采购开发用量")
    private BigDecimal batchAmountUsed;

    @Schema(description = "松布时间（分钟）")
    private Integer looseFabricTiming;

    @Schema(description = "款式bom颜色集合")
    private List<ModelBomItemGetVo> modelBomItemList;

    private String itemValue;

    @Schema(description = "款式bom item颜色")
    private String itemColour;

    /**
     * 只给前端删除用，其他毫无用处
     */
    private String modelBomItemId;

    @Schema(description = "布种物料通用损耗")
    private BigDecimal generalLoss;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "大类代码")
    private String bigCategoryCode;

    @Schema(description = "料率")
    private BigDecimal rate;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "套装标识类型(字典数据)")
    private String suitType;

    @Schema(description = "套装标识类型名称")
    private String suitTypeName;

    @Schema(description = "可用库存")
    private Integer inventoryNumber;

    @Schema(description = "分配库存")
    private Integer allocationNumber;

    @Schema(description = "商品编码")
    private String commodityCode;

    @Schema(description = "商品编码")
    private String materialTexture;

    @Schema(description = "bom行颜色")
    private Integer rowColorType;

    @Schema(description = "单耗(单件用料)")
    private BigDecimal oneAmountMaterial;

    @Schema(description = "物料成本")
    private BigDecimal cost;

    @Schema(description = "预计用量")
    private BigDecimal expectedQty;

    @Schema(description = "收货数量")
    private BigDecimal deliveryQty;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "收货备注")
    private String deliveryRemark;

    @Schema(description = "出库数量")
    private BigDecimal outboundQty;

    @Schema(description = "剩余数量")
    private BigDecimal surplusQty;

    @Schema(description = "出库备注")
    private String outboundRemark;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;
}
