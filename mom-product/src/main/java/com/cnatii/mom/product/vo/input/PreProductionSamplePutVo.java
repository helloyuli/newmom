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
import java.util.List;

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
@Schema(description = "更新产前样技术VO")
public class PreProductionSamplePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键集合")
    private List<String> idList;

    @Schema(description = "产前任务主键")
    private String preJobId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "任务状态(0:待分配|1:已分配|2:已完成)")
    private Integer taskStatus;

    @Schema(description = "节点(0:制版|1:唛架)")
    private Integer tsakNode;

    @Schema(description = "分配人(员工id,员工id)")
    private String assigneePeoples;

    @Schema(description = "分配人集合")
    private List<String> assigneePeoplesList;

    @Schema(description = "完成人")
    private String completePeople;

    @Schema(description = "完成时间")
    private LocalDateTime completeTime;

}
