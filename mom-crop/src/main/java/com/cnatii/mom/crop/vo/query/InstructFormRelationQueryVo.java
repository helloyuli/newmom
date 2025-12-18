package com.cnatii.mom.crop.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪床次报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪床次报工记录表VO")
public class InstructFormRelationQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;
    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "裁剪指令单主键")
    private String id;

    @Schema(description = "裁剪指令单主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "指令单号(床次)")
    private Integer instructFormBedNum;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "顺序号")
    private Integer nextId;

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

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    @Schema(description = "拉布机编号")
    private List<String> spreaderCodeList;

    @Schema(description = "拉布机编号")
    private String spreaderCode;

    @Schema(description = "裁剪任务单分配id")
    private String instructFormAllocationId;

}
