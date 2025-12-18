package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划会议表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新产前计划会议表VO")
public class PrePlanMeetingPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "会议时间")
    private LocalDateTime meetTime;

    @Schema(description = "会议地点")
    private String meetAddr;

    @Schema(description = "会议参与人(名称:工号,名称:工号)")
    private String meetJoinUser;

    @Schema(description = "会议参与人主键列表")
    private List<String> meetJoinUserIdList;

    @Schema(description = "套装标志")
    private String suit;
    @Schema(description = "注意事项列表")
    private List<PrePlanMeetingNotesPostVo> noteList;

    @Schema(description = "参加会议部门列表")
    private List<PrePlanMeetingDeptPutVo> deptList;

    @Schema(description = "会议参与人")
    private List<PrePlanMeetingWorkshopPutVo> meetUserList;

    @Schema(description = "会前附件列表")
    private List<String> preFileList;

    @Schema(description = "会议附件列表")
    private List<String> fileList;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "会议参与人主键列表")
    @NotEmpty(message = "会议参与人不能为空")
    private List<PreMeetingParticipantsPutVo> preMeetingParticipantList;

}
