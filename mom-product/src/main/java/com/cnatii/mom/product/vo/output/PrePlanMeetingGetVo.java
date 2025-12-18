package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingNotesViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "产前计划会议表VO")
public class PrePlanMeetingGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "会议编号")
    private String meetNo;

    @Schema(description = "会议时间")
    private LocalDateTime meetTime;

    @Schema(description = "会议地点")
    private String meetAddr;

    @Schema(description = "会议参与人(名称:工号,名称:工号)")
    private String meetJoinUser;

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

    @Schema(description = "会议参与人名称")
    private String meetJoinUserName;

    @Schema(description = "会议状态(0-待开始,1-已完成)")
    private Integer meetStatus;

    @Schema(description = "会议状态名称")
    private String meetStatusName;

    @Schema(description = "会前资料")
    private List<String> preFileList;

    @Schema(description = "会议附件")
    private List<String> fileList;

    @Schema(description = "注意事项")
    private List<PrePlanMeetingNotesViewDto> noteList;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;

    @Schema(description = "会议参与人")
    private List<String> meetJoinUserIdList;

    @Schema(description = "套装标志")
    private String suit;

    @Schema(description = "部门列表")
    private List<PrePlanMeetingDeptGetVo> deptList;

    @Schema(description = "工段用户列表")
    private List<PrePlanMeetingWorkshopGetVo> meetUserList;

    @Schema(description = "参会人员名称 节点-员工名称1,员工名称2,员工名称3")
    private String templateVersionName;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "产前会议记录-会议参与人")
    private List<PreMeetingParticipantsGetVo> preMeetingParticipantList;
}
