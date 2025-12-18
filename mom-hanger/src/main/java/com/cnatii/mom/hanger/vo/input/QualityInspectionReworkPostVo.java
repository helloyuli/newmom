package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
@Schema(description = "新增线外质检返工表VO")
public class QualityInspectionReworkPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    @NotBlank(message = "派工主键不能为空")
    private String dispatchId;

    @Schema(description = "部位代码列表")
    @NotEmpty(message = "请选择部位")
    private List<String> partCodeList;

    @Schema(description = "疵点列表")
    @NotEmpty(message = "请选择疵点")
    private List<String> defectCodeList;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "返工数量")
    @NotNull(message = "返工数量不能为空")
    private Integer reworkQuantity;


}
