package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 样衣进度DTO
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleClothingProgressQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 页码 */
    private Integer index;

    /** 每页大小(分页查询必传) */
    private Integer size;

    /** 款号 */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCode;

    /** 款ID */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String modelId;

    /** 品类主键 */
    private String styleClassifyId;

    /** 品类名称 */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;

    /** 品牌主键 */
    private String brandId;

    /** 品牌名称 */
    private String brandName;

    /** 季度-字典表详情-name */
    private String quarterDictionaryDetailName;

    /** 季度-字典表详情-code */
    private String quarterDictionaryDetailCode;

    /** 阶段-字典表详情-name */
    private String stageDictionaryDetailName;

    /** 阶段-字典表详情-code */
    private String stageDictionaryDetailCode;

    /** 系列主键 */
    private String seriesId;

    /** 系列名称 */
    @QueryWrapperConfig(field = "series_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String seriesName;

    /** 总数 */
    private Integer totalOrderNum;

    /** 跟单员id */
    private String merchandiser;

    /** 跟单员工名称 */
    @QueryWrapperConfig(field = "merchandiser_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String merchandiserName;

    /** 订单确认日期 */
    private LocalDateTime confirmContractDate;

    /** 交期 */
    private LocalDate deliveryTime;

    /** 出货日期 */
    private LocalDateTime shipmentDate;

    /** 版师id */
    private String patternMaker;

    /** 版师名称 */
    @QueryWrapperConfig(field = "pattern_maker_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String patternMakerName;

    /** 打版确认日期 */
    private LocalDateTime patternConfirmDate;

    /** 唛架师ID */
    private String markerMakerId;

    /** 唛架师姓名 */
    @QueryWrapperConfig(field = "marker_maker_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String markerMakerName;

    /** 唛架师确认日期 */
    private LocalDateTime markerMakerConfirmDate;

    /** 裁剪班组id */
    private String cropWorkshopId;

    /** 裁剪班组code */
    private String cropWorkshopCode;

    /** 裁剪班组名称 */
    @QueryWrapperConfig(field = "crop_workshop_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String cropWorkshopName;

    /** 裁剪完成日期 */
    private LocalDateTime cropRealityEndTime;

    /** 印绣花完成日期 */
    private LocalDate embroideryActualRecycleTime;

    /** 车缝开始日期 */
    private LocalDateTime sewingStartTime;

    /** 车缝完成日期 */
    private LocalDateTime sewingEndTime;

}
