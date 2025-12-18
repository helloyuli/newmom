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
 * 双周计划明细表推送副本VO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "双周计划明细表推送副本VO")
public class BiweeklyPlanItemSnapshotQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "双周计划明细主键")
    private String id;

    @Schema(description = "双周计划明细主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;

    @Schema(description = "双周计划日期关联主键")
    private String productBiweeklyPlanDateId;

    @Schema(description = "关联的顺序号主键")
    private String instructFormCropSortId;

    @Schema(description = "工作指令单主键id")
    private String productInstructFormId;

    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    private String hangerLineName;

    @Schema(description = "部门班组ID")
    private String deptId;

    @Schema(description = "部门班组Name")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色(货号颜色)")
    private String colour;

    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "计划总件数")
    private Integer number;

    @Schema(description = "计划时间")
    private LocalDate plantTime;

    @Schema(description = "实际配送时间(车间配送时间)")
    private LocalDate realityDeliveryTime;

    @Schema(description = "模板配送时间(同模板配送状态)")
    private LocalDate templateDeliveryTime;

    @Schema(description = "星期 1,2..,7")
    private Integer week;

    @Schema(description = "已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态")
    private Integer completeStatus;

    @Schema(description = "配送状态(0-待模板配送,1-待车间配送,2-已配送)")
    private Boolean deliveryStatus;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "备注选择")
    private String memoSelect;

    @Schema(description = "印绣花回复")
    private String yxhReply;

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
