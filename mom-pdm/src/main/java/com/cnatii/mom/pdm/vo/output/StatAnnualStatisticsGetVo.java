package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 研发年度统计中间表VO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "研发年度统计中间表VO")
public class StatAnnualStatisticsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键（雪花算法）")
    private String id;

    @Schema(description = "租户编号")
    private String tenantId;

    @Schema(description = "统计日期（每日快照）")
    private LocalDate statDate;

    @Schema(description = "统计年份")
    private Integer statYear;

    @Schema(description = "累计打样款式数（件）")
    private String samplingStyleCount;

    @Schema(description = "累计打样订单数（个）")
    private String samplingOrderCount;

    @Schema(description = "累计下单样衣数（件）")
    private String orderSampleCount;

    @Schema(description = "累计完成样衣数（件）")
    private String completedSampleCount;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    private String updater;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

}
