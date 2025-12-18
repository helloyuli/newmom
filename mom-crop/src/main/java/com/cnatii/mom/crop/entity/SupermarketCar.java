package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 裁片车管理
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class SupermarketCar extends TenantEntity {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁片车编号
     */
    private String carCode;

    /**
     * 裁片车类型
     */
    private String carType;

    /**
     * 禁用状态(0:禁用1:启用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean carStatus;

    /**
     * 当前库位ID
     */
    private String locationId;
}
