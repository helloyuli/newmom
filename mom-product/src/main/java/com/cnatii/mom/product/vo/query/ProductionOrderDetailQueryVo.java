package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产订单详情表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单详情表VO")
public class ProductionOrderDetailQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "主键ID列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "生产订单主键")
    private String productionOrderId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "预订单数量")
    private Integer preOrderQuantity;

    @Schema(description = "初订单数量")
    private Integer firstOrderQuantity;

    @Schema(description = "最终订单数量")
    private Integer finalOrderQuantity;

    @Schema(description = "正式订单数量")
    private Integer confirmOrderQuantity;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
