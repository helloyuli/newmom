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
 * WMS仓储库区表DTO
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
public class WarehouseAreaViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库区id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 库区编号
     */
    private String areaCode;

    /**
     * 库区名称
     */
    private String areaName;

    /**
     * 库区类型(1:拣货区 2:备料区）
     */
    private String areaType;
    /**
     * 库区类型Name
     */
    private String areaTypeName;

    /**
     * 库区状态(1:启用 0:禁用)
     */
    private Boolean areaStatus;

    /**
     * 所属仓库id（来源:wms_warehouse）
     */
    private String warehouseId;
    /**
     * 所属仓库name（来源:wms_warehouse）
     */
    private String warehouseName;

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
