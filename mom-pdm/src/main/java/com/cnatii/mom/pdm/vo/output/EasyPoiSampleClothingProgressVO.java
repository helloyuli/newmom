package com.cnatii.mom.pdm.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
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
public class EasyPoiSampleClothingProgressVO implements Serializable {

    private static final long serialVersionUID = 1L;


    /** 款号 */
    @Excel(name = "款号")
    private String modelCode;

    /** 品类名称 */
    @Excel(name = "品名")
    private String styleClassifyName;

    /** 品牌名称 */
    @Excel(name = "品牌")
    private String brandName;

    /** 季度-字典表详情-name */
    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    /** 阶段-字典表详情-name */
    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    /** 系列名称 */
    @Excel(name = "系列")
    private String seriesName;

    /** 总数 */
    @Excel(name = "总件数")
    private Integer totalOrderNum;

    /** 跟单员工名称 */
    @Excel(name = "跟单员")
    private String merchandiserName;

    /** 订单确认日期 */
    @Excel(name = "订单确认日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime confirmContractDate;

    /** 交期 */
    @Excel(name = "交期", format = "yyyy-MM-dd", width = 18)
    private LocalDate deliveryTime;

    /** 出货日期 */
    @Excel(name = "出货日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime shipmentDate;

    /** 版师名称 */
    @Excel(name = "版师")
    private String patternMakerName;

    /** 打版确认日期 */
    @Excel(name = "打版确认日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime patternConfirmDate;

    /** 唛架师姓名 */
    @Excel(name = "唛架师")
    private String markerMakerName;

    /** 唛架师确认日期 */
    @Excel(name = "唛架师确认日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime markerMakerConfirmDate;

    /** 裁剪班组名称 */
    @Excel(name = "裁剪班组名称")
    private String cropWorkshopName;

    /** 裁剪完成日期 */
    @Excel(name = "裁剪完成日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime cropRealityEndTime;

    /** 印绣花完成日期 */
    @Excel(name = "印绣花完成日期", format = "yyyy-MM-dd", width = 22)
    private LocalDate embroideryActualRecycleTime;

    /** 车缝开始日期 */
    @Excel(name = "车缝开始日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime sewingStartTime;

    /** 车缝完成日期 */
    @Excel(name = "车缝完成日期", format = "yyyy-MM-dd HH:mm:ss", width = 22)
    private LocalDateTime sewingEndTime;

}
