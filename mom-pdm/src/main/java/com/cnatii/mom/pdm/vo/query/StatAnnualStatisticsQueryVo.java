package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
public class StatAnnualStatisticsQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "年份（可选，默认当年）")
    private Integer year;

    @Schema(description = "创建时间起", example = "2025-01-01 00:00:00")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-12-31 23:59:59")
    private LocalDateTime endCreateTime;

}