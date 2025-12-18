package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 跳码配置主表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataJumpYardQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 部件主键
     */
    private String id;

    /**
     * 租户id
     */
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
     * 启用状态(0:禁用|1:启用)
     */
    private Boolean posStatus;

    /**
     * 品牌ID
     */
    private List<String> brandIdList;

    /**
     * 性别-字典表详情-code
     */
    private List<String> sexDictionaryDetailCodeList;


    /**
     * 上下装-字典表详情-code
     */
    private List<String> udClothingDictionaryDetailCodeList;

    /**
     * 基础尺码类型-字典表code
     */
    private List<String> baseSizeTypeDictionaryCodeList;

}
