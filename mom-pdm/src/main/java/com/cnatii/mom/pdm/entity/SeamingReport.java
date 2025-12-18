package com.cnatii.mom.pdm.entity;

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
 * 缝制报工表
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
public class SeamingReport extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 款条码主键
     */
    private String modelBarcodeId;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 领料表id
     */
    private String pickMaterialId;


    /**
     * 报工人id
     */
    private String reportPersonId;


    /**
     * 报工人名称
     */
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;


    /**
     * 报工审核状态(0-待审核,1-审核通过,2-审核不通过)
     */
    private Byte reportStatus;

    /**
     * 审核数量
     */
    private Integer auditQuantity;

    /**
     * 审核人id
     */
    private String auditPersonId;


    /**
     * 审核人name
     */
    private String auditPersonName;

    /**
     * 报工备注
     */
    private String memo;


    /**
     * 套装标识单个(T1，T2)
     */
    private String suit;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
