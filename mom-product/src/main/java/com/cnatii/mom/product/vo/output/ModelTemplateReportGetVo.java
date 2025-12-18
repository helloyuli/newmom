package com.cnatii.mom.product.vo.output;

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
 * 模板报表返回结果VO
 * </p>
 *
 * @author WangY
 * @since 2025-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "模板报表返回结果VO")
public class ModelTemplateReportGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "月份")
    private String month;

    // 临时字段：创建人，用于查询班组信息（Biz层使用）
    @Schema(description = "创建人", hidden = true)
    private transient String creator;

    // 临时字段：模板ID，用于查询明细数据（仅DAO层使用）
    @Schema(description = "模板ID", hidden = true)
    private transient String templateId;

    @Schema(description = "班组")
    private String teamName;

    @Schema(description = "单数")
    private Integer orderCount;

    @Schema(description = "模板数量")
    private Long templateCount;

    @Schema(description = "回收")
    private Long returnCount;

    @Schema(description = "平均克重")
    private Double avgWeight;

    @Schema(description = "回收次数")
    private Integer returnTimes;

    // 跨行合并配置字段（前端使用）
    @Schema(description = "月份跨行合并配置", hidden = true)
    private transient Object monthCellConfig;

    @Schema(description = "班组跨行合并配置", hidden = true)
    private transient Object teamNameCellConfig;

    @Schema(description = "单数跨行合并配置", hidden = true)
    private transient Object orderCountCellConfig;

    @Schema(description = "模板数量跨行合并配置", hidden = true)
    private transient Object templateCountCellConfig;

    @Schema(description = "回收跨行合并配置", hidden = true)
    private transient Object returnCountCellConfig;

    @Schema(description = "平均克重跨行合并配置", hidden = true)
    private transient Object avgWeightCellConfig;

    @Schema(description = "回收次数跨行合并配置", hidden = true)
    private transient Object returnTimesCellConfig;
}
