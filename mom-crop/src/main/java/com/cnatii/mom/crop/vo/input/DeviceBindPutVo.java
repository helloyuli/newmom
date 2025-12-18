package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 设备绑定明细表VO
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新设备绑定明细表VO")
public class DeviceBindPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备绑定明细表")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "绑定类型1裁剪报；2平板拉布")
    @NotBlank(message = "绑定类型不能为空")
    private Integer bindType;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "设备主键")
    private String deviceId;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "设备类型ID")
    private String deviceTypeId;

    @Schema(description = "设备类型编号")
    private String deviceTypeCode;
    @Schema(description = "完成状态")
    private Boolean state;

    @Schema(description = "操作人id")
    private List<String> operatePersonList;

}
