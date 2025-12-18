package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 跳码设置保存VO - 适配新的查询数据结构
 *
 * @author Claude
 * @since 2025-08-07
 */
@Data
@Schema(description = "跳码设置保存VO - 新结构")
public class ModelJumpYardCalculatePostVo {

    @NotBlank(message = "款式ID不能为空")
    @Schema(description = "款式ID")
    private String modelId;


    @Size(min = 1, message = "尺码数据行不能为空")
    @Schema(description = "款式尺码数据行")
    private List<Map<String, Object>> dataRows;
}