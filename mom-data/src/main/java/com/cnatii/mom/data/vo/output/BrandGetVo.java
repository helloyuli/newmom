package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "品牌表VO")
@AllArgsConstructor
@NoArgsConstructor
public class BrandGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌表主键")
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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "pdm展示")
    private Integer pdmShow;

    @Schema(description = "pdm展示中文")
    private String pdmShowName;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;

    @Schema(description = "尺码类型代码")
    private String sizeTypeCode;

    @Schema(description = "尺码类型名称")
    private String sizeTypeName;

    @Schema(description = "品牌类别")
    private String brandCategories;

    @Schema(description = "启用标志（1-启用，0-禁用）")
    private Integer enableFlag;

    @Schema(description = "启用标志名称（1-是，0-否）")
    private String enableFlagName;
}
