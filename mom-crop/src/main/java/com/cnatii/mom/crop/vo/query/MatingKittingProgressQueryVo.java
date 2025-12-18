package com.cnatii.mom.crop.vo.query;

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
 * 配套齐套进度记录表VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配套齐套进度记录表VO")
public class MatingKittingProgressQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号(模糊)")
    private String likeModelCode;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;


    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "裁剪指令单id")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    private String productInstructCropCode;

    @Schema(description = "订单总数")
    private Integer orderNum;

    @Schema(description = "裁剪报工数")
    private Integer cropReportNum;

    @Schema(description = "编号报工数")
    private Integer bianhaoReportNum;

    @Schema(description = "裁片验片数")
    private Integer inspectNum;

    @Schema(description = "裁片外发数")
    private Integer dispatchOutNum;

    @Schema(description = "裁片回收数")
    private Integer dispatchInNum;

    @Schema(description = "回收验片数")
    private Integer dispatchInspectNum;

    @Schema(description = "配套报工数")
    private Integer cropReportRecordNum;

    @Schema(description = "配套数")
    private Integer kittingNum;

    @Schema(description = "配套交接数")
    private Integer kittingDeliverNum;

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
