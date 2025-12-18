package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName InstructFormSortVO
 * @Description
 * @Author fyname
 * @Date 2023-12-06 16:47
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单顺序号VO")
public class InstructFormSortVO {

    @Schema(description = "顺序号总数")
    private Integer sortNum;

    @Schema(description = "任务总数")
    private Integer taskNum;
}
