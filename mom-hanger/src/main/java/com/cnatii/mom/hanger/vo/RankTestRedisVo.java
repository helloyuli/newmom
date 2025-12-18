package com.cnatii.mom.hanger.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 测试接口
 *
 * @author WangY
 * @date 2023/11/28
 */
@Data
public class RankTestRedisVo {

    @Schema(description = "货号")
    @NotBlank(message = "货号不可为空")
    private String articleNo;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线主键不可为空")
    private String lineId;

    @Schema(description = "衣架列表")
    @NotEmpty(message = "衣架列表不可为空")
    private List<String> carrierCodeList;
}
