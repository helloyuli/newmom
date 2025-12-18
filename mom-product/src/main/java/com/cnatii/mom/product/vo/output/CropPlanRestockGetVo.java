package com.cnatii.mom.product.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表VO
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
@Schema(description = "新增裁剪计划主表VO")
public class CropPlanRestockGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主键")
    private String id;

    @Schema(description = "补裁状态(0部分补裁|1全部补裁)")
    private Boolean restockStatus;


    @Schema(description = "补裁明细列表")
    private List<CropPlanRestockDetailsGetVo> restockDetailsPostVoList;
}
