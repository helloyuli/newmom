package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName CropInfoPostVo
 * @Description
 * @Author fyname
 * @Date 2023-10-13 16:58
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪查询信息VO")
public class CropInfoPostVo {

    @Schema(description = "领料单主键")
    @NotBlank(message = "领料单主键不能为空")
    private String id;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "布种")
    @NotNull(message = "布种不能为空")
    private String partCode;

    @Schema(description = "裁次")
    @NotNull(message = "裁次不能为空")
    private Integer cropTimes;
}
