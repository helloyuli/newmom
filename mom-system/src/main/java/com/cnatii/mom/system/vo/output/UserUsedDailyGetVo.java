package com.cnatii.mom.system.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
@ExcelIgnoreUnannotated
public class UserUsedDailyGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;

    @ExcelProperty(value = "用户工号", order = 1)
    @Schema(description = "用户工号")
    private String workNo;

    @Schema(description = "用户姓名")
    @ExcelProperty(value = "用户姓名", order = 2)
    private String userName;

    @Schema(description = "用户类型")
    private Integer userType;

    @Schema(description = "菜单名称")
    @ExcelProperty(value = "菜单名称", order = 3)
    private String moduleName;

    /**
     * 功能路径
     */
    private String functionPath;

    /**
     * 功能名称
     */
    @ExcelProperty(value = "功能名称", order = 4)
    private String functionName;

    @Schema(description = "使用次数")
    @ExcelProperty(value = "使用次数", order = 5)
    private Integer clickFrequency;

    @Schema(description = "使用日期")
    @ExcelProperty(value = "使用日期", order = 6)
    private LocalDate usedDate;
}
