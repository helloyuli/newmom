package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单关联国家DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderCountryInfoLinkAddDto implements Serializable {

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
     * 租户ID
     */
    private String tenantId;

    /**
     * 生产订单国家关联视图主键
     */
    private String productionOrderCountryInfoId;

    /**
     * 生产订单国家关联主键
     */
    private String productionOrderCountryId;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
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
