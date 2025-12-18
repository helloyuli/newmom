package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 产前样技术
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreProductionSample extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前任务主键
     */
    private String preJobId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 任务状态(0:待分配|1:已分配|2:已完成)
     */
    private Integer taskStatus;


    /**
     * 节点(0:制版|1:唛架)
     */
    private Integer tsakNode;


    /**
     * 分配人(员工id,员工id)
     */
    private String assigneePeoples;


    /**
     * 完成人
     */
    private String completePeople;


    /**
     * 完成时间
     */
    private LocalDateTime completeTime;


}
