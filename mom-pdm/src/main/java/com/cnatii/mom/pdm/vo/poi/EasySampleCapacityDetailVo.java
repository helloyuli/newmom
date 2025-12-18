package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 班组管理表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣产能汇总导出VO")
public class EasySampleCapacityDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "班组")
    private String workTeamName;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "生产状态")
    private String samplingStatusName;

    @ExcelProperty(value = "色组")
    private String colorName;

    @ExcelProperty(value = "色组数量")
    private Integer colorGroupNum;

    @ExcelProperty(value = "总数")
    private Integer sampleQuantity;

    @ExcelProperty(value = "交期")
    private LocalDate deliveryDate;

    @ExcelProperty(value = "上线日期")
    private LocalDate releaseTime;

    @ExcelProperty(value = "完成日期")
    private LocalDate reportCompleteDate;
}
