package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 员工线平衡回显对象
 *
 * @author WangY
 * @date 2023/11/29
 */
@Data
public class RankUserBalanceGetVo {

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "线平衡率")
    private String rate;
}
