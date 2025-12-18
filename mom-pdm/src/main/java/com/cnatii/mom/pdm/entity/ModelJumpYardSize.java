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
 * 跳码配置基础码表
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
public class ModelJumpYardSize extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 跳码配置主表ID
     */
    private String jumpYardId;


    /**
     * 跳码配置主表ID
     */
    private String modelSizeGroupId;


    /**
     * 度量方法
     */
    private String measurementMethhod;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部位代码说明
     */
    private String partCodeMemo;


    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;


    /**
     * 排序号
     */
    private Integer sortNum;


}
