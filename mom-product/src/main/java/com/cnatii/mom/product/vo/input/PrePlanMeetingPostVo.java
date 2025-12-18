package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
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
@Schema(description = "新增产前计划会议表VO")
public class PrePlanMeetingPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String Id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "会议时间")
    private LocalDateTime meetTime;

    @Schema(description = "会议地点")
    private String meetAddr;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "套装标志")
    private String suit;

    @Schema(description = "参加会议部门列表")
    private List<PrePlanMeetingDeptPostVo> deptList;

    @Schema(description = "会议参与人")
    private List<PrePlanMeetingWorkshopPostVo> meetUserList;

    @Schema(description = "会议参与人主键列表")
    private List<PreMeetingParticipantsPostVo> preMeetingParticipantList;

    @Schema(description = "会前资料")
    private List<String> preFileList;

    @Schema(description = "产前会议记录-大货参考资料")
    private List<PreMeetingDetailsPostVo> bulkReferenceMaterialList;

    @Schema(description = "产前会议记录-产前版鉴定意见")
    private List<PreMeetingDetailsPostVo> prenatalVersionIdentificationOpinionList;

    @Schema(description = "产前会议记录-会议记录")
    private List<PreMeetingDetailsPostVo> preMeetingDetailList;

    @Schema(description = "产前会议记录-会后需跟进和落实事项")
    private List<PreMeetingDetailsPostVo> preImplementationMattersList;

    @Schema(description = "产前会议记录-生产信息")
    private PreMeetingProductionDataPostVo preMeetingProductionData;

    @Schema(description = "会议通知人员")
    private List<String> noticeUserList;

    @Schema(description = "会议通知方式")
    private List<String> noticeWayList;

    @Schema(description = "消息通知标题")
    private String noticeTitle;

    @Schema(description = "消息通知内容")
    private String content;

    @Schema(description = "通知岗位(角色)")
    private List<String> roleIdList;


    @Schema(description = "产前会议主键")
    private String prePlanMeetingId;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "计划生产组别")
    private String plannedProductionDept;

    @Schema(description = "计划生产周期")
    private String plannedProductionCycle;

    @Schema(description = "计划外发工序")
    private String plannedOutsourcingProcess;

    @Schema(description = "计划外发工厂")
    private String plannedOutsourcingFactory;

    @Schema(description = "合同交期")
    private LocalDate contractDeliveryDate;

    @Schema(description = "计划开裁日期")
    private LocalDate plannedCuttingDate;

    @Schema(description = "大货头批/TOP版")
    private String bulkFirstBatchTopVersion;


}
