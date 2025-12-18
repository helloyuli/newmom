package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 员工站位日产量汇总表VO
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
@Schema(description = "员工站位日产量汇总表VO")
public class YieldDayStationSumGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "当日产量")
    private Integer dayNum;
}
