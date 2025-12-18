package com.cnatii.mom.common.product.dto.modify;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingNotesAddDto;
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
public class PrePlanMeetingModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
     * 注意事项列表
     * */
    private List<PrePlanMeetingNotesAddDto> noteList;

    /**
     * 会议附件列表
     * */
    private List<String> fileList;

    /**
     * 会前附件列表
     * */
    private List<String> preFileList;

    /**
     * 会议参与人主键列表
     * */
    private List<String> meetJoinUserIdList;

    /**
     * 套装标志
     * */
    private String suit;

    /**
     * 参加会议部门列表
     * */
    private List<PrePlanMeetingDeptModifyDto> deptList;

    /**
     * 会议参与人
     * */
    private List<PrePlanMeetingWorkshopModifyDto> meetUserList;

    /**
     * 备注
     */
    private String remark;

    /**
     * 会议参与人主键列表
     */
    private List<PreMeetingParticipantsModifyDto> preMeetingParticipantList;


}
