package com.cnatii.mom.common.pdm.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 缝制报工用户汇总表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummaryViewDto implements Serializable {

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
     * 款式id
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 班组主键
     */
    private String workTeamId;

    /**
     * 班组名称
     */
    private String workTeamName;

    /**
     * 报工人id
     */
    private String reportPersonId;

    /**
     * 工号
     */
    private String reportPersonWorkNo;

    /**
     * 报工人名称
     */
    private String reportPersonName;

    /**
     * 报工数量
     */
    private Integer reportNum;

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
     * 品名
     */
    private String styleClassifyName;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     */
    private String stageDictionaryDetailName;

    /**
     * 总件数
     */
    private Integer totalTaskNum;

    /**
     * 品检报工数
     */
    private Long qualitySampleNum;

    /**
     * 协助人
     */
    private String assistUserNameJoin;

    /**
     * 样衣工
     */
    private String sampleingTaskUserNameJoin;

    /**
     * 协助工时
     */
    private BigDecimal assistHours;
    /**
     * 异常工时工时
     */
    private BigDecimal problemHours;

    /**
     * 报工审核状态(0-待审核,1-审核通过,2-审核不通过)
     */
    private Byte reportStatus;

    /**
     * 报工审核状态名称
     */
    private String reportStatusName;
    /**
     * 审核数量
     */
    private Integer auditQuantity;

    /**
     * 审核人id
     */
    private String auditPersonId;

    /**
     * 审核人name
     */
    private String auditPersonName;


    /**
     * 报工时间
     */
    private LocalDateTime reportTime;

    /**
     * 审核时间
     */
    private LocalDateTime AuditTime;
    /**
     * 业务板块code
     */
    private String businessPieceId;
    /**
     * 业务板块名称
     */
    private String businessPieceName;
    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 尺码拼接
     */
    private String measureJoin;
}
