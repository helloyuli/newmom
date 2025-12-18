package com.cnatii.mom.data.vo.input;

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
 * 业务板块品牌关联表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新业务板块品牌关联表VO")
public class BrandBusinessPiecePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "业务板块品牌关联表主键")
    @NotBlank(message = "业务板块品牌关联表主键不能为空")
    private String id;

    @Schema(description = "业务板块主键")
    private String businessPieceId;

    @Schema(description = "业务板块主键")
    private String brandId;

}
