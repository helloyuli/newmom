package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 人机排位站位表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位站位表VO")
public class RankStationGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "人机排位站位表")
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

    @Schema(description = "站位编码")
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

    @Schema(description = "排单时间")
    private Integer leadTime;

    @Schema(description = "进站比例")
    private BigDecimal entryRatio;

    @Schema(description = "状态")
    private Integer status;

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

    @Schema(description = "站位关联的工序顺序号")
    private String connectProcessSortNumber;

    @Schema(description = "站位关联的工序代码")
    private String connectProcessCode;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "站位工序列表")
    private List<RankStationProcessGetVo> stationProcessList;

    @Schema(description = "站位状态(默认1:正常|2:满站|0:停用)(字典表数据)")
    private String stationStatus;

    @Schema(description = "在轨衣架数")
    private Integer onTrackVolume;

    @Schema(description = "在途衣架数")
    private Integer onTransitVolume;

    @Schema(description = "逻辑满站数")
    private Integer maxVolume;

    @Schema(description = "总衣架数")
    private Integer currentVolume;

    @Schema(description = "是否为跨线站位标志(0-非跨线,1-跨线)")
    private Integer spanLineFlag;
}
