package com.cnatii.mom.crop.entity;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 裁剪床次报工记录表
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormRelation extends TenantEntity {

    /**
     * 裁剪指令单主键
     */
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
