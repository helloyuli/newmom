package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 通用代码生成规则VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增通用代码生成规则VO")
public class UniversalCodeRulePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "规则编号")
    @NotBlank(message = "规则编号不能为空")
    private String code;

    @Schema(description = "规则名称")
    @NotBlank(message = "规则名称不能为空")
    private String name;

    @Schema(description = "前缀符号")
    private String prefixSymbol;

    @Schema(description = "日期格式")
    private String dateFormat;

    @Schema(description = "后缀符号")
    private String postfixSymbol;

    @Schema(description = "自增序列位数")
    private Integer noDigit;

    @Schema(description = "编码格式模板：1代表前缀，2代表时间，3代表自增序列，4代表后缀")
    @NotBlank(message = "编码格式模板：1代表前缀，2代表时间，3代表自增序列，4代表后缀不能为空")
    private String codeTemplate;

}
