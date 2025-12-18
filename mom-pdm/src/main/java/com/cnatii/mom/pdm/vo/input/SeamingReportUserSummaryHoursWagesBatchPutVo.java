package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新缝制报工用户特殊工时表VO")
public class SeamingReportUserSummaryHoursWagesBatchPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "缝制报工用户汇总主键")
    private String seamingReportUserSummaryId;

    @Schema(description = "异常类型问题code")
    private List<SeamingReportUserSummaryHoursWages> seamingReportUserSummaryHoursWagesList;

    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "异常类型问题code")
    public static class SeamingReportUserSummaryHoursWages {

        @Schema(description = "ID")
        private String seamingReportUserSummaryHoursWagesId;

        @Schema(description = "工时类型(1:协助|2-异常)")
        private Integer wagesType;

        @Schema(description = "目标用户ID")
        private String targetUserId;

        @Schema(description = "工时")
        private BigDecimal hours;

        @Schema(description = "工价")
        private BigDecimal wages;

        @Schema(description = "异常类型问题code")
        private String problemTypeCode;

        @Schema(description = "异常类型问题name")
        private String problemTypeName;

    }

}
