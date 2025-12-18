package com.cnatii.mom.hanger.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 吊挂产线月计划产值表VO
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Data
public class LineMonthlyProductionImportVo implements Serializable {


    @Excel(name = "组别")
    private String deptName;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "计划产量")
    private BigDecimal plannedProduction;

    @Excel(name = "年份")
    private Integer yearName;

    @Excel(name = "月份")
    private Integer monthName;
}
