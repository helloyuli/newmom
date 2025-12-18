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
 * 设备类型表VO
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
@Schema(description = "新增设备类型表VO")
public class DeviceTypePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "类型编号")
    @NotBlank(message = "类型编号不能为空")
    private String typeCode;

    @Schema(description = "类型名称")
    @NotBlank(message = "类型名称不能为空")
    private String typeName;

    @Schema(description = "线迹类型")
    private String stitchType;

    @Schema(description = "设备类型简称")
    private String shortName;

    @Schema(description = "类型状态(0:关闭|1:开启)")
    @NotNull(message = "类型状态(0:关闭|1:开启)不能为空")
    private Boolean typeStatus;

    @Schema(description = "类型备注")
    private String remarks;

    @Schema(description = "类型符号")
    private String symbolType;

    @Schema(description = "设备类型线材配置表")
    private String threadsJson;


}
