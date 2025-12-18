package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class SupermarketStockQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "款号模糊匹配")
    private String likeModelCode;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度code")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "颜色模糊匹配")
    private String likeColour;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "组合查询(裁片名称、裁片编码、对应布料、款号)")
    private String composeQuery;
}
