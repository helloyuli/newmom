package com.cnatii.mom.report.vo.input;

import com.cnatii.mom.report.vo.output.YieldApproveGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 修改产量批量修改接口
 *
 * @author WangY
 * @date 2024/09/19
 */
@Data
public class YieldApproveBatchAddVo {

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "顺序号列表")
    private List<Integer> printNextIdList;

    @Schema(description = "修改表格")
    private List<YieldApproveGetVo> yieldList;
}
