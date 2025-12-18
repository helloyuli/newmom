package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 日产量汇总表VO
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
@Schema(description = "新增日产量汇总表VO")
public class YieldDaySumVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "员工ID")
    private String userId;

    @Schema(description = "员工考勤号")
    private String userPresentNum;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "员工姓名")
    private String userName;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "站位ID")
    private String stationId;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "人机排位ID")
    private String rankId;

    @Schema(description = "人机对应产线ID")
    private String rankLineId;
}
