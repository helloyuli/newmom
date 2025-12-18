package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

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
@Schema(description = "更新设备订阅表VO")
public class DeviceSubscribePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备订阅表主键")
    @NotBlank(message = "设备订阅表主键不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "设备mac")
    private String deviceMac;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "订阅状态(0:否|1:是)")
    private Boolean subStatus;

    @Schema(description = "对应产线ID")
    private String lineId;

    @Schema(description = "对应站位ID")
    private String stationId;

    @Schema(description = "菜单目录ID")
    private String menuId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
