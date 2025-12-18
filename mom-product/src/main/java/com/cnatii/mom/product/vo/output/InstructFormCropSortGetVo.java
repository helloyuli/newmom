package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单裁剪顺序信息表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪顺序信息表VO")
public class InstructFormCropSortGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工作指令单裁剪顺序信息表")
    private String id;

    @Schema(description = "裁剪任务序号")
    private Integer sort;

    @Schema(description = "唛架长度合并")
    private transient RowSpanVo sort_cellConfig;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单设置主键")
    private String instructFormCropInfoId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "马克配比数")
    private Integer markerProp;

    @Schema(description = "马克配比")
    private String measuresMarkerProp;


    @Schema(description = "数量")
    private Integer quality;

    @Schema(description = "起始编号")
    private Integer beginNumber;

    @Schema(description = "结束编号")
    private Integer endNumber;

    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "序号")
    private Integer sequenceNumber;

    @Schema(description = "层数")
    private Integer storey;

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

    @Schema(description = "顺序号的任务数分组")
    private Integer sequentialGrouping;


    /**
     * 计划状态 1-待排  2-已排  3-已做
     */
    @Schema(description = "计划状态 1-待排  2-已排  3-已做")
    private Integer planStatus;
    private String planStatusName;

    /**
     * plantStatus = 3 已做   双周计划id
     */
    @Schema(description = "plantStatus = 3 已做   双周计划id")
    private String productBiweeklyPlanId;
    /**
     * plantStatus = 3 已做 产线+ 时间组合 （防止查询列表反查，只是做一个展示作用）
     * AT15-2023-12-21
     */
    @Schema(description = "plantStatus = 3 已做 产线+ 时间组合 （防止查询列表反查，只是做一个展示作用）  AT15-2023-12-21")
    private String lineAndTime;

    /**
     * 历史标准数量数量
     */
    @Schema(description = "历史标准数量数量")
    private Integer historyStandardQuality;

    @Schema(description = "差异数量")
    private Integer diffQuantity;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;
}
