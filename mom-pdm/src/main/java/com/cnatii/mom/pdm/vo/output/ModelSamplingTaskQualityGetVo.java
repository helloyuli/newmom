package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "打样管理样衣质检返工表VO")
public class ModelSamplingTaskQualityGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailName;

    @Schema(description = "质检类型-字典表详情-name")
    private String qualityTypeName;

}
