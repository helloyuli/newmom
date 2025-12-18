package com.cnatii.mom.pdm.vo.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 研发机构月工资表VO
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
@Schema(description = "季度产能导入")
public class EasyQuarterlyCapacityVo implements Serializable {

    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "款式属性")
    private String styleCategoryName;

    @Excel(name = "人均预估产能")
    private BigDecimal estimatedCapacity;

    @Excel(name = "备注")
    private String memo;
}
