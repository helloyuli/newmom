package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName BindMeasureQualityVo
 * @Description
 * @Author fyname
 * @Date 2024-01-11 17:19
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令床次表VO")
public class BindMeasureQualityVo {

    @Schema(description = "绑定列表")
    private List<MeasureQualityVo> measureQualityVoList;

    @Schema(description = "绑定总件数")
    private BindNumberVo bindNumberVo;
}
