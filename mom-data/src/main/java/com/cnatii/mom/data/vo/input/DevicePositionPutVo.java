package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 设备位置表VO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新设备位置表VO")
public class DevicePositionPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备位置主键")
    @NotBlank(message = "设备位置主键不能为空")
    private String id;

    @Schema(description = "位置编号")
    private String posCode;

    @Schema(description = "位置名称")
    private String posName;

    @Schema(description = "所属区域name")
    private String posRegion;

    @Schema(description = "所属区域code")
    private String posRegionCode;

    @Schema(description = "位置负责人")
    private String posCurator;

    @Schema(description = "负责人电话")
    private String curatorPhone;

    @Schema(description = "启用状态(0:禁用|1:启用)")
    private Boolean posStatus;

    @Schema(description = "位置备注")
    private String remarks;

}
