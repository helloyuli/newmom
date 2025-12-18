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
 * 物料领料明细
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MaterialPickingDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 领料单详情明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 物料单明细主键
     */
    private String pdmMaterialId;


    /**
     * 物料编码
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 领料人
     */
    private String picker;


    /**
     * 领料人名称
     */
    private String pickerName;


    /**
     * 库存数量
     */
    private Integer inventoryNumber;


    /**
     * 出库数量
     */
    private Integer outboundNumber;


    /**
     * 剩余数量
     */
    private Integer surplusNumber;

    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
