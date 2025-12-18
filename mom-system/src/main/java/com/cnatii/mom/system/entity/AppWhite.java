package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * <p>
 * 应用接口白名单
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AppWhite extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 白名单主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 应用授权ID
     */
    private String authorizeId;

    /**
     * 接口名称
     */
    private String interName;

    /**
     * 接口URL
     */
    private String interUrl;
}
