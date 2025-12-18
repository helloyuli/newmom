package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置主表
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelJumpYard extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 基础尺码类型字典ID
     */
    private String baseSizeTypeDictionaryCode;


    /**
     * 基础尺码类型字典名称
     */
    private String baseSizeTypeDictionaryName;


    /**
     * 基础尺码ID
     */
    private String baseSizeId;


    /**
     * 基础尺码值
     */
    private String baseSizeLabel;

    /**
     * 排序号
     */
    private Integer sortNum;


    /**
     * 备注
     */
    private String memo;


}
