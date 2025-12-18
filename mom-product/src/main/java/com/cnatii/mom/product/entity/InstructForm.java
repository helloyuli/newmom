package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 工作指令单表
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructForm extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 工作指令单主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 1 启用,0 禁用
     */
    private Integer status;

    /**
     * 1 被使用,0 未使用
     */

    private Integer used;


    /**
     * 款式主键
     */
    private String styleId;


    /**
     * 布种
     */
    private String clothSeed;

    /**
     * 工作指令单号
     */
    private String instructFormCode;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 款号
     */
    @TableField(exist = false)
    private String modelCode;

    /**
     * 品名
     */
    @TableField(exist = false)
    private String styleClassifyName;

    /**
     * 订单数量
     */
    @TableField(exist = false)
    private String orderNumber;

    /**
     * 颜色
     */
    @TableField(exist = false)
    private String colors;

    /**
     * 尺码
     */
    @TableField(exist = false)
    private String measures;


    /**
     * 顺序号
     */
    @TableField(exist = false)
    private String nextNumber;


    /**
     * 若是是1 则说明未生成裁剪计划
     * 裁剪计划状态(1-待下发,2-已下发,3-已撤回)
     */
    private Integer cropPlantStatus;

}
