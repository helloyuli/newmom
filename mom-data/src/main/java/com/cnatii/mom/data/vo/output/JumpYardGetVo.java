package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置主表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "跳码配置主表VO")
public class JumpYardGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "部件主键")
    private String id;

    @Schema(description = "跳码编号")
    private String yardCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "性别-字典表详情-name")
    private String sexDictionaryDetailName;

    @Schema(description = "性别-字典表详情-code")
    private String sexDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    private String udClothingDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "基础尺码类型-字典表id")
    private String baseSizeTypeDictionaryCode;

    @Schema(description = "基础尺码类型-字典name")
    private String baseSizeTypeDictionaryName;

    @Schema(description = "基础尺码ID")
    private String baseSizeId;

    @Schema(description = "基础尺码label")
    private String baseSizeLabel;

    @Schema(description = "部位数量")
    private Integer partCount;

    @Schema(description = "启用状态(0:禁用|1:启用)")
    private Boolean posStatus;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    private String memo;

}
