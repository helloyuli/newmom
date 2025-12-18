package com.cnatii.mom.common.pdm.dto.view;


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
 * 库位维护表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarehouseLocalViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 库位代码
     */
    private String localCode;

    /**
     * 库位名称
     */
    private String localName;

    /**
     * 仓库主键
     */
    private String warehouseId;
    private String warehouseName;

    /**
     * 库区主键
     */
    private String areaId;
    private String areaName;

    /**
     * 最小库存量
     */
    private Integer minInventory;

    /**
     * 最大库存量
     */
    private Integer maxInventory;

    /**
     * 单位编码
     */
    private String unitCode;

    /**
     * 单位名称
     */
    private String unitName;

    /**
     * 状态(0-禁用,1-启用)
     */
    private Boolean status;

    /**
     * 备注
     */
    private String memo;

    /**
     * 二维码图片地址
     */
    private String imgUrl;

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
