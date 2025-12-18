package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 班组管理表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新班组管理表VO")
public class WorkTeamPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;


    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "人均日产量")
    private BigDecimal dailyProduction;

    @Schema(description = "班组类型")
    private String teamType;

    @Schema(description = "班组类型name")
    private String teamTypeName;

    @Schema(description = "成员列表")
    @NotNull(message = "成员")
    private List<WorkTeamPersonPostVo> workTeamPersonList;
}
