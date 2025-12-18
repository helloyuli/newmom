package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 车缝线外产量上报回显对象
 *
 * @author WangY
 * @date 2024/09/19
 */
@Data
public class YieldApproveSumGetVo {

    @Schema(description = "因为是组合数据，这里使用工序Id")
    private String id;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序code")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "员工报工产量")
    private String reportDayNum;

    @Schema(description = "合计报工产量")
    private Integer sumReportDayNum;

    @Schema(description = "合计领裁数")
    private Integer sumClaimNum;

    @Schema(description = "差异数量")
    private Integer diffNum;

    @Schema(description = "状态")
    private String approveStatusName;

    @Schema(description = "是否停用标志(1-启用,0-停用)")
    private Integer disableFlag;

    @Schema(description = "禁用标志名称")
    private String disableFlagName;
}
