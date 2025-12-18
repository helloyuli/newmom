package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 线用量核算VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线用量核算VO")
public class LineUsageSummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "线名称")
    private String lineName;

    @Schema(description = "线颜色")
    private String lineColour;

    @Schema(description = "线现用量")
    private BigDecimal currentDosage;

    @Schema(description = "线原用量")
    private BigDecimal originalDosage;

    @Schema(description = "减少比例（小数形式，如0.25表示25%）")
    private BigDecimal reduceProportion;

    @Schema(description = "增加量")
    private BigDecimal increasingAmount;

    @Schema(description = "报采购量")
    private BigDecimal purchaseQuantity;

    @Schema(description = "审核状态：1-待审核 2-审核通过 3-审核驳回")
    private Integer auditStatus;

    @Schema(description = "审核状态：1-待审核 2-审核通过 3-审核驳回")
    private String auditStatusName;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
