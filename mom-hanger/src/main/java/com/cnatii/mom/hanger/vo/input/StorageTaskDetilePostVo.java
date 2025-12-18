package com.cnatii.mom.hanger.vo.input;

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
 * 存储杆呼叫任务从表（任务衣架）VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增存储杆呼叫任务从表（任务衣架）VO")
public class StorageTaskDetilePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "任务主表id")
    @NotBlank(message = "任务主表id不能为空")
    private String storageTaskId;

    @Schema(description = "衣架id")
    @NotBlank(message = "衣架id不能为空")
    private String carrierId;

    @Schema(description = "衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "当前产线")
    @NotBlank(message = "当前产线不能为空")
    private String currentLineId;

    @Schema(description = "当前产线编号")
    @NotBlank(message = "当前产线编号不能为空")
    private String currentLineCode;

    @Schema(description = "当前站位")
    @NotBlank(message = "当前站位不能为空")
    private String currentStationId;

    @Schema(description = "当前站位编号")
    @NotBlank(message = "当前站位编号不能为空")
    private String currentStationCode;

    @Schema(description = "站位进轨id")
    @NotBlank(message = "站位进轨id不能为空")
    private String stationOrbitId;

    @Schema(description = "进轨编号")
    @NotBlank(message = "进轨编号不能为空")
    private String inOrbitCode;

    @Schema(description = "下一站")
    @NotBlank(message = "下一站不能为空")
    private String nextStationId;

    @Schema(description = "下一站编号")
    @NotBlank(message = "下一站编号不能为空")
    private String nextStationCode;

    @Schema(description = "下一站进轨id")
    @NotBlank(message = "下一站进轨id不能为空")
    private String nextOrbitId;

    @Schema(description = "下一站的进轨编号")
    @NotBlank(message = "下一站的进轨编号不能为空")
    private String nextOrbitCode;

    @Schema(description = "国家")
    @NotBlank(message = "国家不能为空")
    private String countryName;

    @Schema(description = "国家编号")
    @NotBlank(message = "国家编号不能为空")
    private String countryCode;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String style;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String singleFlowMeasures;

    @Schema(description = "产线")
    @NotBlank(message = "产线不能为空")
    private String lineName;

    @Schema(description = "排序队列值")
    @NotBlank(message = "排序队列值不能为空")
    private String trainSort;

    @Schema(description = "完成状态")
    @NotNull(message = "完成状态不能为空")
    private Boolean finshStatus;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
