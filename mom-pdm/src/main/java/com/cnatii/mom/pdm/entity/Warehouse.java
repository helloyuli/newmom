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
 * 仓库维护表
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
public class Warehouse extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 仓库编码
     */
    private String warehouseCode;


    /**
     * 仓库名称
     */
    private String warehouseName;


    /**
     * 仓库容量
     */
    private String warehouseCapacity;


    /**
     * 可用容量
     */
    private String availableCapacity;


    /**
     * 单位编码
     */
    private String unitCode;


    /**
     * 单位名称
     */
    private String unitName;


    /**
     * 状态(1-启用,0-禁用)
     */
    private Boolean status;


    /**
     * 仓库地址
     */
    private String warehouseAddress;


    /**
     * 联系人
     */
    private String contactPerson;


    /**
     * 联系电话
     */
    private String tel;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
