package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * 款条码码表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelBarcode extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 入库状态(0-否 1-是)
     */
    private Boolean stockStuts;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;

    /**
     * 分配人员
     */
    private String assignEmployees;

    /**
     * 分配时间
     */
    private LocalDateTime allocateTime;

}
