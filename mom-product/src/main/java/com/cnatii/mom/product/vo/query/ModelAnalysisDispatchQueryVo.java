package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class ModelAnalysisDispatchQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品牌主键")
    private String brandId;
    private List<String> brandIdList;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度编码")
    private String quarterCode;
    private List<String> quarterCodeList;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段编码")
    private String stageCode;
    private List<String> stageCodeList;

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
    private List<Integer> statusList;

    @Schema(description = "派工类型(0:配套|1:车缝)")
    private Boolean dispatchType;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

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

    @Schema(description = "版本号")
    private Integer versionNumber;
}
