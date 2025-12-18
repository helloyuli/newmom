package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式-加工方案VO
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式-加工方案VO")
public class ModelWorkSchemePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式加工方案主键")
    private String id;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类name")
    private String styleClassifyName;

    @Schema(description = "订单数量(件)")
    private Integer orderNum;

    @Schema(description = "上线时间")
    private LocalDate releaseTime;

    @Schema(description = "裁剪注意事项")
    private String corpNote;

    @Schema(description = "套装标识单个")
    private String suit;
    @Schema(description = "裁片流向和时间")
    private transient Object workshopCourseAndTimeObject;

}
