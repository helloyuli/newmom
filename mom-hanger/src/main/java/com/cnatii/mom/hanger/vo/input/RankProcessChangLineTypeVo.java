package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 人机工序修改线内线外实体类
 *
 * @author WangY
 * @date 2024/01/16
 */
@Data
public class RankProcessChangLineTypeVo {

    @Schema(description = "人机排位主键")
    @NotBlank(message = "人机排位主键不能为空")
    private String rankId;

    @Schema(description = "工序主键")
    @NotBlank(message = "工序主键不能为空")
    private String processId;

    @Schema(description = "产线类型")
    @NotNull(message = "产线类型不能为空")
    private Integer lineType;
}
