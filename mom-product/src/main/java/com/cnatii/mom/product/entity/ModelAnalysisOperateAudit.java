package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisOperateAudit extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号
     */
    private String produceArticleNo;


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
     * 是否为线上版本(1是|0否)
     */
    private Boolean isOnline;

}
