package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.core.validate.Split;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息设置表显示报表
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
@EqualsAndHashCode
@Schema(description = "工作指令单裁剪信息设置表显示报表合并列")
public class InstructFormCropInfoGetReportMergerVo {

    @Schema(description = "主键")
    private String id;

    @Schema(description = "裁剪信息合并需要用到的id列表")
    private List<String> idList;

    @Schema(description = "裁剪信息合并需要用到的按钮状态隐藏 0-显示 1-隐藏")
    private Integer btnsStatus;

    @Schema(description = "床次")
    private Integer bedCode;

    @Schema(description = "序号")
    private Integer sort;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单款式设置主键")
    private String instructSettingSortId;


    @Schema(description = "工作指令单款式设置主键")
    private String instructFormCropInfo;

    @Schema(description = "颜色/尺码")
    private String colouNmeasures;

    @Schema(description = "颜色/尺码合并")
    private transient RowSpanVo colouNmeasures_cellConfig;


    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号合并")
    private transient RowSpanVo articleNo_cellConfig;

    @Schema(description = "本次计划数量")
    private Integer cropNum;

    @Schema(description = "本次计划数量合并")
    private transient RowSpanVo cropNum_cellConfig;

    @Schema(description = "裁剪数量")
    private Integer realityNum;

    @Schema(description = "马克配比数")
    private Integer markerProp;

    @Schema(description = "马克配比数合并")
    private transient RowSpanVo markerProp_cellConfig;

    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    @Schema(description = "唛架长度合并")
    private transient RowSpanVo markerLength_cellConfig;

    @Schema(description = "裁剪层数")
    @Split(message = "只能输入非0正整数")
    private Integer storey;

    @Schema(description = "裁剪层数合并")
    private transient RowSpanVo storey_cellConfig;

    @Schema(description = "最大层数")
    private Integer maxNum;

    @Schema(description = "最大件数合并")
    private transient RowSpanVo maxNum_cellConfig;

    @Schema(description = "最小层数")
    private Integer minNum;

    @Schema(description = "最小件数合并")
    private transient RowSpanVo minNum_cellConfig;


    @Schema(description = "顺序号的任务数分组")
    private Integer sequentialGrouping;
}
