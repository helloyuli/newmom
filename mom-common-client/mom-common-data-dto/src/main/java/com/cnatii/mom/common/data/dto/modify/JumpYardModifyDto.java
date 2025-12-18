package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 跳码配置主表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class JumpYardModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 部件主键
     */
    private String id;
    private String tenantId;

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
     * 是否启用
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

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
