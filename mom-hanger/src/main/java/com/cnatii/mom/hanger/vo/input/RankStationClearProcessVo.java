package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 站位清除工序对象
 *
 * @author WangY
 * @date 2024/01/17
 */
@Data
public class RankStationClearProcessVo {


    @Schema(description = "人机排位站位主键")
    @NotBlank(message = "人机排位站位主键不能为空")
    private String rankStationId;
}
