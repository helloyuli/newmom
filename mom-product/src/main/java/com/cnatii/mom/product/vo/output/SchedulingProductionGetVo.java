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
import java.util.Map;

/**
 * <p>
 * 预排产数量VO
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
@Schema(description = "预排产数量VO")
public class SchedulingProductionGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "预排产数量主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "订单数")
    private Integer productionQuantityGt;

    @Schema(description = "预增数量")
    private Integer preIncreaseQuantity;

    @Schema(description = "限制是否可编辑")
    private transient Map<String, Boolean> productionQuantityGt_cellConfig;

    @Schema(description = "限制是否可显示按钮")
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
