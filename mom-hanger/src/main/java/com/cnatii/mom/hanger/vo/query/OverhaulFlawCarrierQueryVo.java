package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 衣架质检返修工序VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "衣架质检返修工序VO")
public class OverhaulFlawCarrierQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "衣架ID")
    @NotBlank(message = "衣架ID不可为空")
    private String carrierId;
}
