package com.cnatii.mom.pdm.vo.output;

import lombok.*;
import lombok.experimental.Accessors;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@Schema(description = "样衣进度表-详情返回VO")
public class SampleClothingProgressGetVo implements Serializable {

    private static final long serialVersionUID = 1L;


    /** 款号 */
    @Schema(description = "款号")
    private String modelCode;

    /** 款ID */
    @Schema(description = "款ID")
    private String modelId;

    /** 品类主键 */
    @Schema(description = "品类主键")
    private String styleClassifyId;

    /** 品类名称 */
    @Schema(description = "品类名称")
    private String styleClassifyName;

    /** 品牌主键 */
    @Schema(description = "品牌主键")
    private String brandId;

    /** 品牌名称 */
    @Schema(description = "品牌名称")
    private String brandName;

    /** 季度-字典表详情-name */
    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    /** 季度-字典表详情-code */
    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    /** 阶段-字典表详情-name */
    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    /** 阶段-字典表详情-code */
    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    /** 系列主键 */
    @Schema(description = "系列主键")
    private String seriesId;

    /** 系列名称 */
    @Schema(description = "系列名称")
    private String seriesName;

    /** 总数 */
    @Schema(description = "总数")
    private Integer totalOrderNum;

    /** 跟单员id */
    @Schema(description = "跟单员id")
    private String merchandiser;

    /** 跟单员工名称 */
    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    /** 订单确认日期 */
    @Schema(description = "订单确认日期")
    private LocalDateTime confirmContractDate;

    /** 交期 */
    @Schema(description = "交期")
    private LocalDate deliveryTime;

    /** 出货日期 */
    @Schema(description = "出货日期")
    private LocalDateTime shipmentDate;

    /** 版师id */
    @Schema(description = "版师id")
    private String patternMaker;

    /** 版师名称 */
    @Schema(description = "版师名称")
    private String patternMakerName;

    /** 打版确认日期 */
    @Schema(description = "打版确认日期")
    private LocalDateTime patternConfirmDate;

    /** 唛架师ID */
    @Schema(description = "唛架师ID")
    private String markerMakerId;

    /** 唛架师姓名 */
    @Schema(description = "唛架师姓名")
    private String markerMakerName;

    /** 唛架师确认日期 */
    @Schema(description = "唛架师确认日期")
    private LocalDateTime markerMakerConfirmDate;

    /** 裁剪班组id */
    @Schema(description = "裁剪班组id")
    private String cropWorkshopId;

    /** 裁剪班组code */
    @Schema(description = "裁剪班组code")
    private String cropWorkshopCode;

    /** 裁剪班组名称 */
    @Schema(description = "裁剪班组名称")
    private String cropWorkshopName;

    /** 裁剪完成日期 */
    @Schema(description = "裁剪完成日期")
    private LocalDateTime cropRealityEndTime;

    /** 印绣花完成日期 */
    @Schema(description = "印绣花完成日期")
    private LocalDate embroideryActualRecycleTime;

    /** 车缝开始日期 */
    @Schema(description = "车缝开始日期")
    private LocalDateTime sewingStartTime;

    /** 车缝完成日期 */
    @Schema(description = "车缝完成日期")
    private LocalDateTime sewingEndTime;
}