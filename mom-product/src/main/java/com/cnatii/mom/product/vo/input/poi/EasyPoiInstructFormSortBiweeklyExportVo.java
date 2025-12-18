package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

/**
 * 双周计划导入排序
 */
@Data
public class EasyPoiInstructFormSortBiweeklyExportVo {



    @Excel(name = "序号")
    private Integer serialNumber;

//    @Excel(name = "序号")
//    private Integer sortNum;

    @Excel(name = "颜色")
    private String colour;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @Excel(name = "尺码")
    private String measures;

    @Excel(name = "件数")
    private Integer quality;

    @Excel(name = "顺序号Id勿动")
    private String id;



    /**
     * 工作指令单序号
     */

    private Integer sort;


    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单设置主键
     */
    private String instructFormCropInfoId;


    /**
     * 款式主键
     */
    private String modelId;



    /**
     * 马克配比数
     */
    private Integer markerProp;




    /**
     * 历史标准数量数量
     */
    private Integer historyStandardQuality;

    /**
     * 起始编号
     */
    private Integer beginNumber;

    /**
     * 结束编号
     */
    private Integer endNumber;

    /**
     * 序号
     */
    private Integer sequenceNumber;

    /**
     * 层数
     */
    private Integer storey;


    /**
     * 1-禁用,0-启用
     */
    private Integer status;


    /**
     * 顺序号的任务数分组
     */
    private Integer sequentialGrouping;


    /**
     * 计划状态 1-待排  2-已排  3-已做
     */
    private Integer planStatus;

    /**
     * plantStatus = 3 已做   双周计划id
     */
    private String productBiweeklyPlanId;
    /**
     * plantStatus = 3 已做 产线+ 时间组合 （防止查询列表反查，只是做一个展示作用）
     * AT15-2023-12-21
     */
    private String lineAndTime;

    /**
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;

    //双周转换
    private Integer number;
}
