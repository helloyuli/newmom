package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单关联国家VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单关联国家VO")
public class ProductionOrderCountryInfoGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "生产订单主键")
    private String productionOrderId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品类主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "订单数量")
    private Long orderCount;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据业务板块-名称")
    private String businessPieceName;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "系列名称")
    private String seriesName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "翻单状态(0-否,1-是)")
    private Integer replicationStatus;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "最后订单批次")
    private String lastOrderBatch;

    @Schema(description = "最后订单批次名称(当前阶段)")
    private String lastOrderBatchName;

    @Schema(description = "需求合同交期")
    private LocalDate deliveryTime;

    @Schema(description = "销售和分销凭证号（SAP销售订单）")
    private String vbeln;

    @Schema(description = "销售和分销凭证的项目号")
    private String posnr;

    @Schema(description = "订单唯一性标识")
    private String orderUnique;

    @Schema(description = "同步状态(0未同步|1已同步)")
    private Boolean syncStatus;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
