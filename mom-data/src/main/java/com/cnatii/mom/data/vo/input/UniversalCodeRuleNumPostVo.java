package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 单号记录VO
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
@Schema(description = "新增单号记录VO")
public class UniversalCodeRuleNumPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "编码规则 ID")
    @NotBlank(message = "编码规则 ID不能为空")
    private String codeRuleId;

    @Schema(description = "编码序列标识号：根据编码模板生成的不包括自增序列的字符串")
    @NotBlank(message = "编码序列标识号：根据编码模板生成的不包括自增序列的字符串不能为空")
    private String codeMk;

    @Schema(description = "自增序列，默认从1开始")
    @NotNull(message = "自增序列，默认从1开始不能为空")
    private Long num;

}
