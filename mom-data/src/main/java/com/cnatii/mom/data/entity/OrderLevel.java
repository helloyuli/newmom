package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 订单系数
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OrderLevel extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 订单系数主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 数量起
     */
    private Integer orderNumberBegin;

    /**
     * 数量止
     */
    private Integer orderNumberEnd;

    /**
     * 订单系数
     */
    private BigDecimal orderLevel;

    /**
     * 品牌Id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 工段Id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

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
