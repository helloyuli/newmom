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
 * 转款时间规则
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TransferTimeRule extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 转款时间规则主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 特殊工艺
     */
    private String specialCraftsmanship;

    /**
     * 培训时间
     */
    private Integer trainingTime;

    /**
     * 裁剪配套日期
     */
    private Integer cropMatchingDate;

    /**
     * 裁剪配齐日期
     */
    private Integer trimmingMatchingDate;

    /**
     * 产前样/报补裁日期
     */
    private Integer prenatalSampleDate;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
