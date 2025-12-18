package com.cnatii.mom.hanger.vo.input;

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
@Schema(description = "更新吊挂产线班组详情表VO")
public class LineDeptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线班组主键")
    @NotBlank(message = "吊挂产线班组主键不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "吊挂产线主键")
    private String hangerLineId;

    @Schema(description = "部门班组ID")
    private String deptId;

    @Schema(description = "部门班组Name")
    private String deptName;

    @Schema(description = "组长id")
    private String leaderId;

    @Schema(description = "组长name")
    private String leaderName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
