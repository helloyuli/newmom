package com.cnatii.mom.common.data.dto.view;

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
 * 计量单位采购单位关联表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseUnitViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 计量单位采购单位关联表
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 计量单位主键
     */
    private String unitId;

    /**
     * 计量单位code
     */
    private String unitCode;

    /**
     * 计量单位name
     */
    private String unitName;

    /**
     * 采购单位
     */
    private String purchaseUnit;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;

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

}
