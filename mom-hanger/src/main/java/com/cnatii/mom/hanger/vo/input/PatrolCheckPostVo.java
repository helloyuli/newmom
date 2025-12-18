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
 * @since 2025-06-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class PatrolCheckPostVo implements Serializable {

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
    /**
     * 套装标识单个
     */
    private String suit;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "检验数")
    @NotNull(message = "检验数不能为空")
    private Integer checkNumber;

    @Schema(description = "不良数")
    @NotNull(message = "不良数不能为空")
    private Integer badNumber;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "耗时（分钟数）")
    @NotNull(message = "耗时（分钟数）不能为空")
    private Integer timeConsuming;

    @Schema(description = "工艺核对")
    @NotBlank(message = "工艺核对不能为空")
    private String processVerification;

    @Schema(description = "瑕疵列表")
    private List<PatrolCheckBadPostVo> badList;

}
