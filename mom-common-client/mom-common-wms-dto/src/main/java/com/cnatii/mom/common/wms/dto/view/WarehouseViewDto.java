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
 * WMS仓库表DTO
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
public class WarehouseViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 仓库类型Name值
     */
    private String warehouseTypeName;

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
