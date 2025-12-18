package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
 * 工作指令单裁剪顺序信息表VO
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
@Schema(description = "工作指令单裁剪顺序信息表VO")
public class InstructFormCropSortQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "工作指令单裁剪顺序信息表")
    private String id;

    @Schema(description = "工作指令单裁剪顺序信息表列表")
    private List<String> idList;

    @Schema(description = "裁剪任务序号")
    private Integer sort;


    @Schema(description = "不在裁剪任务序号")
    private Integer notSort;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    /**
     * 款号
     */
    private String modelCode;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键 不能为空")
    private String instructFormId;

    @Schema(description = "工作指令设置单主键")
    private String instructFormCropInfoId;


    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "数量")
    private Integer quality;

    @Schema(description = "起始编号")
    private Integer beginNumber;

    @Schema(description = "结束编号")
    private Integer endNumber;

    @Schema(description = "1 启用, 0禁用")
    private Integer status;

    @Schema(description = "层数")
    private Integer storey;


    @Schema(description = "排产状态")
    private Integer schedulingStatus;

    /**
     * 顺序号
     */
    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "计划状态 1-待排  2-已排  3-已做")
    private Integer planStatus;


    @Schema(description = "是否培训样顺序号 0-否 1-是")
    private Boolean trainNextStatus;

    @Schema(description = "套装标识(T1  T2)")
    private String suit;

//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;
//
//    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
//    private LocalDateTime startCreateTime;
//
//    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
//    private LocalDateTime endCreateTime;

}
