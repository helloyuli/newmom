package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令任务表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令任务表VO")
public class InstructFromAllGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁剪计划主键")
    private String productCropPlanId;

    @Schema(description = "裁剪指令单号")
    private String cropInstructFormCode;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

//    @Schema(description = "裁剪计划裁次表主键")
//    private String cropPlanTimesId;

    @Schema(description = "款式货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;
    /**
     * 部件代码备注  AB合裁添加
     */
    @Schema(description = "部件代码备注  AB合裁添加")
    private String partCodeMemo;

    @Schema(description = "布种(显示)")
    private String showPartCode;

    @Schema(description = "任务编码(应用码数)")
    private String taskNum;

    @Schema(description = "任务数量")
    private String jobNum;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪")
    private Byte cropStatus;

    @Schema(description = "领料状态 0 待领料，1 已领料")
    private Byte pickingStatus;

    @Schema(description = "拉布状态 0 待分配， 1 待拉布, 2 已拉布")
    private Byte spreaderStatus;

    @Schema(description = "部门id(车间)")
    private String workshopId;

    @Schema(description = "部门名称(车间)")
    private String workshopName;

    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布计划开始时间")
    private LocalDateTime spreaderStartTime;

    @Schema(description = "拉布计划结束时间")
    private LocalDateTime spreaderEndTime;

    @Schema(description = "裁剪计划开始时间")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪计划结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "拉布实际开始时间")
    private LocalDateTime spreaderRealityStartTime;

    @Schema(description = "拉布实际结束时间")
    private LocalDateTime spreaderRealityEndTime;

    @Schema(description = "裁剪实际开始时间")
    private LocalDateTime cropRealityStartTime;

    @Schema(description = "裁剪实际结束时间")
    private LocalDateTime cropRealityEndTime;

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

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "季度名称")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段名称")
    private String stageDictionaryDetailName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "裁剪状态名称")
    private String cropStatusName;

    @Schema(description = "领料状态名称")
    private String pickingStatusName;

    @Schema(description = "拉布状态名称")
    private String spreaderStatusName;

    @Schema(description = "应用码数")
    private String useYard;

    @Schema(description = "前端动态显示裁剪分配按钮")
    private Integer btnStatus;

    @Schema(description = "拉布计划时间区间")
    private List<String> spreaderTime;

    @Schema(description = "裁剪计划时间区间")
    private List<String> cropTime;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "流水id拼接")
    private String flowingIdJoint;
}
