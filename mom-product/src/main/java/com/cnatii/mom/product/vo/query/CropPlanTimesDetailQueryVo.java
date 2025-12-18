package com.cnatii.mom.product.vo.query;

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
 * 裁剪计划裁次详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪计划裁次详情表VO")
public class CropPlanTimesDetailQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "裁剪计划裁次详情表主键")
    private String id;

    @Schema(description = "裁剪计划裁次详情表主键列表")
    private List<String> idList;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "指令单序号")
    private Integer instructFormDetailId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "接图张数")
    private Integer imageNum;

    @Schema(description = "唛架配比")
    private Integer sizeMarker;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起" , example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止" , example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "工作指令单裁剪信息设置表主键")
    private String instructFormCropInfoId;

    @Schema(description = "工作指令单关联的顺序号")
    private String sortNumber;

    @Schema(description = "A布顺序号以及对应件数")
    private String sortQuality;

    @Schema(description = "yd码")
    private BigDecimal ydYard;
}
