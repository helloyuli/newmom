package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 裁剪任务主表(布种)VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪任务主表(布种)VO")
public class InstructFormMarkerPropPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称不能为空")
    private String brandName;

    @Schema(description = "季度code")
    @NotBlank(message = "季度code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    @NotBlank(message = "季度name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    @NotBlank(message = "阶段code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    @NotBlank(message = "阶段name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "生产单主键")
    @NotBlank(message = "生产单主键不能为空")
    private String productionOrderId;

    @Schema(description = "生产单单号")
    @NotBlank(message = "生产单单号不能为空")
    private String productionOrderCode;

    @Schema(description = "裁剪指令单id")
    @NotBlank(message = "裁剪指令单id不能为空")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    @NotBlank(message = "裁剪指令单号不能为空")
    private String productInstructCropCode;

    @Schema(description = "唛架主表id")
    @NotBlank(message = "唛架主表id不能为空")
    private String productMarkerPropId;

    @Schema(description = "裁剪任务单号")
    @NotBlank(message = "裁剪任务单号不能为空")
    private String cropMarkerPropTaskCode;

    @Schema(description = "流水id")
    @NotNull(message = "流水id不能为空")
    private Integer flowingId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "部件代码备注")
    @NotBlank(message = "部件代码备注不能为空")
    private String partCodeMemo;


    /**
     * 材料编码
     */
    private String materialCode;

    /**
     * 材料名称
     */
    private String materialName;


    /**
     * bom物料颜色
     */
    private String itemColour;

    @Schema(description = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布")
    @NotNull(message = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布不能为空")
    private Byte spreaderStatus;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪")
    @NotNull(message = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪不能为空")
    private Byte cropStatus;

    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    @NotNull(message = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)不能为空")
    private Integer ticketPrintStatus;

    @Schema(description = "部门编码")
    @NotBlank(message = "部门编码不能为空")
    private String workshopId;

    @Schema(description = "部门名称")
    @NotBlank(message = "部门名称不能为空")
    private String workshopName;

    @Schema(description = "分配状态(0-待分配|1-已分配)")
    @NotNull(message = "分配状态(0-待分配|1-已分配)不能为空")
    private Boolean allocatedStatus;

    @Schema(description = "拉布机编码(拼接)")
    @NotBlank(message = "拉布机编码(拼接)不能为空")
    private String spreaderCodeJoin;

    @Schema(description = "拉布机名称(拼接)")
    @NotBlank(message = "拉布机名称(拼接)不能为空")
    private String spreaderNameJoin;

    @Schema(description = "拉布实际开始时间(方式时间区间查询)")
    @NotNull(message = "拉布实际开始时间(方式时间区间查询)不能为空")
    private LocalDateTime spreaderRealityStartTime;

    @Schema(description = "拉布实际结束时间")
    @NotNull(message = "拉布实际结束时间不能为空")
    private LocalDateTime spreaderRealityEndTime;

    @Schema(description = "裁剪实际开始时间")
    @NotNull(message = "裁剪实际开始时间不能为空")
    private LocalDateTime cropRealityStartTime;

    @Schema(description = "裁剪实际结束时间")
    @NotNull(message = "裁剪实际结束时间不能为空")
    private LocalDateTime cropRealityEndTime;

}
