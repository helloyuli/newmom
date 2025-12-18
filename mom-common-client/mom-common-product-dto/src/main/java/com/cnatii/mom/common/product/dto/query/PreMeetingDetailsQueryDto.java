package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class PreMeetingDetailsQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
