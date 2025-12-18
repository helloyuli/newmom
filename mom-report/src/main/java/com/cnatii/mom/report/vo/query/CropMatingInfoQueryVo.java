package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @program: mom
 * @description:
 * @author: sxm
 * @create: 2024-04-10 14:38
 **/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪配套用量核对表")
public class CropMatingInfoQueryVo {
    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式主键")
    @NotBlank(message = "款号不能为空")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;
    @Schema(description = "布种")
    private String partCode;
}
