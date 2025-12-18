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
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "流程节点详情报表VO")
public class TaskProcessDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "姓名")
    @ExcelProperty(value = "姓名")
    private String employeeName;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "品牌")
    @ExcelProperty(value = "品牌")
    private String brandName;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "品名")
    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号")
    private String modelCode;

    @Schema(description = "生产状态")
    @ExcelProperty(value = "生产状态")
    private String modelTaskFlagName;

    @Schema(description = "交期")
    @ExcelProperty(value = "交期")
    private LocalDate deliveryDate;

    @Schema(description = "分配时间")
    @ExcelProperty(value = "分配时间")
    private LocalDateTime createTime;

    @Schema(description = "完成日期")
    @ExcelProperty(value = "完成日期")
    private LocalDateTime actualFinishTime;

    @Schema(description = "款式主键")
    @ExcelIgnore
    private String modelId;

}
