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
 * 裁剪班组分配VO
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪班组分配VO")
public class ClassMeteQueryVo implements Serializable {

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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String itemColour;

    @Schema(description = "数量")
    private Integer number;

    @Schema(description = "裁剪计划id")
    private String cropPlanId;

    @Schema(description = "裁剪计划单号")
    private String cropPlanNo;

    @Schema(description = "裁次数量")
    private Integer cropNumber;

    @Schema(description = "上市时间")
    private LocalDateTime launchTime;

    @Schema(description = "裁片需求时间")
    private LocalDateTime cropNeedTime;

    @Schema(description = "状态:0待分配,1已分配")
    private Byte status;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名字")
    private String deptName;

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

    @Schema(description = "款式编码或者货号")
    private String keyword;

    @Schema(description = "品名id")
    private String styleClassifyId;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "货号-模糊")
    private String likeArticleNo;

}
