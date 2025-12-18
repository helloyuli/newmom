package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "款式信息-工序表VO")
public class ModelProcessLibGetNewVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "机种")
    private String machineType;
    @Schema(description = "机种名称")
    private String machineTypeName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;
    /**
     * 工段ID
     */
    @Schema(description = "工段")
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

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "流水时间--> 分析时间*0.7 小数点两位")
    private BigDecimal flowingWaterTime;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "工序等级名称")
    private String processLevelName;

    @Schema(description = "款式类型名称")
    private String styleTypeName;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "视频列表")
    private List<String> videoList;

    @Schema(description = "派工人的id列表")
    private List<String> userIdList;

    @Schema(description = "派工人的name列表")
    private List<String> userNameList;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "派工人列表")
    private transient List<Map<String, Object>> userList;

    /**
     * 排序序号
     */
    @Schema(description = "排序序号")
    private Integer sortNumber;
}
