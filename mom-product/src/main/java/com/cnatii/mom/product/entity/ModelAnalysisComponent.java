package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serial;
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
 * 款式工序法分析部件表
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisComponent extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析部件表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式工序分析表主键
     */
    private String analysisId;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;


    /**
     * 部件做工说明
     * */
    private String componentExplain;

    /**
     * 部件类型
     * */
    private String componentType;

    /**
     * 排序序号
     */
    private Integer sortNumber;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
