package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "更新人机排位站位表VO")
public class RankStationPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "人机排位站位表")
    @NotBlank(message = "人机排位站位表不能为空")
    private String id;

    @Schema(description = "人机排位主表主键")
    private String rankId;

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

    @Schema(description = "拷贝的人机排位站位主键")
    private List<String> copyRankStationIdList;

    @Schema(description = "状态(0-启用,1-禁用)")
    private Integer status;
}
