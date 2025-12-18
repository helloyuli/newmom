package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 品牌表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新品牌表VO")
@AllArgsConstructor
@NoArgsConstructor
public class BrandPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌表主键", required = true)
    @NotBlank(message = "品牌表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "品牌代码")
    private String brandCode;

    @Schema(description = "品牌名称")
    private String brandName;
    @Schema(description = "ESCM品牌名称")
    private String escmBrandName;

    @Schema(description = "来源标志")
    private String source;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "pdm展示")
    private Integer pdmShow;

    @Schema(description = "尺码类型代码")
    private String sizeTypeCode;

    @Schema(description = "品牌类别")
    private String brandCategories;

    @Schema(description = "启用标志（1-启用，0-禁用）")
    private Integer enableFlag;
}
