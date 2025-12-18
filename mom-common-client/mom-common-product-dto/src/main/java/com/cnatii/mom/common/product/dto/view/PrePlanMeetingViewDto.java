package com.cnatii.mom.common.product.dto.view;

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
 * 产前计划会议表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanMeetingViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 会议编号
     */
    private String meetNo;

    /**
     * 款号品名组合字段
     * */
    private String modelCodeClassifyName;

    /**
     * 会议编号-数字
     * */
    private Integer meetIntNo;

    /**
     * 会议时间
     */
    private LocalDateTime meetTime;

    /**
     * 会议地点
     */
    private String meetAddr;

    /**
     * 会议参与人(名称:工号,名称:工号)
     */
    private String meetJoinUser;

    /**
     * 会议参与人
     * */
    private List<String> meetJoinUserIdList;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 会议参与人名称
     * */
    private String meetJoinUserName;

    /**
     * 会议状态(0-待开始,1-已完成)
     * */
    private Integer meetStatus;

    /**
     * 会议状态名称
     * */
    private String meetStatusName;

    /**
     * 会前资料
     * */
    private List<String> preFileList;

    /**
     * 会议附件
     * */
    private List<String> fileList;

    /**
     * 注意事项
     * */
    private List<PrePlanMeetingNotesViewDto> noteList;

    /**
     * 按钮类型
     */
    private Integer btnsStatus;

    /**
     * 套装标志
     * */
    private String suit;

    /**
     * 部门列表
     * */
    private List<PrePlanMeetingDeptViewDto> deptList;

    /**
     * 工段用户列表
     * */
    private List<PrePlanMeetingWorkshopViewDto> meetUserList;

    /**
     * 参会人员名称 节点-员工名称1,员工名称2,员工名称3
     */
    private String templateVersionName;

    /**
     * 备注
     */
    private String remark;


    /**
     * 产前会议记录-大货参考资料
     */
    private List<PreMeetingDetailsViewDto> bulkReferenceMaterialList;

    /**
     * 产前会议记录-产前版鉴定意见
     */
    private List<PreMeetingDetailsViewDto> prenatalVersionIdentificationOpinionList;

    /**
     * 产前会议记录-会议记录
     */
    private List<PreMeetingDetailsViewDto> preMeetingDetailList;

    /**
     * 产前会议记录-会后需跟进和落实事项
     */
    private List<PreMeetingDetailsViewDto> preImplementationMattersList;

    /**
     * 产前会议记录-生产信息
     */
    private PreMeetingProductionDataViewDto preMeetingProductionData;

    /**
     * 产前会议记录-会议参与人
     */
    private List<PreMeetingParticipantsViewDto> preMeetingParticipantList;


    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 计划生产组别
     */
    private String plannedProductionDept;

    /**
     * 计划生产周期
     */
    private String plannedProductionCycle;

    /**
     * 计划外发工序
     */
    private String plannedOutsourcingProcess;

    /**
     * 计划外发工厂
     */
    private String plannedOutsourcingFactory;

    /**
     * 合同交期
     */
    private LocalDate contractDeliveryDate;

    /**
     * 计划开裁日期
     */
    private LocalDate plannedCuttingDate;

    /**
     * 大货头批/TOP版
     */
    private String bulkFirstBatchTopVersion;
}
