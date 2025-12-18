package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报表VO")
public class YieldApproveGetUndoneVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;

    @Schema(description = "报工类型")
    private Integer reportType;
    @Schema(description = "报工类型")
    private String reportTypeName;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    private Integer approveStatus;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    private String approveStatusName;
}
