package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 款详情条码详情表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款详情条码详情表VO")
public class ModelDetailBarcodeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款条码主键")
    private String modelBarcodeId;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣工厂")
    private String sampleFactoryName;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "品名")
    private String styleClassifyName;
    /**
     * 基础数据品牌-主键
     */
    @Schema(description = "品牌")
    private String brandName;

    /**
     * 季度-字典表详情-code
     */
    @Schema(description = "季度")
    private String quarterDictionaryDetailName;
    /**
     * 阶段-字典表详情-code
     */
    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    /**
     * 性别-字典表详情-mame
     */
    @Schema(description = "性别")
    private String sexDictionaryDetailName;

    /**
     * 上下装-字典表详情-name
     */
    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;


    /**
     * 针梭织-字典表详情-name
     */
    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "版师")
    private String markerName;

    @Schema(description = "样衣工")
    private String seamingReportPersonName;

    /**
     * 款式图片集合
     */
    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "二维码Code")
    private String qrCode;

    @Schema(description = "任务质检款式尺寸尺码ID")
    private String samplingTaskQualityMeasureId;

    /**
     * 交期
     */
    @Schema(description = "交期")
    private LocalDate deliveryDate;
}
