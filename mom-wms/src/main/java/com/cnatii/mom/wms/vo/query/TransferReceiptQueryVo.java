package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 物料调拨单VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "物料调拨单VO")
public class TransferReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "物料调拨单id")
    private String id;

    @Schema(description = "物料调拨单id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "调出物料库存id")
    private String stockDetailsReceiptId;

    @Schema(description = "调拨单编号")
    private String transferOrderNumber;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "调拨数量")
    private BigDecimal transferQuantity;

    @Schema(description = "调拨款号")
    private String transferModelCode;

    @Schema(description = "调拨货号")
    private String transferArticleNo;

    @Schema(description = "调拨审核状态(0:待审核 1:已审核)")
    private Integer transferStatus;

    @Schema(description = "调拨审核结果(0:不通过 1:通过)")
    private Integer transferResult;

    @Schema(description = "审核人")
    private String reviewedBy;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核时间区间集合")
    private List<String> auditTimeList;

    @Schema(description = "备注")
    private String remarks;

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
