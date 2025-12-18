package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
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
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新派工主表VO")
public class DispatchPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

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

    @Schema(description = "派工工序列表")
    private List<RankProcessFlowViewDto> processList;
}
