package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "预排产权重VO")
public class SchedulingWeightGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "预排产权重主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "顺序")
    private Integer sort;

    @Schema(description = "优先规则(0:随机 1:班组效率 2:班组空挡时间 3:班组款式品类定位顺序 4:班组顺序)")
    private Integer priorityRule;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
