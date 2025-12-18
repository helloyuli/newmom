package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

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
@Schema(description = "补片类型vo")
public class PatchTypesPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "补片类型code")
    private String dictCode;

    @Schema(description = "补片类型name")
    private String dictName;

    @Schema(description = "数值")
    private String patchTypeValue;

}
