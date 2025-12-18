package com.cnatii.mom.crop.vo.output;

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
 * 裁片超市区域VO
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片超市区域VO")
@AllArgsConstructor
@NoArgsConstructor
public class SupermarketRegionGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "区域名称")
    private String regName;

    @Schema(description = "禁用状态(0:禁用1:启用)")
    private Boolean regStatus;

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
