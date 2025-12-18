package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "新增设备绑定明细表VO")
public class DeviceBindPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//    @Schema(description = "租户id")
//    private String tenantId;

    @Schema(description = "绑定类型1裁剪报；2平板拉布")
    @NotNull(message = "绑定类型1裁剪报；2平板拉布不能为空")
    private Integer bindType;

//    @Schema(description = "用户主键")
//    private String userId;
//
//    @Schema(description = "用户名称")
//    private String userName;

//    @Schema(description = "设备主键")
//    @NotBlank(message = "设备主键不能为空")
//    private String deviceId;

    @Schema(description = "设备主键列表")
    private List<String> deviceIdList;
//
//    @Schema(description = "设备名称")
//    private String deviceName;
//
//    @Schema(description = "设备编号")
//    private String deviceCode;
//
//    @Schema(description = "设备类型ID")
//    private String deviceTypeId;
//
//    @Schema(description = "设备类型编号")
//    private String deviceTypeCode;


//    @Schema(description = "完成状态")
//    private Boolean state;

}
