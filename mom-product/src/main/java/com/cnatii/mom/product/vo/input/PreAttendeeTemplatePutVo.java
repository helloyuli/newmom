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
 * 产前会议-参会人员模板表VO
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
@Schema(description = "更新产前会议-参会人员模板表VO")
public class PreAttendeeTemplatePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "版本id")
    private String templateVersionId;

    @Schema(description = "版本名称")
    private String templateVersionName;

    @Schema(description = "任务code(数据来源:数据字典)")
    private String taskCode;

    @Schema(description = "任务名称(数据来源:数据字典)")
    private String taskName;

    @Schema(description = "责任人(员工id,员工id)")
    private String responsiblePersons;

}
