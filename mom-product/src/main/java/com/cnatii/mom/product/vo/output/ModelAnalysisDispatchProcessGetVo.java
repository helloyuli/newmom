package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工序派工工序表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工序派工工序表VO")
public class ModelAnalysisDispatchProcessGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "派工工序二维码")
    private String dispatchProcessCode;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "派工主键列表")
    private List<String> dispatchIdList;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工段id")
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

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "产线类型(1-线内,2-线外)")
    private Byte lineType;

    /**
     * 款式分类名称
     */
    @Schema(description = "款式分类名称")
    private String styleClassifyName;

    /**
     * 部门名称
     */
    @Schema(description = "部门名称")
    private String deptName;

    /**
     * 颜色
     */
    @Schema(description = "颜色")
    private String color;


    @Schema(description = "停用标志(0-启用,1-停用)")
    private Boolean disableFlag;

    @Schema(description = "停用标志(0-启用,1-停用)")
    private String disableFlagName;

    @Schema(description = "停用标志高亮展示")
    private Integer rowColorType;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工序派工管理用户")
    private List<ModelAnalysisDispatchProcessPersonGetVo> processPersonList;


}
