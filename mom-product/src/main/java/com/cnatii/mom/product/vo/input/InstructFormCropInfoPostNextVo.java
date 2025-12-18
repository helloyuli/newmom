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
 * 工作指令单裁剪信息设置表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪信息ID和顺序号修改VO")
public class InstructFormCropInfoPostNextVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "指令单顺序")
    @NotNull(message = "指令单顺序不能为空")
    Integer bedCode;

    @Schema(description = "1已排计划 , 0未排计划")
    @NotNull(message = "计划状态不能为空")
    Integer produceStatus;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;


    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

}
