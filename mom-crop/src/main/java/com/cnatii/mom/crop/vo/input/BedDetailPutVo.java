package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪指令床次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁剪指令床次表VO")
public class BedDetailPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令床次表")
//    @NotBlank(message = "裁剪指令床次表不能为空")
    private String id;


    @Schema(description = "裁剪任务单床次绑定主键id列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "床次")
    private Integer bedNum;

    @Schema(description = "裁剪开始时间")
    private LocalDateTime cropBeginTime;

    @Schema(description = "裁剪结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "裁剪状态(0-待裁剪,1-已裁剪)")
    private Boolean cropFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "裁剪计划裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "部门编号")
    private String workshopId;

}
