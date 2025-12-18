package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisOperateAuditViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 租户ID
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
     * 款式工序分析主键
     */
    private String analysisId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号
     */
    private String produceArticleNo;


    /**
     * 审核主键-冗余
     */
    private String operateAuditId;

    /**
     * 款式工序分析阶段
     */
    private Integer stage;

    /**
     * 审核状态(0-否,1-是)
     */
    private Integer auditStatus;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核人主键
     */
    private String auditPerson;

    /**
     * 审核人姓名
     */
    private String auditPersonName;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Integer delFlag;

    /**
     * 是否存在生产中人机的状态
     */
    private Integer productRankFlag;

    /**
     * 是否置灰的标志
     */
    private Boolean disabled;

    /**
     * 是否为线上版本(1是|0否)
     */
    private Boolean isOnline;

}
