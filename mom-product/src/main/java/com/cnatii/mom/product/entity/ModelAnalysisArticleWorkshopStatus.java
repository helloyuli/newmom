package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 工价创建货号工段状态表
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleWorkshopStatus extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 工序分析主键
     */
    private String analysisId;


    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 工段
     */
    private String workshop;


    /**
     * 工段代码
     */
    private String workshopNo;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工价上传状态
     */
    private Integer status;


    /**
     * 确认人
     */
    private String confirmPerson;


    /**
     * 确认人名称
     */
    private String confirmPersonName;


    /**
     * 确认完成时间
     */
    private LocalDateTime confirmTime;


    /**
     * 确认备注
     */
    private String confirmMemo;


    /**
     * 审核提交状态(0-未提交,1-已提交)
     */
    private Integer auditSubmitFlag;


    /**
     * 同步状态(0-未同步,1-已同步)
     */
    private Integer syncFlag;


    /**
     * 审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
     */
    private Integer auditStatus;


    /**
     * 审批路径
     */
    private String passAuditPath;


    /**
     * 审批人
     */
    private String auditPerson;


    /**
     * 审批人名称
     */
    private String auditPersonName;


    /**
     * 审批完成时间
     */
    private LocalDateTime auditTime;


    /**
     * 审核备注
     */
    private String auditMemo;


    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 是否拆分按照货号推送工价(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;

    /**
     * 翻单前缀
     */
    private String turnOrderPrefix;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
