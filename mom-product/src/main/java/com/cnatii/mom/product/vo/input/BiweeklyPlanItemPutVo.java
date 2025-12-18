package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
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
@Schema(description = "更新双周计划明细表VO")
public class BiweeklyPlanItemPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "双周计划明细主键")
//    @NotBlank(message = "双周计划明细主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;

    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    private String hangerLineName;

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

    @Schema(description = "星期 1,2..,7")
    private Integer week;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "备注选择")
    private String memoSelect;

    /**
     * 备注说明
     */
    @Schema(description = "备注说明")
    private String memo;

    @Schema(description = "模板配送时间(同模板配送状态)")
    private LocalDate templateDeliveryTime;

    /**
     * 实际配送时间
     */
    @Schema(description = "实际配送时间(车间配送时间)")
    private LocalDate realityDeliveryTime;

    @Schema(description = "印绣花回复")
    private String yxhReply;

    @Schema(description = "报工是否审核(0:未审核 1:已审核)")
    private Boolean reportExamineStatus;

    private List<BiweeklyPlanItemPutVo> itemList;
}
