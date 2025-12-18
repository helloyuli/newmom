package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Description: 新增款式工序法分析工序表按工段分组VO
 * @Author: sxm
 * @Date: 2024/3/22 16:14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式工序法分析工序表按工段分组VO")
public class ModelAnalysisProcessByWorkshopPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析表主键")
    @NotBlank(message = "款式工序分析表主键不能为空")
    private String analysisId;

    @Schema(description = "工段")
    @NotBlank(message = "工段不能为空")
    private String workshop;

}
