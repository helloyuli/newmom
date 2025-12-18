package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description: 车间月产值报表
 * @Author: sxm
 * @Date: 2024/4/29 13:26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "车间月产值报表")
public class ClassRoomProductionReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "课室")
    private String classRoom;
    @Schema(description = "班组")
    private String lineName;
    @Schema(description = "班组排序")
    private Integer lineSort;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "上线天数")
    private Long workDay;
    @Schema(description = "应到人数")
    private Integer supposedPeopleNum;
    @Schema(description = "出勤人数")
    private Integer attendancePeopleNum;
    @Schema(description = "计效率人数")
    private Integer efficiencyPeopleNum;
    @Schema(description = "上班时间")
    private Integer workTime;
    @Schema(description = "上班总工时")
    private Integer totalWorkTime;
    @Schema(description = "SAH值")
    private BigDecimal sah;
    @Schema(description = "当日目标数")
    private Integer dayPlanYield;
    @Schema(description = "当日完成产量")
    private Integer dayRealityYield;
    @Schema(description = "当日达成率")
    private BigDecimal dayFinishRate;
    @Schema(description = "产出SAH")
    private BigDecimal productSah;
    @Schema(description = "当日效率")
    private BigDecimal dayRealityEfficiency;

    @Schema(description = "当月目标数")
    private Integer monthPlanYield;
    @Schema(description = "当月完成产量")
    private Integer monthRealityYield;
    @Schema(description = "当月达成率")
    private BigDecimal monthFinishRate;
    @Schema(description = "当月产生总SAH")
    private Integer monthYieldTimeSAH;
    @Schema(description = "当月效率")
    private BigDecimal monthRealityEfficiency;


    @Schema(description = "分配数")
    private Integer allotmentQuantity;
    @Schema(description = "累计完成")
    private Integer totalRealityYield;
    @Schema(description = "当日领裁片")
    private Integer dayDelivery;
    @Schema(description = "累计领裁片")
    private Integer totalDelivery;
    @Schema(description = "WIP")
    private Integer wip;
    @Schema(description = "WIP天数")
    private BigDecimal wipDayNum;

}