package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName PrintGetVo
 * @Description
 * @Author fyname
 * @Date 2023-10-17 13:57
 * @Version 1.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "打印vo")
public class PrintGetVo {

    @Schema(description = "头部裁剪详情以及列表")
    private CropPlanTimesGetVo cropPlanTimesGetVo;

}
