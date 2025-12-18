package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 产前样技术VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增产前样技术VO")
public class PreProductionSamplePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产前任务主键")
    @NotBlank(message = "产前任务主键不能为空")
    private String preJobId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "任务状态(0:待分配|1:已分配|2:已完成)")
    @NotNull(message = "任务状态(0:待分配|1:已分配|2:已完成)不能为空")
    private Integer taskStatus;

    @Schema(description = "节点(0:制版|1:唛架)")
    @NotNull(message = "节点(0:制版|1:唛架)不能为空")
    private Integer tsakNode;

    @Schema(description = "分配人(员工id,员工id)")
    @NotBlank(message = "分配人(员工id,员工id)不能为空")
    private String assigneePeoples;

    @Schema(description = "完成人")
    @NotBlank(message = "完成人不能为空")
    private String completePeople;

    @Schema(description = "完成时间")
    @NotNull(message = "完成时间不能为空")
    private LocalDateTime completeTime;

}
