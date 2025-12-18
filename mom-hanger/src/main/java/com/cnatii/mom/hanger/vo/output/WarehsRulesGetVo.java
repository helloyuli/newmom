package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "入库规则VO")
public class WarehsRulesGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "入库规则表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "入库规则编号")
    private String rulesCode;

    @Schema(description = "入库规则名称")
    private String rulesName;

    @Schema(description = "组合字段编号集合")
    private List<String> rulesGroups;

    @Schema(description = "组合字段编号")
    private String rulesGroup;

    @Schema(description = "组合字段名称")
    private String rulesGroupName;

    @Schema(description = "规则状态(0:未启用|默认1:已启用)")
    private Boolean rulesStatus;

    @Schema(description = "规则描述")
    private String rulesRemark;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;



}
