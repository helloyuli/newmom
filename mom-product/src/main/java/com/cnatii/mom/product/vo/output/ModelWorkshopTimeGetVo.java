package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案-工段时间VO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式-加工方案-工段时间VO")
public class ModelWorkshopTimeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式加工方案关联时间主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式加工方案主键")
    private String workSchemeId;

    @Schema(description = "选择时间")
    private LocalDate selectTime;

    @Schema(description = "基础数据工段主键")
    private String dataWorkshopId;

    @Schema(description = "基础数据工段code")
    private String dataWorkshopCode;

    @Schema(description = "基础数据工段名称")
    private String dataWorkshopName;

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
