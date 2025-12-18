package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁剪计划裁次详情表VO")
public class CropPlanTimesDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划裁次详情表主键")
    private String id;

    @Schema(description = "裁剪计划裁次详情表主键，前端需要字段")
    @NotBlank(message = "裁次详情主键不能为空")
    private String cropPlanTimesDetailId;

    @Schema(description = "顺序号列表")
    private List<Integer> sortList;


    @Schema(description = "接图张数")
    private Integer imageNum;

    @Schema(description = "工作指令单裁剪信息设置表主键")
    private String instructFormCropInfoId;

    @Schema(description = "工作指令单关联的顺序号")
    private String sortNumber;

    @Schema(description = "A布顺序号以及对应件数")
    private String sortQuality;

    @Schema(description = "yd码")
    private BigDecimal ydYard;
}
