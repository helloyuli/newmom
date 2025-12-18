package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName InstructFormCropSortTaskVo
 * @Description
 * @Author fyname
 * @Date 2023-12-06 17:02
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单顺序号VO")
public class InstructFormCropSortTaskVo {

    @Schema(description = "工作指令单顺序号，任务数信息")
    private InstructFormSortVO instructFormSortVO;

    @Schema(description = "工作指令单顺序信息")
    private List<InstructFormCropSortGetVo> getVoList;
}
