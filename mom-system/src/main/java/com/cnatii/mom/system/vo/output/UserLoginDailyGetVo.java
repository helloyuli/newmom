package com.cnatii.mom.system.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class UserLoginDailyGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;

    @Schema(description = "使用年月")
    @ExcelProperty(value = "使用年月", order = 1)
    private String usedDate;

    @Schema(description = "员工工号")
    @ExcelProperty(value = "员工工号", order = 2)
    private String workNo;

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名", order = 3)
    private String userName;

    @Schema(description = "用户类型")
    private Integer userType;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "部门编码")
    @ExcelProperty(value = "部门编码", order = 4)
    private String deptCode;

    @Schema(description = "部门名称")
    @ExcelProperty(value = "部门名称", order = 5)
    private String deptName;

    @Schema(description = "使用天数")
    @ExcelProperty(value = "使用天数", order = 6)
    private Integer usageDays;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
