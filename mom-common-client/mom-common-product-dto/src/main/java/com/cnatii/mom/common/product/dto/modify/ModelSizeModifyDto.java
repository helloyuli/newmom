package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 款式基础信息-关联尺码DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSizeModifyDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 款式尺码Id
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 尺码类型-字典表详情-name
     */
    private String sizeDictionaryDetailName;

    /**
     * 尺码类型-字典表详情-code
     */
    private String sizeDictionaryDetailCode;

    /**
     * 基础数据-尺码id
     */
    private String dataSizeId;

    /**
     * 基础数据-尺码name
     */
    private String dataSizeName;

    /**
     * 排序
     */
    private Integer sort;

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
