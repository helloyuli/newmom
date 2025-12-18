package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.time.LocalDate;


/**
 * 类名称: EasyPoiPdmModelSize
 * <p>
 * 描述: 导入pdm款式尺码vo
 * 创建人: lifuhao
 * 创建人名称: 2024/12/24 10:10:47
 */
@Data
public class EasyPoiPdmModelSize {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "颜色")
    private String color;

    @Excel(name = "尺码")
    private String size;

    @Excel(name = "POP")
    private Integer popqty;

    @Excel(name = "陈列")
    private Integer displayqty;

    @Excel(name = "模拟店")
    private Integer mockqty;

    @Excel(name = "海外挑选")
    private Integer overseasqty;

    @Excel(name = "常规数量")
    private Integer normalqty;

    @Excel(name = "试穿样")
    private Integer tryonqty;

    @Excel(name = "培训服")
    private Integer trainingqty;

    @Excel(name = "代言人")
    private Integer agentqty;

    @Excel(name = "领导试穿")
    private Integer leadertryonqty;

    @Excel(name = "走秀")
    private Integer showqty;

    @Excel(name = "验证")
    private Integer verifyqty;
}
