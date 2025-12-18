package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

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
public class EasySampleCapacitySummaryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "班组")
    private String workTeamName;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "生产中订单数")
    private Integer productionOrderNum;

    @ExcelProperty(value = "已完成订单数")
    private Integer completeOrderNum;

    @ExcelProperty(value = "样衣组总订单数")
    private Integer totalOrderNum;

}
