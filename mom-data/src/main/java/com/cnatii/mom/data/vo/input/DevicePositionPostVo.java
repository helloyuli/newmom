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
@Schema(description = "新增设备位置表VO")
public class DevicePositionPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "位置编号")
    @NotBlank(message = "位置编号不能为空")
    private String posCode;

    @Schema(description = "位置名称")
    @NotBlank(message = "位置名称不能为空")
    private String posName;

    @Schema(description = "所属区域name")
    private String posRegion;

    /**
     * 所属区域code
     */
    @Schema(description = "所属区域code")
    @NotBlank(message = "所属区域name不能为空")
    private String posRegionCode;



    @Schema(description = "位置负责人")
    private String posCurator;

    @Schema(description = "负责人电话")
    private String curatorPhone;

    @Schema(description = "启用状态(0:禁用|1:启用)")
    @NotNull(message = "启用状态(0:禁用|1:启用)不能为空")
    private Boolean posStatus;

    @Schema(description = "位置备注")
    @NotBlank(message = "位置备注不能为空")
    private String remarks;


}
