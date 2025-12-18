package com.cnatii.mom.hanger.vo.poi;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 派工工序表导出对象
 *
 * @author WangY
 * @date 2025/03/14
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiDispatchProcessVo {

    /**
     * 派工工序主键
     * */
    private String id;

    @ExcelProperty(value = "顺序号")
    private Integer sortNum;

    @ExcelProperty(value = "工序代码")
    private String processCode;

    /**
     * 产线类型(1-线内,2-线外)
     */
    private Integer lineType;

    @ExcelProperty(value = "线内线外")
    private String lineTypeName;

    @ExcelProperty(value = "工序名称")
    private String processName;

    /**
     * 关键工序标志(0-否,1-是)
     * */
    private Integer importantProcessFlag;

    @ExcelProperty(value = "关键工序")
    private String importantProcessFlagName;

    @ExcelProperty(value = "工序等级")
    private String processLevelName;

    @ExcelProperty(value = "部件")
    private String componentName;

    @ExcelProperty(value = "工段")
    private String workshopName;

    @ExcelProperty(value = "机种")
    private String machineTypeName;

    @ExcelProperty(value = "针布类别")
    private String clothingTypeName;

    @ExcelProperty(value = "操作人")
    private String operator;

}
