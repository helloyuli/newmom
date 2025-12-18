package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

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
public class YieldApproveModifyArticleNoVo implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 货号
     */
    @NotBlank(message = "货号")
    private String articleNo;
    @Schema(description = "账单日期")
    private LocalDate billDate;
    /**
     * 新货号
     */
    @NotBlank(message = "新货号")
    private String newArticleNo;

}
