package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣报工报表VO")
public class ModelSamplingTaskReportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    // 款式信息
    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;                // 款号

    @Schema(description = "品牌")
    @ExcelProperty(value = "品牌", order = 2)
    private String brandName;                // 品牌

    @Schema(description = "品名")
    @ExcelProperty(value = "品名", order = 3)
    private String styleClassifyName;        // 品名

    @Schema(description = "季度")
    @ExcelProperty(value = "季度", order = 4)
    private String quarterDictionaryDetailName; // 季度

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段", order = 5)
    private String stageDictionaryDetailName;   // 阶段

    @Schema(description = "交期")
    @ExcelProperty(value = "交期", order = 6)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deliveryTime;       // 交期

    @Schema(description = "质检报工数")
    @ExcelProperty(value = "质检报工数", order = 7)
    private Integer inspectionWorkHoursReport;

    @Schema(description = "总件数")
    @ExcelProperty(value = "总件数", order = 8)
    private Integer totalNum;

    @Schema(description = "报工件数")
    @ExcelProperty(value = "报工件数", order = 9)
    private Integer reportQuantity;

    @Schema(description = "员工工号")
    @ExcelProperty(value = "员工工号", order = 10)
    private String employeeCode;             // 员工工号

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名", order = 11)
    private String employeeName;             // 员工姓名

    @Schema(description = "报工日期")
    @ExcelProperty(value = "报工日期", order = 12)
    private LocalDate createTime;         // 报工日期

    @Schema(description = "班组")
    @ExcelProperty(value = "班组", order = 13)
    private String workTeamName;              // 班组

    @Schema(description = "实际开始时间")
    @ExcelProperty(value = "实际开始时间", order = 14)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualStartTime;    // 实际开始时间

    @Schema(description = "计划结束时间")
    @ExcelProperty(value = "计划结束时间", order = 15)
    private LocalDate planFinishDateTime; // 计划结束时间、

    @Schema(description = "备注")
    @ExcelProperty(value = "备注", order = 16)
    private String memo;                      // 备注
}
