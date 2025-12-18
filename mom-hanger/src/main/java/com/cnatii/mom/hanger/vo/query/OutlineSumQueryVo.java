package com.cnatii.mom.hanger.vo.query;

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
 * 线外报工统计表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线外报工统计表VO")
public class OutlineSumQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "报工类型(1-单件流,2-包流)")
    private Integer reportType;

    @Schema(description = "顺序号")
    private Integer printNextId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "工段主键")
    private String workshopId;

    @Schema(description = "工段编码")
    private String workshopCode;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "报工部门主键")
    private String reportDeptId;

    @Schema(description = "报工部门名称")
    private String reportDeptName;

    @Schema(description = "报工人主键")
    private String reportPersonId;

    @Schema(description = "报工人工号")
    private String reportPersonWorkNo;

    @Schema(description = "报工人名称")
    private String reportPersonName;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "报工日期")
    private LocalDate reportDate;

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
