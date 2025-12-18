package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 线外质检返工表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新线外质检返工表VO")
public class QualityInspectionReworkPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "部位代码列表")
    private List<String> partCodeList;

    @Schema(description = "疵点列表")
    private List<String> defectCodeList;

    @Schema(description = "返工数量")
    @NotNull(message = "返工数量不能为空")
    private Integer reworkQuantity;

}
