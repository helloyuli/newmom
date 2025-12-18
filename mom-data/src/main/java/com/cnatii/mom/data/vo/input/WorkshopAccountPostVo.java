package com.cnatii.mom.data.vo.input;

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
 * 工段用户关联表VO
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工段用户关联表VO")
public class WorkshopAccountPostVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String tenantId;

    @Schema(description = "工段code")
    private String dataWorkshopCode;

    @Schema(description = "工段主键")
    @NotBlank(message = "工段主键不能为空")
    private String dataWorkshopId;

    @Schema(description = "工段名称")
    private String dataWorkshopName;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String accountUserId;

    @Schema(description = "用户名称")
    private String accountUserName;



}
