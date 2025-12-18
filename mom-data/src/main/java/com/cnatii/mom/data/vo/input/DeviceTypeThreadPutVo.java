package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Schema(description = "更新设备类型线材配置表VO")
public class DeviceTypeThreadPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "线材类型（face:面线, bottom:底线, other:其他）")
    private String threadType;

    @Schema(description = "现有")
    private BigDecimal currentUsage;

    @Schema(description = "原有")
    private BigDecimal originalUsage;

    @Schema(description = "排序字段")
    private Integer sort;

}
