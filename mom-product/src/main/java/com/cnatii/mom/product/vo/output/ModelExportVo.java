package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@ExcelIgnoreUnannotated
public class ModelExportVo {

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "状态")
    private String modelStatusName;

    @ExcelProperty(value = "急单")
    private String urgentFlagName;

    @ExcelProperty(value = "同步状态")
    private String syncFlagName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "性别")
    private String sexDictionaryDetailName;

    @ExcelProperty(value = "问题分类")
    private String questionClassification;

    @ExcelProperty(value = "故事主题")
    private String topicName;

    @ExcelProperty(value = "是否淘汰")
    private String eliminateStatusName;

    @ExcelProperty(value = "是否预下单")
    private String preOrderPaymentName;

    @ExcelProperty(value = "光身办")
    private String nakedName;

    @ExcelProperty(value = "上下装")
    private String udClothingDictionaryDetailName;

    @ExcelProperty(value = "针梭织")
    private String knitWovenDictionaryDetailName;

    @ExcelProperty(value = "业务版块")
    private String businessPieceName;

    @ExcelProperty(value = "系列")
    private String seriesName;

    @ExcelProperty(value = "客户名称")
    private String customer;

    @ExcelProperty(value = "客户款号")
    private String customerModelCode;

    @ExcelProperty(value = "设计师")
    private String designer;

    @ExcelProperty(value = "来源")
    private String sourceTypeName;

    @ExcelProperty(value = "创建人")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;

    @ExcelProperty(value = "确认人")
    private String confirmStaffName;

    @ExcelProperty(value = "确认时间")
    private LocalDateTime confirmDate;

    @ExcelProperty(value = "跟单人")
    private String merchandiserName;

    @ExcelProperty(value = "版师")
    private String patternMakerName;

    @ExcelProperty(value = "交期")
    private LocalDate deliveryDate;

    @ExcelProperty(value = "备注")
    private String memo;
}
