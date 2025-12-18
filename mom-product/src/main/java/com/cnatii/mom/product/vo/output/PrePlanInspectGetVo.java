package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 封样品检VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "封样品检VO")
public class PrePlanInspectGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "产前任务主键")
    private String preJobId;

    @Schema(description = "检验单号")
    private String inspectNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "内检结果(0-待检测,1-合格,2-不合格)")
    private Byte internalInspecResult;

    @Schema(description = "内检日期")
    private LocalDateTime internalInspecDate;

    @Schema(description = "内检人")
    private String internalInspecPerson;

    @Schema(description = "内检人名称")
    private String internalInspecPersonName;

    @Schema(description = "内检备注")
    private String internalInspecMemo;

    @Schema(description = "外检结果(0-待检测,1-合格,2-不合格)")
    private Byte externalInspecResult;

    @Schema(description = "外检日期")
    private LocalDateTime externalInspecDate;

    @Schema(description = "外检人")
    private String externalInspecPerson;

    @Schema(description = "外检人名称")
    private String externalInspecPersonName;

    @Schema(description = "外检备注")
    private String externalInspecMemo;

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

    @Schema(description = "内检附件")
    private List<String> internalInspecFileUrl;

    @Schema(description = "外检附件")
    private List<String> externalInspecFileUrl;

    @Schema(description = "内检结果中文")
    private String internalInspecResultName;

    @Schema(description = "外检结果中文")
    private String externalInspecResultName;

    @Schema(description = "检验任务状态(0-准备中,1-进行中)")
    private Integer inspectJobStatus;

    @Schema(description = "任务单号")
    private String jobNo;

    @Schema(description = "任务类型(0:封样|1:产前样)")
    private String taskTypeName;

    @Schema(description = "尺码数量")
    private String taskSizeNumbers;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

}
