package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产订单变更记录VO
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单变更记录VO")
public class ProductionOrderHisQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "生产订单主键")
    private String productionOrdderId;

    @Schema(description = "变更类型")
    private Integer changeType;

    @Schema(description = "变更时间")
    private String changeDate;

    @Schema(description = "最后订单批次")
    private String lastOrderBatch;

    @Schema(description = "最后订单批次名称")
    private String lastOrderBatchName;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "交货日期")
    private String deliveryDate;

    @Schema(description = "尺码明细")
    private String sizeDetail;

    @Schema(description = "总数量")
    private Integer sumQuantity;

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
