package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 补裁计划明细表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "补裁计划明细表VO")
public class RestockPlanDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "补裁计划明细主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组名称")
    private String deptName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "顺序号")
    private Integer sortNumber;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "补裁数量")
    private Integer restockNum;

    @Schema(description = "是否新增辅料(0否|是)")
    private Boolean isAddAccessory;

    @Schema(description = "责任人名称")
    private String responsiblePersonName;

    @Schema(description = "备注")
    private String remark;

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


}
