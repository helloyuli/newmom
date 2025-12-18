package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 固定薪及非福利性补贴VO
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "固定薪及非福利性补贴VO")
public class WelfareSubsidiesGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "固定薪及非福利性补贴")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "项目")
    private String project;

    @Schema(description = "金额")
    private BigDecimal amountOfMoney;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
