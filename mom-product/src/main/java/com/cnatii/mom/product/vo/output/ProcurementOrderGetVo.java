package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购销售订单VO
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
@Schema(description = "采购销售订单VO")
public class ProcurementOrderGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购销售订单表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "销售订单表主键")
    private String productOrderId;

    @Schema(description = "销售订单号")
    private String orderNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)")
    private Integer approvalStatus;

    @Schema(description = "审核状态中文")
    private String approvalStatusName;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "针梭织name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "大货成衣厂")
    private String developDictionaryDetailName;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "订单数量")
    private Long orderQuality;

    @Schema(description = "订单批次中文")
    private String orderBatchName;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "计件单位")
    private String orderUnitName;

    @Schema(description = "销售类型中文")
    private String saleTypeName;

    @Schema(description = "订单属性中文")
    private String orderAttributeName;

    @Schema(description = "入库仓库中文")
    private String warehouseName;

    @Schema(description = "业务板块")
    private String businessPieceName;

    @Schema(description = "系列")
    private String seriesName;

    @Schema(description = "故事包")
    private String storyPack;

    @Schema(description = "客户名称中文")
    private String customerName;

    @Schema(description = "下单时间")
    private LocalDate orderTime;

    @Schema(description = "来源")
    private String source;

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

    @Schema(description = "联查条件")
    private String selectParam;

    @Schema(description = "审批意见")
    private String approvalReason;

    @Schema(description = "按钮是否可用(0:显示编辑,作废按钮 1:显示编辑 2.重构 3:无按钮)")
    private Integer btnsStatus;
}
