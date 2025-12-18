package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * pdm物料档案VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "pdm物料档案VO")
public class MaterialGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "物料档案主键")
    private String id;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "物料id")
    private String dataMaterialId;

    @Schema(description = "物料代码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "供应商主键")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "库存数量")
    private Integer inventoryNumber;

    @Schema(description = "当前库存+单位名称拼接")
    private String inventoryAndUnit;

    @Schema(description = "可用库存数量")
    private Integer usableStock;

    @Schema(description = "可用库存+单位名称拼接")
    private String usableStockAndUnit;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "计量单位名称")
    private String unitName;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "规格")
    private String specs;


    @Schema(description = "入库来源类型(1-采购入库 5-其他)")
    private Integer sourceType;

    @Schema(description = "入库来源类型(1-采购入库 5-其他)")
    private String sourceTypeName;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "备注")
    private String memo;


    @Schema(description = "领料人")
    private String picker;
    @Schema(description = "出库数量")
    private Integer outboundNumber;
    @Schema(description = "领料出库时间")
    private LocalDateTime outboundDateTime;


    @Schema(description = "物料信息")
    private transient Object materialInfo;


    @Schema(description = "入库信息")
    private transient Object warehousingInfo;

    @Schema(description = "领料信息")
    private transient Object pickingInfo;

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


    @Schema(description = "功能性")
    private String functionality;

    @Schema(description = "后整理")
    private String fabricFinish;

    @Schema(description = "阶段")
    private String stageDetailCode;

    @Schema(description = "阶段name")
    private String stageDetailCodeName;

    @Schema(description = "业务板块")
    private String businessPieceName;

    @Schema(description = "使用款式")
    private String modelCodeJoin;

    /**
     * 防止查询唯一方便(用库表后期数据多方便)
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private String combinationSummary;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "针梭织名称")
    private String knitWovenName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;
}
