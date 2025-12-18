package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 查询款式货号VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "查询款式货号VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelColourGroupBasicVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "色域货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String color;
}
