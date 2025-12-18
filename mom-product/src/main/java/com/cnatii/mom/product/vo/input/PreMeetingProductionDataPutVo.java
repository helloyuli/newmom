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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
@Schema(description = "更新产前会议记录-生产信息VO")
public class PreMeetingProductionDataPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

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

}
