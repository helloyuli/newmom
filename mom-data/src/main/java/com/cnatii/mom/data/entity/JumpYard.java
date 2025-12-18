package com.cnatii.mom.data.entity;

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
 * @since 2025-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class JumpYard extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 跳码编号
     */
    private String yardCode;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 性别-字典表详情-name
     */
    private String sexDictionaryDetailName;


    /**
     * 性别-字典表详情-code
     */
    private String sexDictionaryDetailCode;


    /**
     * 上下装-字典表详情-name
     */
    private String udClothingDictionaryDetailName;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 基础尺码类型-字典表id
     */
    private String baseSizeTypeDictionaryCode;

    /**
     * 基础尺码类型-字典name
     */
    private String baseSizeTypeDictionaryName;

    /**
     * 基础尺码ID
     */
    private String baseSizeId;

    /**
     * 基础尺码label
     */
    private String baseSizeLabel;

    /**
     * 部位数量
     */
    private Integer partCount;

    /**
     * 启用状态(0:禁用|1:启用)
     */
    private Boolean posStatus;
    /**
     * 排序
     */
    private Integer sortNum;

    /**
     * 备注
     */
    private String memo;


}
