package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 工序工价提交货号记录表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序工价提交货号记录表VO")
public class ModelAnalysisWagesArticleNoPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "工序分析主键")
    @NotBlank(message = "工序分析主键不能为空")
    private String analysisId;

    @Schema(description = "套装标识单个")
    @NotBlank(message = "套装标识单个不能为空")
    private String suit;

    @Schema(description = "工段")
    @NotBlank(message = "工段不能为空")
    private String workshop;

    @Schema(description = "工段代码")
    @NotBlank(message = "工段代码不能为空")
    private String workshopNo;

    @Schema(description = "工段名称")
    @NotBlank(message = "工段名称不能为空")
    private String workshopName;

    @Schema(description = "工段类型 1-线内报工  2-线外报工")
    @NotNull(message = "工段类型 1-线内报工  2-线外报工不能为空")
    private Boolean workshopType;

    @Schema(description = "是否拆分(默认0:否 1:是)")
    @NotNull(message = "是否拆分(默认0:否 1:是)不能为空")
    private Boolean splitArticleNoStatus;

    @Schema(description = "推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)")
    @NotNull(message = "推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)不能为空")
    private Integer pushType;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "生产货号")
    @NotBlank(message = "生产货号不能为空")
    private String produceArticleNo;

}
