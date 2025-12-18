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
 * 班组定位-款式品类
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TeamPositioningStyleClassify extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 班组定位主键
     */
    private String teamPositioningId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;

    /**
     * 季度代码
     */
    private String quarterDictionaryDetailCode;

    /**
     * 顺序
     */
    private Integer sort;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
