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
 * 衣架周期检测表VO
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新衣架周期检测表VO")
public class RefreshCyclePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂周期表")
    @NotBlank(message = "吊挂周期表不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "周期天数")
    private Integer cycleDays;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
