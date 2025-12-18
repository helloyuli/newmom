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
 * WMS仓储库位表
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
public class WarehouseLocation extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库位id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 库位编号
     */
    private String locationCode;

    /**
     * 库位名称
     */
    private String locationName;

    /**
     * 所属库区id
     */
    private String areaId;

    /**
     * 所属仓库id
     */
    private String warehouseId;

    /**
     * 最低库存
     */
    private BigDecimal minStock;

    /**
     * 最高库存
     */
    private BigDecimal maxStock;

    /**
     * 计量单位
     */
    private String locationUnit;

    /**
     * 库位状态(1:启用 0:禁用)
     */
    private Boolean locationStatus;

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
