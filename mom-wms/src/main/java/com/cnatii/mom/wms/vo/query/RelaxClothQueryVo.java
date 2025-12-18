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
 * WMS松布管理VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS松布管理VO")
public class RelaxClothQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "松布管理id")
    private String id;

    @Schema(description = "松布管理id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "出库单ID")
    private String outReceiptId;

    @Schema(description = "领料单明细主键")
    private String fabricPickingDetailId;

    @Schema(description = "松布单号")
    private String relaxClothCode;

    @Schema(description = "关联裁剪计划单号")
    private String cropCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "松布状态(0:未松布 1:已松布 2:未完成)")
    private Integer relaxClothResultStatus;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "应用码数")
    private BigDecimal appNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "时间查询区间集合")
    private List<String> relaxClothStartTimeList;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "状态(0:未完成 1:已完成 2:松布中)")
    private Integer completedStatus;

    @Schema(description = "发货详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "松布日期")
    private LocalDateTime relaxClothTime;

    @Schema(description = "松布未完成原因")
    private String reason;

    @Schema(description = "松布主表id")
    private String relaxClothId;
}
