package com.cnatii.mom.product.vo.input;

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
@Schema(description = "更新封样品检VO")
public class PrePlanInspectPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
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

    @Schema(description = "检验日期")
    private LocalDate taInternalInspecDate;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "(0-内检,1-外检)")
    private Integer sign;

    @Schema(description = "内检附件")
    private List<String> internalInspecFileUrl;

    @Schema(description = "外检附件")
    private List<String> externalInspecFileUrl;
}
