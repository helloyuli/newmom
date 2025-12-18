package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * <p>
 * 模板管理出借记录详情表VO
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
@Schema(description = "新增模板管理出借记录详情表VO")
public class ModelTemplateLendDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式模板主键")
    @NotBlank(message = "款式模板主键不能为空")
    private String templateId;

    @Schema(description = "款式模板明细主键")
    @NotBlank(message = "款式模板明细主键不能为空")
    private String templateDetailId;

    @Schema(description = "出借记录主键")
    @NotBlank(message = "出借记录主键不能为空")
    private String lendId;

    @Schema(description = "领用类型")
    @NotBlank(message = "领用类型不能为空")
    private String receiveType;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "部位名称")
    @NotBlank(message = "部位名称不能为空")
    private String partName;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measure;

    @Schema(description = "出借/归还数量")
    @NotNull(message = "出借/归还数量不能为空")
    private Long lendNumber;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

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

    @Schema(description = "出借类型(0-出借,1-归还)")
    private Integer lendType;

}
