package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 研发机构薪资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "流程订单汇总报表VO")
public class TaskProcessSummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "员工主键")
    @ExcelIgnore
    private String employeeId;

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名")
    private String employeeName;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "待完成")
    @ExcelProperty(value = "待完成")
    private Integer noteNum;

    @Schema(description = "已完成")
    @ExcelProperty(value = "已完成")
    private Integer completeNum;

    @Schema(description = "订单总数")
    @ExcelProperty(value = "订单总数")
    private Integer totalNum;

    @Schema(description = "季度code列表")
    @ExcelIgnore
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段code列表")
    @ExcelIgnore
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "查询日期区间")
    @ExcelIgnore
    private List<String> dayDateList;
}
