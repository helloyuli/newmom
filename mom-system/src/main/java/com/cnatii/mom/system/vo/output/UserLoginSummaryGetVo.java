package com.cnatii.mom.system.vo.output;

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
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class UserLoginSummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;

    @Schema(description = "使用年月")
    @ExcelProperty(value = "使用年月", order = 1)
    private String usedDate;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "部门编码")
    @ExcelProperty(value = "部门编码", order = 2)
    private String deptCode;

    @Schema(description = "部门名称")
    @ExcelProperty(value = "部门名称", order = 3)
    private String deptName;

    @Schema(description = "总用户数")
    @ExcelProperty(value = "总用户数", order = 4)
    private long userTotal;

    @Schema(description = "使用人数")
    @ExcelProperty(value = "使用人数", order = 5)
    private long usedCount;

    @Schema(description = "未使用人数")
    @ExcelProperty(value = "未使用人数", order = 6)
    private long unUsedCount;

    @Schema(description = "使用率")
    @ExcelProperty(value = "使用率", order = 7)
    private String usedRate;
}
