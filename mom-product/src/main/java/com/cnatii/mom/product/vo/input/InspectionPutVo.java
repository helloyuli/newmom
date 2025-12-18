package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 巡检管理主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新巡检管理主表VO")
public class InspectionPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "巡检管理主键")
    @NotBlank(message = "巡检管理主键不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "巡检单号")
    private String inspectionNumber;

    @Schema(description = "班组id")
    private String lineId;

    @Schema(description = "检验类型(数据来源:数据字典)")
    private String inspectionTypeCode;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "检验尺码")
    private String sizeName;

    @Schema(description = "结果裁定")
    private String resultRuling;

    @Schema(description = "检验结果")
    private String inspectionResults;

    @Schema(description = "改善建议")
    private String recommendation;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "巡检明细信息集合")
    private List<InspectionDetailsPutVo> inspectionDetails;
}
