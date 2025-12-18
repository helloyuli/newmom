package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工序库历史表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工序库历史表VO")
public class ProcessLibHisPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工序库历史表主键")
    @NotBlank(message = "工序库历史表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序库主键")
    private String processId;

    @Schema(description = "工序版本")
    private Integer version;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改人名称")
    private String creator;

    @Schema(description = "修改人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private LocalDateTime createTime;

}
