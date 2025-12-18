package com.cnatii.mom.report.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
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
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报表VO")
public class YieldApproveGetUndoneExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "产线名称")
    private String lineName;

    @ExcelProperty(value = "报工日期")
    private LocalDate presentDate;

    @ExcelProperty(value = "报工类型")
    private String reportTypeName;

    @ExcelProperty(value = "审核状态")
    private String approveStatusName;
}
