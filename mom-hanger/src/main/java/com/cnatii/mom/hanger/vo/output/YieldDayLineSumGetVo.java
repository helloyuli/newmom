package com.cnatii.mom.hanger.vo.output;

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
 * 员工产线日产量汇总表VO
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
@Schema(description = "日产量汇总表VO")
public class YieldDayLineSumGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "员工ID")
    private String userId;

    @Schema(description = "员工姓名")
    private String userName;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "当日产量")
    private Integer dayNum;

    @Schema(description = "当日产量日期")
    private LocalDate dayDate;

}
