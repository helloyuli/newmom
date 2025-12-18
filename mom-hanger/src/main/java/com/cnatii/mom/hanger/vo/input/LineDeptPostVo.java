package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 吊挂产线班组详情表VO
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂产线班组详情表VO")
public class LineDeptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "部门班组ID")
    @NotBlank(message = "部门班组ID不能为空")
    private String deptId;


    @Schema(description = "组长id")
    @NotBlank(message = "组长id不能为空")
    private String leaderId;


}
