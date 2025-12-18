package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.LossViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料采购损耗VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "面料采购损耗VO")
public class LossesRuleGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料采购损耗主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则名称")
    private String ruleName;

    @Schema(description = "面料类型")
    private String fabricType;

    @Schema(description = "面料类型名称")
    private String fabricTypeName;

    @Schema(description = "状态(0:未启用 1:已启用)")
    private Boolean status;

    @Schema(description = "损耗规则")
    private String lossRule;

    @Schema(description = "损耗率信息集合")
    private List<LossGetVo> lossViewDtos;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "品牌名称")
    private String brandId;

    @Schema(description = "品牌名称集合")
    private List<String> brandIdList;

    @Schema(description = "品牌名称")
    private String brandName;

}
