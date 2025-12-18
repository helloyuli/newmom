package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 工作指令单表VO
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
@Schema(description = "更新工作指令单表VO")
public class InstructFormPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String id;

    @Schema(description = "1 启用,0 禁用")
    @NotNull(message = "状态不能为空")
    private Integer status;

}
