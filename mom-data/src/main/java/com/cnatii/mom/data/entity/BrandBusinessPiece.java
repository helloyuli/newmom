package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 业务板块品牌关联表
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
public class BrandBusinessPiece implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 业务板块品牌关联表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 租户ID
     * */
    private String tenantId;

    /**
     * 业务板块主键
     */
    private String businessPieceId;

    /**
     * 业务板块主键
     */
    private String brandId;

}
