package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置基础码详情表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增跳码配置基础码详情表VO")
public class ModelJumpYardSizeDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "跳码主表ID")
    @NotBlank(message = "跳码主表ID不能为空")
    private String jumpYardId;

    @Schema(description = "跳码基础尺码主键")
    @NotBlank(message = "跳码基础尺码主键不能为空")
    private String jumpYardSizeId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String sizeLabel;

    @Schema(description = "尺码数据")
    @NotBlank(message = "尺码数据不能为空")
    private String sizeData;

    @Schema(description = "尺码类型：1-正常尺码 2-基础尺码")
    @NotNull(message = "尺码类型：1-正常尺码 2-基础尺码不能为空")
    private Integer sizeType;

    @Schema(description = "排序号")
    @NotNull(message = "排序号不能为空")
    private Integer sortNum;

}
