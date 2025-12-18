package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
 * 工作指令单裁剪信息设置表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪信息设置表VO")
public class InstructFormCropInfoQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "工作指令单裁剪信息设置表主键")
    private String id;

    @Schema(description = "工作指令单裁剪信息设置表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单款式设置主键")
    private String instructSettingSortId;

    @Schema(description = "床次")
    private Integer bedCode;

    @Schema(description = "序号")
    @NotNull(message = "序号不能为空")
    private Integer sort;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "本次计划数量")
    private Integer cropNum;

    @Schema(description = "马克配比数")
    private Integer markerProp;

    @Schema(description = "唛架长度")
    private Integer markerLength;

    @Schema(description = "裁剪层数")
    private Integer storey;

    @Schema(description = "最大件数")
    private Integer maxNum;

    @Schema(description = "最小件数")
    private Integer minNum;

    @Schema(description = "1-禁用,0-启用")
    private Boolean status;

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
