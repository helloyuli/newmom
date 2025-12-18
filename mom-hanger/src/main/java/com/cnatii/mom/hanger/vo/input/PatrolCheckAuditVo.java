package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.common.core.vo.AuditProcessPutVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class PatrolCheckAuditVo extends AuditProcessPutVo {
    @Schema(description = "id")
    @NotBlank(message = "id不能为空")
    private String id;
}
