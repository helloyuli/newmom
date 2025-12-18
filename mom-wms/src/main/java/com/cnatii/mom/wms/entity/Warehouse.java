package com.cnatii.mom.wms.entity;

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
 * WMS仓库表
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Warehouse extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 仓库编码
     */
    private String warehouseCode;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 仓库类型(1:成品仓2:面料仓3:辅料仓4:暂存仓)
     */
    private String warehouseType;

    /**
     * 仓库容量
     */
    private BigDecimal warehouseSum;

    /**
     * 可用容量
     */
    private BigDecimal warehouseUsesum;

    /**
     * 仓库地址
     */
    private String warehouseAddres;

    /**
     * 计量单位
     */
    private String warehouseUnit;

    /**
     * 仓库状态(1:启用 0:禁用)
     */
    private Boolean warehouseStatus;

    /**
     * 联系人
     */
    private String contacter;

    /**
     * 联系人电话
     */
    private String contacterPhone;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
