package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 派工主表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "派工主表VO")
public class DispatchQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式分类主键")
    private String styleClassifyId;

    @Schema(description = "款式分类名称")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号(模糊查询)")
    private String articleNoLike;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "状态(0-未派工,1-已派工,2-已完成)")
    private Integer status;

    @Schema(description = "开始生产日期")
    private LocalDateTime productStartDate;

    @Schema(description = "结束生产日期")
    private LocalDateTime productEndDate;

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

    @Schema(description = "查询参数(款号，品名，货号)")
    private String selectParam;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序代码列表")
    private List<String> processCodeList;

    @Schema(description = "菲票主键")
    private String instructFormPrintId;

    @Schema(description = "工序代码列表")
    private String rankProcessFlowId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterCode;

    @Schema(description = "品牌Id")
    private String brandId;


}
