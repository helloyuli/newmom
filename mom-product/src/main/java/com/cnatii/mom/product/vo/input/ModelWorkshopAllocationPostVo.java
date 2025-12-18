package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 款式-加工方案-工段分配表VO
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式-加工方案-工段分配表VO")
public class ModelWorkshopAllocationPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "款式加工方案主键")
    @NotBlank(message = "款式加工方案主键不能为空")
    private String workSchemeId;

    @Schema(description = "责任人id")
    @NotBlank(message = "责任人id不能为空")
    private String accountUserId;

    @Schema(description = "责任人name")
    @NotBlank(message = "责任人name不能为空")
    private String accountUserName;

    @Schema(description = "分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)")
    @NotNull(message = "分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)不能为空")
    private Integer type;

    @Schema(description = "基础数据工段code")
    @NotBlank(message = "基础数据工段code不能为空")
    private String dataWorkshopCode;

    @Schema(description = "基础数据工段主键")
    @NotBlank(message = "基础数据工段主键不能为空")
    private String dataWorkshopId;

    @Schema(description = "基础数据工段名称")
    @NotBlank(message = "基础数据工段名称不能为空")
    private String dataWorkshopName;

    @Schema(description = "基础数据工段-简称(缩写)")
    @NotBlank(message = "基础数据工段-简称(缩写)不能为空")
    private String dataWorkshopAbbreviation;

    @Schema(description = "状态(1-待填写,2-待确认, 3-已确认,4-已拒绝)")
    @NotNull(message = "状态(1-待填写,2-待确认, 3-已确认,4-已拒绝)不能为空")
    private Integer status;

    @Schema(description = "statuus=3,拒绝原因")
    @NotBlank(message = "statuus=3,拒绝原因不能为空")
    private String rejectReason;

    @Schema(description = "完善时间(填写时间)")
    @NotNull(message = "完善时间(填写时间)不能为空")
    private LocalDateTime perfectTime;

    @Schema(description = "确认时间(审核确认时间)")
    @NotNull(message = "确认时间(审核确认时间)不能为空")
    private LocalDateTime confirmTime;


    @Schema(description = "计划完成时间")
    private LocalDateTime planCompleteTime;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
