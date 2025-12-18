package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;

/**
 * <p>
 * 裁片抽包记录VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁片抽包记录VO")
public class InstructFormPrintExtractPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "菲票包码ID")
    @NotBlank(message = "菲票包码ID不能为空")
    private String instructFormPrintId;

    @Schema(description = "包次全部编号")
    @NotNull(message = "包次全部编号不能为空")
    private List<Integer> printCodeList;

    @Schema(description = "抽取件数")
    private Integer extractNumber;

    @Schema(description = "抽包编号")
    private List<Integer> extractCodeList;

    @Schema(description = "备注")
    private String memo;

}
