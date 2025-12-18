package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 修改账单日期
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "修改账单日期")
public class YieldApproveModifyBillDateVo implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Id列表
     */
    @NotEmpty(message = "请选择要变更的数据")
    private List<String> idList;
    @Schema(description = "账单日期")
    @NotNull(message = "账单日期不能为空")
    private LocalDate billDate;

}
