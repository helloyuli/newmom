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
 * <p>
 * 款式工序法分析上传工价
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式工序法分析上传工价")
public class ModelAnalysisPushVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析表主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String analysisId;
    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;
    @Schema(description = "生产货号")
    private String produceArticleNo;
    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "版本号")
    private Integer versionNumber;
}
