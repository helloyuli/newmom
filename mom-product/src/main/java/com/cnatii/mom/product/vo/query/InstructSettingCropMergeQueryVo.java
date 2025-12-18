package com.cnatii.mom.product.vo.query;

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
 * 工作指令单裁剪信息合并表VO
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪信息合并表VO")
public class InstructSettingCropMergeQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "顺序号的任务数分组")
    private Integer num;

    @Schema(description = "床次")
    private Integer bedCode;

    @Schema(description = "颜色/尺码")
    private String colouNmeasures;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "本次计划数量")
    private Integer cropNum;

    @Schema(description = "工作指令单裁剪信息设置主键")
    private String instructFormCropInfoId;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单裁款式设置主键")
    private String instructSettingSortId;

    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    @Schema(description = "马克配比数")
    private Integer markerProp;

    @Schema(description = "最大件数")
    private Integer maxNum;

    @Schema(description = "最小件数")
    private Integer minNum;

    @Schema(description = "裁剪数量")
    private Integer realityNum;

    @Schema(description = "顺序号的任务数分组")
    private Integer sequentialGrouping;

    @Schema(description = "序号")
    private Integer sort;

    @Schema(description = "裁剪层数")
    private Integer storey;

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
