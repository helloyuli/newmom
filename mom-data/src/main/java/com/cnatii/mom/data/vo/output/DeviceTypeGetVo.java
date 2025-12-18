package com.cnatii.mom.data.vo.output;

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
 * 设备类型表VO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "设备类型表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DeviceTypeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备类型主键")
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

    @Schema(description = "符号类型")
    private String symbolType;

    @Schema(description = "线材配置")
    private String threadsJson;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
