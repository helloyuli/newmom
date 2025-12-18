package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 设备类型线材配置表VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备类型线材配置表VO")
public class DeviceTypeThreadGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "设备类型ID，关联data_device_type.id")
    private String deviceTypeId;

    @Schema(description = "线材类型（face:面线, bottom:底线, other:其他）")
    private String threadType;

    @Schema(description = "现有")
    private BigDecimal currentUsage;

    @Schema(description = "原有")
    private BigDecimal originalUsage;

    @Schema(description = "排序字段")
    private Integer sort;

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


}
