package com.cnatii.mom.product.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划主表VO")
public class CropPlanRestockDetailsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "补裁数量")
    private Integer restockNum;

    @Schema(description = "开始编号")
    private Integer startNum;

    @Schema(description = "结束编号")
    private Integer endNum;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "责任人")
    private String responsiblePersonName;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "是否新增辅料(0否|是)")
    private Boolean isAddAccessory;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组名称")
    private String deptName;
}
