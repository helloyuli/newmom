package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "复制款式印绣花VO")
public class ModelPrintEmbroideryCopyPostVo {

    @Schema(description = "源款式id列表")
    @NotEmpty(message = "请选择源款式")
    private List<String> sourceModelIds;

    @Schema(description = "目标款式id")
    @NotBlank(message = "请选择目标款式")
    private String targetModelId;
}
