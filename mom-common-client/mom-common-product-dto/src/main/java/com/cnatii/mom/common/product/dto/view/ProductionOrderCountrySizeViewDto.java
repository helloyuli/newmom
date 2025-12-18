package com.cnatii.mom.common.product.dto.view;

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
public class ProductionOrderCountrySizeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    /**
     * 生产订单主键
     */
    private String productionOrderCountryId;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 数量
     */
    private Long number;

    /**
     * sap 尺码行号
     */
    private String vbelp;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     *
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
