package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName CropPlanTimesAllGet
 * @Description
 * @Author fyname
 * @Date 2023-12-09 17:33
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪计划裁次详情表包含A，B布种VO")
@AllArgsConstructor
@NoArgsConstructor
public class CropPlanTimesAllGet {

    @Schema(description = "裁剪详情A布种")
    private List<CropPlanTimesDetailGetVo> timesDetailListA;

    @Schema(description = "裁剪详情B布种")
    private List<CropPlanTimesDetailGetVo> timesDetailListB;

}
