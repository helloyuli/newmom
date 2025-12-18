package com.cnatii.mom.product.vo.output;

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
public class InstructSettingCropMergeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
