package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 设备订阅表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备订阅表VO")
public class DeviceSubscribeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备订阅表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "设备mac")
    private String deviceMac;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "订阅状态(0:否|1:是)")
    private Boolean subStatus;

    @Schema(description = "订阅状态名称")
    private String subStatusName;

    @Schema(description = "对应产线ID")
    private String lineId;

    @Schema(description = "对应产线名称")
    private String lineName;

    @Schema(description = "对应站位ID")
    private String stationId;

    @Schema(description = "对应站位名称")
    private String stationName;

    @Schema(description = "菜单目录ID")
    private String menuId;

    @Schema(description = "菜单目录名称")
    private String menuName;

    @Schema(description = "备注")
    private String remark;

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

    @Schema(description = "是否显示")
    private Integer btnsStatus;
}
