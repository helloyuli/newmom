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
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式工序法分析表VO")
public class ModelAnalysisPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String id;

    @Schema(description = "款式工序分析主键")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "阶段")
    private Integer stage;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Schema(description = "工序分析工段主键列表")
    private List<String> analysisWorkshopIdList;

    @Schema(description = "工价创建货号状态表主键")
    private String articleStatusId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号列表")
    private List<String> articleNoList;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号列表")
    private List<String> produceArticleNoList;
}
