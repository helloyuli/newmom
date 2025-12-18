package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName SeparationPaperVo
 * @Description
 * @Author fyname
 * @Date 2024-03-05 16:49
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "割纸信息VO")
public class SeparationPaperVo {


    /**
     * 新增任务分配之后，这个地方本来应该叫裁剪任务分配主键的,这里做兼容
     */
//    @Schema(description = "裁剪任务单主键")
//    @NotBlank(message = "裁剪任务单主键不能为空")
//    private String id;


    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;

    @Schema(description = "割纸信息")
    @NotBlank(message = "割纸信息不能为空")
    private String separationPaper;
}
