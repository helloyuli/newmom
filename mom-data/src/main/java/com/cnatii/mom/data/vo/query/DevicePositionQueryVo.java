package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "设备位置表VO")
public class DevicePositionQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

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

    @Schema(description = "启用状态(0:禁用|1:启用)")
    private Boolean posStatus;
}
