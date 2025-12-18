package com.cnatii.mom.data.vo.input;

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
@Schema(description = "更新设备类型表VO")
public class DeviceTypePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备类型主键")
    @NotBlank(message = "设备类型主键不能为空")
    private String id;

    @Schema(description = "类型编号")
    private String typeCode;

    @Schema(description = "类型名称")
    private String typeName;

    @Schema(description = "线迹类型")
    private String stitchType;

    @Schema(description = "设备类型简称")
    private String shortName;

    @Schema(description = "类型状态(0:关闭|1:开启)")
    private Boolean typeStatus;

    @Schema(description = "类型备注")
    private String remarks;
    
    @Schema(description = "设备类型线材配置表")
    private String threadsJson;

}
