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
 * 生产订单表VO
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
@Schema(description = "生产订单表VO")
public class ProductionOrderQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "款式编码模糊查询")
    private String modelCodeLike;

    @Schema(description = "套装款号-模糊")
    private String likeSuitModelCode;

    @Schema(description = "预订单数量")
    private Integer preOrderQuantity;

    @Schema(description = "初订单数量")
    private Integer firstOrderQuantity;

    @Schema(description = "最终订单数量")
    private Integer finalOrderQuantity;

    @Schema(description = "正式订单数量")
    private Integer confirmOrderQuantity;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "生产状态")
    private Integer productionStatus;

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

    @Schema(description = "展现类型:1.生产明细，2.颜色汇总，3.国家汇总")
    private Integer showType;

    @Schema(description = "品牌ID")
    private String brandId;

    @Schema(description = "季度字典明细编码")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段代码")
    private String stageCode;

    @Schema(description = "货号")
    private String articleNo;
}
