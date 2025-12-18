package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class QualityCheckPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "车间")
    @NotBlank(message = "车间不能为空")
    private String workShopId;

    @Schema(description = "车间")
    @NotBlank(message = "车间不能为空")
    private String workShopName;

    @Schema(description = "部门")
    @NotBlank(message = "部门不能为空")
    private String deptId;

    @Schema(description = "部门")
    @NotBlank(message = "部门不能为空")
    private String deptName;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "国家")
    private String country;
    /**
     * 套装标识单个
     */
    private String suit;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "检验数")
    @NotNull(message = "检验数不能为空")
    private Integer checkNumber;
    /**
     * 合格数
     */
    @Schema(description = "合格数")
    @NotNull(message = "合格数不能为空")
    private Integer passNumber;

    @Schema(description = "不良数")
    @NotNull(message = "不良数不能为空")
    private Integer badNumber;

    @Schema(description = "备注")
    private String remark;

    private List<QualityCheckBadPostVo> badList;
    @NotNull(message = "尺码不能为空")
    private List<QualityCheckSizePostVo> sizeList;
}
