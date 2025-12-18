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
 * 补片管理表VO
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新补片管理表VO")
public class PatchManagePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "补片管理id")
    @NotBlank(message = "补片管理id不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "班组id")
    private String lineId;

    @Schema(description = "申请人")
    private String applicant;

    @Schema(description = "补片日期")
    private LocalDate patchDate;

    @Schema(description = "工序id")
    private String modelAnalysisProcessId;

    @Schema(description = "补片类型有序拼接数值字段(1,2,3)")
    private String patchTypeValues;

    @Schema(description = "补片类型有序拼接code字段(1,2,3)")
    private String patchTypeCodes;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "补片类型集合")
    private List<PatchTypesPostVo> patchTypePostVoList;
}
