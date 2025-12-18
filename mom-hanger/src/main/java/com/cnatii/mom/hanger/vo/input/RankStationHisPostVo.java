package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增人机排位站位表-历史表VO")
public class RankStationHisPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "人机排位主表主键")
    @NotBlank(message = "人机排位主表主键不能为空")
    private String rankId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "站位主键")
    @NotBlank(message = "站位主键不能为空")
    private String stationId;

    @Schema(description = "站位编号")
    @NotBlank(message = "站位编号不能为空")
    private String stationCode;

    @Schema(description = "站位名称")
    @NotBlank(message = "站位名称不能为空")
    private String stationName;

    @Schema(description = "站位人员主键")
    @NotBlank(message = "站位人员主键不能为空")
    private String stationUserId;

    @Schema(description = "站位人员名称")
    @NotBlank(message = "站位人员名称不能为空")
    private String stationUserName;

    @Schema(description = "设备主键")
    @NotBlank(message = "设备主键不能为空")
    private String stationDeviceId;

    @Schema(description = "设备名称")
    @NotBlank(message = "设备名称不能为空")
    private String stationDeviceName;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线主键不能为空")
    private String stationLineId;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String stationLineName;

    @Schema(description = "标准工时")
    @NotNull(message = "标准工时不能为空")
    private Integer standTime;

    @Schema(description = "进站比例")
    @NotNull(message = "进站比例不能为空")
    private BigDecimal entryRatio;

    @Schema(description = "站位关联的工序顺序号")
    @NotBlank(message = "站位关联的工序顺序号不能为空")
    private String connectProcessSortNumber;

    @Schema(description = "状态")
    @NotNull(message = "状态不能为空")
    private Byte status;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer sortNum;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "日志序号")
    private String logNo;
}
