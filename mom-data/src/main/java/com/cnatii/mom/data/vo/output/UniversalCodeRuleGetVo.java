package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "通用代码生成规则VO")
public class UniversalCodeRuleGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "规则编号")
    private String code;

    @Schema(description = "规则名称")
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
    private String codeTemplate;


}
