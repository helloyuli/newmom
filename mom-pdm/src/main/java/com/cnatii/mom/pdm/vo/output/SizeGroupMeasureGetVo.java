package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式尺寸库-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式尺寸库-关联尺码VO")
public class SizeGroupMeasureGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式尺码Id")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式尺寸库主键")
    private String sizeGroupId;

    @Schema(description = "尺码类型-字典表详情-name")
    private String sizeDetailName;

    @Schema(description = "尺码类型-字典表详情-code")
    private String sizeDetailCode;

    @Schema(description = "基础数据-尺码id")
    private String dataSizeId;

    @Schema(description = "基础数据-尺码name")
    private String dataSizeName;

    @Schema(description = "排序")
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
