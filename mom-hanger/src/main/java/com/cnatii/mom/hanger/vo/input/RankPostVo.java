package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.RankStationGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 人机排位主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增人机排位主表VO")
public class RankPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线主键")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "部门班组主键")
    private String deptId;

    @Schema(description = "部门班组名称")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "站位新增列表")
    private List<RankStationPostVo> stationAddList;

    @Schema(description = "工序列表")
    private List<RankProcessFlowGetVo> processFlowList;

    @Schema(description = "站位列表")
    private List<RankStationGetVo> stationList;

    @Schema(description = "当前人机排位")
    private String rankId;

    @Schema(description = "拷贝的人机排位")
    private String copyRankId;
}
