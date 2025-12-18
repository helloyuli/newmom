package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * <p>
 * 模板管理出借记录表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增模板管理出借记录表VO")
public class ModelTemplateLendPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式模板主键")
    @NotBlank(message = "款式模板主键不能为空")
    private String templateId;

    @Schema(description = "出借日期")
    @NotNull(message = "出借日期不能为空")
    private LocalDateTime lendDate;

    @Schema(description = "出借人")
    @NotBlank(message = "出借人不能为空")
    private String lendPerson;

    @Schema(description = "出借/归还人名称")
    @NotBlank(message = "出借/归还人名称不能为空")
    private String lendPersonName;

    @Schema(description = "出借类型(0-出借,1-归还)")
    @NotNull(message = "出借类型(0-出借,1-归还)不能为空")
    private Integer lendType;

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

}
