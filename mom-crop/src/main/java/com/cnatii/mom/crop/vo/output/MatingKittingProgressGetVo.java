package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class MatingKittingProgressGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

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

    @Schema(description = "裁片是否外发(0-不外发|1-外发)")
    private Boolean dispatchStatus;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 基础数据品牌
     */
    @Schema(description = "基础数据品牌")
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    /**
     * 累计配套数
     */
    @Schema(description = "累计配套数")
    private Integer accumulateKittingNum;
}
