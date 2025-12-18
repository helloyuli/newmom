package com.cnatii.mom.pdm.vo.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportModelPlushFillingDetailsConverVo {

    @Excel(name = "样片")
    private String cutPiecesName;

    @Excel(name = "尺码")
    private String size;

    @Excel(name = "直线")
    private BigDecimal straightLine;

    @Excel(name = "曲线")
    private BigDecimal curve;

    @Excel(name = "总长")
    private BigDecimal totalLength;

    @Excel(name = "面积")
    private BigDecimal area;

    @Excel(name = "总面积")
    private BigDecimal totalArea;

}
