package com.cnatii.mom.product.vo.query;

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
 * 产前计划-尺码VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前计划-尺码VO")
public class PrePlanSizeQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "产前任务id")
    private String preJobId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colorDetail;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "封样数量")
    private Integer sealedSampleNum;

    @Schema(description = "培训样/技转样数量")
    private Integer trainingSampleNum;

    @Schema(description = "产前样数量")
    private Integer preProductSampleNum;

    @Schema(description = "内检数量")
    private Integer internalInspectNum;

    @Schema(description = "外检数量")
    private Integer externalInspectNum;

    @Schema(description = "汇总数量")
    private Integer sumNum;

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

    @Schema(description = "款号品名组合字段")
    private String modelCodeClassifyName;

}
