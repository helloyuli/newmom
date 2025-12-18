package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/** 
* @Description: 件资管理报表VO
* @Author: sxm
* @Date: 2024/4/12 13:20
*/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "件资管理报表VO")
public class SalaryManagementQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "课室集合(1:生产A区;2:生产B区;3:生产C区)")
    private List<Integer> classRoomList;

    @Schema(description = "班组主键集合")
    private List<String> lineIdList;

    @Schema(description = "用户主键集合")
    private List<String> userIdList;

    @NotNull(message = "查询周期不能为空")
    @Schema(description = "类型(1:日件资/明细;2:周件资/明细;3:月件资/明细)")
    private Integer repostType;

    @NotNull(message = "查询类型不能为空")
    @Schema(description = "查询平均件资低于140(1:是;0:否)")
    private Integer queryType;

/*    @Schema(description = "班组主键(明细查询条件)")
    private String lineId;*/
    @Schema(description = "用户主键(明细查询条件)")
    private String userId;
    @Schema(description = "日期(明细查询条件)")
    private LocalDate day;
    @Schema(description = "款号(明细查询条件)")
    private String modelCode;
}
