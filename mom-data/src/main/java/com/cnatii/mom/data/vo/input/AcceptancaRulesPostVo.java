package com.cnatii.mom.data.vo.input;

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
import java.util.List;

/**
 * <p>
 * 仓储允收规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增仓储允收规则VO")
public class AcceptancaRulesPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "物料档案主键")
    @NotBlank(message = "物料档案主键不能为空")
    private String materialId;

    @Schema(description = "订单数量大于等于")
    private BigDecimal orderQuantityGeEt;

    @Schema(description = "订单数量小于")
    private BigDecimal orderQuantityLt;

    @Schema(description = "计量单位主键")
    private String unitId;

    @Schema(description = "固定值")
    private BigDecimal fixedValue;

    @Schema(description = "接收范围(%)")
    private BigDecimal receivingRange;

    @Schema(description = "不超过")
    private BigDecimal notMoreThan;

    @Schema(description = "是否启用(1-启用,0-禁用)")
    private Boolean enebleFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "复制规则物料id集合")
    private List<String> copyMaterialIdList;

    @Schema(description = "单位名称")
    private String unitName;


}
