package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新表字段更新记录VO")
public class TableUpdateColumnLogPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "关联业务主键")
    private String businessId;

    @Schema(description = "关联表")
    private String businessTable;

    @Schema(description = "修改字段")
    private String updateColumn;

    @Schema(description = "修改字段name")
    private String updateColumnName;

    @Schema(description = "更改前内容")
    private String updateBefore;

    @Schema(description = "更改后内容")
    private String updateAfter;

    @Schema(description = "排序")
    private Integer sort;

}
