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

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 吊挂指定打站记录表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂指定打站记录表VO")
public class AssignGoalPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "衣架对应当前站位ID")
    @NotBlank(message = "衣架对应当前站位ID不能为空")
    private String currentStationId;

    @Schema(description = "指定打站目标站位ID")
    @NotBlank(message = "指定打站目标站位ID不能为空")
    private String goalStationId;

    @Schema(description = "指定打站可选衣架ID集合")
    @NotEmpty(message = "指定打站可选衣架ID不能为空")
    private List<String> carrierIds;
}
