package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 双周计划明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "双周计划明细表VO")
public class BiweeklyPlanItemQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;

    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组主键列表")
    private List<String> hangerLineIdList;

    @Schema(description = "科室code集合")
    private List<String> departmentCodeList;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号")
    private Integer serialNumber;
    @Schema(description = "顺序号列表")
    private List<Integer> serialNumberList;

    @Schema(description = "计划时间")
    private LocalDate plantTime;

    @Schema(description = "计划时间区间")
    private List<LocalDate> plantTimeList;

    @Schema(description = "实际配送时间(车间配送时间)区间")
    private List<LocalDate> realityDeliveryTimeList;


    @Schema(description = "星期 1,2..,7")
    private Integer week;

    /**
     * 工作指令单主键id
     */
    private String productInstructFormId;

    @Schema(description = "配送状态(0-模板配送,1-车间配送,2-已配送)")
    private Integer deliveryStatus;

    @Schema(description = "模板配送时间(同模板配送状态)")
    private LocalDate templateDeliveryTime;

    @Schema(description = " 实际配送时间(车间配送时间)")
    private LocalDate realityDeliveryTime;


    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组主键列表")
    private List<String> deptIdList;

    @Schema(description = "菲票id(app配套日计划扫码所需字段)")
    private String printId;

    @Schema(description = "套装标识")
    private String suit;
}
