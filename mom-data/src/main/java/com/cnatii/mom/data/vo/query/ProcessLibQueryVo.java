package com.cnatii.mom.data.vo.query;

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
 * 工序库VO
 * </p>
 *
 * @author fyname
 * @since 2023-12-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工序库VO")
public class ProcessLibQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "工序库主键")
    private String id;

    @Schema(description = "工序库主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "精准匹配")
    private String  eqProcessName;

    @Schema(description = "工序类别")
    private String categoryCode;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "机种名")
    private String machineName;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "针梭织名称")
    private String knittingName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "款式类型名")
    private String styleName;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "部件名")
    private String componentName;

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

    @Schema(description = "款式类型查询列表")
    private List<String> styleTypeList;

    @Schema(description = "部件列表")
    private List<String> componentList;

    @Schema(description = "工段列表")
    private List<String> workShopList;

    @Schema(description = "不等于的工段")
    private String neWorkshopName;
}
