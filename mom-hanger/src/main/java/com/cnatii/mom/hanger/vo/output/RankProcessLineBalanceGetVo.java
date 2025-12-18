package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 工序线平衡列表对象
 *
 * @author WangY
 * @date 2023/11/30
 */
@Data
public class RankProcessLineBalanceGetVo {

    @Schema(description = "加工设备名称")
    private String deviceName;

    @Schema(description = "站位号")
    private String stationCode;

    @Schema(description = "员工姓名")
    private String stationUserName;

    @Schema(description = "进站比例")
    private String entryRatio;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "当日数量")
    private Integer currentNum;

    @Schema(description = "当日合计")
    private Integer currentSum;
}
