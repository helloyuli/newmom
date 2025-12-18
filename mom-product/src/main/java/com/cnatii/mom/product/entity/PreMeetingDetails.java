package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 产前会议记录-会议记录明细
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreMeetingDetails extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 排序
     */
    private Integer sort;

}
