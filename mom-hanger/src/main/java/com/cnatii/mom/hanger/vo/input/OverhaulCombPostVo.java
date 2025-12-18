package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 吊挂检修组合表VO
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
@Schema(description = "新增吊挂检修表组合VO")
public class OverhaulCombPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "检修类型(1:组检|2:返修:3:终检,4:中检)")
    @NotNull(message = "检修类型不能为空")
    private Integer overhaulType;

    @Schema(description = "产线类型: 1线内, 2线外")
    private Integer lineType;

    @Schema(description = "工序对应疵点集合")
    private List<@Valid OverhaulFlawCombPostVo> overhaulFlawCombPostVos;

    @Schema(description = "设备MAC编码")
    private String deviceExternalCode;
}
