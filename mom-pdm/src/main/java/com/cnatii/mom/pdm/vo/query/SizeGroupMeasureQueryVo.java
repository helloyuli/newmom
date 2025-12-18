package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class SizeGroupMeasureQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式尺码Id")
    private String id;

    @Schema(description = "款式尺码Id列表")
    private List<String> idList;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
