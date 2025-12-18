package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人机排位站位工序表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位站位工序表VO")
public class RankStationProcessGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "人机排位站位表")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "人机排位主表主键")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    private String rankStationId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "产线类型")
    private Integer lineType;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "标准工时")
    private Integer standTime;

    @Schema(description = "排单时间(秒)")
    private Integer leadTime;

    @Schema(description = "状态")
    private Integer status;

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

    @Schema(description = "下一道工序主键")
    private String nextProcessId;

    @Schema(description = "上一个工序的主键")
    private String beforeProcessId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "上一道工序代码")
    private String beforeProcessCode;

    @Schema(description = "下一道工序代码")
    private String nextProcessCode;

    @Schema(description = "回流标志(0-不回流,1-回流)")
    private Integer reflowFlag;

    @Schema(description = "回流标志名称")
    private String reflowFlagName;
}
