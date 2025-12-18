package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 核定效率维护表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂返修处理统计表VO")
public class AssessedEfficiencyQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "查询时间")
    private LocalDate date;

    @Schema(description = "核定效率")
    private BigDecimal rate;
}
