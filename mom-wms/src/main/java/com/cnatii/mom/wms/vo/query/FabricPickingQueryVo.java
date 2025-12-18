package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料领料单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "面料领料单VO")
public class FabricPickingQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "面料领料单主键")
    private String id;

    @Schema(description = "面料领料单主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "领料单号")
    private String pickingNumber;

    @Schema(description = "出库类型: 1面料领料单")
    private Boolean outType;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "1 自动，0 手动")
    private Boolean orderFrom;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪单号")
    private String cropCode;

        /**
     * 裁次  裁剪指令单过来的
     */
    private Integer cropTimes;


    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private Boolean status;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private List<Integer> statusList;

    @Schema(description = "应用码")
    private BigDecimal appNumber;


    @Schema(description = "裁剪任务单-->尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "批次编码")
    private String batchNo;

    @Schema(description = "领料单汇总主表主键")
    private String fabricPickingHeaderId;

    @Schema(description = "领料单汇总主表主键集合")
    private List<String> fabricPickingHeaderIdList;

    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;
}
