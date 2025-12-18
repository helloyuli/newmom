package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工价审核记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleAuditHisQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
}
