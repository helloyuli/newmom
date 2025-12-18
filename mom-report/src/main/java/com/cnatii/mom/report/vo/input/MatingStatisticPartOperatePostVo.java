package com.cnatii.mom.report.vo.input;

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
import java.util.List;

/**
 * <p>
 * 报工记录配套裁片参与表VO
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工记录配套裁片参与表VO")
public class MatingStatisticPartOperatePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式裁片ID")
//    @NotBlank(message = "款式裁片ID不能为空")
    private String modelPartId;

    @Schema(description = "款式裁片名称")
//    @NotBlank(message = "款式裁片名称不能为空")
    private String modelPartName;

    @Schema(description = "使用状态 1-是 0-否")
//    @NotNull(message = "使用状态 1-是 0-否不能为空")
    private Integer useStatus;

    transient List<String> modelPartIdList;

}
