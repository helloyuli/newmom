package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 产前会议记录-生产信息VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前会议记录-生产信息VO")
public class PreMeetingProductionDataQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前会议主键")
    private String prePlanMeetingId;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "计划生产组别")
    private String plannedProductionDept;

    @Schema(description = "计划生产周期")
    private String plannedProductionCycle;

    @Schema(description = "计划外发工序")
    private String plannedOutsourcingProcess;

    @Schema(description = "计划外发工厂")
    private String plannedOutsourcingFactory;

    @Schema(description = "合同交期")
    private LocalDate contractDeliveryDate;

    @Schema(description = "计划开裁日期")
    private LocalDate plannedCuttingDate;

    @Schema(description = "大货头批/TOP版")
    private String bulkFirstBatchTopVersion;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
