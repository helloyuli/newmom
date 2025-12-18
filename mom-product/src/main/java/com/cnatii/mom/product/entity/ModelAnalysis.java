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
 * 款式工序法分析表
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
public class ModelAnalysis extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 阶段(1分析2编排3工价)
     */
    private Integer stage;

    /**
     * 状态
     */
    private Integer status;


    /**
     * 是否存在人机的状态
     * */
    private Integer existRankFlag;

    /**
     * 是否存在派工的状态(0-否,1-是,2-部分同步)
     */
    private Integer existDispatchFlag;

    /**
     * 预估工价
     * */
    private BigDecimal estimateWages;


    /**
     * 套装标识单个(T1,T2)
     * */
    private String suit;

    /**
     * 冻结状态(0未冻结|1已冻结)
     */
    private Boolean freezeStatus;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
