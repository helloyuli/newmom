package com.cnatii.mom.pdm.vo.input;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 进度追踪表导出对象
 *
 * @author WangY
 * @date 2025/01/08
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiProgressTrackingVo {

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "是否追单")
    private String chaseOrderName;

    @ExcelProperty(value = "色组")
    private String colorName;

    @ExcelProperty(value = "色组数量")
    private Integer colorNameQuantity;

    @ExcelProperty(value = "sku数")
    private Integer skuNum;

    @ExcelProperty(value = "总数")
    private Integer totalNum;

    @ExcelProperty(value = "完成数")
    private Integer completeNum;

    @ExcelProperty(value = "订单交期")
    private LocalDate deliveryDate;

    @ExcelProperty(value = "版师名称")
    private String patternMakerName;

    @ExcelProperty(value = "跟单员工名称")
    private String merchandiserName;

    @ExcelProperty(value = "打样任务状态")
    private String samplingStatusName;

    @ExcelProperty(value = "缝制工")
    private String allocationPersonName;

    @ExcelProperty(value = "版师实际完成时间")
    private String patternMakerTime;

    @ExcelProperty(value = "唛架实际完成时间")
    private String markerTime;

    @ExcelProperty(value = "印绣花实际完成时间")
    private String printingEmbroideryTime;

    @ExcelProperty(value = "烫/膜/激光实际完成时间")
    private String hotFilmLaserTime;

    @ExcelProperty(value = "面料齐套预计完成时间")
    private String fabricPlanFinishTime;

    @ExcelProperty(value = "面料齐套完成时间")
    private String fabricTime;

    @ExcelProperty(value = "辅料齐套预计完成时间")
    private String accessoriesPlanFinishTime;

    @ExcelProperty(value = "辅料齐套完成时间")
    private String accessoriesTime;

    @ExcelProperty(value = "裁剪实际完成时间")
    private String cropTime;

    @ExcelProperty(value = "缝制计划完成时间")
    private String sewPlanFinishTime;

    @ExcelProperty(value = "缝制实际完成时间")
    private String sewTime;

}
