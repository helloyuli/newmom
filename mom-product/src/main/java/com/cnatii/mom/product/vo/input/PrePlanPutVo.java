package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 产前计划VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新产前计划VO")
public class PrePlanPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "计划单号")
    private String planNo;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "尺码信息")
    private List<PrePlanSizePutVo> prePlanSizePutVos;

    @Schema(description = "bom信息")
    private List<PrePlanBomPutVo> prePlanBomPutVos;

    @Schema(description = "印绣花信息")
    private List<PrePlanPrintInfoPutVo> prePlanPrintInfoPutVos;

    @Schema(description = "计划配置")
    private List<PrePlanConfPutVo> prePlanConfPutVos;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "对接人")
    private String contactPerson;

    @Schema(description = "封样预计完成时间")
    private LocalDate sealedSampleFinishDate;

    @Schema(description = "产前样预计完成时间")
    private LocalDate preProductSampleFinishDate;
}
