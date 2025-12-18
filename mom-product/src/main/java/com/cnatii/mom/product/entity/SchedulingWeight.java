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
 * 预排产权重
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
public class SchedulingWeight extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 预排产权重主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 顺序
     */
    private Integer sort;

    /**
     * 优先规则(0:随机 1:班组效率 2:班组空挡时间 3:班组款式品类定位顺序 4:班组顺序)
     */
    private Integer priorityRule;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
