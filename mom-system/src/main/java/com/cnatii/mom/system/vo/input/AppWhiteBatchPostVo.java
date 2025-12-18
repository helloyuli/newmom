package com.cnatii.mom.system.vo.input;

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
 * 批量新增应用白名单VO
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "批量新增应用白名单VO")
public class AppWhiteBatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权ID")
    @NotBlank(message = "应用授权ID不能为空")
    private String authorizeId;

    @Schema(description = "新增应用白名单VO")
    @NotNull(message = "应用白名单不能为空")
    private transient List<AppWhitePostVo> postAppWhiteVos;
}
