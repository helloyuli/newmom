package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工价审核记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleAuditHisViewDto implements Serializable {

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
     * 货号
     */
    private String articleNo;

    /**
     * 款式工序分析主键
     */
    private String analysisId;

    /**
     * 工序分析货号状态表主键
     */
    private String articleStatusId;

    /**
     * 任务创建人工号
     */
    private String createJobPerson;

    /**
     * 任务创建人名称
     */
    private String createJobPersonName;

    /**
     * 类型(1-确认,2-审核)
     */
    private Integer type;

    /**
     * 类型名称
     * */
    private String typeName;

    /**
     * 审核人
     */
    private String auditPerson;

    /**
     * 审核人名称
     */
    private String auditPersonName;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 操作类型(1-审核通过,2-驳回)
     */
    private Integer actionType;

    /**
     * 操作类型中文
     * */
    private String actionTypeName;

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
     * 备注
     * */
    private String memo;

    /**
     * 工段code
     * */
    private String workshopCode;

    /**
     * 工段name
     * */
    private String workshopName;
}
