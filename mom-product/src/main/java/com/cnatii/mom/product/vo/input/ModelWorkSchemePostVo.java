package com.cnatii.mom.product.vo.input;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "新增款式-加工方案VO")
public class ModelWorkSchemePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "新增加工方案款式Id字段")
    private String styleId;

    @Schema(description = "订单数量(件)")
    private Integer orderNum;

    @Schema(description = "上线时间")
    private LocalDate releaseTime;

    @Schema(description = "裁剪注意事项")
    private String corpNote;

    @Schema(description = "裁片流向和时间")
    private transient Object workshopCourseAndTimeObject;

    @Schema(description = "复制款式Id")
    private String copyModelId;


    @Schema(description = "款式Id")
    private String modelId;


    @Schema(description = "套装标识单个")
    private String suit;


    /**
     * 0.3.4 加工方案流向任务分配责任人
     */
    @Schema(description = "0.3.4 裁片流向和时间")
    private transient Object workshopCourseAllocationObject;
}
