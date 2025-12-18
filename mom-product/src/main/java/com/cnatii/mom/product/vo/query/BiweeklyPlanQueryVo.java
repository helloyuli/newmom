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
 * 双周计划表VO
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
@Schema(description = "双周计划表VO")
public class BiweeklyPlanQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;


    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组主键(产线主键)集合")
    private List<String> hangerLineIdList;

    @Schema(description = "部门班组主键集合")
    private List<String> deptIdList;

    @Schema(description = "组别主键")
    private String deptId;


    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;


    @Schema(description = "已排计划截止日期")
    private LocalDate plantEndTime;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "按照时间查询")
    private List<LocalDate> plantEndTimeList;

    @Schema(description = "科室code集合")
    private List<String> departmentCodeList;




}
