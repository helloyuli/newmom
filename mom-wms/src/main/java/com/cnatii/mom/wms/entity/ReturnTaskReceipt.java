package com.cnatii.mom.wms.entity;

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
 * 退货任务
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReturnTaskReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 退货任务id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 退货任务单号
     */
    private String returnTaskNumber;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 退货状态(0:待开始 1:进行中 2:已完成 3:已取消)
     */
    private Integer returnStatus;


    /**
     * 退货原因
     */
    private String returnReason;


    /**
     * 备注
     */
    private String remark;


}
