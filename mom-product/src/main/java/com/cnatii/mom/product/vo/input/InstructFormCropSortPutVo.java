package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 工作指令单裁剪顺序信息表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工作指令单裁剪顺序信息表VO")
public class InstructFormCropSortPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工作指令单裁剪顺序信息表")
    @NotBlank(message = "工作指令单裁剪顺序信息表不能为空")
    private String id;

    @Schema(description = "数量")
    private Integer quality;


    @Schema(description = "顺序号")
    private Integer serialNumber;

}
