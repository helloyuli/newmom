package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人机排位站位表-历史表VO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位站位表-历史表VO")
public class RankStationHisGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "人机排位主表主键")
    private String rankId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "站位主键")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "站位人员主键")
    private String stationUserId;

    @Schema(description = "站位人员名称")
    private String stationUserName;

    @Schema(description = "设备主键")
    private String stationDeviceId;

    @Schema(description = "设备名称")
    private String stationDeviceName;

    @Schema(description = "产线主键")
    private String stationLineId;

    @Schema(description = "产线名称")
    private String stationLineName;

    @Schema(description = "标准工时")
    private Integer standTime;

    @Schema(description = "进站比例")
    private BigDecimal entryRatio;

    @Schema(description = "站位关联的工序顺序号")
    private String connectProcessSortNumber;

    @Schema(description = "状态")
    private Byte status;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "日志序号")
    private String logNo;
}
