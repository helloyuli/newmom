package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SampleClothingProgressQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款ID")
    private String modelId;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "系列主键")
    private String seriesId;

    @Schema(description = "系列名称")
    private String seriesName;

    @Schema(description = "总数")
    private Integer totalOrderNum;

    @Schema(description = "跟单员id")
    private String merchandiser;

    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    @Schema(description = "订单确认日期")
    private LocalDateTime confirmContractDate;

    @Schema(description = "交期")
    private LocalDate deliveryTime;

    @Schema(description = "出货日期")
    private LocalDateTime shipmentDate;

    @Schema(description = "版师id")
    private String patternMaker;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "打版确认日期")
    private LocalDateTime patternConfirmDate;

    @Schema(description = "唛架师ID")
    private String markerMakerId;

    @Schema(description = "唛架师姓名")
    private String markerMakerName;

    @Schema(description = "唛架师确认日期")
    private LocalDateTime markerMakerConfirmDate;

    @Schema(description = "裁剪班组id")
    private String cropWorkshopId;

    @Schema(description = "裁剪班组code")
    private String cropWorkshopCode;

    @Schema(description = "裁剪班组名称")
    private String cropWorkshopName;

    @Schema(description = "裁剪完成日期")
    private LocalDateTime cropRealityEndTime;

    @Schema(description = "印绣花完成日期")
    private LocalDate embroideryActualRecycleTime;

    @Schema(description = "车缝开始日期")
    private LocalDateTime sewingStartTime;

    @Schema(description = "车缝完成日期")
    private LocalDateTime sewingEndTime;

} 