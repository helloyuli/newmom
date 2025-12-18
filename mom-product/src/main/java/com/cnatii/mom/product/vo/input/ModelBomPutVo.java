package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式基础信息-BOM表VO")
public class ModelBomPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
//    @NotBlank(message = "应用授权主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "escm部位代码")
    private String escmPartCode;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "使用部位")
    private String usedPart;

    @Schema(description = "材料商(基础数据-客商-主键)")
    private String customerId;

    @Schema(description = "单件用量")
    private BigDecimal oneAmountUsed;

    @Schema(description = "采购开发用量")
    private BigDecimal batchAmountUsed;

    @Schema(description = "松布时间（分钟）")
    private Integer looseFabricTiming;

//    @Schema(description = "创建人")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;

    @Schema(description = "bom颜色集合")
    private List<ModelBomItemPutVo> modelBomItemList;

    /**
     * 布种物料通用损耗
     */
    @Schema(description = "布种物料通用损耗")
    private BigDecimal generalLoss;


    /**
     * 物料计量单位
     */
    @Schema(description = "物料计量单位")
    private String unit;

    /**
     * 物料门幅
     */
    @Schema(description = "物料门幅")
    private String width;

    /**
     * 物料克重
     */
    @Schema(description = "物料克重")
    private String weight;

    /**
     * 大类名称
     * */
    @Schema(description = "大类名称")
    private String bigCategoryName;


    /**
     * 大类代码
     * */
    @Schema(description = "大类代码")
    private String bigCategoryCode;


    @Schema(description = "货号")
    private String articleNo;


    @Schema(description = "颜色信息(bom手动填写)")
    private String itemColour;

//    @Schema(description = "每单位用量")
//    private BigDecimal perUnitUsage;
//
//    @Schema(description = "用量单位")
//    private String unitMeasure;

    @Schema(description = "料率")
    private BigDecimal rate;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "物料规格型号")
    private String specsType;


    @Schema(description = "套装标识类型(字典数据)")
    private List<String> suitTypeList;
    @Schema(description = "套装标识类型(字典数据)")
    private List<String> suitTypeNameList;


    @Schema(description = "套装标识类型(字典数据)")
    private String suitType;

    @Schema(description = "套装标识类型名称")
    private String suitTypeName;

    @Schema(description = "分配库存")
    private Integer allocationNumber;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "材料使用说明")
    private String materialsDesc;

    @Schema(description = "bom行颜色")
    private Integer rowColorType;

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


    /**
     * 默认是
     * bom布种齐套设置状态(0-否 1-是)
     */
    private Boolean kittingSettingStatus;

    /**
     * bom布种其他设置列表
     */
    private List<ModelBomPutVo> modelBomUpdateList;
}
