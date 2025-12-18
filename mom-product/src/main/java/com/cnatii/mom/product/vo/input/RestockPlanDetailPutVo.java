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
 * 补裁计划明细表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新补裁计划明细表VO")
public class RestockPlanDetailPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "补裁计划明细主键")
    @NotBlank(message = "补裁计划明细主键不能为空")
    private String id;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "顺序号")
    private Integer sortNumber;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "是否新增辅料(0否|是)")
    private Boolean isAddAccessory;

    @Schema(description = "责任人名称")
    private String responsiblePersonName;

    @Schema(description = "备注")
    private String remark;

}
