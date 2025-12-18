package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 销售订单详情表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OrderDetails extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单详情主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 订单主键
     */
    private String orderId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint ;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 数量
     */
    private Long number;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * escm 主键
     * */
    private String escmId;
}
