package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 跳码配置基础码表DTO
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
public class DataJumpYardSizeViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部件主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 跳码配置主表ID
     */
    private String jumpYardId;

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

    /**
     * 跳码配置子表
     */
    private List<DataJumpYardSizeDetailViewDto> jumpYardSizeDetailList;

}
