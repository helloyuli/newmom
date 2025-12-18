package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 成品仓出货计划表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "成品仓出货计划表VO")
public class FinishedShipmentPlanQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号-模糊")
    private String likeModelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号-模糊")
    private String likeArticleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "采购订单号-模糊")
    private String likePoNum;

    @Schema(description = "行号")
    private String rowNo;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "应季属性")
    private String quarterlyAttribute;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "计划入库日期")
    private LocalDate plannedReceiptDate;

    @Schema(description = "计划入库量")
    private Integer plannedReceiptQuantity;

    @Schema(description = "计划出库日期")
    private LocalDate plannedDeliveryDate;

    @Schema(description = "物料确认状态(1入库|0不入库)")
    private Boolean materialPersonStatus;

    @Schema(description = "完成状态(0未完成|1已完成)")
    private Boolean finishStatus;

    @Schema(description = "出库数量")
    private Integer deliveryQuantity;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
