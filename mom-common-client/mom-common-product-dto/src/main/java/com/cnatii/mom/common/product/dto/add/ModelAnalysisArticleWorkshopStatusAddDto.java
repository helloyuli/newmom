package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工价创建货号工段状态表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleWorkshopStatusAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 工价创建状态表主键
     * */
    private String articleStatusId;

    /**
     * 工价创建状态表主键
     * */
    private List<String> articleStatusIdList;


    /**
     * 是否拆分按照货号推送工价(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;

    /**
     * 翻单前缀
     */
    private String turnOrderPrefix;
}
