package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 公共的
 *
 * @author WangY
 * @date 2025/03/31
 */
@Data
public class CommonOwnerGetVo {

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "用户名")
    private String userName;
}
