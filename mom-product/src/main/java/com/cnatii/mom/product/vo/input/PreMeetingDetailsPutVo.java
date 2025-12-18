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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 产前会议记录-会议记录明细VO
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
@Schema(description = "更新产前会议记录-会议记录明细VO")
public class PreMeetingDetailsPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "产前会议主键")
    private String prePlanMeetingId;

    @Schema(description = "会议记录类别(0:大货参考资料|1:产前版鉴定意见|2:会议记录|3:会后需跟进和落实事项)")
    private Integer meetingCategory;

    @Schema(description = "会议记录项目code(数据来源:数据字典)")
    private String meetingRecordProjectCode;

    @Schema(description = "会议记录项目名称(数据来源:数据字典)")
    private String meetingRecordProjectName;

    @Schema(description = "是否准备(0:YES|1:NO|2:无)")
    private Integer prepareStatus;

    @Schema(description = "审核意见")
    private String reviewOpinion;

    @Schema(description = "鉴定意见")
    private String appraisalOpinion;

    @Schema(description = "内容详情")
    private String contentDetails;

    @Schema(description = "责任人")
    private String responsiblePerson;

    @Schema(description = "完成期限")
    private LocalDate deadlineDate;

}
