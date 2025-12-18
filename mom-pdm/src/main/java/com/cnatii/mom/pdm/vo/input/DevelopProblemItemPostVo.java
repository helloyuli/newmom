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
@Schema(description = "新增开发问题汇总明细表VO")
public class DevelopProblemItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "基础数据流程配置表Id")
    @NotBlank(message = "基础数据流程配置表Id不能为空")
    private String dataProcessConfigId;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "问题描述")
    @NotBlank(message = "问题描述不能为空")
    private String problemDescribe;


    @Schema(description = "问题分类代码")
    private String problemReasonCode;

    @Schema(description = "问题分类名称")
    private String problemReasonName;

}
