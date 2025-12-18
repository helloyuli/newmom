package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "产前会议记录-会议记录明细VO")
public class PreMeetingDetailsQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
