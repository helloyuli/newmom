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
 * 鸟勾存储站位库存明细(衣架级别)VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "鸟勾存储站位库存明细(衣架级别)VO")
public class BirdStorageDetailsQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "鸟勾存储站位库存明细id")
    private String id;

    @Schema(description = "鸟勾存储站位库存明细id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "关联鸟勾存储站位库存id")
    private String birdStorageId;

    @Schema(description = "衣架id")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线编号")
    private String lineCode;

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

    @Schema(description = "排序队列值")
    private Long trainSort;

    @Schema(description = "鸟勾衣架在库状态(0:未出库1:已出库)")
    private Long bridStorageDetailsStatus;

    @Schema(description = "单件流id")
    private String singleFlowId;

    @Schema(description = "单件流编号")
    private String singleFlowCode;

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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
