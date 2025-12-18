package com.cnatii.mom.pdm.vo.input;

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
 * 开发问题汇总明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新开发问题汇总明细表VO")
public class DevelopProblemItemPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "开发问题汇总主表主键")
    private String developProblemId;

    @Schema(description = "基础数据流程配置表Id")
    private String dataProcessConfigId;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "问题描述")
    private String problemDescribe;

    @Schema(description = "问题分类代码")
    private String problemReasonCode;

    @Schema(description = "问题分类名称")
    private String problemReasonName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
