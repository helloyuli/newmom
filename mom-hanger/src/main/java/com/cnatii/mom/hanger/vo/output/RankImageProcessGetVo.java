package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 排位图-工序 返回对象
 *
 * @author WangY
 * @date 2023/11/29
 */
@Data
public class RankImageProcessGetVo {

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序名称")
    private String processName;
    @Schema(description = "工序编码")
    private String processCode;
    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "设备主键")
    private String stationDeviceId;

    @Schema(description = "设备名称")
    private String stationDeviceName;

    @Schema(description = "站位号")
    private String stationCode;

    @Schema(description = "站位人员主键")
    private String stationUserId;

    @Schema(description = "站位人员名称")
    private String stationUserName;

    @Schema(description = "进站比例")
    private String entryRatio;

    @Schema(description = "当日数量")
    private Integer currentNum;

    @Schema(description = "当日合计")
    private Integer currentSum;

    @Schema(description = "站位状态")
    private String stationStatusName;

    @Schema(description = "软满载数")
    private String maxVolume;

    @Schema(description = "衣架数")
    private String currentVolume;


}
