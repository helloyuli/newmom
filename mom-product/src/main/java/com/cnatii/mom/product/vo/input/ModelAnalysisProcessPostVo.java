package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表VO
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
@Schema(description = "新增款式工序法分析工序表VO")
public class ModelAnalysisProcessPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "款式工序分析表主键")
    private String analysisId;

    @Schema(description = "临时工序库工序主键列表")
    private List<String> processIdList;

    @Schema(description = "拷贝的参数传递")
    private String param;

    @Schema(description = "款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)")
    private Integer processStatus;

    @Schema(description = "清空数据的类型：1-基准时间,2-异常时间,3-测定时间,4-异常单价,5-工序等级")
    private Integer clearDataType;

    @Schema(description = "款式工序分析工序主键列表")
    private List<String> analysisProcessIdList;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "工序描述")
    private String processDescribe;
}
