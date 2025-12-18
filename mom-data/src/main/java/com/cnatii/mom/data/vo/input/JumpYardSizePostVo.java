package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 跳码配置基础码表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增跳码配置基础码表VO")
public class JumpYardSizePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "度量方法")
    @NotBlank(message = "度量方法不能为空")
    private String measurementMethhod;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位代码说明")
    private String partCodeMemo;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "跳码基础码 尺码详情list")
    private List<JumpYardSizeDetailPostVo> jumpYardSizeDetailList;

}
