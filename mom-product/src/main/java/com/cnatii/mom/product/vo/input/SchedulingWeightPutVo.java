package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 预排产权重VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新预排产权重VO")
public class SchedulingWeightPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "预排产权重主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "顺序")
    private Integer sort;

    @Schema(description = "优先规则(0:随机 1:班组效率 2:班组空挡时间 3:班组款式品类定位顺序 4:班组顺序)")
    @NotNull(message = "优先规则不能为空")
    private Integer priorityRule;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
