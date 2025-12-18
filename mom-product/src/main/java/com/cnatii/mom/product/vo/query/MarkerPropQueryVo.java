package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.product.vo.output.MarkerPropGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架配比主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架配比主表VO")
public class MarkerPropQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "唛架配比主表主键")
    private String id;

    @Schema(description = "唛架配比主表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "面料名称")
    private String fabricName;

    @Schema(description = "面料编号")
    private String fabricCode;

    @Schema(description = "面料颜色")
    private String fabricColor;

    @Schema(description = "幅宽")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    private BigDecimal fabricWeight;

    @Schema(description = "采购")
    private BigDecimal fabricProcure;

    @Schema(description = "实耗")
    private BigDecimal fabricUse;

    @Schema(description = "损耗")
    private BigDecimal fabricLoss;

    @Schema(description = "单位")
    private String fabricUnit;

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

    @Schema(description = "唛架批次")
    private String batchId;

    @Schema(description = "部位")
    private String component;

    @Schema(description = "裁剪单号")
    private String cropPlanId;

    @Schema(description = "裁剪单裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "目标款式id")
    private String targetStyleId;

    @Schema(description = "目标款式批次id")
    private String targetBatchId;

    @Schema(description = "目标款式货号")
    private String targetArticleNo;

    @Schema(description = "唛架配比复制提交列表")
    private List<MarkerPropAddDto> markerPropCopyList;
}
