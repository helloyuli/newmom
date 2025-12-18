package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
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
 * 库位维护表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WarehouseLocal extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


    /**
     * 库区主键
     */
    private String areaId;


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
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
