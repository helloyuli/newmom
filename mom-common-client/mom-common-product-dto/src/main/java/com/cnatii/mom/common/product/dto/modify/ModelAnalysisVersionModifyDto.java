package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式分析版本表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisVersionModifyDto implements Serializable {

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
     * 款式分析版本主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式工序分析主键
     */
    private String analysisId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    /**
     * 款式工序分析审核记录主键
     */
    private String operateAuditId;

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

}
