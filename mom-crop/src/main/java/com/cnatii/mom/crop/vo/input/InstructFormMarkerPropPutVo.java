package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新裁剪任务主表(布种)VO")
public class InstructFormMarkerPropPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "生产单主键")
    private String productionOrderId;

    @Schema(description = "生产单单号")
    private String productionOrderCode;

    @Schema(description = "裁剪指令单id")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    private String productInstructCropCode;

    @Schema(description = "唛架主表id")
    private String productMarkerPropId;

    @Schema(description = "裁剪任务单号")
    private String cropMarkerPropTaskCode;

    @Schema(description = "流水id")
    private Integer flowingId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "部件代码备注")
    private String partCodeMemo;

    @Schema(description = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布")
    private Byte spreaderStatus;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪")
    private Byte cropStatus;

    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    private Integer ticketPrintStatus;

    @Schema(description = "部门编码")
    private String workshopId;

    @Schema(description = "部门名称")
    private String workshopName;

    @Schema(description = "分配状态(0-待分配|1-已分配)")
    private Boolean allocatedStatus;

    @Schema(description = "拉布机编码(拼接)")
    private String spreaderCodeJoin;

    @Schema(description = "拉布机名称(拼接)")
    private String spreaderNameJoin;

    @Schema(description = "拉布实际开始时间(方式时间区间查询)")
    private LocalDateTime spreaderRealityStartTime;

    @Schema(description = "拉布实际结束时间")
    private LocalDateTime spreaderRealityEndTime;

    @Schema(description = "裁剪实际开始时间")
    private LocalDateTime cropRealityStartTime;

    @Schema(description = "裁剪实际结束时间")
    private LocalDateTime cropRealityEndTime;

    @Schema(description = "唛架床次")
    private Integer markerBedNum;

    /**
     * 部门主键
     */
    @Schema(description = "部门主键")
    private String deptId;

    /**
     * 部门名字
     */
    @Schema(description = "部门名字")
    private String deptName;

    /**
     * 是否分配班组(1是0否)
     */
    @Schema(description = "是否分配班组(1是0否)")
    private Boolean isClassMete;

    @Schema(description = "床次主键")
    private List<String> instructFormBedIdList;
}
