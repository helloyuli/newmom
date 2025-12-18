package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 班组定位VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "班组定位VO")
public class TeamPositioningOptionQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull(message = "生产产能不能为空")
    @Schema(description = "生产产能")
    private BigDecimal productionCapacity;

    @NotBlank(message = "款式品类主键集合不能为空")
    @Schema(description = "款式品类主键集合")
    private String styleClassifyId;

    @NotBlank(message = "季度代码集合不能为空")
    @Schema(description = "季度代码集合")
    private String quarterDictionaryDetailCode;
}
