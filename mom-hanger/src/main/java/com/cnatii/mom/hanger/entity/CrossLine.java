package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂跨线配置
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CrossLine extends TenantEntity {

    /**
     * 吊挂跨线表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 前置产线ID
     */
    private String preLineId;

    /**
     * 后置产线ID
     */
    private String backLineId;

    /**
     * 启用状态(0:停用|1:启用)
     */
    private Boolean crossStatus;

    /**
     * 备注
     */
    private String remarks;
}
