package com.cnatii.mom.common.report.dto.view;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 产量上报统计展示视图
 *
 * @author WangY
 * @date 2024/09/19
 */
@Data
@ExcelIgnoreUnannotated
public class YieldApproveSumViewDto {

    /**
     * 因为是组合数据，这里使用工序Id
     * */
    private String id;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序code
     */
    @ExcelProperty(value = "工序编码")
    private String processCode;

    /**
     * 工序名称
     */
    @ExcelProperty(value = "工序名称")
    private String processName;

    /**
     * 禁用标志名称
     */
    @ExcelProperty(value = "工序状态")
    private String disableFlagName;

    /**
     * 员工报工产量
     */
    @ExcelProperty(value = "员工报工产量")
    private String reportDayNum;


    /**
     * 合计报工产量
     */
    @ExcelProperty(value = "合计报工产量")
    private Integer sumReportDayNum;

    /**
     * 合计领裁数
     */
    @ExcelProperty(value = "合计领裁数")
    private Integer sumClaimNum;

    /**
     * 差异数量
     */
    @ExcelProperty(value = "差异数量")
    private Integer diffNum;

    /**
     * 状态
     * */
    @ExcelProperty(value = "状态")
    private String approveStatusName;


    /**
     * 是否停用标志(1-启用,0-停用)
     * */
    private Integer disableFlag;



}
