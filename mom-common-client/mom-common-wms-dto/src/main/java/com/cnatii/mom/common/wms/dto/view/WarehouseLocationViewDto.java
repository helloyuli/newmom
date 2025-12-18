package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS仓储库位表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarehouseLocationViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库位id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 所属库区Name
     */
    private String areaName;


    /**
     * 所属仓库id
     */
    private String warehouseId;

    /**
     * 所属仓库Name
     */
    private String warehouseName;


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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     *  二维码code
     */
    private String qrCode;

}
