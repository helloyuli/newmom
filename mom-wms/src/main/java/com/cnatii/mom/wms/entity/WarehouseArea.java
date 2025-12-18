package com.cnatii.mom.wms.entity;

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
 * WMS仓储库区表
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
public class WarehouseArea extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库区id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 库区编号
     */
    private String areaCode;

    /**
     * 库区名称
     */
    private String areaName;

    /**
     * 库区类型(来源:数据字典）
     */
    private String areaType;

    /**
     * 库区状态(1:启用 0:禁用)
     */
    private Boolean areaStatus;

    /**
     * 所属仓库id（来源:wms_warehouse）
     */
    private String warehouseId;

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
