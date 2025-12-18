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
import java.util.List;

/**
 * <p>
 * 入库规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新入库规则VO")
public class WarehsRulesPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "入库规则表主键")
    @NotBlank(message = "入库规则表主键不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "入库规则编号")
    private String rulesCode;

    @Schema(description = "入库规则名称")
    private String rulesName;

    @Schema(description = "规则状态(0:未启用|默认1:已启用)")
    private Boolean rulesStatus;

    @Schema(description = "规则描述")
    private String rulesRemark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "规则标识列表", example = "")
    private List<String> rulesGroups;

}
