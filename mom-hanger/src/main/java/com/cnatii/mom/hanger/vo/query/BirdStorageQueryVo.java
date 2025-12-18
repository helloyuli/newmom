package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "鸟勾存储站位库存VO")
public class BirdStorageQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "鸟勾存储站位库存id")
    private String id;

    @Schema(description = "鸟勾存储站位库存id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "衣架数量")
    private Integer bridStorageSum;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "国家编号")
    private String countryCode;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "鸟勾仓储id集合")
    private List<String> bridStorageIds;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
