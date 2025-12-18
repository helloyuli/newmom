package com.cnatii.mom.product.vo.output;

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
import java.util.Map;

/**
 * <p>
 * VO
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
@Schema(description = "VO")
public class LossGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "损耗主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "损耗规则id")
    private String lossesRuleId;

    @Schema(description = "订单数")
    private Integer orderQuantityGt;

    @Schema(description = "损耗值")
    private BigDecimal lossValue;

    @Schema(description = "是否可编辑限制")
    private transient Map<String,Boolean> orderQuantityGt_cellConfig;

    @Schema(description = "按钮显示限制状态")
    private Integer btnsStatus;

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


}
