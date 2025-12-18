package com.cnatii.mom.pdm.dto.view;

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
 * @since 2025-08-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelJumpYardViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 部位数量
     */
    private Integer partCount;

    /**
     * 排序号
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
     * 创建时间
     */
    private LocalDateTime createTime;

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
