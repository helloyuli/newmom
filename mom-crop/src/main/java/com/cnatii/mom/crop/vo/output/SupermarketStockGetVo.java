package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片库存表VO
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片库存表VO")
public class SupermarketStockGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "品牌name")
    private String brandName;

    @Schema(description = "国家code")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
}
