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
 * 设备位置表VO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "设备位置表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DevicePositionGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备位置主键")
    private String id;

    @Schema(description = "位置编号")
    private String posCode;

    @Schema(description = "位置名称")
    private String posName;

    @Schema(description = "设备位置name(位置表code+name)")
    private String devicePositionName;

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

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
