package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
 * 工作进度统计查询VO（精简版）
 * </p>
 *
 * @author hucj
 * @since 2025-12-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作进度统计查询VO")
public class StatWorkProgressQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "角色类型不能为空")
    @Schema(description = "角色类型：CUTTING_TEAM,MERCHANDISER,PATTERN_MASTER,MARKER_MASTER", required = true)
    private String roleType;

}
