package com.cnatii.mom.common.product.dto.view;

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
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelBomViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 款式基础信息-BOM表主键
     */
    private String modelBomId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式色域主键
     */
    private String modelColourGroupId;

    /**
     * 色域货号
     */
    private String colourArticleNo;

    /**
     * 颜色信息(bom手动填写)
     */
    private String itemColour;

    /**
     * 基础数据物料主键
     */
    private String materialId;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;
    
    /**
     * 商品编码 材料纹理
     */
    private String materialTexture;

    /**
     * 物料颜色
     */
    private String materialColor;

    /**
     * 中类名称
     */
    private String midCategoryName;

    /**
     * 物料计量单位
     */
    private String unit;

    /**
     * 采购单位
     */
    private String purchaseUnit;

    /**
     * 物料门幅
     */
    private String width;

    /**
     * 物料克重
     */
    private String weight;

    /**
     * 物料规格型号
     */
    private String specsType;

    /**
     * escm部位代码
     */
    private String escmPartCode;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 使用部位
     */
    private String usedPart;

    /**
     * 材料商(基础数据-客商-主键)
     */
    private String customerId;

    /**
     * 材料商-name
     */
    private String customerName;

    /**
     * 材料商简称
     */
    private String simpleName;

    /**
     * 单件用量
     */
    private BigDecimal oneAmountUsed;

    /**
     * 采购开发用量
     */
    private BigDecimal batchAmountUsed;

    /**
     * 松布时间（分钟）
     */
    private Integer looseFabricTiming;

    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * 大类代码
     */
    private String bigCategoryCode;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 款式bom颜色集合
     */
    private List<ModelBomItemViewDto> modelBomItemList;

    /**
     * 颜色信息
     */
    private String itemValue;


    /**
     * 只给前端删除用，其他毫无用处
     */
    private String modelBomItemId;

    /**
     * 布种物料通用损耗
     */
    private BigDecimal generalLoss;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 未拆分套装货号
     */
    private String oldArticleNo;

    /**
     * 款式色域主键
     */
    private String modelColorGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 料率
     */
    private BigDecimal rate;

    /**
     * 备注
     */
    private String memo;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 套装标识类型(字典数据)
     */
    private String suitType;

    /**
     * 套装标识类型名称
     */
    private String suitTypeName;

    /**
     * 分配库存
     */
    private Integer allocationNumber;

    /**
     * 商品编码
     */
    private String commodityCode;

    /**
     * 数据行号，无实际意义
     */
    private Integer rowNo;

    /**
     * 面料功能性
     */
    private String fabricFunctionality;

    /**
     * 面料后整理
     */
    private String fabricFinish;

    /**
     * 材料使用说明
     */
    private String materialsDesc;

    /**
     * 套装标识类型(字典数据)
     */
    private List<String> suitTypeList;

    /**
     * 套装标识类型(字典数据)
     */
    private List<String> suitTypeNameList;

    /**
     * bom行颜色
     */
    private Integer rowColorType;

    /**
     * 单耗(单件用料)
     */
    private BigDecimal oneAmountMaterial;

    /**
     * 物料成本
     */
    private BigDecimal cost;

    /**
     * 预计用量
     */
    private BigDecimal expectedQty;

    /**
     * 收货数量
     */
    private BigDecimal deliveryQty;

    /**
     * 收货日期
     */
    private LocalDate deliveryDate;

    /**
     * 收货备注
     */
    private String deliveryRemark;

    /**
     * 出库数量
     */
    private BigDecimal outboundQty;

    /**
     * 剩余数量
     */
    private BigDecimal surplusQty;

    /**
     * 出库备注
     */
    private String outboundRemark;

    /**
     * 同步SAP标志(0-未同步,1-已同步)
     */
    private Integer syncSapFlag;


    /**
     * 默认是
     * bom布种齐套设置状态(0-否 1-是)
     */
    private Boolean kittingSettingStatus;

    /**
     * 默认是
     * bom布种齐套设置状态(0-否 1-是)
     */
    private String kittingSettingStatusName;
}
