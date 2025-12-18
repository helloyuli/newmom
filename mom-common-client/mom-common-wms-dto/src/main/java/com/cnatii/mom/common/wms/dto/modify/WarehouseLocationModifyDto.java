package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class WarehouseLocationModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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

}
