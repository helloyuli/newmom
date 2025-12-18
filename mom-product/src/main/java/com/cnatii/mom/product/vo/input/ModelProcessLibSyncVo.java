package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 款式信息-工序表同步
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "同步款式信息-工序表VO")
public class ModelProcessLibSyncVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

}
