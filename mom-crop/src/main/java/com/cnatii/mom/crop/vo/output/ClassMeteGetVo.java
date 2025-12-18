package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪班组分配VO
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪班组分配VO")
public class ClassMeteGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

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

    @Schema(description = "状态名称")
    private String statusName;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名字")
    private String deptName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "前端按钮显隐(0:显|1:否)")
    private Integer btnsStatus;
}
