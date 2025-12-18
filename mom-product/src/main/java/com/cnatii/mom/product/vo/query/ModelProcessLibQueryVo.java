package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式信息-工序表VO
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式信息-工序表VO")
public class ModelProcessLibQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "部件主键")
    private String componentId;

    @Schema(description = "部件代码")
    private String componentCode;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    /**
     * 工段ID
     */
    @Schema(description = "工段ID")
    private String workshopId;
    /**
     * 工段代码
     */
    @Schema(description = "工段代码")
    private String workshopCode;
    /**
     * 工段名称
     */
    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "工价")
    private BigDecimal wages;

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


    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "产线类型")
    private Integer lineType;

    @Schema(description = "下道工序主键")
    private String nextProcessId;

    @Schema(description = "上道工序主键字符串")
    private String beforeProcessIdStr;

    @Schema(description = "下道工序所属部件")
    private String nextComponentProcessId;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "机种名称")
    private String machineTypeName;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "针梭织名称")
    private String knittingName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "款式工序分析工序主键")
    private String modelAnalysisProcessId;

    @Schema(description = "阶段(1:工序分析;2:工序编排;3:工价创建;)")
    private Byte stage;

}
