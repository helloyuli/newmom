package com.cnatii.mom.common.pdm.dto.modify;

import cn.hutool.json.JSONArray;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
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
 * 款式细码表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDetailSizeModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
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
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 数量
     */
    private Integer quantity;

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

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;


    private JSONArray dataSourceArray;


    /**
     * 尺码分类
     */
    private String measureType;

}
