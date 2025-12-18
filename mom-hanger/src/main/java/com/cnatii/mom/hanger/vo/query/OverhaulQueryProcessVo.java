package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 检修衣架号对应工序VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "检修衣架号对应工序VO")
public class OverhaulQueryProcessVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "检修衣架号")
    @NotBlank(message = "检修衣架号不可为空")
    private String carrierCode;

    @Schema(description = "检修类型(1:组检|2:返修:3:终检:4:中检)")
    @NotNull(message = "检修类型不可为空")
    private Integer overhaulType;
}
