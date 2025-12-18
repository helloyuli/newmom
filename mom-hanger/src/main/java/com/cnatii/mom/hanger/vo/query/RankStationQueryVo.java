package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class RankStationQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "人机排位站位表")
    private String id;

    @Schema(description = "人机排位站位表列表")
    private List<String> idList;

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

    @Schema(description = "进站比例")
    private BigDecimal entryRatio;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "站位关联的工序顺序号")
    private String connectProcessSortNumber;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "人机排位主键列表")
    private List<String> rankIdList;
}
