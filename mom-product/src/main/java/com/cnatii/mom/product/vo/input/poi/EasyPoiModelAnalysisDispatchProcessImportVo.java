package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 派工工序导入
 * </p>
 *
 */
@Data
public class EasyPoiModelAnalysisDispatchProcessImportVo implements Serializable {

    @Excel(name = "顺序号")
    private Integer sort;

    @Excel(name = "工序代码")
    private String processCode;


    @Excel(name = "工序名称")
    private String processName;


    @Excel(name = "员工工号")
    private String workNo;


    @Excel(name = "员工姓名")
    private String userName;


}
