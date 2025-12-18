package com.cnatii.mom.crop.vo.query;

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
 * 拉布记录详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录详情VO")
public class InstructSpreaderDetailQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "包次部位主键")
    private String id;

    @Schema(description = "包次部位主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪单主键")
    private String instructFormId;



    @Schema(description = "指令单号(床次)")
    private Integer instructFormBedNum;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "马克配比")
    private Integer markerProp;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "计划件数")
    private Integer plannedQuantity;

    @Schema(description = "接图张数")
    private Integer imageNum;

    @Schema(description = "马克长(损耗)")
    private BigDecimal markerPropLength;

    @Schema(description = "计划层数")
    private Integer plannedStorey;

    @Schema(description = "计划用码量")
    private BigDecimal plannedUsedMarker;

    @Schema(description = "实际用码量")
    private BigDecimal usedMarker;

    @Schema(description = "实际拉布层数")
    private Integer spreaderStorey;

    @Schema(description = "布头数量")
    private BigDecimal clothHeadNum;

    @Schema(description = "欠布数量")
    private BigDecimal underdistributionNum;


    @Schema(description = "床次")
    private Integer bedNum;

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

    @Schema(description = "裁剪状态(0-否,1-是)")
    private Boolean cropFlag;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

}
