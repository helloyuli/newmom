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
 * 款式分析版本表
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisVersion extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式分析版本主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
