package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 请求删除表VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "请求删除表VO")
public class DeleteInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "裁剪指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "裁剪任务分配单id")
    @NotBlank(message = "裁剪任务分配单主键不能为空")
    private String cropInstructFormAllocationId;

    @Schema(description = "床次号")
    @NotBlank(message = "床次号不能为空")
    private Integer bedNum;
}
