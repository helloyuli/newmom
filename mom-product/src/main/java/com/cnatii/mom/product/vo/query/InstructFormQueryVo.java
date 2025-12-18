package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 工作指令单表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单表VO")
public class InstructFormQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "工作指令单主键")
    private String id;

    @Schema(description = "启用禁用 1 启用, 0禁用")
    private Integer status;

    @Schema(description = "使用未使用用 1 被使用, 未使用")
    private Integer used;

    @Schema(description = "工作指令单主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "布种")
    private String clothSeed;

    @Schema(description = "工作指令单号")
    private String instructFormCode;


    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号-模糊查询")
    private String likeModelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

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

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "阶段代码")
    private String stageCode;
}
