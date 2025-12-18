package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 订单细码报表导出对象
 *
 * @author WangY
 * @date 2024/09/24
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiModelDevelopOrderGroupVo {

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "状态")
    private String confirmStatusName;

    @ExcelProperty(value = "订单状态")
    private String developOrderStatusName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度")
    private String quarterDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDetailName;

    @ExcelProperty(value = "针梭织")
    private String knitWovenName;

    @ExcelProperty(value = "业务板块")
    private String businessPieceName;

    @ExcelProperty(value = "交期")
    private LocalDate deliveryTime;

    @ExcelProperty(value = "颜色")
    private String colorName;

    @ExcelProperty(value = "常规")
    private String routineName;

    @ExcelProperty(value = "POP")
    private String popName;

    @ExcelProperty(value = "陈列")
    private String displayName;

    @ExcelProperty(value = "模拟店")
    private String simulateName;

    @ExcelProperty(value = "海外")
    private String overseasNames;

    @ExcelProperty(value = "领导试穿")
    private String leaderName;

    @ExcelProperty(value = "试穿")
    private String fitName;

    @ExcelProperty(value = "培训服")
    private String trainingName;

    @ExcelProperty(value = "走秀")
    private String catwalkName;

    @ExcelProperty(value = "代言人")
    private String spokesmanName;

    @ExcelProperty(value = "送审样")
    private String auditName;

    @ExcelProperty(value = "科技拍摄")
    private String shotName;

    @ExcelProperty(value = "验证")
    private String verifyName;

    @ExcelProperty(value = "水洗")
    private String washingName;

    @ExcelProperty(value = "技转")
    private String techniqueName;

    @ExcelProperty(value = "留底")
    private String stubName;

    @ExcelProperty(value = "总计")
    private Integer totalArticleQuantity;

    @ExcelProperty(value = "备注")
    private String memo;
}
