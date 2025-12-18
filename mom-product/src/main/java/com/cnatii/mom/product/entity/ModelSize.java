package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


/**
 * <p>
 * 款式基础信息-关联尺码
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSize  extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式尺码Id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 双周计划排序
     */
    private Integer biweeklySort;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
