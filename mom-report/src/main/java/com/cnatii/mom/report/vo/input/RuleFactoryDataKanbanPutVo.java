package com.cnatii.mom.report.vo.input;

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
 * 工厂数据看板规则VO
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工厂数据看板规则VO")
public class RuleFactoryDataKanbanPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "规则code")
    private String code;

    @Schema(description = "区域类型(1-本年度数据 2-季度数据  3-数据监控 4-今日概览)")
    private Integer regionType;

    @Schema(description = "展示类型 0-真实数据  1-添加前置数量  2-固定数量")
    private Integer showType;

    @Schema(description = "显示使用状态(0:未启用|默认1:已启用)")
    private Boolean showStatus;

    @Schema(description = "展示类型配置,使用 , 拼接(0,1,2),同展示类型")
    private String typeConfigure;

    @Schema(description = "自定义数量")
    private BigDecimal customNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
