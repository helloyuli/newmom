package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 转款时间规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新转款时间规则VO")
public class TransferTimeRulePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "转款时间规则主键")
    @NotBlank(message = "转款时间规则主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则名称")
    private String ruleName;

    @Schema(description = "特殊工艺")
    private String specialCraftsmanship;

    @Schema(description = "培训时间")
    private Integer trainingTime;

    @Schema(description = "裁剪配套日期")
    private Integer cropMatchingDate;

    @Schema(description = "裁剪配齐日期")
    private Integer trimmingMatchingDate;

    @Schema(description = "产前样/报补裁日期")
    private Integer prenatalSampleDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
