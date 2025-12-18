package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 产前会议记录-会议记录明细DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreMeetingDetailsViewDto implements Serializable {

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
     * 产前会议主键
     */
    private String prePlanMeetingId;

    /**
     * 会议记录类别(0:大货参考资料|1:产前版鉴定意见|2:会议记录|3:会后需跟进和落实事项)
     */
    private Integer meetingCategory;

    /**
     * 会议记录项目code(数据来源:数据字典)
     */
    private String meetingRecordProjectCode;

    /**
     * 会议记录项目名称(数据来源:数据字典)
     */
    private String meetingRecordProjectName;

    /**
     * 是否准备(0:YES|1:NO|2:无)
     */
    private Integer prepareStatus;

    /**
     * 审核意见
     */
    private String reviewOpinion;

    /**
     * 鉴定意见
     */
    private String appraisalOpinion;

    /**
     * 内容详情
     */
    private String contentDetails;

    /**
     * 责任人
     */
    private String responsiblePerson;

    /**
     * 责任人名称
     */
    private String responsiblePersonName;


    /**
     * 完成期限
     */
    private LocalDate deadlineDate;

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
     * 排序
     */
    private Integer sort;

}
