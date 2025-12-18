package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 打样管理样衣质检返工表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新打样管理样衣质检返工表VO")
public class ModelSamplingTaskQualityPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "部位编码")
    private String partCode;

    @Schema(description = "其他部位")
    private String otherPartName;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "疵点编码")
    private String defectCode;

    @Schema(description = "其他疵点")
    private String otherDefectName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "质检返工时间")
    private LocalDate qualityTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
