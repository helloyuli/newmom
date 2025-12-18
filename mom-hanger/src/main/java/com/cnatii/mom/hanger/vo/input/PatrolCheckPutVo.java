package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
@Schema(description = "更新VO")
public class PatrolCheckPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "车间")
    private String workShopId;

    @Schema(description = "车间")
    private String workShopName;

    @Schema(description = "部门")
    private String deptId;

    @Schema(description = "部门")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;
    /**
     * 套装标识单个
     */
    private String suit;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|已同步:99)")
    private Integer status;

    @Schema(description = "检验数")
    private Integer checkNumber;

    @Schema(description = "不良数")
    private Integer badNumber;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "耗时（分钟数）")
    private Integer timeConsuming;

    @Schema(description = "工艺核对")
    private String processVerification;

    @Schema(description = "瑕疵列表")
    @NotEmpty(message = "瑕疵列表不能为空")
    @Valid
    private List<PatrolCheckBadPostVo> badList;
}
