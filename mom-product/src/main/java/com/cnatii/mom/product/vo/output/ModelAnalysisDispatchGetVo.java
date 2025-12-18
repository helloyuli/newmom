package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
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
 * 工序派工货号表VO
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
@Schema(description = "工序派工货号表VO")
public class ModelAnalysisDispatchGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度编码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段编码")
    private String stageCode;

    @Schema(description = "阶段名称")
    private String stageName;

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

    @Schema(description = "状态name")
    private String statusName;

    @Schema(description = "派工类型(0:配套|1:车缝)")
    private Boolean dispatchType;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    /**
     * 按钮状态
     */
    @Schema(description = "按钮状态")
    private Integer btnsStatus;

    @Schema(description = "派工二维码")
    private String dispatchCode;


    @Schema(description = "指派工序数")
    private Long dispatchProcessNum;

    @Schema(description = "全部已报数量")
    private Integer allReportRecordNum;

    /**
     * 版本号
     */
    @Schema(description = "版本号")
    private Integer versionNumber;

    /**
     * 工段id
     */
    @Schema(description = "工段id")
    private String workshopId;

    /**
     * 工段编码
     */
    @Schema(description = "工段编码")
    private String workshopCode;


    /**
     * 工段名称
     */
    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    /**
     * 修改人
     */
    @Schema(description = "修改人")
    private String updater;

    /**
     * 修改人名称
     */
    @Schema(description = "修改人名称")
    private String updateName;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "工序列表")
    private List<ModelAnalysisDispatchProcessGetVo> processList;
}
