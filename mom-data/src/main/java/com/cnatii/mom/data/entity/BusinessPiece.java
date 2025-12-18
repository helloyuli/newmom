package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 业务板块库
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BusinessPiece extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 业务板块表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 业务板块代码
     */
    private String code;

    /**
     * 业务板块名称
     */
    private String name;

    /**
     * 来源标志
     */
    private String source;

    /**
     * 备注
     */
    private String memo;

    /**
     * 排序
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED, insertStrategy = FieldStrategy.IGNORED)
    private Integer sort;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
