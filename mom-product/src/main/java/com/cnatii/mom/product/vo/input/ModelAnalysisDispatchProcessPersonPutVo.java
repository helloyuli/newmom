package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序派工员工表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工序派工员工表VO")
public class ModelAnalysisDispatchProcessPersonPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "派工主键")
    private String dispatchId;



    @Schema(description = "派工工序主键")
    private String dispatchProcessId;

    @Schema(description = "启用标识(0-关闭,1-启用)")
    private Boolean openFlag;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "员工主键")
    private String userId;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "员工工号")
    private String userWorkNo;

    @Schema(description = "分配比例")
    private BigDecimal allocationRatio;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "派工主键")
    private List<String> dispatchIdList;

}
