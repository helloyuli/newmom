package com.cnatii.mom.report.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelCollection;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

/**
 * 车间生产报表导出对象
 *
 * @author WangY
 * @date 2024/09/13
 */
@Getter
@Setter
public class WorkshopProductionExportVo implements Serializable {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "订单数量")
    private Long orderNum;

    @Excel(name = "指令单数量")
    private Long productNum;

    @Excel(name = "裁片数")
    private Long partCount;

    @Excel(name = "合计裁片数")
    private Long sumPartCount;

    @ExcelCollection(name = "实际产量")
    private transient List<ProductCount> realCount;

    @ExcelCollection(name = "差异数")
    private transient List<ProductCount> catCount;

    /**
     * 产量
     *
     * @author WangY
     * @date 2024/09/13
     */
    @Getter
    @Setter
    public static class ProductCount {

        @Excel(name = "裁床")
        private Long ccNum;

        @Excel(name = "验片")
        private Long ypNum;

        @Excel(name = "烫画")
        private Long thNum;

        @Excel(name = "线外")
        private Long xyNum;

        @Excel(name = "模板")
        private Long mbjNum;

        @Excel(name = "充绒")
        private Long crNum;

        @Excel(name = "车缝")
        private Long cfNum;

        @Excel(name = "大烫")
        private Long dtNum;

        @Excel(name = "包装")
        private Long bzNum;
    }


}
