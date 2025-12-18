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
 * 裁片上架管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片上架管理VO")
public class CutPiecePutOnQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "菲票ID")
    @NotBlank(message = "菲票ID不能为空")
    private String id;

    @Schema(description = "上架类型(1:单件上架|2:双件上架)")
    @NotBlank(message = "上架类型不能为空")
    private String putOnType;

    @Schema(description = "设备MAC编码")
    private String deviceExternalCode;
}
