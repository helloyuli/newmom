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
@Schema(description = "新增产前会议-参会人员VO")
public class PreMeetingParticipantsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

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
