package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁片上架绑定VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片上架管理VO")
public class CutPiecePutOnAutoBindVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "绑定的衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "菲票码(小包码)")
    @NotBlank(message = "菲票ID不可为空")
    private String id;
}
