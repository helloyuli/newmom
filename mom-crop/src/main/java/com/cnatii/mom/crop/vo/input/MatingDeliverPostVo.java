package com.cnatii.mom.crop.vo.input;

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
 * 配套交接表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套交接表VO")
public class MatingDeliverPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "交接单号")
    @NotBlank(message = "交接单号不能为空")
    private String matingDeliverCode;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称不能为空")
    private String brandName;

    @Schema(description = "季度code")
    @NotBlank(message = "季度code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    @NotBlank(message = "季度name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    @NotBlank(message = "阶段code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    @NotBlank(message = "阶段name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "工段车间主键")
    @NotBlank(message = "工段车间主键不能为空")
    private String workshopId;

    @Schema(description = "工段车间code")
    @NotBlank(message = "工段车间code不能为空")
    private String workshopCode;

    @Schema(description = "工段车间name")
    @NotBlank(message = "工段车间name不能为空")
    private String workshopName;

    @Schema(description = "班组部门主键")
    @NotBlank(message = "班组部门主键不能为空")
    private String deptId;

    @Schema(description = "班组部门code")
    @NotBlank(message = "班组部门code不能为空")
    private String deptCode;

    @Schema(description = "班组部门name")
    @NotBlank(message = "班组部门name不能为空")
    private String deptName;

    @Schema(description = "货号主键")
    @NotBlank(message = "货号主键不能为空")
    private String colourGroupId;

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "接收人用户id")
    @NotBlank(message = "接收人用户id不能为空")
    private String receiveUserId;

    @Schema(description = "接收人name")
    @NotBlank(message = "接收人name不能为空")
    private String receiveUserName;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

    @Schema(description = "审核状态(0:待审核|1:审核中|2:已审核)")
    @NotNull(message = "审核状态(0:待审核|1:审核中|2:已审核)不能为空")
    private Integer auditStatus;

}
