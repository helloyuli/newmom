package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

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
@Schema(description = "更新产前计划-尺码VO")
public class PrePlanSizePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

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

    @Schema(description = "其他数量")
    private Integer otherNum;

    @Schema(description = "备注")
    private String memo;

}
