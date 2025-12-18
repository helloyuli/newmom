package com.cnatii.mom.common.data.dto.modify;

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
public class PurchaseUnitModifyDto implements Serializable {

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
