package com.cnatii.mom.account.vo.input;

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
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新VO")
public class TenantAuthorizePutVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @NotBlank(message = "id不能为空")
    private String id;

    @Schema(description = "用户ID")
    @NotBlank(message = "用户ID不能为空")
    private String userId;
}
