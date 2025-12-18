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
 * 产前会议-参会人员VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新产前会议-参会人员VO")
public class PreMeetingParticipantsPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "会议主键")
    private String prePlanMeetingId;

    @Schema(description = "任务code(数据来源:数据字典)")
    private String taskCode;

    @Schema(description = "任务名称(数据来源:数据字典)")
    private String taskName;

    @Schema(description = "责任人(员工id,员工id)")
    private String responsiblePersons;

    @Schema(description = "责任人(员工id,员工id)集合")
    private List<String> responsiblePersonList;

}
