package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 表字段更新记录VO
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增表字段更新记录VO")
public class TableUpdateColumnLogPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "关联业务主键")
    @NotBlank(message = "关联业务主键不能为空")
    private String businessId;

    @Schema(description = "关联表")
    @NotBlank(message = "关联表不能为空")
    private String businessTable;

    @Schema(description = "修改字段")
    @NotBlank(message = "修改字段不能为空")
    private String updateColumn;

    @Schema(description = "修改字段name")
    @NotBlank(message = "修改字段name不能为空")
    private String updateColumnName;

    @Schema(description = "更改前内容")
    @NotBlank(message = "更改前内容不能为空")
    private String updateBefore;

    @Schema(description = "更改后内容")
    @NotBlank(message = "更改后内容不能为空")
    private String updateAfter;

    @Schema(description = "排序")
    @NotNull(message = "排序不能为空")
    private Integer sort;

}
