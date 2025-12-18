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
 * 裁片超市库位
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
public class SupermarketLocation extends TenantEntity {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 库位名称
     */
    private String locationName;

    /**
     * 库位区域ID
     */
    private String regId;

    /**
     * 禁用状态(0:禁用1:启用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean locationStatus;
}
